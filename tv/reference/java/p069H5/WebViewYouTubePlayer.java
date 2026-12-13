package p069H5;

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
import p016B6.InterfaceC0107a;
import p024C5.C0177a;
import p033D5.YouTubePlayer;
import p033D5.YouTubePlayerBridge;
import p042E5.FullscreenListener;
import p042E5.YouTubePlayerListener;
import p051F5.IFramePlayerOptions;
import p060G5.VideoIdParser;
import p197V7.StringsJVM;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Unit;
import p386n6._Collections;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: H5.c, reason: use source file name */
/* JADX INFO: compiled from: WebViewYouTubePlayer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u001e\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B-\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0013\u001a\u00020\u000f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001d\u0010\u0018J\u0017\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\tH\u0014¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010#\u001a\u00020\u000f2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0003¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010'R\u0014\u0010+\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\"\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010-R\"\u00105\u001a\u00020\u001a8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u0014\u00107\u001a\u00020\u000e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b6\u0010\u0016R\u001a\u0010;\u001a\b\u0012\u0004\u0012\u00020\u0019088VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b9\u0010:¨\u0006<"}, m19802d2 = {"LH5/c;", "Landroid/webkit/WebView;", "LD5/q$b;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "LE5/b;", "listener", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;LE5/b;Landroid/util/AttributeSet;I)V", "Lkotlin/Function1;", "LD5/e;", "Lm6/E;", "initListener", "LF5/a;", "playerOptions", "e", "(Lkotlin/jvm/functions/Function1;LF5/a;)V", "getInstance", "()LD5/e;", "a", "()V", "LE5/d;", "", "c", "(LE5/d;)Z", "destroy", "visibility", "onWindowVisibilityChanged", "(I)V", "Landroid/view/ViewStructure;", "structure", "dispatchProvideStructure", "(Landroid/view/ViewStructure;)V", DateTokenConverter.CONVERTER_KEY, "(LF5/a;)V", "LE5/b;", "LH5/f;", IntegerTokenConverter.CONVERTER_KEY, "LH5/f;", "_youTubePlayer", "j", "Lkotlin/jvm/functions/Function1;", "youTubePlayerInitListener", "k", "Z", "f", "()Z", "setBackgroundPlaybackEnabled$core_release", "(Z)V", "isBackgroundPlaybackEnabled", "getYoutubePlayer$core_release", "youtubePlayer", "", "getListeners", "()Ljava/util/Collection;", "listeners", "core_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class WebViewYouTubePlayer extends WebView implements YouTubePlayerBridge.b {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final FullscreenListener listener;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final WebViewYouTubePlayer3 _youTubePlayer;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public Function1<? super YouTubePlayer, Unit> youTubePlayerInitListener;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public boolean isBackgroundPlaybackEnabled;

    /* JADX INFO: renamed from: H5.c$a */
    /* JADX INFO: compiled from: WebViewYouTubePlayer.kt */
    @Metadata(m19801d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m19802d2 = {"H5/c$a", "Landroid/webkit/WebChromeClient;", "Landroid/view/View;", "view", "Landroid/webkit/WebChromeClient$CustomViewCallback;", "callback", "Lm6/E;", "onShowCustomView", "(Landroid/view/View;Landroid/webkit/WebChromeClient$CustomViewCallback;)V", "onHideCustomView", "()V", "Landroid/graphics/Bitmap;", "getDefaultVideoPoster", "()Landroid/graphics/Bitmap;", "core_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class a extends WebChromeClient {

        /* JADX INFO: renamed from: H5.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: WebViewYouTubePlayer.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7681a extends Lambda implements InterfaceC0107a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ WebChromeClient.CustomViewCallback f1904e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C7681a(WebChromeClient.CustomViewCallback customViewCallback) {
                super(0);
                this.f1904e = customViewCallback;
            }

            @Override // p016B6.InterfaceC0107a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f1904e.onCustomViewHidden();
            }
        }

        /* JADX INFO: renamed from: H5.c$a$b */
        /* JADX INFO: compiled from: WebViewYouTubePlayer.kt */
        @Metadata(m19801d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m19802d2 = {"H5/c$a$b", "Landroid/widget/FrameLayout;", "", "hasFocus", "Lm6/E;", "dispatchWindowFocusChanged", "(Z)V", "", "visibility", "dispatchWindowVisibilityChanged", "(I)V", "core_release"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class b extends FrameLayout {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ WebViewYouTubePlayer f1905e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(WebViewYouTubePlayer webViewYouTubePlayer, Context context) {
                super(context);
                this.f1905e = webViewYouTubePlayer;
            }

            @Override // android.view.ViewGroup, android.view.View
            public void dispatchWindowFocusChanged(boolean hasFocus) {
                if (!this.f1905e.getIsBackgroundPlaybackEnabled() || hasFocus) {
                    super.dispatchWindowFocusChanged(hasFocus);
                }
            }

            @Override // android.view.ViewGroup, android.view.View
            public void dispatchWindowVisibilityChanged(int visibility) {
                if (this.f1905e.getIsBackgroundPlaybackEnabled() && (visibility == 8 || visibility == 4)) {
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
            WebViewYouTubePlayer.this.listener.mo1186a();
        }

        @Override // android.webkit.WebChromeClient
        public void onShowCustomView(View view, WebChromeClient.CustomViewCallback callback) {
            Intrinsics.m19859f(view, "view");
            Intrinsics.m19859f(callback, "callback");
            super.onShowCustomView(view, callback);
            b bVar = new b(WebViewYouTubePlayer.this, WebViewYouTubePlayer.this.getContext());
            bVar.addView(view);
            view.setKeepScreenOn(true);
            WebViewYouTubePlayer.this.listener.mo1187b(bVar, new C7681a(callback));
        }
    }

    /* JADX INFO: renamed from: H5.c$b */
    /* JADX INFO: compiled from: WebViewYouTubePlayer.kt */
    @Metadata(m19801d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"H5/c$b", "Landroid/webkit/WebViewClient;", "Landroid/webkit/WebView;", "view", "Landroid/webkit/WebResourceRequest;", "request", "", "shouldOverrideUrlLoading", "(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Z", "core_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class b extends WebViewClient {

        /* JADX INFO: renamed from: H5.c$b$a */
        /* JADX INFO: compiled from: WebViewYouTubePlayer.kt */
        @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f1907a;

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
                f1907a = iArr;
            }
        }

        public b() {
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
            Context context;
            Context context2;
            VideoIdParser.b bVarM1758c = VideoIdParser.f1501a.m1758c(String.valueOf(request != null ? request.getUrl() : null), view != null ? view.getHitTestResult() : null);
            if (bVarM1758c instanceof VideoIdParser.b.Redirect) {
                VideoIdParser.b.Redirect redirect = (VideoIdParser.b.Redirect) bVarM1758c;
                int i9 = a.f1907a[redirect.getLinkType().ordinal()];
                if (i9 != 1) {
                    if (i9 == 2) {
                        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(redirect.getUrl()));
                        intent.setFlags(262144);
                        if (view != null && (context = view.getContext()) != null) {
                            context.startActivity(intent);
                        }
                    } else {
                        if (i9 != 3) {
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
                    WebViewYouTubePlayer2.m2225a(view, redirect.getUrl());
                }
            } else if (!(bVarM1758c instanceof VideoIdParser.b.a)) {
                if (!(bVarM1758c instanceof VideoIdParser.b.Success)) {
                    throw new NoWhenBranchMatchedException();
                }
                VideoIdParser.b.Success success = (VideoIdParser.b.Success) bVarM1758c;
                WebViewYouTubePlayer.this.getYoutubePlayer$core_release().mo775d(success.getId(), success.getTimeCode());
                Collection<YouTubePlayerListener> listeners = WebViewYouTubePlayer.this.getListeners();
                WebViewYouTubePlayer webViewYouTubePlayer = WebViewYouTubePlayer.this;
                Iterator<T> it = listeners.iterator();
                while (it.hasNext()) {
                    ((YouTubePlayerListener) it.next()).mo1178d(webViewYouTubePlayer.getYoutubePlayer$core_release(), success.getId());
                }
            }
            return true;
        }
    }

    public /* synthetic */ WebViewYouTubePlayer(Context context, FullscreenListener fullscreenListener, AttributeSet attributeSet, int i9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, fullscreenListener, (i10 & 4) != 0 ? null : attributeSet, (i10 & 8) != 0 ? 0 : i9);
    }

    @Override // p033D5.YouTubePlayerBridge.b
    /* JADX INFO: renamed from: a */
    public void mo803a() {
        Function1<? super YouTubePlayer, Unit> function1 = this.youTubePlayerInitListener;
        if (function1 == null) {
            Intrinsics.m19876w("youTubePlayerInitListener");
            function1 = null;
        }
        function1.invoke(this._youTubePlayer);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m2221c(YouTubePlayerListener listener) {
        Intrinsics.m19859f(listener, "listener");
        return this._youTubePlayer.m2229g().add(listener);
    }

    @RequiresApi(21)
    @SuppressLint({"SetJavaScriptEnabled"})
    /* JADX INFO: renamed from: d */
    public final void m2222d(IFramePlayerOptions playerOptions) {
        WebSettings settings = getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setMediaPlaybackRequiresUserGesture(false);
        settings.setCacheMode(-1);
        addJavascriptInterface(new YouTubePlayerBridge(this), "YouTubePlayerBridge");
        InputStream inputStreamOpenRawResource = getResources().openRawResource(C0177a.f510a);
        Intrinsics.m19858e(inputStreamOpenRawResource, "openRawResource(...)");
        loadDataWithBaseURL(playerOptions.m1640b(), StringsJVM.m7128E(WebViewYouTubePlayer2.m2226b(inputStreamOpenRawResource), "<<injectedPlayerVars>>", playerOptions.toString(), false, 4, null), "text/html", "utf-8", null);
        setWebChromeClient(new a());
        setWebViewClient(new b());
    }

    @Override // android.webkit.WebView
    public void destroy() {
        this._youTubePlayer.m2231j();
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
    public final void m2223e(Function1<? super YouTubePlayer, Unit> initListener, IFramePlayerOptions playerOptions) {
        Intrinsics.m19859f(initListener, "initListener");
        this.youTubePlayerInitListener = initListener;
        if (playerOptions == null) {
            playerOptions = IFramePlayerOptions.INSTANCE.m1645a();
        }
        m2222d(playerOptions);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getIsBackgroundPlaybackEnabled() {
        return this.isBackgroundPlaybackEnabled;
    }

    @Override // p033D5.YouTubePlayerBridge.b
    public YouTubePlayer getInstance() {
        return this._youTubePlayer;
    }

    @Override // p033D5.YouTubePlayerBridge.b
    public Collection<YouTubePlayerListener> getListeners() {
        return _Collections.m21910d1(this._youTubePlayer.m2229g());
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
    public WebViewYouTubePlayer(Context context, FullscreenListener listener, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(listener, "listener");
        this.listener = listener;
        this._youTubePlayer = new WebViewYouTubePlayer3(this);
    }
}
