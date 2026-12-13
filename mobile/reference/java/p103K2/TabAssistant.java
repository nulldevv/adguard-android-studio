package p103K2;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.net.http.SslCertificate;
import android.webkit.WebView;
import androidx.p562lifecycle.MutableLiveData;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.corelibs.network.OutboundProxyConfig;
import com.adguard.corelibs.proxy.ProxyFilter;
import com.adguard.corelibs.proxy.webview.CoreWebClient;
import java.io.ByteArrayInputStream;
import java.math.BigInteger;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p026C5.OptionalHolder;
import p071H0.OriginalCertificateInfo;
import p139N8.Strings2;
import p141O0.PrivateBrowserManager;
import p323e7.Unit;
import p334f7.CollectionsJVM;
import p334f7._Collections;
import p385k3.AndroidVersion;
import p407m3.Threading;
import p416n1.CertificateInfoConverter;
import p471s1.Tab;
import p488t7.InterfaceC10177a;
import p505v2.BrowserEngine;
import p505v2.FullscreenEventListener;
import p505v2.PageLoadingState;
import p505v2.PrivateBrowserDialog;
import p505v2.SuggestionProvider;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: K2.g, reason: use source file name */
/* JADX INFO: compiled from: TabAssistant.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 e2\u00020\u0001:\u0001fB?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011JW\u0010!\u001a\u00020 2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00192\u0014\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u001b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b!\u0010\"J\u001f\u0010#\u001a\u00020 2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020 ¢\u0006\u0004\b%\u0010&J\u0015\u0010'\u001a\u00020 2\u0006\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020 ¢\u0006\u0004\b)\u0010&J\u0015\u0010*\u001a\u00020 2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b*\u0010+J\u0019\u0010-\u001a\u00020 2\b\u0010,\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b-\u0010(J'\u00100\u001a\u00020 2\b\u0010,\u001a\u0004\u0018\u00010\u00062\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00060.H\u0014¢\u0006\u0004\b0\u00101J\r\u00102\u001a\u00020 ¢\u0006\u0004\b2\u0010&J\u001f\u00106\u001a\u0004\u0018\u00010\u00062\u0006\u00104\u001a\u0002032\u0006\u00105\u001a\u00020\u0019¢\u0006\u0004\b6\u00107J/\u0010:\u001a\u00020 2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u00109\u001a\u0002082\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b:\u0010;J!\u0010?\u001a\u00020 2\u0006\u0010=\u001a\u00020<2\b\u0010>\u001a\u0004\u0018\u000103H\u0002¢\u0006\u0004\b?\u0010@J\u0019\u0010B\u001a\u00020 2\b\u0010A\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\bB\u0010(J\u0017\u0010C\u001a\u00020 2\u0006\u0010\u0018\u001a\u00020\u0006H\u0002¢\u0006\u0004\bC\u0010(J\u0015\u0010F\u001a\u0004\u0018\u00010E*\u00020DH\u0002¢\u0006\u0004\bF\u0010GR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010NR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR#\u0010W\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020S0R0Q8\u0006¢\u0006\f\n\u0004\b0\u0010T\u001a\u0004\bU\u0010VR\u001a\u0010Z\u001a\b\u0012\u0004\u0012\u00020S0R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u001a\u0010\\\u001a\b\u0012\u0004\u0012\u00020<0R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010YR(\u0010a\u001a\u0016\u0012\u0004\u0012\u00020^\u0012\u0006\u0012\u0004\u0018\u000103\u0012\u0004\u0012\u00020 0]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R*\u0010d\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010b\u0012\u0004\u0012\u00020 0]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010`¨\u0006g"}, m34209d2 = {"LK2/g;", "LK2/d;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Ls1/d;", "tab", "", "sessionId", "LO0/a;", "privateBrowserManager", "Lv2/c;", "browserEngine", "Lv2/A;", "suggestionProvider", "Lm3/N;", "threading", "<init>", "(Landroid/content/Context;Ls1/d;Ljava/lang/String;LO0/a;Lv2/c;Lv2/A;Lm3/N;)V", "Lcom/adguard/corelibs/proxy/ProxyFilter;", "proxyFilter", "Lcom/adguard/corelibs/network/OutboundProxyConfig;", "outboundProxyConfig", "", "tabsCount", "input", "", "isDarkTheme", "Lkotlin/Function1;", "Lv2/p;", "browserDialogListener", "Lv2/l;", "fullscreenEventListener", "Le7/E;", "P", "(Lcom/adguard/corelibs/proxy/ProxyFilter;Lcom/adguard/corelibs/network/OutboundProxyConfig;ILjava/lang/String;ZLkotlin/jvm/functions/Function1;Lv2/l;)V", "N", "(Lcom/adguard/corelibs/proxy/ProxyFilter;Lcom/adguard/corelibs/network/OutboundProxyConfig;)V", "E", "()V", "G", "(Ljava/lang/String;)V", "M", "L", "(Z)V", "searchQuery", "l", "", "suggestions", "n", "(Ljava/lang/String;Ljava/util/List;)V", "D", "Landroid/webkit/WebView;", "webView", "enabled", "O", "(Landroid/webkit/WebView;Z)Ljava/lang/String;", "Lv2/c$c;", "sessionBundle", "I", "(ILv2/c$c;Ljava/lang/String;Z)V", "LK2/h$c;", "pageLoading", "view", "K", "(LK2/h$c;Landroid/webkit/WebView;)V", "url", "H", "J", "Lcom/adguard/corelibs/proxy/webview/CoreWebClient$ViewInfo;", "LH0/a;", "Q", "(Lcom/adguard/corelibs/proxy/webview/CoreWebClient$ViewInfo;)LH0/a;", IntegerTokenConverter.CONVERTER_KEY, "Landroid/content/Context;", "j", "Ls1/d;", "k", "Ljava/lang/String;", "LO0/a;", "m", "Lv2/c;", "Landroidx/lifecycle/MutableLiveData;", "LC5/b;", "LK2/h;", "Landroidx/lifecycle/MutableLiveData;", "F", "()Landroidx/lifecycle/MutableLiveData;", "configurationLiveData", "o", "LC5/b;", "configurationHolder", "p", "loadPageConfigurationData", "Lkotlin/Function2;", "Lv2/o;", "q", "Lkotlin/jvm/functions/Function2;", "progressListener", "Landroid/graphics/Bitmap;", "r", "onReceivedIconListener", "s", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class TabAssistant extends SearchAndSuggestionsAssistant {

    /* JADX INFO: renamed from: t */
    public static final Logger2 f6031t = LoggerFactory.f756a.m1215b(Reflection.m34216b(TabAssistant.class));

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Tab tab;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final String sessionId;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final PrivateBrowserManager privateBrowserManager;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final BrowserEngine browserEngine;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final MutableLiveData<OptionalHolder<TabConfiguration>> configurationLiveData;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final OptionalHolder<TabConfiguration> configurationHolder;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final OptionalHolder<TabConfiguration.PageLoading> loadPageConfigurationData;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final Function2<PageLoadingState, WebView, Unit> progressListener;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final Function2<String, Bitmap, Unit> onReceivedIconListener;

    /* JADX INFO: renamed from: K2.g$b */
    /* JADX INFO: compiled from: TabAssistant.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC10177a<Unit> {
        public b() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Object sync = TabAssistant.this.getSync();
            TabAssistant tabAssistant = TabAssistant.this;
            synchronized (sync) {
                tabAssistant.m7104f();
                TabConfiguration.PageLoading pageLoading = (TabConfiguration.PageLoading) tabAssistant.loadPageConfigurationData.m1363a();
                if (pageLoading == null) {
                    return;
                }
                tabAssistant.configurationHolder.m1367e(pageLoading);
                tabAssistant.m7129F().postValue(tabAssistant.configurationHolder);
                Unit unit = Unit.f31232a;
            }
        }
    }

    /* JADX INFO: renamed from: K2.g$c */
    /* JADX INFO: compiled from: TabAssistant.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<Unit> {
        public c() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TabAssistant.this.browserEngine.m39159c(TabAssistant.this.sessionId);
        }
    }

    /* JADX INFO: renamed from: K2.g$d */
    /* JADX INFO: compiled from: TabAssistant.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f6045i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str) {
            super(0);
            this.f6045i = str;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Object sync = TabAssistant.this.getSync();
            TabAssistant tabAssistant = TabAssistant.this;
            String str = this.f6045i;
            synchronized (sync) {
                tabAssistant.m7104f();
                tabAssistant.m7133J(str);
                Unit unit = Unit.f31232a;
            }
        }
    }

    /* JADX INFO: renamed from: K2.g$e */
    /* JADX INFO: compiled from: TabAssistant.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"", "url", "Landroid/graphics/Bitmap;", "bitmap", "Le7/E;", "a", "(Ljava/lang/String;Landroid/graphics/Bitmap;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements Function2<String, Bitmap, Unit> {

        /* JADX INFO: renamed from: K2.g$e$a */
        /* JADX INFO: compiled from: TabAssistant.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ TabAssistant f6047e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Bitmap f6048i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f6049j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(TabAssistant tabAssistant, Bitmap bitmap, String str) {
                super(0);
                this.f6047e = tabAssistant;
                this.f6048i = bitmap;
                this.f6049j = str;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                BitmapDrawable bitmapDrawable;
                Tab tab = this.f6047e.tab;
                Bitmap bitmap = this.f6048i;
                if (bitmap != null) {
                    Resources resources = this.f6047e.context.getResources();
                    Intrinsics3.m34266f(resources, "getResources(...)");
                    bitmapDrawable = new BitmapDrawable(resources, bitmap);
                } else {
                    bitmapDrawable = null;
                }
                tab.m37886m(bitmapDrawable);
                this.f6047e.m7131H(this.f6049j);
            }
        }

        public e() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m7141a(String str, Bitmap bitmap) {
            TabAssistant.this.getSingleThread().mo34931d(new a(TabAssistant.this, bitmap, str));
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(String str, Bitmap bitmap) {
            m7141a(str, bitmap);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: K2.g$f */
    /* JADX INFO: compiled from: TabAssistant.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lv2/o;", "progress", "Landroid/webkit/WebView;", "view", "Le7/E;", "a", "(Lv2/o;Landroid/webkit/WebView;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements Function2<PageLoadingState, WebView, Unit> {

        /* JADX INFO: renamed from: K2.g$f$a */
        /* JADX INFO: compiled from: TabAssistant.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ PageLoadingState f6051e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ TabAssistant f6052i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ WebView f6053j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(PageLoadingState pageLoadingState, TabAssistant tabAssistant, WebView webView) {
                super(0);
                this.f6051e = pageLoadingState;
                this.f6052i = tabAssistant;
                this.f6053j = webView;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                TabConfiguration.PageLoading pageLoading = new TabConfiguration.PageLoading(this.f6051e);
                this.f6052i.loadPageConfigurationData.m1367e(pageLoading);
                if (this.f6052i.configurationHolder.m1363a() instanceof TabConfiguration.Search) {
                    return;
                }
                this.f6052i.m7134K(pageLoading, this.f6053j);
            }
        }

        public f() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m7142a(PageLoadingState progress, WebView webView) {
            Intrinsics3.m34267g(progress, "progress");
            TabAssistant.this.getSingleThread().mo34931d(new a(progress, TabAssistant.this, webView));
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(PageLoadingState pageLoadingState, WebView webView) {
            m7142a(pageLoadingState, webView);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: K2.g$g */
    /* JADX INFO: compiled from: TabAssistant.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f6055i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(boolean z9) {
            super(0);
            this.f6055i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            BrowserEngine.c cVarM39164h = TabAssistant.this.browserEngine.m39164h(TabAssistant.this.sessionId);
            if (cVarM39164h == null) {
                return;
            }
            TabAssistant.this.configurationHolder.m1367e(new TabConfiguration.Reconfiguration(cVarM39164h, this.f6055i));
            TabAssistant.this.m7129F().postValue(TabAssistant.this.configurationHolder);
        }
    }

    /* JADX INFO: renamed from: K2.g$h */
    /* JADX INFO: compiled from: TabAssistant.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC10177a<Unit> {
        public h() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Object sync = TabAssistant.this.getSync();
            TabAssistant tabAssistant = TabAssistant.this;
            synchronized (sync) {
                tabAssistant.configurationHolder.m1367e(TabConfiguration.e.f6079a);
                tabAssistant.m7129F().postValue(tabAssistant.configurationHolder);
                Unit unit = Unit.f31232a;
            }
        }
    }

    /* JADX INFO: renamed from: K2.g$i */
    /* JADX INFO: compiled from: TabAssistant.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ProxyFilter f6058i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ OutboundProxyConfig f6059j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(ProxyFilter proxyFilter, OutboundProxyConfig outboundProxyConfig) {
            super(0);
            this.f6058i = proxyFilter;
            this.f6059j = outboundProxyConfig;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TabAssistant.this.browserEngine.m39166j(TabAssistant.this.sessionId, this.f6058i, this.f6059j);
        }
    }

    /* JADX INFO: renamed from: K2.g$j */
    /* JADX INFO: compiled from: TabAssistant.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC5/b;", "", "a", "()LC5/b;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class j extends Lambda implements InterfaceC10177a<OptionalHolder<String>> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ WebView f6061i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f6062j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(WebView webView, boolean z9) {
            super(0);
            this.f6061i = webView;
            this.f6062j = z9;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final OptionalHolder<String> invoke() {
            return new OptionalHolder<>(TabAssistant.this.browserEngine.m39168l(TabAssistant.this.sessionId, this.f6061i, this.f6062j));
        }
    }

    /* JADX INFO: renamed from: K2.g$k */
    /* JADX INFO: compiled from: TabAssistant.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class k extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ProxyFilter f6064i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ OutboundProxyConfig f6065j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Function1<PrivateBrowserDialog, Boolean> f6066k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ FullscreenEventListener f6067l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ int f6068m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ String f6069n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ boolean f6070o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public k(ProxyFilter proxyFilter, OutboundProxyConfig outboundProxyConfig, Function1<? super PrivateBrowserDialog, Boolean> function1, FullscreenEventListener fullscreenEventListener, int i10, String str, boolean z9) {
            super(0);
            this.f6064i = proxyFilter;
            this.f6065j = outboundProxyConfig;
            this.f6066k = function1;
            this.f6067l = fullscreenEventListener;
            this.f6068m = i10;
            this.f6069n = str;
            this.f6070o = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TabAssistant.this.m7132I(this.f6068m, TabAssistant.this.browserEngine.m39170n(TabAssistant.this.sessionId, this.f6064i, this.f6065j, TabAssistant.this.progressListener, TabAssistant.this.onReceivedIconListener, this.f6066k, this.f6067l), this.f6069n, this.f6070o);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabAssistant(Context context, Tab tab, String sessionId, PrivateBrowserManager privateBrowserManager, BrowserEngine browserEngine, SuggestionProvider suggestionProvider, Threading threading) {
        super("browser-tab-assistant-" + sessionId, privateBrowserManager, suggestionProvider, threading);
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(tab, "tab");
        Intrinsics3.m34267g(sessionId, "sessionId");
        Intrinsics3.m34267g(privateBrowserManager, "privateBrowserManager");
        Intrinsics3.m34267g(browserEngine, "browserEngine");
        Intrinsics3.m34267g(suggestionProvider, "suggestionProvider");
        Intrinsics3.m34267g(threading, "threading");
        this.context = context;
        this.tab = tab;
        this.sessionId = sessionId;
        this.privateBrowserManager = privateBrowserManager;
        this.browserEngine = browserEngine;
        this.configurationLiveData = new MutableLiveData<>();
        this.configurationHolder = new OptionalHolder<>(null, 1, null);
        this.loadPageConfigurationData = new OptionalHolder<>(null, 1, null);
        this.progressListener = new f();
        this.onReceivedIconListener = new e();
    }

    /* JADX INFO: renamed from: D */
    public final void m7127D() {
        getSingleThread().mo34931d(new b());
    }

    /* JADX INFO: renamed from: E */
    public final void m7128E() {
        getSingleThread().mo34949b(new c());
    }

    /* JADX INFO: renamed from: F */
    public final MutableLiveData<OptionalHolder<TabConfiguration>> m7129F() {
        return this.configurationLiveData;
    }

    /* JADX INFO: renamed from: G */
    public final void m7130G(String input) {
        Intrinsics3.m34267g(input, "input");
        getSingleThread().mo34931d(new d(input));
    }

    /* JADX INFO: renamed from: H */
    public final void m7131H(String url) {
        if (Intrinsics3.m34262b(this.tab.getUrl(), url)) {
            TabConfiguration tabConfigurationM1363a = this.configurationHolder.m1363a();
            if (tabConfigurationM1363a instanceof TabConfiguration.PageLoading) {
                this.configurationLiveData.postValue(this.configurationHolder);
            } else {
                if ((tabConfigurationM1363a instanceof TabConfiguration.Search) || (tabConfigurationM1363a instanceof TabConfiguration.Load) || (tabConfigurationM1363a instanceof TabConfiguration.Initial) || (tabConfigurationM1363a instanceof TabConfiguration.e)) {
                    return;
                }
                boolean z9 = tabConfigurationM1363a instanceof TabConfiguration.Reconfiguration;
            }
        }
    }

    /* JADX INFO: renamed from: I */
    public final void m7132I(int tabsCount, BrowserEngine.c sessionBundle, String input, boolean isDarkTheme) {
        this.configurationHolder.m1367e(new TabConfiguration.Initial(tabsCount, input, sessionBundle, isDarkTheme));
        this.configurationLiveData.postValue(this.configurationHolder);
    }

    /* JADX INFO: renamed from: J */
    public final void m7133J(String input) {
        this.configurationHolder.m1367e(new TabConfiguration.Load(this.browserEngine.m39165i(input)));
        this.configurationLiveData.postValue(this.configurationHolder);
    }

    /* JADX INFO: renamed from: K */
    public final void m7134K(TabConfiguration.PageLoading pageLoading, WebView view) {
        CoreWebClient.ViewInfo viewInfoM39162f = this.browserEngine.m39162f(this.sessionId, view);
        this.configurationHolder.m1367e(pageLoading);
        this.tab.m37889p(pageLoading.getPageLoadingState().getUrl());
        this.tab.m37888o(pageLoading.getPageLoadingState().getTitle());
        this.tab.m37884k(viewInfoM39162f != null ? m7140Q(viewInfoM39162f) : null);
        this.tab.m37886m(null);
        this.tab.m37883j(viewInfoM39162f != null ? Integer.valueOf(viewInfoM39162f.blockedCount) : null);
        this.tab.m37885l(this.browserEngine.m39163g(this.sessionId, view));
        this.configurationLiveData.postValue(this.configurationHolder);
    }

    /* JADX INFO: renamed from: L */
    public final void m7135L(boolean isDarkTheme) {
        getSingleThread().mo34931d(new g(isDarkTheme));
    }

    /* JADX INFO: renamed from: M */
    public final void m7136M() {
        getSingleThread().mo34931d(new h());
    }

    /* JADX INFO: renamed from: N */
    public final void m7137N(ProxyFilter proxyFilter, OutboundProxyConfig outboundProxyConfig) {
        Intrinsics3.m34267g(proxyFilter, "proxyFilter");
        getSingleThread().mo34949b(new i(proxyFilter, outboundProxyConfig));
    }

    /* JADX INFO: renamed from: O */
    public final String m7138O(WebView webView, boolean enabled) {
        Intrinsics3.m34267g(webView, "webView");
        return (String) ((OptionalHolder) getSingleThread().mo34949b(new j(webView, enabled))).m1363a();
    }

    /* JADX INFO: renamed from: P */
    public final void m7139P(ProxyFilter proxyFilter, OutboundProxyConfig outboundProxyConfig, int tabsCount, String input, boolean isDarkTheme, Function1<? super PrivateBrowserDialog, Boolean> browserDialogListener, FullscreenEventListener fullscreenEventListener) {
        Intrinsics3.m34267g(proxyFilter, "proxyFilter");
        Intrinsics3.m34267g(input, "input");
        getSingleThread().mo34931d(new k(proxyFilter, outboundProxyConfig, browserDialogListener, fullscreenEventListener, tabsCount, input, isDarkTheme));
    }

    /* JADX INFO: renamed from: Q */
    public final OriginalCertificateInfo m7140Q(CoreWebClient.ViewInfo viewInfo) {
        String strM35361c;
        BigInteger serialNumber;
        try {
            Certificate certificateGenerateCertificate = CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(viewInfo.certificate));
            X509Certificate x509Certificate = certificateGenerateCertificate instanceof X509Certificate ? (X509Certificate) certificateGenerateCertificate : null;
            SslCertificate sslCertificate = x509Certificate != null ? new SslCertificate(x509Certificate) : null;
            boolean z9 = viewInfo.isCertificateValid;
            if (sslCertificate == null) {
                return null;
            }
            String cName = sslCertificate.getIssuedTo().getCName();
            String oName = sslCertificate.getIssuedTo().getOName();
            String cName2 = sslCertificate.getIssuedBy().getCName();
            String oName2 = sslCertificate.getIssuedBy().getOName();
            Date validNotBeforeDate = sslCertificate.getValidNotBeforeDate();
            Date validNotAfterDate = sslCertificate.getValidNotAfterDate();
            byte[] certificate = viewInfo.certificate;
            Intrinsics3.m34266f(certificate, "certificate");
            String strM35360b = CertificateInfoConverter.m35360b(certificate, "SHA-256");
            byte[] certificate2 = viewInfo.certificate;
            Intrinsics3.m34266f(certificate2, "certificate");
            String strM35360b2 = CertificateInfoConverter.m35360b(certificate2, "SHA-1");
            List<String> listM35362d = CertificateInfoConverter.m35362d(x509Certificate);
            if (AndroidVersion.f36465a.m33748e()) {
                X509Certificate x509Certificate2 = sslCertificate.getX509Certificate();
                strM35361c = CertificateInfoConverter.m35361c((x509Certificate2 == null || (serialNumber = x509Certificate2.getSerialNumber()) == null) ? null : serialNumber.toByteArray());
            } else {
                strM35361c = null;
            }
            Intrinsics3.m34264d(cName);
            Intrinsics3.m34264d(oName);
            Intrinsics3.m34264d(cName2);
            Intrinsics3.m34264d(oName2);
            Intrinsics3.m34264d(validNotBeforeDate);
            Intrinsics3.m34264d(validNotAfterDate);
            return new OriginalCertificateInfo(cName, oName, cName2, oName2, strM35361c, validNotBeforeDate, validNotAfterDate, strM35360b, strM35360b2, listM35362d, z9);
        } catch (Throwable th) {
            f6031t.mo1129m("Certificate exception occurred", th);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0059  */
    @Override // p103K2.SearchAndSuggestionsAssistant
    /* JADX INFO: renamed from: l */
    public void mo7096l(String searchQuery) {
        List listM28616e;
        List<String> listMo7082a;
        List listM28203e0;
        String str = searchQuery == null ? "" : searchQuery;
        OptionalHolder<TabConfiguration> optionalHolder = this.configurationHolder;
        boolean zMo9090f3 = this.privateBrowserManager.mo9090f3();
        List<String> listM7106h = m7106h(searchQuery);
        TabConfiguration tabConfigurationM1363a = this.configurationHolder.m1363a();
        TabConfiguration.Search search = tabConfigurationM1363a instanceof TabConfiguration.Search ? (TabConfiguration.Search) tabConfigurationM1363a : null;
        if (search == null || (listMo7082a = search.mo7082a()) == null || (listM28203e0 = _Collections.m28203e0(listMo7082a, 1)) == null) {
            listM28616e = CollectionsJVM.m28616e(str);
        } else {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listM28203e0) {
                if (Strings2.m9018P((String) obj, str, false, 2, null)) {
                    arrayList.add(obj);
                }
            }
            listM28616e = _Collections.m28175I0(arrayList, str);
            if (listM28616e == null) {
                listM28616e = CollectionsJVM.m28616e(str);
            }
        }
        optionalHolder.m1367e(new TabConfiguration.Search(zMo9090f3, listM28616e, listM7106h, this.privateBrowserManager.mo9098x1().name(), this.privateBrowserManager.mo9091g() || this.privateBrowserManager.mo9090f3()));
        this.configurationLiveData.postValue(this.configurationHolder);
    }

    @Override // p103K2.SearchAndSuggestionsAssistant
    /* JADX INFO: renamed from: n */
    public void mo7097n(String searchQuery, List<String> suggestions) {
        Intrinsics3.m34267g(suggestions, "suggestions");
        OptionalHolder<TabConfiguration> optionalHolder = this.configurationHolder;
        boolean zMo9090f3 = this.privateBrowserManager.mo9090f3();
        List<String> listM7106h = m7106h(searchQuery);
        if (searchQuery == null) {
            searchQuery = "";
        }
        optionalHolder.m1367e(new TabConfiguration.Search(zMo9090f3, _Collections.m28175I0(suggestions, searchQuery), listM7106h, this.privateBrowserManager.mo9098x1().name(), this.privateBrowserManager.mo9091g() || this.privateBrowserManager.mo9090f3()));
        this.configurationLiveData.postValue(this.configurationHolder);
    }
}
