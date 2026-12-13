package p505v2;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.p298ui.activity.AdGuardSchemeSortingActivity;
import com.adguard.corelibs.proxy.ProxyFilter;
import com.adguard.corelibs.proxy.webview.CoreWebClient;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.util.List;
import java.util.function.BiConsumer;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p139N8.Charsets;
import p139N8.Strings2;
import p323e7.Unit;
import p343g5.Navigation2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: v2.g, reason: use source file name */
/* JADX INFO: compiled from: CoreWebViewClient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 <2\u00020\u00012\u00020\u0002:\u0001=B5\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\u001a\u001a\u00020\u00192\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010\u001c\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ#\u0010\u001e\u001a\u00020\u00192\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0019H\u0016¢\u0006\u0004\b \u0010!J%\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b#\u0010$JG\u0010)\u001a\u00020\u00192\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0018\u0010&\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010%2\b\u0010'\u001a\u0004\u0018\u00010\u00032\b\u0010(\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b)\u0010*J\u0019\u0010,\u001a\u0004\u0018\u00010+2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b,\u0010-J!\u00102\u001a\u00020\u00192\b\u0010/\u001a\u0004\u0018\u00010.2\u0006\u00101\u001a\u000200H\u0002¢\u0006\u0004\b2\u00103J\u001f\u00104\u001a\u00020\u00192\u0006\u0010/\u001a\u00020.2\u0006\u00101\u001a\u000200H\u0002¢\u0006\u0004\b4\u00103J\u001f\u00105\u001a\u00020\u00192\u0006\u0010/\u001a\u00020.2\u0006\u00101\u001a\u000200H\u0002¢\u0006\u0004\b5\u00103J\u001f\u00106\u001a\u00020\u00192\u0006\u0010/\u001a\u00020.2\u0006\u00101\u001a\u000200H\u0002¢\u0006\u0004\b6\u00103J\u001f\u00107\u001a\u00020\u00192\u0006\u0010/\u001a\u00020.2\u0006\u00101\u001a\u000200H\u0002¢\u0006\u0004\b7\u00103R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R$\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;¨\u0006>"}, m34209d2 = {"Lv2/g;", "Lcom/adguard/corelibs/proxy/webview/CoreWebClient;", "Ljava/io/Closeable;", "", "namespaceId", "Lcom/adguard/corelibs/proxy/ProxyFilter;", "proxyFilter", "Lcom/adguard/corelibs/proxy/webview/CoreWebClient$Settings;", "settings", "Lkotlin/Function1;", "Lv2/p;", "", "browserDialogListener", "<init>", "(Ljava/lang/String;Lcom/adguard/corelibs/proxy/ProxyFilter;Lcom/adguard/corelibs/proxy/webview/CoreWebClient$Settings;Lkotlin/jvm/functions/Function1;)V", "Landroid/webkit/WebView;", "view", "Landroid/webkit/RenderProcessGoneDetail;", "detail", "onRenderProcessGone", "(Landroid/webkit/WebView;Landroid/webkit/RenderProcessGoneDetail;)Z", "Landroid/webkit/WebResourceRequest;", "request", "Landroid/webkit/WebResourceError;", "error", "Le7/E;", "onReceivedError", "(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;Landroid/webkit/WebResourceError;)V", "shouldOverrideUrlLoading", "(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Z", "s0", "(Lkotlin/jvm/functions/Function1;)V", "close", "()V", "Landroid/webkit/WebResourceResponse;", "shouldInterceptRequest", "(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Landroid/webkit/WebResourceResponse;", "Ljava/util/function/BiConsumer;", "handler", "host", "realm", "onReceivedCoreHttpAuthRequest", "(Landroid/webkit/WebView;Ljava/util/function/BiConsumer;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/adguard/corelibs/proxy/webview/CoreWebClient$ViewInfo;", "N", "(Landroid/webkit/WebView;)Lcom/adguard/corelibs/proxy/webview/CoreWebClient$ViewInfo;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/net/Uri;", "url", "p0", "(Landroid/content/Context;Landroid/net/Uri;)V", "X", "R", "f0", "l0", "e", "Ljava/lang/String;", IntegerTokenConverter.CONVERTER_KEY, "Lkotlin/jvm/functions/Function1;", "j", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class CoreWebViewClient extends CoreWebClient implements Closeable {

    /* JADX INFO: renamed from: k */
    public static final AsyncLoggerDecorator f41039k = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(CoreWebViewClient.class)));

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final String namespaceId;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public Function1<? super PrivateBrowserDialog, Boolean> browserDialogListener;

    /* JADX INFO: renamed from: v2.g$b */
    /* JADX INFO: compiled from: CoreWebViewClient.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lv2/p$g;", "it", "Le7/E;", "a", "(Lv2/p$g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<PrivateBrowserDialog.LogInCredentials, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ BiConsumer<String, String> f41042e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(BiConsumer<String, String> biConsumer) {
            super(1);
            this.f41042e = biConsumer;
        }

        /* JADX INFO: renamed from: a */
        public final void m39196a(PrivateBrowserDialog.LogInCredentials it) {
            Intrinsics3.m34267g(it, "it");
            BiConsumer<String, String> biConsumer = this.f41042e;
            if (biConsumer != null) {
                biConsumer.accept(it.getLogin(), it.getPassword());
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PrivateBrowserDialog.LogInCredentials logInCredentials) {
            m39196a(logInCredentials);
            return Unit.f31232a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoreWebViewClient(String namespaceId, ProxyFilter proxyFilter, CoreWebClient.Settings settings, Function1<? super PrivateBrowserDialog, Boolean> function1) {
        super(2, proxyFilter, settings);
        Intrinsics3.m34267g(namespaceId, "namespaceId");
        Intrinsics3.m34267g(proxyFilter, "proxyFilter");
        Intrinsics3.m34267g(settings, "settings");
        this.namespaceId = namespaceId;
        this.browserDialogListener = function1;
    }

    /* JADX INFO: renamed from: x0 */
    public static final void m39188x0(WebView webView, CoreWebViewClient this$0) {
        Function1<? super PrivateBrowserDialog, Boolean> function1;
        Intrinsics3.m34267g(this$0, "this$0");
        String url = webView.getUrl();
        if (url == null || (function1 = this$0.browserDialogListener) == null) {
            return;
        }
        function1.invoke(new PrivateBrowserDialog.ShareYouTube(url));
    }

    /* JADX INFO: renamed from: N */
    public final CoreWebClient.ViewInfo m39189N(WebView view) {
        if (view != null) {
            return getViewInfo(view);
        }
        return null;
    }

    /* JADX INFO: renamed from: R */
    public final void m39190R(Context context, Uri url) {
        Intent intent = new Intent("android.intent.action.VIEW", url);
        intent.setClass(context, AdGuardSchemeSortingActivity.class);
        intent.addFlags(268435456);
        try {
            context.startActivity(intent);
        } catch (Exception e10) {
            f41039k.error("Failed to open AdGuardSchemeSortingActivity with data: " + url, e10);
        }
    }

    /* JADX INFO: renamed from: X */
    public final void m39191X(Context context, Uri url) {
        Intent intent = new Intent("android.intent.action.VIEW", url);
        List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 0);
        Intrinsics3.m34264d(listQueryIntentActivities);
        if (!(!listQueryIntentActivities.isEmpty())) {
            listQueryIntentActivities = null;
        }
        if (listQueryIntentActivities != null) {
            try {
                context.startActivity(intent);
                return;
            } catch (Exception e10) {
                f41039k.error("Failed to open AdGuard VPN", e10);
                return;
            }
        }
        f41039k.warn("No application found to handle URL: " + url);
    }

    @Override // com.adguard.corelibs.proxy.webview.CoreWebClient, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        setProxyFilter(null);
        this.browserDialogListener = null;
        super.close();
    }

    /* JADX INFO: renamed from: f0 */
    public final void m39192f0(Context context, Uri url) {
        try {
            Intent uri = Intent.parseUri(url.toString(), 1);
            uri.addCategory("android.intent.category.BROWSABLE");
            uri.setSelector(null);
            uri.addFlags(268435456);
            context.startActivity(uri);
        } catch (ActivityNotFoundException unused) {
            f41039k.warn("No application found to handle intent scheme URL: " + url);
        } catch (Exception e10) {
            f41039k.error("Failed to handle intent scheme URL: " + url, e10);
        }
    }

    /* JADX INFO: renamed from: l0 */
    public final void m39193l0(Context context, Uri url) {
        Intent intent = new Intent("android.intent.action.VIEW", url);
        intent.addFlags(268435456);
        try {
            context.startActivity(intent);
        } catch (ActivityNotFoundException unused) {
            f41039k.warn("No application found to handle URL: " + url);
        } catch (Exception e10) {
            f41039k.error("Failed to handle custom scheme URL: " + url, e10);
        }
    }

    @Override // com.adguard.corelibs.proxy.webview.CoreWebClient
    public void onReceivedCoreHttpAuthRequest(WebView view, BiConsumer<String, String> handler, String host, String realm) {
        Function1<? super PrivateBrowserDialog, Boolean> function1 = this.browserDialogListener;
        if (function1 != null) {
            function1.invoke(new PrivateBrowserDialog.LogIn(view, new b(handler), host));
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
        super.onReceivedError(view, request, error);
        if (request == null || error == null) {
            return;
        }
        AsyncLoggerDecorator asyncLoggerDecorator = f41039k;
        Uri url = request.getUrl();
        CharSequence description = error.getDescription();
        asyncLoggerDecorator.warn("An error occurred while loading " + url + ": [description=" + ((Object) description) + ", code=" + error.getErrorCode() + "], currentUrl = " + (view != null ? view.getUrl() : null));
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView view, RenderProcessGoneDetail detail) {
        Intrinsics3.m34267g(view, "view");
        Intrinsics3.m34267g(detail, "detail");
        if (detail.didCrash()) {
            return false;
        }
        f41039k.error("Handle killed webView's render process");
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        view.destroy();
        return true;
    }

    /* JADX INFO: renamed from: p0 */
    public final void m39194p0(Context context, Uri url) {
        if (context == null) {
            return;
        }
        String scheme = url.getScheme();
        if (scheme != null) {
            int iHashCode = scheme.hashCode();
            if (iHashCode != -1183762788) {
                if (iHashCode != -1144835998) {
                    if (iHashCode == 526198098 && scheme.equals("adguardvpn")) {
                        m39191X(context, url);
                        return;
                    }
                } else if (scheme.equals("adguard")) {
                    m39190R(context, url);
                    return;
                }
            } else if (scheme.equals("intent")) {
                m39192f0(context, url);
                return;
            }
        }
        m39193l0(context, url);
    }

    /* JADX INFO: renamed from: s0 */
    public final void m39195s0(Function1<? super PrivateBrowserDialog, Boolean> browserDialogListener) {
        this.browserDialogListener = browserDialogListener;
    }

    @Override // com.adguard.corelibs.proxy.webview.CoreWebClient, android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(final WebView view, WebResourceRequest request) {
        Uri url;
        boolean z9;
        if (request != null) {
            try {
                url = request.getUrl();
            } catch (Exception e10) {
                f41039k.error("Failed to intercept request", e10);
                return new WebResourceResponse(null, null, new ByteArrayInputStream(new byte[0]));
            }
        } else {
            url = null;
        }
        if (url == null) {
            return super.shouldInterceptRequest(view, request);
        }
        String string = url.toString();
        Intrinsics3.m34266f(string, "toString(...)");
        if (!Strings2.m9018P(string, "youtubei/v1/share/get_share_panel", false, 2, null)) {
            String string2 = url.toString();
            Intrinsics3.m34266f(string2, "toString(...)");
            z9 = Strings2.m9018P(string2, "youtubei/v1/share/get_web_player_share_panel", false, 2, null);
        }
        boolean z10 = (Intrinsics3.m34262b(url.getScheme(), "http") || Intrinsics3.m34262b(url.getScheme(), "https")) ? false : true;
        if (z9) {
            if (view != null) {
                view.post(new Runnable() { // from class: v2.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        CoreWebViewClient.m39188x0(view, this);
                    }
                });
            }
            byte[] bytes = "{ }".getBytes(Charsets.UTF_8);
            Intrinsics3.m34266f(bytes, "getBytes(...)");
            return new WebResourceResponse("application/json", "utf-8", new ByteArrayInputStream(bytes));
        }
        if (!z10) {
            return super.shouldInterceptRequest(view, request);
        }
        m39194p0(view != null ? view.getContext() : null, url);
        byte[] bytes2 = "{ }".getBytes(Charsets.UTF_8);
        Intrinsics3.m34266f(bytes2, "getBytes(...)");
        return new WebResourceResponse("application/json", "utf-8", new ByteArrayInputStream(bytes2));
    }

    @Override // com.adguard.corelibs.proxy.webview.CoreWebClient, android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
        Uri url = request != null ? request.getUrl() : null;
        if (url == null) {
            return true;
        }
        Context context = view != null ? view.getContext() : null;
        if (context == null) {
            return true;
        }
        Uri uri = Intrinsics3.m34262b(url.getScheme(), "market") ? url : null;
        String queryParameter = uri != null ? uri.getQueryParameter("id") : null;
        if (queryParameter == null) {
            if (Intrinsics3.m34262b(url.getScheme(), "http") || Intrinsics3.m34262b(url.getScheme(), "https")) {
                view.loadUrl(url.toString());
                return false;
            }
            f41039k.debug("Custom scheme detected: " + url);
            m39194p0(context, url);
            return true;
        }
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(queryParameter);
        if (launchIntentForPackage == null) {
            Navigation2.m29026D(Navigation2.f32346a, context, queryParameter, null, 4, null);
            return true;
        }
        try {
            context.startActivity(launchIntentForPackage);
        } catch (Exception e10) {
            f41039k.error("Failed to open app with package name " + queryParameter, e10);
        }
        return true;
    }
}
