package p541y6;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewStructure;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import androidx.annotation.RequiresApi;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.io.InputStream;
import java.util.Collection;
import java.util.Iterator;
import p139N8.StringsJVM;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p334f7._Collections;
import p487t6.C10175a;
import p488t7.InterfaceC10177a;
import p498u6.YouTubePlayer;
import p498u6.YouTubePlayerBridge;
import p509v6.FullscreenListener;
import p509v6.YouTubePlayerListener;
import p520w6.IFramePlayerOptions;
import p531x6.VideoIdParser;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: y6.c, reason: use source file name */
/* JADX INFO: compiled from: WebViewYouTubePlayer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u001e\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B-\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0013\u001a\u00020\u000f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001d\u0010\u0018J\u0017\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\tH\u0014¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010#\u001a\u00020\u000f2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0003¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010'R\u0014\u0010+\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\"\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010-R\"\u00105\u001a\u00020\u001a8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u0014\u00107\u001a\u00020\u000e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b6\u0010\u0016R\u001a\u0010;\u001a\b\u0012\u0004\u0012\u00020\u0019088VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b9\u0010:¨\u0006<"}, m34209d2 = {"Ly6/c;", "Landroid/webkit/WebView;", "Lu6/q$b;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lv6/b;", "listener", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Lv6/b;Landroid/util/AttributeSet;I)V", "Lkotlin/Function1;", "Lu6/e;", "Le7/E;", "initListener", "Lw6/a;", "playerOptions", "e", "(Lkotlin/jvm/functions/Function1;Lw6/a;)V", "getInstance", "()Lu6/e;", "a", "()V", "Lv6/d;", "", "c", "(Lv6/d;)Z", "destroy", "visibility", "onWindowVisibilityChanged", "(I)V", "Landroid/view/ViewStructure;", "structure", "dispatchProvideStructure", "(Landroid/view/ViewStructure;)V", DateTokenConverter.CONVERTER_KEY, "(Lw6/a;)V", "Lv6/b;", "Ly6/f;", IntegerTokenConverter.CONVERTER_KEY, "Ly6/f;", "_youTubePlayer", "j", "Lkotlin/jvm/functions/Function1;", "youTubePlayerInitListener", "k", "Z", "f", "()Z", "setBackgroundPlaybackEnabled$core_release", "(Z)V", "isBackgroundPlaybackEnabled", "getYoutubePlayer$core_release", "youtubePlayer", "", "getListeners", "()Ljava/util/Collection;", "listeners", "core_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class WebViewYouTubePlayer extends WebView implements YouTubePlayerBridge.b {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final FullscreenListener listener;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final WebViewYouTubePlayer3 _youTubePlayer;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public Function1<? super YouTubePlayer, Unit> youTubePlayerInitListener;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public boolean isBackgroundPlaybackEnabled;

    /* JADX INFO: renamed from: y6.c$a */
    /* JADX INFO: compiled from: WebViewYouTubePlayer.kt */
    @Metadata(m34208d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m34209d2 = {"y6/c$a", "Landroid/webkit/WebChromeClient;", "Landroid/view/View;", "view", "Landroid/webkit/WebChromeClient$CustomViewCallback;", "callback", "Le7/E;", "onShowCustomView", "(Landroid/view/View;Landroid/webkit/WebChromeClient$CustomViewCallback;)V", "onHideCustomView", "()V", "Landroid/graphics/Bitmap;", "getDefaultVideoPoster", "()Landroid/graphics/Bitmap;", "core_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a extends WebChromeClient {

        /* JADX INFO: renamed from: y6.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: WebViewYouTubePlayer.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11740a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ WebChromeClient.CustomViewCallback f42096e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C11740a(WebChromeClient.CustomViewCallback customViewCallback) {
                super(0);
                this.f42096e = customViewCallback;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f42096e.onCustomViewHidden();
            }
        }

        /* JADX INFO: renamed from: y6.c$a$b */
        /* JADX INFO: compiled from: WebViewYouTubePlayer.kt */
        @Metadata(m34208d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"y6/c$a$b", "Landroid/widget/FrameLayout;", "", "hasFocus", "Le7/E;", "dispatchWindowFocusChanged", "(Z)V", "", "visibility", "dispatchWindowVisibilityChanged", "(I)V", "core_release"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class b extends FrameLayout {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ WebViewYouTubePlayer f42097e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(WebViewYouTubePlayer webViewYouTubePlayer, Context context) {
                super(context);
                this.f42097e = webViewYouTubePlayer;
            }

            @Override // android.view.ViewGroup, android.view.View
            public void dispatchWindowFocusChanged(boolean hasFocus) {
                if (!this.f42097e.getIsBackgroundPlaybackEnabled() || hasFocus) {
                    super.dispatchWindowFocusChanged(hasFocus);
                }
            }

            @Override // android.view.ViewGroup, android.view.View
            public void dispatchWindowVisibilityChanged(int visibility) {
                if (this.f42097e.getIsBackgroundPlaybackEnabled() && (visibility == 8 || visibility == 4)) {
                    return;
                }
                super.dispatchWindowVisibilityChanged(visibility);
            }
        }

        public a() {
        }

        @Override // android.webkit.WebChromeClient
        public Bitmap getDefaultVideoPoster() {
            Bitmap defaultVideoPoster = super.getDefaultVideoPoster();
            return defaultVideoPoster == null ? Bitmap.createBitmap(1, 1, Bitmap.Config.RGB_565) : defaultVideoPoster;
        }

        @Override // android.webkit.WebChromeClient
        public void onHideCustomView() {
            super.onHideCustomView();
            WebViewYouTubePlayer.this.listener.mo25954b();
        }

        @Override // android.webkit.WebChromeClient
        public void onShowCustomView(View view, WebChromeClient.CustomViewCallback callback) {
            Intrinsics3.m34267g(view, "view");
            Intrinsics3.m34267g(callback, "callback");
            super.onShowCustomView(view, callback);
            b bVar = new b(WebViewYouTubePlayer.this, WebViewYouTubePlayer.this.getContext());
            bVar.addView(view);
            view.setKeepScreenOn(true);
            WebViewYouTubePlayer.this.listener.mo25953a(bVar, new C11740a(callback));
        }
    }

    /* JADX INFO: renamed from: y6.c$b */
    /* JADX INFO: compiled from: WebViewYouTubePlayer.kt */
    @Metadata(m34208d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"y6/c$b", "Landroid/webkit/WebViewClient;", "Landroid/webkit/WebView;", "view", "Landroid/webkit/WebResourceRequest;", "request", "", "shouldOverrideUrlLoading", "(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Z", "core_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b extends WebViewClient {

        /* JADX INFO: renamed from: y6.c$b$a */
        /* JADX INFO: compiled from: WebViewYouTubePlayer.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f42099a;

            static {
                int[] iArr = new int[VideoIdParser.a.values().length];
                try {
                    iArr[VideoIdParser.a.CopyToClipboard.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[VideoIdParser.a.OpenInBrowser.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[VideoIdParser.a.ChooserIntent.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f42099a = iArr;
            }
        }

        public b() {
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
            Context context;
            Context context2;
            VideoIdParser.b bVarM39990c = VideoIdParser.f41828a.m39990c(String.valueOf(request != null ? request.getUrl() : null), view != null ? view.getHitTestResult() : null);
            if (bVarM39990c instanceof VideoIdParser.b.Redirect) {
                VideoIdParser.b.Redirect redirect = (VideoIdParser.b.Redirect) bVarM39990c;
                int i10 = a.f42099a[redirect.getLinkType().ordinal()];
                if (i10 != 1) {
                    if (i10 == 2) {
                        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(redirect.getUrl()));
                        intent.setFlags(262144);
                        if (view != null && (context = view.getContext()) != null) {
                            context.startActivity(intent);
                        }
                    } else {
                        if (i10 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        Intent intent2 = new Intent();
                        intent2.setAction("android.intent.action.SEND");
                        intent2.putExtra("android.intent.extra.TEXT", redirect.getUrl());
                        intent2.setType("text/plain");
                        Intent intentCreateChooser = Intent.createChooser(intent2, "Share link");
                        if (view != null && (context2 = view.getContext()) != null) {
                            context2.startActivity(intentCreateChooser);
                        }
                    }
                } else if (view != null) {
                    WebViewYouTubePlayer2.m40441a(view, redirect.getUrl());
                }
            } else if (!(bVarM39990c instanceof VideoIdParser.b.a)) {
                if (!(bVarM39990c instanceof VideoIdParser.b.Success)) {
                    throw new NoWhenBranchMatchedException();
                }
                VideoIdParser.b.Success success = (VideoIdParser.b.Success) bVarM39990c;
                WebViewYouTubePlayer.this.getYoutubePlayer$core_release().mo38441h(success.getId(), success.getTimeCode());
                Collection<YouTubePlayerListener> listeners = WebViewYouTubePlayer.this.getListeners();
                WebViewYouTubePlayer webViewYouTubePlayer = WebViewYouTubePlayer.this;
                Iterator<T> it = listeners.iterator();
                while (it.hasNext()) {
                    ((YouTubePlayerListener) it.next()).mo28951h(webViewYouTubePlayer.getYoutubePlayer$core_release(), success.getId());
                }
            }
            return true;
        }
    }

    public /* synthetic */ WebViewYouTubePlayer(Context context, FullscreenListener fullscreenListener, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, fullscreenListener, (i11 & 4) != 0 ? null : attributeSet, (i11 & 8) != 0 ? 0 : i10);
    }

    @Override // p498u6.YouTubePlayerBridge.b
    /* JADX INFO: renamed from: a */
    public void mo38468a() {
        Function1<? super YouTubePlayer, Unit> function1 = this.youTubePlayerInitListener;
        if (function1 == null) {
            Intrinsics3.m34284x("youTubePlayerInitListener");
            function1 = null;
        }
        function1.invoke(this._youTubePlayer);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m40437c(YouTubePlayerListener listener) {
        Intrinsics3.m34267g(listener, "listener");
        return this._youTubePlayer.m40445j().add(listener);
    }

    @RequiresApi(21)
    @SuppressLint({"SetJavaScriptEnabled"})
    /* JADX INFO: renamed from: d */
    public final void m40438d(IFramePlayerOptions playerOptions) {
        WebSettings settings = getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setMediaPlaybackRequiresUserGesture(false);
        settings.setCacheMode(-1);
        addJavascriptInterface(new YouTubePlayerBridge(this), "YouTubePlayerBridge");
        InputStream inputStreamOpenRawResource = getResources().openRawResource(C10175a.f40000a);
        Intrinsics3.m34266f(inputStreamOpenRawResource, "openRawResource(...)");
        loadDataWithBaseURL(playerOptions.m39567b(), StringsJVM.m8982E(WebViewYouTubePlayer2.m40442b(inputStreamOpenRawResource), "<<injectedPlayerVars>>", playerOptions.toString(), false, 4, null), "text/html", "utf-8", null);
        setWebChromeClient(new a());
        setWebViewClient(new b());
    }

    @Override // android.webkit.WebView
    public void destroy() {
        this._youTubePlayer.m40447m();
        super.destroy();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchProvideStructure(ViewStructure structure) {
        if (Build.VERSION.SDK_INT != 28) {
            super.dispatchProvideStructure(structure);
        } else {
            try {
                super.dispatchProvideStructure(structure);
            } catch (NullPointerException unused) {
            }
        }
    }

    @RequiresApi(21)
    /* JADX INFO: renamed from: e */
    public final void m40439e(Function1<? super YouTubePlayer, Unit> initListener, IFramePlayerOptions playerOptions) {
        Intrinsics3.m34267g(initListener, "initListener");
        this.youTubePlayerInitListener = initListener;
        if (playerOptions == null) {
            playerOptions = IFramePlayerOptions.INSTANCE.m39572a();
        }
        m40438d(playerOptions);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getIsBackgroundPlaybackEnabled() {
        return this.isBackgroundPlaybackEnabled;
    }

    @Override // p498u6.YouTubePlayerBridge.b
    public YouTubePlayer getInstance() {
        return this._youTubePlayer;
    }

    @Override // p498u6.YouTubePlayerBridge.b
    public Collection<YouTubePlayerListener> getListeners() {
        return _Collections.m28202d1(this._youTubePlayer.m40445j());
    }

    public final YouTubePlayer getYoutubePlayer$core_release() {
        return this._youTubePlayer;
    }

    @Override // android.webkit.WebView, android.view.View
    public void onWindowVisibilityChanged(int visibility) {
        if (this.isBackgroundPlaybackEnabled && (visibility == 8 || visibility == 4)) {
            return;
        }
        super.onWindowVisibilityChanged(visibility);
    }

    public final void setBackgroundPlaybackEnabled$core_release(boolean z9) {
        this.isBackgroundPlaybackEnabled = z9;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebViewYouTubePlayer(Context context, FullscreenListener listener, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(listener, "listener");
        this.listener = listener;
        this._youTubePlayer = new WebViewYouTubePlayer3(this);
    }
}
