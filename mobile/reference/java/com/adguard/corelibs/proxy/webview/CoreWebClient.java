package com.adguard.corelibs.proxy.webview;

import android.graphics.Bitmap;
import android.net.Uri;
import android.util.Base64;
import android.util.Log;
import android.util.Pair;
import android.webkit.CookieManager;
import android.webkit.JavascriptInterface;
import android.webkit.ServiceWorkerClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.browser.trusted.sharing.ShareTarget;
import ch.qos.logback.classic.spi.CallerData;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import com.adguard.corelibs.network.OutboundProxyConfig;
import com.adguard.corelibs.network.OutboundProxyMode;
import com.adguard.corelibs.proxy.HttpHeader;
import com.adguard.corelibs.proxy.HttpHeaders;
import com.adguard.corelibs.proxy.ProxyFilter;
import com.adguard.corelibs.proxy.ProxyUtils;
import com.fasterxml.jackson.core.JsonLocation;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p457q9.MessageFormatter;

/* JADX INFO: loaded from: classes2.dex */
@RequiresApi(api = 24)
public class CoreWebClient extends WebViewClient implements Closeable {
    private final int MAX_REDIRECTS;
    private int attachmentIdCounter;
    private final Map<WebView, AttachmentsManager> attachmentsManagers;
    private Pair<String, AuthInfo> lastAuthorization;
    private final Object lastAuthorizationLock;
    private long nativePtr;
    private final ReentrantReadWriteLock nativePtrLock;
    private final ConcurrentHashMap<Integer, byte[]> postDataMap;
    private ProxyFilter proxyFilter;
    public final ServiceWorkerClient serviceWorkerClient;
    private Settings settings;
    private final WeakHashMap<WebView, ViewInfo> viewInfoByView;

    public class AttachmentsManager {
        public AttachmentsManager() {
        }

        @JavascriptInterface
        public int getCurrentAttachmentId() {
            return CoreWebClient.access$008(CoreWebClient.this);
        }

        @JavascriptInterface
        public int saveAttachmentData(int i10, String str) {
            CoreWebClient.this.postDataMap.put(Integer.valueOf(i10), Base64.decode(str, 0));
            return i10;
        }
    }

    public static class AuthInfo {
        String authPart;

        public AuthInfo(String str) {
            this.authPart = str;
        }
    }

    public static class AutoLock implements AutoCloseable {
        private final Lock lock;

        public AutoLock(Lock lock) {
            this.lock = lock;
            lock.lock();
        }

        @Override // java.lang.AutoCloseable
        public void close() {
            this.lock.unlock();
        }
    }

    public static class Settings {
        public int localDnsProxyTcpPort;
        public int mainFrameTimeoutMs;

        @Nullable
        public OutboundProxyConfig outboundProxyConfig;
        public int resourcesTimeoutMs;
    }

    public static class ViewInfo {
        public int blockedCount;
        public byte[] certificate;
        public String domain;
        public boolean isCertificateValid;
        public boolean isErrorPage;
        public int redirectCount;
        public String url;
    }

    public CoreWebClient(int i10, ProxyFilter proxyFilter, Settings settings) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.nativePtrLock = reentrantReadWriteLock;
        this.attachmentsManagers = new WeakHashMap();
        this.lastAuthorizationLock = new Object();
        this.viewInfoByView = new WeakHashMap<>();
        this.MAX_REDIRECTS = 20;
        this.postDataMap = new ConcurrentHashMap<>();
        this.attachmentIdCounter = 1;
        this.serviceWorkerClient = new ServiceWorkerClient() { // from class: com.adguard.corelibs.proxy.webview.CoreWebClient.1
            @Override // android.webkit.ServiceWorkerClient
            @Nullable
            public WebResourceResponse shouldInterceptRequest(WebResourceRequest webResourceRequest) {
                return CoreWebClient.this.shouldInterceptRequest((WebView) null, webResourceRequest);
            }
        };
        this.proxyFilter = proxyFilter;
        this.settings = settings;
        AutoLock autoLock = new AutoLock(reentrantReadWriteLock.writeLock());
        try {
            this.nativePtr = init(i10, ProxyUtils.getCertificates());
            setOutboundProxyConfig(settings.outboundProxyConfig);
            setDnsProxyPort(this.nativePtr, settings.localDnsProxyTcpPort);
            autoLock.close();
        } catch (Throwable th) {
            try {
                autoLock.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static /* synthetic */ int access$008(CoreWebClient coreWebClient) {
        int i10 = coreWebClient.attachmentIdCounter;
        coreWebClient.attachmentIdCounter = i10 + 1;
        return i10;
    }

    private static native void close(long j10);

    private Uri computeRedirectUrl(HttpHeaders httpHeaders, HttpHeaders httpHeaders2) {
        Uri uriResolveUri;
        if (httpHeaders2.getStatus() < 300 || httpHeaders2.getStatus() > 399) {
            return null;
        }
        for (HttpHeader httpHeader : httpHeaders2.getHeaders()) {
            if (httpHeader.getName().equalsIgnoreCase("location") && (uriResolveUri = resolveUri(httpHeaders, httpHeader.getValue())) != null) {
                return uriResolveUri;
            }
        }
        return null;
    }

    private Map<String, String> convertHttpHeadersToMap(HttpHeaders httpHeaders) {
        HashMap map = new HashMap();
        for (HttpHeader httpHeader : httpHeaders.getHeaders()) {
            if (!httpHeader.getName().equalsIgnoreCase("Content-Type")) {
                if (map.containsKey(httpHeader.getName())) {
                    map.put(httpHeader.getName(), ((String) map.get(httpHeader.getName())) + ", " + httpHeader.getValue());
                } else {
                    map.put(httpHeader.getName(), httpHeader.getValue());
                }
            }
        }
        return map;
    }

    private HttpHeaders convertRequestToHttpHeaders(WebResourceRequest webResourceRequest, Uri uri) {
        String str;
        if (uri == null) {
            uri = webResourceRequest.getUrl();
        }
        String encodedPath = uri.getEncodedPath();
        if (uri.getQuery() != null) {
            encodedPath = (encodedPath + CallerData.f14938NA) + uri.getEncodedQuery();
        }
        String str2 = encodedPath;
        String authority = uri.getAuthority();
        Objects.requireNonNull(authority);
        int iLastIndexOf = authority.lastIndexOf(64);
        if (iLastIndexOf != -1) {
            String strSubstring = authority.substring(0, iLastIndexOf);
            authority = authority.substring(iLastIndexOf + 1);
            str = strSubstring;
        } else {
            str = null;
        }
        HttpHeaders httpHeaders = new HttpHeaders(webResourceRequest.getMethod(), uri.getScheme(), authority, str2, 0, null);
        for (Map.Entry<String, String> entry : webResourceRequest.getRequestHeaders().entrySet()) {
            httpHeaders.putHeader(new HttpHeader(entry.getKey(), processRequestHeaderValue(entry)));
        }
        if (str != null) {
            synchronized (this) {
                this.lastAuthorization = new Pair<>(authority, new AuthInfo(str));
            }
        } else {
            synchronized (this) {
                try {
                    Pair<String, AuthInfo> pair = this.lastAuthorization;
                    if (pair != null && ((String) pair.first).equals(authority)) {
                        str = ((AuthInfo) this.lastAuthorization.second).authPart;
                    } else if (webResourceRequest.isForMainFrame()) {
                        this.lastAuthorization = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (str != null) {
            httpHeaders.putHeader(new HttpHeader("Authorization", "Basic " + Base64.encodeToString(str.getBytes(StandardCharsets.UTF_8), 2)));
        }
        if (webResourceRequest.isForMainFrame()) {
            httpHeaders.putHeader(new HttpHeader("Pragma", "no-cache"));
            httpHeaders.putHeader(new HttpHeader("Cache-Control", "no-cache"));
            httpHeaders.putHeader(new HttpHeader("Sec-Fetch-Dest", "document"));
            httpHeaders.putHeader(new HttpHeader("Sec-Fetch-Mode", "navigate"));
            httpHeaders.putHeader(new HttpHeader("Sec-Fetch-Site", "user"));
            httpHeaders.putHeader(new HttpHeader("Sec-Fetch-User", "?1"));
            httpHeaders.putHeader(new HttpHeader("Accept-Encoding", "gzip, deflate, br, zstd"));
            httpHeaders.putHeader(new HttpHeader("Accept-Language", "en-CY,en-US;q=0.9,en;q=0.8"));
        }
        return httpHeaders;
    }

    private static native void delete(long j10);

    private static String extractRealm(String str) {
        Matcher matcher = Pattern.compile("realm=\"([^\"]*)\"").matcher(str);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return null;
    }

    private String getHost(Uri uri) {
        String authority = uri.getAuthority();
        Objects.requireNonNull(authority);
        return authority.replaceAll("^.*@", "");
    }

    private String[] getMimeTypeAndCharset(HttpHeaders httpHeaders) {
        for (HttpHeader httpHeader : httpHeaders.getHeaders()) {
            if (httpHeader.getName().equalsIgnoreCase("Content-Type")) {
                return splitContentType(httpHeader.getValue());
            }
        }
        return new String[2];
    }

    private static native byte[] getTooManyRedirectsPage();

    private native String getWebViewAppName();

    private WebResourceResponse handleHttpAuthentication(final WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        final String host = getHost(webResourceRequest.getUrl());
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        final AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
        final String strExtractRealm = null;
        for (Map.Entry<String, String> entry : webResourceResponse.getResponseHeaders().entrySet()) {
            if ("Www-Authenticate".equalsIgnoreCase(entry.getKey())) {
                strExtractRealm = extractRealm(entry.getValue());
            }
        }
        webView.post(new Runnable() { // from class: com.adguard.corelibs.proxy.webview.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f24988e.lambda$handleHttpAuthentication$3(webView, atomicBoolean, host, atomicBoolean2, strExtractRealm);
            }
        });
        synchronized (this.lastAuthorizationLock) {
            if (!atomicBoolean.get()) {
                try {
                    this.lastAuthorizationLock.wait(40000L);
                } catch (InterruptedException e10) {
                    throw new RuntimeException(e10);
                }
            }
        }
        if (atomicBoolean2.get()) {
            return shouldInterceptRequest(webView, webResourceRequest);
        }
        return null;
    }

    private RequestResult handleTooManyRedirects(int i10, boolean z9) {
        if (z9 || i10 != 0) {
            return null;
        }
        RequestResult requestResult = new RequestResult();
        requestResult.isResponseError = true;
        requestResult.response = new WebResourceResponse("text/plain", null, new ByteArrayInputStream(new byte[0]));
        return requestResult;
    }

    private static native long init(int i10, byte[][] bArr);

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ViewInfo lambda$doUpdateVisitedHistory$5(WebView webView) {
        return new ViewInfo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ViewInfo lambda$getViewInfo$4(WebView webView) {
        return new ViewInfo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleHttpAuthentication$2(AtomicBoolean atomicBoolean, String str, AtomicBoolean atomicBoolean2, String str2, String str3) {
        synchronized (this.lastAuthorizationLock) {
            try {
                atomicBoolean.set(true);
                if (str2 != null && str3 != null) {
                    this.lastAuthorization = new Pair<>(str, new AuthInfo(str2 + CoreConstants.COLON_CHAR + str3));
                    atomicBoolean2.set(true);
                }
                this.lastAuthorizationLock.notifyAll();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleHttpAuthentication$3(WebView webView, final AtomicBoolean atomicBoolean, final String str, final AtomicBoolean atomicBoolean2, String str2) {
        onReceivedCoreHttpAuthRequest(webView, new BiConsumer() { // from class: com.adguard.corelibs.proxy.webview.c
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                this.f24982a.lambda$handleHttpAuthentication$2(atomicBoolean, str, atomicBoolean2, (String) obj, (String) obj2);
            }
        }, str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ViewInfo lambda$shouldInterceptRequest$0(WebView webView) {
        return new ViewInfo();
    }

    private static void log(String str, Object... objArr) {
        Log.i("CoreWebClient", MessageFormatter.m37660a(str, objArr).m37658a());
    }

    private RequestResult performFilteredRequest(ProxyFilter proxyFilter, WebResourceRequest webResourceRequest, byte[] bArr, int i10, Uri uri) {
        AutoLock autoLock = new AutoLock(this.nativePtrLock.readLock());
        try {
            if (this.nativePtr != 0) {
                RequestResult requestResultPerformFilteredRequest = performFilteredRequest(proxyFilter, webResourceRequest, bArr, i10, uri, 20);
                autoLock.close();
                return requestResultPerformFilteredRequest;
            }
            RequestResult requestResult = new RequestResult();
            requestResult.response = new WebResourceResponse("text/plain", null, JsonLocation.MAX_CONTENT_SNIPPET, "CoreWebClient is closing", Collections.emptyMap(), new ByteArrayInputStream(new byte[0]));
            requestResult.isResponseError = true;
            autoLock.close();
            return requestResult;
        } catch (Throwable th) {
            try {
                autoLock.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private static native Object[] performFilteredRequest0(long j10, long j11, HttpHeaders httpHeaders, byte[] bArr, int i10, boolean z9, boolean z10, boolean z11);

    private String processRequestHeaderValue(Map.Entry<String, String> entry) {
        return entry.getKey().equalsIgnoreCase("Sec-Ch-Ua") ? entry.getValue().replace("Android WebView", "Google Chrome") : entry.getValue();
    }

    private Pair<Integer, String> sanitizeStatus(HttpHeaders httpHeaders) {
        if (httpHeaders.getStatus() < 300 || httpHeaders.getStatus() > 399) {
            return (httpHeaders.getStatusString() == null || httpHeaders.getStatusString().isEmpty()) ? new Pair<>(Integer.valueOf(httpHeaders.getStatus()), "Processed") : new Pair<>(Integer.valueOf(httpHeaders.getStatus()), httpHeaders.getStatusString());
        }
        return new Pair<>(200, "Processed with status code changed from " + httpHeaders.getStatus());
    }

    private void setCookiesFromResponseHeaders(String str, HttpHeaders httpHeaders) {
        for (HttpHeader httpHeader : httpHeaders.getHeaders()) {
            if (httpHeader.getName().equalsIgnoreCase("Set-Cookie")) {
                CookieManager.getInstance().setCookie(str, httpHeader.getValue());
            }
        }
    }

    private static native void setDnsProxyPort(long j10, int i10);

    private static native void setOutboundProxyConfig(long j10, OutboundProxyConfig outboundProxyConfig);

    /* JADX WARN: Code duplicated, block: B:7:0x0028  */
    public static String[] splitContentType(String str) {
        String strTrim;
        String[] strArrSplit = str.split(";", 2);
        String strTrim2 = strArrSplit[0].trim();
        if (strArrSplit.length > 1) {
            String[] strArrSplit2 = strArrSplit[1].trim().split("=");
            if (strArrSplit2.length > 1) {
                strTrim = strArrSplit2[1].trim();
            } else {
                strTrim = null;
            }
        } else {
            strTrim = null;
        }
        return new String[]{strTrim2, strTrim};
    }

    public String changeFilteringState(WebView webView, boolean z9) {
        String str = getViewInfo(webView).domain;
        ProxyFilter proxyFilterUpref = this.proxyFilter.upref();
        try {
            String strChangeFilteringState = proxyFilterUpref.changeFilteringState(str, z9);
            proxyFilterUpref.close();
            return strChangeFilteringState;
        } catch (Throwable th) {
            if (proxyFilterUpref != null) {
                try {
                    proxyFilterUpref.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        AutoLock autoLock = new AutoLock(this.nativePtrLock.readLock());
        try {
            long j10 = this.nativePtr;
            if (j10 == 0) {
                autoLock.close();
                return;
            }
            close(j10);
            autoLock.close();
            AutoLock autoLock2 = new AutoLock(this.nativePtrLock.writeLock());
            try {
                long j11 = this.nativePtr;
                if (j11 == 0) {
                    autoLock2.close();
                    return;
                }
                delete(j11);
                this.nativePtr = 0L;
                autoLock2.close();
            } catch (Throwable th) {
                try {
                    autoLock2.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            try {
                autoLock.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    @Override // android.webkit.WebViewClient
    public void doUpdateVisitedHistory(WebView webView, String str, boolean z9) {
        synchronized (this) {
            this.viewInfoByView.computeIfAbsent(webView, new Function() { // from class: com.adguard.corelibs.proxy.webview.b
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return CoreWebClient.lambda$doUpdateVisitedHistory$5((WebView) obj);
                }
            }).redirectCount = 0;
        }
        super.doUpdateVisitedHistory(webView, str, z9);
    }

    public ProxyFilter.FilteringState getFilteringState(WebView webView) {
        String str = getViewInfo(webView).url;
        ProxyFilter proxyFilterUpref = this.proxyFilter.upref();
        try {
            ProxyFilter.FilteringState filteringState = proxyFilterUpref.getFilteringState(str, getWebViewAppName());
            proxyFilterUpref.close();
            return filteringState;
        } catch (Throwable th) {
            if (proxyFilterUpref != null) {
                try {
                    proxyFilterUpref.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public ViewInfo getViewInfo(WebView webView) {
        ViewInfo viewInfo;
        synchronized (this) {
            ViewInfo viewInfoComputeIfAbsent = this.viewInfoByView.computeIfAbsent(webView, new Function() { // from class: com.adguard.corelibs.proxy.webview.a
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return CoreWebClient.lambda$getViewInfo$4((WebView) obj);
                }
            });
            viewInfo = new ViewInfo();
            viewInfo.redirectCount = viewInfoComputeIfAbsent.redirectCount;
            viewInfo.url = viewInfoComputeIfAbsent.url;
            viewInfo.domain = viewInfoComputeIfAbsent.domain;
            viewInfo.blockedCount = viewInfoComputeIfAbsent.blockedCount;
            viewInfo.isErrorPage = viewInfoComputeIfAbsent.isErrorPage;
            viewInfo.certificate = viewInfoComputeIfAbsent.certificate;
            viewInfo.isCertificateValid = viewInfoComputeIfAbsent.isCertificateValid;
        }
        return viewInfo;
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        webView.evaluateJavascript("/* remove service workers */\nif ('serviceWorker' in navigator) {\n    navigator.serviceWorker.getRegistrations()\n        .then(registrations => {\n            registrations.forEach(reg => reg.unregister());\n            if (registrations.length !== 0) {\n                window.location.reload();\n            }\n        });\n}\ndelete navigator.__proto__.serviceWorker;", null);
        OutboundProxyConfig outboundProxyConfig = this.settings.outboundProxyConfig;
        if (outboundProxyConfig == null || outboundProxyConfig.getMode() == OutboundProxyMode.DIRECT) {
            super.onPageStarted(webView, str, bitmap);
        } else {
            webView.evaluateJavascript("(async function () {\nfunction bufferToBase64(buffer) {\n    // Base64 encoding table\n    const base64Table = 'ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/';\n\n    // Convert buffer (ArrayBuffer or Uint8Array) to a Uint8Array\n    const uint8Array = buffer instanceof Uint8Array ? buffer : new Uint8Array(buffer);\n\n    let base64 = '';\n    let padding = '';\n    const length = uint8Array.length;\n\n    // Process input 3 bytes at a time\n    for (let i = 0; i < length; i += 3) {\n        // Get the next 3 bytes (or less if near the end)\n        const byte1 = uint8Array[i] || 0;\n        const byte2 = i + 1 < length ? uint8Array[i + 1] : 0;\n        const byte3 = i + 2 < length ? uint8Array[i + 2] : 0;\n\n        // Encode into 4 Base64 characters\n        const base64Index1 = byte1 >> 2;\n        const base64Index2 = ((byte1 & 0x03) << 4) | (byte2 >> 4);\n        const base64Index3 = ((byte2 & 0x0F) << 2) | (byte3 >> 6);\n        const base64Index4 = byte3 & 0x3F;\n\n        base64 += base64Table[base64Index1];\n        base64 += base64Table[base64Index2];\n        base64 += i + 1 < length ? base64Table[base64Index3] : '=';\n        base64 += i + 2 < length ? base64Table[base64Index4] : '=';\n    }\n\n    return base64;\n}\n\n    // Save POST data with AttachmentsManager and get __adg_webview_attachment_id__\n    function saveAttachmentDataWithId(id, data) {\n        if (data instanceof FormData) {            data = Array.from(data.entries())\n                .map(([key, value]) => encodeURIComponent(key) + '=' + encodeURIComponent(value))\n                .join('&');\n        }        const utf8EncodedData = new TextEncoder().encode(data);\n        const base64Data = bufferToBase64(utf8EncodedData);\n        attachmentsManager.saveAttachmentData(id, base64Data); // Save and get __adg_webview_attachment_id__\n    }\n\n    // Intercept XMLHttpRequest\n    const originalXHROpen = XMLHttpRequest.prototype.open;\n    XMLHttpRequest.prototype.open = function (method, url) {\n        this._method = method;\n        if (method === 'POST' || method === 'PUT') {\n            const attachmentId = attachmentsManager.getCurrentAttachmentId();\n            console.log('Generated attachment ID for XHR:', attachmentId);\n            url += (url.includes('?') ? '&' : '?') + `__adg_webview_attachment_id__=${attachmentId}`;\n            console.log('Modified URL in open:', url);\n            arguments[1] = url;\n            this._attachmentId = attachmentId;\n        }\n        return originalXHROpen.apply(this, arguments);\n    };\n\n    const originalXHRSend = XMLHttpRequest.prototype.send;\n    XMLHttpRequest.prototype.send = function (body) {\n        console.log('Saving attachment body for ID:', this._attachmentId);\n        if (this._method === 'POST' && body && this._attachmentId !== undefined) {\n            saveAttachmentDataWithId(this._attachmentId, body); // Save POST data\n        }\n        return originalXHRSend.apply(this, arguments);\n    };\n\n    // Intercept fetch\n    const originalFetch = window.fetch;\n    window.fetch = function (input, init) {\n        let url = typeof input === 'string' ? input : input.url;\n        const method = (init && init.method) || 'GET';\n\n        if (method === 'POST' || method === 'PUT') {\n            const attachmentId = attachmentsManager.getCurrentAttachmentId();\n            console.log('Generated attachment ID for fetch:', attachmentId);\n            url += (url.includes('?') ? '&' : '?') + `__adg_webview_attachment_id__=${attachmentId}`;\n            console.log('Modified URL in fetch:', url);\n\n            // Handle body for fetch requests\n            if (init && init.body) {\n                const body = typeof init.body === 'string' ? init.body : JSON.stringify(init.body);\n                saveAttachmentDataWithId(attachmentId, body);\n            }\n\n            // Update the URL in the request\n            if (typeof input === 'string') {\n                input = url;\n            } else {\n                input = new Request(url, input);\n            }\n        }\n\n        return originalFetch.apply(this, [input, init]);\n    };\n\n    // Intercept form submissions\n    document.addEventListener('submit', function (event) {\n        const form = event.target;\n\n        // Generate a unique Post ID\n        const attachmentId = attachmentsManager.getCurrentAttachmentId();\n        console.log('Generated attachment ID for form:', attachmentId);\n\n        // Modify the action URL to include the __adg_webview_attachment_id__\n        let action = form.action || window.location.href;\n        action += (action.includes('?') ? '&' : '?') + `__adg_webview_attachment_id__=${attachmentId}`;\n        console.log('Modified form action URL:', action);\n\n        // Serialize form data into x-www-form-urlencoded format\n        const formData = new FormData(form);\n\n        // Save the serialized form data\n        saveAttachmentDataWithId(attachmentId, formData);\n\n        // Allow the form to submit with the modified action\n        form.action = action;\n    });\n})();", null);
            super.onPageStarted(webView, str, bitmap);
        }
    }

    public void onReceivedCoreHttpAuthRequest(WebView webView, BiConsumer<String, String> biConsumer, String str, String str2) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    public void prepareWebView(WebView webView) {
        synchronized (this) {
            try {
                if (!this.attachmentsManagers.containsKey(webView)) {
                    AttachmentsManager attachmentsManager = new AttachmentsManager();
                    this.attachmentsManagers.put(webView, attachmentsManager);
                    webView.addJavascriptInterface(attachmentsManager, "attachmentsManager");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Uri resolveUri(HttpHeaders httpHeaders, String str) {
        return Uri.parse(URI.create(new Uri.Builder().scheme(httpHeaders.getScheme()).authority(httpHeaders.getAuthority()).encodedPath(httpHeaders.getPath()).build().toString()).resolve(URI.create(str)).toString());
    }

    public void setCoreWebClientSettings(Settings settings) {
        this.settings = settings;
        setOutboundProxyConfig(settings.outboundProxyConfig);
    }

    public void setOutboundProxyConfig(OutboundProxyConfig outboundProxyConfig) {
        AutoLock autoLock = new AutoLock(this.nativePtrLock.writeLock());
        try {
            long j10 = this.nativePtr;
            if (j10 != 0) {
                setOutboundProxyConfig(j10, outboundProxyConfig);
            }
            autoLock.close();
        } catch (Throwable th) {
            try {
                autoLock.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public void setProxyFilter(ProxyFilter proxyFilter) {
        this.proxyFilter = proxyFilter;
    }

    @Override // android.webkit.WebViewClient
    @Nullable
    public WebResourceResponse shouldInterceptRequest(final WebView webView, WebResourceRequest webResourceRequest) {
        Uri uriBuild;
        byte[] bArr;
        WebResourceResponse webResourceResponse;
        if (Action.FILE_ATTRIBUTE.equalsIgnoreCase(webResourceRequest.getUrl().getScheme())) {
            return null;
        }
        ProxyFilter proxyFilterUpref = this.proxyFilter.upref();
        try {
            if (webResourceRequest.getMethod().equals(ShareTarget.METHOD_POST) || webResourceRequest.getMethod().equals("PUT")) {
                String queryParameter = webResourceRequest.getUrl().getQueryParameter("__adg_webview_attachment_id__");
                byte[] bArrRemove = queryParameter != null ? this.postDataMap.remove(Integer.valueOf(Integer.parseInt(queryParameter))) : null;
                OutboundProxyConfig outboundProxyConfig = this.settings.outboundProxyConfig;
                boolean z9 = (outboundProxyConfig == null || outboundProxyConfig.getMode() == OutboundProxyMode.DIRECT) ? false : true;
                if (bArrRemove == null && (z9 || queryParameter != null)) {
                    HashMap map = new HashMap();
                    map.put("Access-Control-Allow-Origin", "*");
                    WebResourceResponse webResourceResponse2 = new WebResourceResponse("text/plain", null, 200, "OK", map, new ByteArrayInputStream("This POST query is already sent".getBytes(StandardCharsets.UTF_8)));
                    if (proxyFilterUpref != null) {
                        proxyFilterUpref.close();
                    }
                    return webResourceResponse2;
                }
                Uri.Builder builderClearQuery = webResourceRequest.getUrl().buildUpon().clearQuery();
                for (String str : webResourceRequest.getUrl().getQueryParameterNames()) {
                    if (!str.equals("__adg_webview_attachment_id__")) {
                        Iterator<String> it = webResourceRequest.getUrl().getQueryParameters(str).iterator();
                        while (it.hasNext()) {
                            builderClearQuery.appendQueryParameter(str, it.next());
                        }
                    }
                }
                uriBuild = builderClearQuery.build();
                bArr = bArrRemove;
            } else {
                bArr = null;
                uriBuild = null;
            }
            RequestResult requestResultPerformFilteredRequest = performFilteredRequest(proxyFilterUpref, webResourceRequest, bArr, webResourceRequest.isForMainFrame() ? this.settings.mainFrameTimeoutMs : this.settings.resourcesTimeoutMs, uriBuild);
            if (webResourceRequest.isForMainFrame() && (webResourceResponse = requestResultPerformFilteredRequest.response) != null && webResourceResponse.getStatusCode() == 401) {
                WebResourceResponse webResourceResponseHandleHttpAuthentication = handleHttpAuthentication(webView, webResourceRequest, requestResultPerformFilteredRequest.response);
                if (webResourceResponseHandleHttpAuthentication != null) {
                    if (proxyFilterUpref != null) {
                        proxyFilterUpref.close();
                    }
                    return webResourceResponseHandleHttpAuthentication;
                }
            }
            synchronized (this) {
                try {
                    if (webResourceRequest.isForMainFrame() && requestResultPerformFilteredRequest.redirectUrl == null) {
                        this.viewInfoByView.remove(webView);
                    }
                    ViewInfo viewInfoComputeIfAbsent = this.viewInfoByView.computeIfAbsent(webView, new Function() { // from class: com.adguard.corelibs.proxy.webview.d
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            return CoreWebClient.lambda$shouldInterceptRequest$0((WebView) obj);
                        }
                    });
                    if (requestResultPerformFilteredRequest.isBlocked) {
                        viewInfoComputeIfAbsent.blockedCount++;
                    }
                    Uri uri = requestResultPerformFilteredRequest.redirectUrl;
                    if (uri == null) {
                        if (webResourceRequest.isForMainFrame()) {
                            viewInfoComputeIfAbsent.url = webResourceRequest.getUrl().toString();
                            viewInfoComputeIfAbsent.domain = getHost(webResourceRequest.getUrl());
                            viewInfoComputeIfAbsent.isErrorPage = requestResultPerformFilteredRequest.isResponseError;
                            viewInfoComputeIfAbsent.certificate = requestResultPerformFilteredRequest.certificate;
                            viewInfoComputeIfAbsent.isCertificateValid = requestResultPerformFilteredRequest.isCertificateValid;
                        }
                        WebResourceResponse webResourceResponse3 = requestResultPerformFilteredRequest.response;
                        if (proxyFilterUpref != null) {
                            proxyFilterUpref.close();
                        }
                        return webResourceResponse3;
                    }
                    int i10 = viewInfoComputeIfAbsent.redirectCount + 1;
                    viewInfoComputeIfAbsent.redirectCount = i10;
                    if (i10 > 20) {
                        viewInfoComputeIfAbsent.redirectCount = 0;
                        WebResourceResponse webResourceResponse4 = new WebResourceResponse("text/html", null, new ByteArrayInputStream(getTooManyRedirectsPage()));
                        if (proxyFilterUpref != null) {
                            proxyFilterUpref.close();
                        }
                        return webResourceResponse4;
                    }
                    final String string = uri.toString();
                    webView.post(new Runnable() { // from class: com.adguard.corelibs.proxy.webview.e
                        @Override // java.lang.Runnable
                        public final void run() {
                            webView.loadUrl(string);
                        }
                    });
                    WebResourceResponse webResourceResponse5 = new WebResourceResponse("text/plain", null, new ByteArrayInputStream(new byte[0]));
                    if (proxyFilterUpref != null) {
                        proxyFilterUpref.close();
                    }
                    return webResourceResponse5;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            if (proxyFilterUpref == null) {
                throw th2;
            }
            try {
                proxyFilterUpref.close();
                throw th2;
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
                throw th2;
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        return super.shouldOverrideUrlLoading(webView, webResourceRequest);
    }

    public static class RequestResult {
        byte[] certificate;
        boolean isBlocked;
        boolean isBypassed;
        boolean isCertificateValid;
        boolean isResponseError;
        Uri redirectUrl;
        WebResourceResponse response;

        public RequestResult(Uri uri) {
            this.redirectUrl = uri;
        }

        public RequestResult() {
            this(null);
        }
    }

    private RequestResult performFilteredRequest(ProxyFilter proxyFilter, WebResourceRequest webResourceRequest, byte[] bArr, int i10, Uri uri, int i11) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        RequestResult requestResultHandleTooManyRedirects = handleTooManyRedirects(i11, webResourceRequest.isForMainFrame());
        if (requestResultHandleTooManyRedirects != null) {
            return requestResultHandleTooManyRedirects;
        }
        HttpHeaders httpHeadersConvertRequestToHttpHeaders = convertRequestToHttpHeaders(webResourceRequest, uri);
        String string = httpHeadersConvertRequestToHttpHeaders.toUri().toString();
        String cookie = CookieManager.getInstance().getCookie(string);
        if (cookie != null) {
            httpHeadersConvertRequestToHttpHeaders.putHeader(new HttpHeader("Cookie", cookie));
        }
        Object[] objArrPerformFilteredRequest0 = performFilteredRequest0(this.nativePtr, proxyFilter.getNativeHandle(), httpHeadersConvertRequestToHttpHeaders, bArr, i10, webResourceRequest.isForMainFrame(), false, webResourceRequest.hasGesture());
        HttpHeaders httpHeaders = (HttpHeaders) objArrPerformFilteredRequest0[0];
        byte[] bArr2 = (byte[]) objArrPerformFilteredRequest0[1];
        setCookiesFromResponseHeaders(string, httpHeaders);
        Uri uriComputeRedirectUrl = computeRedirectUrl(httpHeadersConvertRequestToHttpHeaders, httpHeaders);
        if (uriComputeRedirectUrl != null) {
            if (webResourceRequest.isForMainFrame()) {
                return new RequestResult(uriComputeRedirectUrl);
            }
            return performFilteredRequest(proxyFilter, webResourceRequest, bArr, Math.max(1, i10 - ((int) (System.currentTimeMillis() - jCurrentTimeMillis))), uriComputeRedirectUrl, i11 - 1);
        }
        RequestResult requestResult = new RequestResult();
        String[] mimeTypeAndCharset = getMimeTypeAndCharset(httpHeaders);
        Pair<Integer, String> pairSanitizeStatus = sanitizeStatus(httpHeaders);
        boolean z9 = objArrPerformFilteredRequest0[6] != null;
        requestResult.isBypassed = z9;
        if (!z9) {
            requestResult.response = new WebResourceResponse(mimeTypeAndCharset[0], mimeTypeAndCharset[1], ((Integer) pairSanitizeStatus.first).intValue(), (String) pairSanitizeStatus.second, convertHttpHeadersToMap(httpHeaders), new ByteArrayInputStream(bArr2));
        }
        requestResult.isResponseError = objArrPerformFilteredRequest0[2] != null;
        requestResult.certificate = (byte[]) objArrPerformFilteredRequest0[3];
        requestResult.isCertificateValid = objArrPerformFilteredRequest0[4] != null;
        requestResult.isBlocked = objArrPerformFilteredRequest0[5] != null;
        return requestResult;
    }
}
