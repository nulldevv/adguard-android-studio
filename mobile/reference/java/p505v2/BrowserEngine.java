package p505v2;

import android.graphics.Bitmap;
import android.net.Uri;
import android.webkit.WebView;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.model.private_browser.SearchEngine;
import com.adguard.corelibs.network.OutboundProxyConfig;
import com.adguard.corelibs.proxy.ProxyFilter;
import com.adguard.corelibs.proxy.webview.CoreWebClient;
import java.util.HashMap;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p066G5.C0661e;
import p139N8.Regex4;
import p139N8.Strings2;
import p139N8.StringsJVM;
import p141O0.PrivateBrowserManager;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p471s1.BrowserSession;
import p471s1.BrowserSessionConfiguration;
import p488t7.InterfaceC10192p;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: v2.c, reason: use source file name */
/* JADX INFO: compiled from: BrowserEngine.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 92\u00020\u0001:\u0003; \u001eB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0081\u0001\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u001a\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\u000f0\f2\u001c\u0010\u0012\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0004\u0012\u00020\u000f0\f2\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00132\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010 \u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b \u0010\u001fJ5\u0010!\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00132\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b!\u0010\"J\u0015\u0010#\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b#\u0010\u001fJ\u0017\u0010$\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b$\u0010%J\u0015\u0010'\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u0006¢\u0006\u0004\b'\u0010(J!\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010)\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b+\u0010,J'\u0010/\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\u000e2\u0006\u0010.\u001a\u00020\u0015¢\u0006\u0004\b/\u00100J\u001f\u00102\u001a\u0002012\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010)\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b2\u00103J\u0017\u00106\u001a\u0002052\u0006\u00104\u001a\u00020\u0006H\u0002¢\u0006\u0004\b6\u00107J\u0019\u00109\u001a\u0002082\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b9\u0010:J\u0013\u0010;\u001a\u00020\u0006*\u00020\u0006H\u0002¢\u0006\u0004\b;\u0010(J\u001b\u0010=\u001a\u00020\u0006*\u00020<2\u0006\u0010&\u001a\u00020\u0006H\u0002¢\u0006\u0004\b=\u0010>R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010?R\u0014\u0010B\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010AR\u0014\u0010E\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010D¨\u0006F"}, m34209d2 = {"Lv2/c;", "", "LO0/a;", "browserManager", "<init>", "(LO0/a;)V", "", "sessionId", "Lcom/adguard/corelibs/proxy/ProxyFilter;", "proxyFilter", "Lcom/adguard/corelibs/network/OutboundProxyConfig;", "outboundProxyConfig", "Lkotlin/Function2;", "Lv2/o;", "Landroid/webkit/WebView;", "Le7/E;", "progressListener", "Landroid/graphics/Bitmap;", "onReceivedIconListener", "Lkotlin/Function1;", "Lv2/p;", "", "browserDialogListener", "Lv2/l;", "fullscreenEventListener", "Lv2/c$c;", "n", "(Ljava/lang/String;Lcom/adguard/corelibs/proxy/ProxyFilter;Lcom/adguard/corelibs/network/OutboundProxyConfig;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lv2/l;)Lv2/c$c;", "j", "(Ljava/lang/String;Lcom/adguard/corelibs/proxy/ProxyFilter;Lcom/adguard/corelibs/network/OutboundProxyConfig;)V", "c", "(Ljava/lang/String;)V", "b", "m", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lv2/l;)V", "k", "h", "(Ljava/lang/String;)Lv2/c$c;", "input", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;)Ljava/lang/String;", "view", "Lcom/adguard/corelibs/proxy/webview/CoreWebClient$ViewInfo;", "f", "(Ljava/lang/String;Landroid/webkit/WebView;)Lcom/adguard/corelibs/proxy/webview/CoreWebClient$ViewInfo;", "webView", "enabled", "l", "(Ljava/lang/String;Landroid/webkit/WebView;Z)Ljava/lang/String;", "Lv2/k;", "g", "(Ljava/lang/String;Landroid/webkit/WebView;)Lv2/k;", "uid", "Ls1/a;", "e", "(Ljava/lang/String;)Ls1/a;", "Lcom/adguard/corelibs/proxy/webview/CoreWebClient$Settings;", DateTokenConverter.CONVERTER_KEY, "(Lcom/adguard/corelibs/network/OutboundProxyConfig;)Lcom/adguard/corelibs/proxy/webview/CoreWebClient$Settings;", "a", "Lcom/adguard/android/model/private_browser/SearchEngine;", "o", "(Lcom/adguard/android/model/private_browser/SearchEngine;Ljava/lang/String;)Ljava/lang/String;", "LO0/a;", "Lv2/c$a;", "Lv2/c$a;", "sessions", "LN8/k;", "LN8/k;", "domainMatcher", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class BrowserEngine {

    /* JADX INFO: renamed from: e */
    public static final Logger2 f41009e = LoggerFactory.f756a.m1215b(Reflection.m34216b(BrowserEngine.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final PrivateBrowserManager browserManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final a sessions;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Regex4 domainMatcher;

    /* JADX INFO: renamed from: v2.c$a */
    /* JADX INFO: compiled from: BrowserEngine.kt */
    @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R3\u0010\f\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006`\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR$\u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\r\u001a\u0004\b\b\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m34209d2 = {"Lv2/c$a;", "", "<init>", "()V", "Ljava/util/HashMap;", "", "Lv2/c$c;", "Lkotlin/collections/HashMap;", "a", "Ljava/util/HashMap;", "b", "()Ljava/util/HashMap;", "sessions", "Lv2/c$c;", "()Lv2/c$c;", "c", "(Lv2/c$c;)V", "currentSession", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final HashMap<String, c> sessions = new HashMap<>();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public c currentSession;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final c getCurrentSession() {
            return this.currentSession;
        }

        /* JADX INFO: renamed from: b */
        public final HashMap<String, c> m39173b() {
            return this.sessions;
        }

        /* JADX INFO: renamed from: c */
        public final void m39174c(c cVar) {
            this.currentSession = cVar;
        }
    }

    /* JADX INFO: renamed from: v2.c$c */
    /* JADX INFO: compiled from: BrowserEngine.kt */
    @Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0015\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\n¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR0\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u001d\u001a\u0004\b\u0010\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006!"}, m34209d2 = {"Lv2/c$c;", "", "", "uid", "Ls1/a;", "browserSession", "Lv2/g;", "webViewClient", "Lv2/e;", "webChromeClient", "Lkotlin/Function1;", "Lv2/p;", "", "browserDialogListener", "<init>", "(Ljava/lang/String;Ls1/a;Lv2/g;Lv2/e;Lkotlin/jvm/functions/Function1;)V", "a", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "b", "Ls1/a;", "()Ls1/a;", "Lv2/g;", "e", "()Lv2/g;", DateTokenConverter.CONVERTER_KEY, "Lv2/e;", "()Lv2/e;", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "f", "(Lkotlin/jvm/functions/Function1;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final String uid;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final BrowserSession browserSession;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final CoreWebViewClient webViewClient;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final CoreWebChromeClient webChromeClient;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public Function1<? super PrivateBrowserDialog, Boolean> browserDialogListener;

        public c(String uid, BrowserSession browserSession, CoreWebViewClient webViewClient, CoreWebChromeClient webChromeClient, Function1<? super PrivateBrowserDialog, Boolean> function1) {
            Intrinsics3.m34267g(uid, "uid");
            Intrinsics3.m34267g(browserSession, "browserSession");
            Intrinsics3.m34267g(webViewClient, "webViewClient");
            Intrinsics3.m34267g(webChromeClient, "webChromeClient");
            this.uid = uid;
            this.browserSession = browserSession;
            this.webViewClient = webViewClient;
            this.webChromeClient = webChromeClient;
            this.browserDialogListener = function1;
        }

        /* JADX INFO: renamed from: a */
        public final Function1<PrivateBrowserDialog, Boolean> m39175a() {
            return this.browserDialogListener;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final BrowserSession getBrowserSession() {
            return this.browserSession;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getUid() {
            return this.uid;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final CoreWebChromeClient getWebChromeClient() {
            return this.webChromeClient;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final CoreWebViewClient getWebViewClient() {
            return this.webViewClient;
        }

        /* JADX INFO: renamed from: f */
        public final void m39180f(Function1<? super PrivateBrowserDialog, Boolean> function1) {
            this.browserDialogListener = function1;
        }
    }

    /* JADX INFO: renamed from: v2.c$d */
    /* JADX INFO: compiled from: BrowserEngine.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f41020a;

        static {
            int[] iArr = new int[SearchEngine.values().length];
            try {
                iArr[SearchEngine.DuckDuckGo.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SearchEngine.Google.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SearchEngine.Yandex.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SearchEngine.Bing.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[SearchEngine.Yahoo.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[SearchEngine.Baidu.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f41020a = iArr;
        }
    }

    /* JADX INFO: renamed from: v2.c$e */
    /* JADX INFO: compiled from: BrowserEngine.kt */
    @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u00072\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"Landroid/webkit/WebView;", "view", "", "progress", "", "url", "title", "Le7/E;", "a", "(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10192p<WebView, Integer, String, String, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Function2<PageLoadingState, WebView, Unit> f41021e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(Function2<? super PageLoadingState, ? super WebView, Unit> function2) {
            super(4);
            this.f41021e = function2;
        }

        /* JADX INFO: renamed from: a */
        public final void m39181a(WebView webView, int i10, String str, String str2) {
            if (i10 < 100) {
                this.f41021e.mo40893invoke(new PageLoadingState.a(String.valueOf(str), str2, i10), webView);
            } else {
                this.f41021e.mo40893invoke(new PageLoadingState.b(String.valueOf(str), str2), webView);
            }
        }

        @Override // p488t7.InterfaceC10192p
        public /* bridge */ /* synthetic */ Unit invoke(WebView webView, Integer num, String str, String str2) {
            m39181a(webView, num.intValue(), str, str2);
            return Unit.f31232a;
        }
    }

    public BrowserEngine(PrivateBrowserManager browserManager) {
        Intrinsics3.m34267g(browserManager, "browserManager");
        this.browserManager = browserManager;
        this.sessions = new a();
        this.domainMatcher = new Regex4("^(?:[a-zA-Z0-9\\u0400-\\u04FF-]+\\.)*(?:xn--[a-zA-Z0-9]+|[a-zA-Z0-9\\u0400-\\u04FF-]+)\\.[a-zA-Z\\u0400-\\u04FF]{2,}$");
    }

    /* JADX INFO: renamed from: a */
    public final String m39157a(String str) {
        if (StringsJVM.m8988K(str, "http://", false, 2, null) || StringsJVM.m8988K(str, "https://", false, 2, null)) {
            return str;
        }
        return "http://" + str;
    }

    /* JADX INFO: renamed from: b */
    public final void m39158b(String sessionId) {
        Intrinsics3.m34267g(sessionId, "sessionId");
        c cVar = this.sessions.m39173b().get(sessionId);
        if (cVar == null) {
            return;
        }
        cVar.m39180f(null);
        cVar.getWebChromeClient().m39186f(null, null);
        cVar.getWebViewClient().m39195s0(null);
    }

    /* JADX INFO: renamed from: c */
    public final void m39159c(String sessionId) {
        Intrinsics3.m34267g(sessionId, "sessionId");
        Logger2 logger2 = f41009e;
        logger2.debug("Request 'close session' for session with ID " + sessionId + " received");
        c cVarRemove = this.sessions.m39173b().remove(sessionId);
        if (cVarRemove == null) {
            logger2.debug("Cannot process request 'close session' for session with ID " + sessionId + ": session not found");
            return;
        }
        cVarRemove.getWebChromeClient().close();
        cVarRemove.getWebViewClient().close();
        cVarRemove.m39180f(null);
        c currentSession = this.sessions.getCurrentSession();
        if (Intrinsics3.m34262b(currentSession != null ? currentSession.getUid() : null, sessionId)) {
            this.sessions.m39174c(null);
        }
        logger2.debug("Request 'close session' for session with ID " + sessionId + " processed");
    }

    /* JADX INFO: renamed from: d */
    public final CoreWebClient.Settings m39160d(OutboundProxyConfig outboundProxyConfig) {
        CoreWebClient.Settings settings = new CoreWebClient.Settings();
        settings.mainFrameTimeoutMs = 15000;
        settings.resourcesTimeoutMs = 30000;
        settings.outboundProxyConfig = outboundProxyConfig;
        return settings;
    }

    /* JADX INFO: renamed from: e */
    public final BrowserSession m39161e(String uid) {
        return new BrowserSession(uid, new BrowserSessionConfiguration(true, true, false, true, true, true));
    }

    /* JADX INFO: renamed from: f */
    public final CoreWebClient.ViewInfo m39162f(String sessionId, WebView view) {
        CoreWebViewClient webViewClient;
        Intrinsics3.m34267g(sessionId, "sessionId");
        c cVar = this.sessions.m39173b().get(sessionId);
        if (cVar == null || (webViewClient = cVar.getWebViewClient()) == null) {
            return null;
        }
        return webViewClient.m39189N(view);
    }

    /* JADX INFO: renamed from: g */
    public final FilteringState2 m39163g(String sessionId, WebView view) {
        CoreWebViewClient webViewClient;
        Intrinsics3.m34267g(sessionId, "sessionId");
        FilteringState2.a aVar = FilteringState2.a.f41054a;
        Logger2 logger2 = f41009e;
        ProxyFilter.FilteringState filteringState = null;
        try {
            try {
                c cVar = this.sessions.m39173b().get(sessionId);
                if (cVar != null && (webViewClient = cVar.getWebViewClient()) != null) {
                    filteringState = webViewClient.getFilteringState(view);
                }
            } catch (Throwable unused) {
                f41009e.debug("Failed to get filtering state for view " + view);
            }
            if (filteringState == null) {
                f41009e.error("Failed to get filtering state for sessionId=" + sessionId + ": no state");
                return FilteringState2.a.f41054a;
            }
            Logger2 logger3 = f41009e;
            logger3.debug("Filtering state for sessionId=" + sessionId + ": [filtered=" + filteringState.filtered + ", immutable=" + filteringState.immutable + ", whiteListRule=" + filteringState.whiteListRule + "]");
            boolean z9 = filteringState.filtered;
            if (z9 && !filteringState.immutable) {
                return FilteringState2.d.f41057a;
            }
            if (z9 && filteringState.immutable) {
                return FilteringState2.e.f41058a;
            }
            if (!z9 && !filteringState.immutable) {
                return FilteringState2.b.f41055a;
            }
            if (!z9 && filteringState.immutable) {
                return FilteringState2.c.f41056a;
            }
            logger3.error("Error filtering state for sessionId=" + sessionId + ": [filtered=" + z9 + ", immutable=" + filteringState.immutable + ", whiteListRule=" + filteringState.whiteListRule + "]");
            return FilteringState2.a.f41054a;
        } catch (Throwable th) {
            logger2.error("Failed to get filtering state for sessionId=" + sessionId, th);
            return aVar;
        }
    }

    /* JADX INFO: renamed from: h */
    public final c m39164h(String sessionId) {
        Intrinsics3.m34267g(sessionId, "sessionId");
        return this.sessions.m39173b().get(sessionId);
    }

    /* JADX INFO: renamed from: i */
    public final String m39165i(String input) {
        Intrinsics3.m34267g(input, "input");
        if (C0661e.f2609n.m3791c(input, false)) {
            input = m39157a(input);
        } else if (!Strings2.m9018P(input, "://", false, 2, null)) {
            input = this.domainMatcher.m8871e(Strings2.m9033W0(input, "/", input)) ? m39157a(input) : m39171o(this.browserManager.mo9098x1(), input);
        }
        String str = input;
        return StringsJVM.m8988K(Strings2.m9021Q0(str, "://", null, 2, null), "www.", false, 2, null) ? StringsJVM.m8984G(str, "www.", "", false, 4, null) : str;
    }

    /* JADX INFO: renamed from: j */
    public final void m39166j(String sessionId, ProxyFilter proxyFilter, OutboundProxyConfig outboundProxyConfig) {
        CoreWebViewClient webViewClient;
        Intrinsics3.m34267g(sessionId, "sessionId");
        Intrinsics3.m34267g(proxyFilter, "proxyFilter");
        Logger2 logger2 = f41009e;
        logger2.debug("Request 'refresh proxy filter with proxyFilter " + proxyFilter + " and outboundProxyConfig " + outboundProxyConfig + " for session " + sessionId + "' received");
        c cVar = this.sessions.m39173b().get(sessionId);
        if (cVar == null || (webViewClient = cVar.getWebViewClient()) == null) {
            logger2.debug("Request 'refresh proxy filter with proxyFilter " + proxyFilter + " and outboundProxyConfig " + outboundProxyConfig + " for session " + sessionId + "' cannot be processed due to absence of a session");
            return;
        }
        webViewClient.setProxyFilter(proxyFilter);
        webViewClient.setCoreWebClientSettings(m39160d(outboundProxyConfig));
        logger2.debug("Request 'refresh proxy filter with proxyFilter " + proxyFilter + " and outboundProxyConfig " + outboundProxyConfig + " for session " + sessionId + "' processed");
    }

    /* JADX INFO: renamed from: k */
    public final void m39167k(String sessionId) {
        Intrinsics3.m34267g(sessionId, "sessionId");
        Logger2 logger2 = f41009e;
        logger2.debug("Request 'set current session' for session with ID " + sessionId + " received");
        a aVar = this.sessions;
        aVar.m39174c(aVar.m39173b().get(sessionId));
        logger2.debug("Request 'set current session' for session with ID " + sessionId + " processed");
    }

    /* JADX INFO: renamed from: l */
    public final String m39168l(String sessionId, WebView webView, boolean enabled) {
        CoreWebViewClient webViewClient;
        Intrinsics3.m34267g(sessionId, "sessionId");
        Intrinsics3.m34267g(webView, "webView");
        try {
            c cVar = this.sessions.m39173b().get(sessionId);
            if (cVar == null || (webViewClient = cVar.getWebViewClient()) == null) {
                return null;
            }
            return webViewClient.changeFilteringState(webView, enabled);
        } catch (Throwable unused) {
            f41009e.error("Failed to create filtering rule to change 'filtering' state to " + enabled + " for session " + sessionId);
            return null;
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m39169m(String sessionId, Function1<? super PrivateBrowserDialog, Boolean> browserDialogListener, FullscreenEventListener fullscreenEventListener) {
        Intrinsics3.m34267g(sessionId, "sessionId");
        c cVar = this.sessions.m39173b().get(sessionId);
        if (cVar == null) {
            return;
        }
        cVar.m39180f(browserDialogListener);
        cVar.getWebChromeClient().m39186f(browserDialogListener, fullscreenEventListener);
        cVar.getWebViewClient().m39195s0(browserDialogListener);
    }

    /* JADX INFO: renamed from: n */
    public final c m39170n(String sessionId, ProxyFilter proxyFilter, OutboundProxyConfig outboundProxyConfig, Function2<? super PageLoadingState, ? super WebView, Unit> progressListener, Function2<? super String, ? super Bitmap, Unit> onReceivedIconListener, Function1<? super PrivateBrowserDialog, Boolean> browserDialogListener, FullscreenEventListener fullscreenEventListener) {
        Intrinsics3.m34267g(sessionId, "sessionId");
        Intrinsics3.m34267g(proxyFilter, "proxyFilter");
        Intrinsics3.m34267g(progressListener, "progressListener");
        Intrinsics3.m34267g(onReceivedIconListener, "onReceivedIconListener");
        Logger2 logger2 = f41009e;
        logger2.debug("Request 'start new session' with session ID " + sessionId + " received");
        c cVar = new c(sessionId, m39161e(sessionId), new CoreWebViewClient(sessionId, proxyFilter, m39160d(outboundProxyConfig), browserDialogListener), new CoreWebChromeClient(sessionId, new e(progressListener), onReceivedIconListener, browserDialogListener, fullscreenEventListener), browserDialogListener);
        this.sessions.m39173b().put(sessionId, cVar);
        this.sessions.m39174c(cVar);
        logger2.debug("Request 'start new session' with session ID " + sessionId + " processed");
        return cVar;
    }

    /* JADX INFO: renamed from: o */
    public final String m39171o(SearchEngine searchEngine, String str) {
        switch (d.f41020a[searchEngine.ordinal()]) {
            case 1:
                return "https://duckduckgo.com/?q=" + Uri.encode(str);
            case 2:
                return "https://www.google.com/search?q=" + Uri.encode(str);
            case 3:
                return "https://yandex.com/?q=" + Uri.encode(str);
            case 4:
                return "https://www.bing.com/search?q=" + Uri.encode(str);
            case 5:
                return "https://search.yahoo.com/search?p=" + Uri.encode(str);
            case 6:
                return "https://www.baidu.com/s?wd=" + Uri.encode(str);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
