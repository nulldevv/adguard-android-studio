package lowered.y6;

/** WebViewYouTubePlayer.kt (y6.c) */
public final class WebViewYouTubePlayer$c {
    /** Lv6/b; */
    public Object listener;
    /** Ly6/f; */
    public Object _youTubePlayer;
    /** Lkotlin/jvm/functions/Function1; */
    public Object youTubePlayerInitListener;
    public boolean isBackgroundPlaybackEnabled;

    /** <init>(Landroid/content/Context;Lv6/b;Landroid/util/AttributeSet;I)V */
    public static void initialize(Object self, Object context, Object listener, Object attrs, int defStyleAttr) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = "listener";
        api.kotlin.jvm.internal.Intrinsics.g(listener, o0);
        ((api.android.webkit.WebView) self).$init(context, attrs, defStyleAttr);
        ((api.y6.WebViewYouTubePlayer$c) self).listener = listener;
        context = api.y6.WebViewYouTubePlayer$f.$allocate();
        ((api.y6.WebViewYouTubePlayer$f) context).$init(self);
        ((api.y6.WebViewYouTubePlayer$c) self)._youTubePlayer = context;
        return;
    }

    /** <init>(Landroid/content/Context;Lv6/b;Landroid/util/AttributeSet;IILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, int arg4, int arg5, Object arg6) throws Throwable {
        Object oA4 = null;
        int iA3 = 0, iA6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA6 = arg5 & 4;
                    if (iA6 == 0) { block = 2; continue; }
                case 1:
                    iA3 = 0;
                    arg3 = null;
                case 2:
                    arg5 = arg5 & 8;
                    if (arg5 == 0) { block = 4; continue; }
                case 3:
                    arg4 = 0;
                    oA4 = null;
                case 4:
                    ((api.y6.WebViewYouTubePlayer$c) self).$init(arg1, arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** b(Ly6/c;)Lv6/b; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.y6.WebViewYouTubePlayer$c) arg1).listener;
        return arg1;
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y6.WebViewYouTubePlayer$c) self).youTubePlayerInitListener;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "youTubePlayerInitListener";
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    i0 = 0;
                    o0 = null;
                case 2:
                    o1 = ((api.y6.WebViewYouTubePlayer$c) self)._youTubePlayer;
                    ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
                    return;
            }
        }
    }

    /** c(Lv6/d;)Z */
    public static int c(Object self, Object listener) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "listener";
        api.kotlin.jvm.internal.Intrinsics.g(listener, o0);
        o0 = ((api.y6.WebViewYouTubePlayer$c) self)._youTubePlayer;
        o0 = ((api.y6.WebViewYouTubePlayer$f) o0).getListeners();
        iA1 = ((api.java.util.Set) o0).add(listener);
        return iA1;
    }

    /** d(Lw6/a;)V */
    public static void d(Object self, Object playerOptions) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null;
        int i1 = 0, i5 = 0, i6 = 0, i7 = 0, i13 = 0;
        o0 = ((api.android.webkit.WebView) self).getSettings();
        i1 = 1;
        ((api.android.webkit.WebSettings) o0).setJavaScriptEnabled(i1);
        i1 = 0;
        o1 = null;
        ((api.android.webkit.WebSettings) o0).setMediaPlaybackRequiresUserGesture(i1);
        i1 = -1;
        ((api.android.webkit.WebSettings) o0).setCacheMode(i1);
        o0 = api.u6.YouTubePlayerBridge.$allocate();
        ((api.u6.YouTubePlayerBridge) o0).$init(self);
        o1 = "YouTubePlayerBridge";
        ((api.android.webkit.WebView) self).addJavascriptInterface(o0, o1);
        o0 = ((api.android.view.View) self).getResources();
        i1 = api.t6.a.a;
        o0 = ((api.android.content.res.Resources) o0).openRawResource(i1);
        o1 = "openRawResource(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        o2 = api.y6.WebViewYouTubePlayer$d.b(o0);
        o4 = ((api.w6.IFramePlayerOptions) playerOptions).$toString();
        i6 = 4;
        i7 = 0;
        o7 = null;
        o3 = "<<injectedPlayerVars>>";
        i5 = 0;
        o5 = null;
        o10 = api.N8.o.E(o2, o3, o4, i5, i6, o7);
        o9 = ((api.w6.IFramePlayerOptions) playerOptions).b();
        o12 = "utf-8";
        i13 = 0;
        o13 = null;
        o11 = "text/html";
        o8 = self;
        ((api.android.webkit.WebView) o8).loadDataWithBaseURL(o9, o10, o11, o12, o13);
        playerOptions = api.y6.WebViewYouTubePlayer$a.$allocate();
        ((api.y6.WebViewYouTubePlayer$a) playerOptions).$init(self);
        ((api.android.webkit.WebView) self).setWebChromeClient(playerOptions);
        playerOptions = api.y6.WebViewYouTubePlayer$b.$allocate();
        ((api.y6.WebViewYouTubePlayer$b) playerOptions).$init(self);
        ((api.android.webkit.WebView) self).setWebViewClient(playerOptions);
        return;
    }

    /** destroy()V */
    public static void destroy(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y6.WebViewYouTubePlayer$c) self)._youTubePlayer;
        ((api.y6.WebViewYouTubePlayer$f) o0).m();
        ((api.android.webkit.WebView) self).$parent$destroy();
        return;
    }

    /** dispatchProvideStructure(Landroid/view/ViewStructure;)V */
    public static void dispatchProvideStructure(Object self, Object structure) throws Throwable {
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 28;
                    if (i0 != i1) { block = 3; continue; }
                case 1:
                    try {
                        ((api.android.view.View) self).$parent$dispatchProvideStructure(structure);
                    } catch (caught.api.java.lang.NullPointerException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    ((api.android.view.View) self).$parent$dispatchProvideStructure(structure);
                case 4:
                    return;
            }
        }
    }

    /** e(Lkotlin/jvm/functions/Function1;Lw6/a;)V */
    public static void e(Object self, Object initListener, Object playerOptions) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "initListener";
                    api.kotlin.jvm.internal.Intrinsics.g(initListener, o0);
                    ((api.y6.WebViewYouTubePlayer$c) self).youTubePlayerInitListener = initListener;
                    if (playerOptions != null) { block = 2; continue; }
                case 1:
                    initListener = api.w6.IFramePlayerOptions.b;
                    playerOptions = ((api.w6.IFramePlayerOptions$b) initListener).a();
                case 2:
                    ((api.y6.WebViewYouTubePlayer$c) self).d(playerOptions);
                    return;
            }
        }
    }

    /** f()Z */
    public static int isBackgroundPlaybackEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.y6.WebViewYouTubePlayer$c) self).isBackgroundPlaybackEnabled2;
        return i0;
    }

    /** getInstance()Lu6/e; */
    public static Object getInstance(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y6.WebViewYouTubePlayer$c) self)._youTubePlayer;
        return o0;
    }

    /** getListeners()Ljava/util/Collection; */
    public static Object getListeners(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y6.WebViewYouTubePlayer$c) self)._youTubePlayer;
        o0 = ((api.y6.WebViewYouTubePlayer$f) o0).getListeners();
        o0 = api.f7.q.d1(o0);
        return o0;
    }

    /** getYoutubePlayer$core_release()Lu6/e; */
    public static Object getYoutubePlayer(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y6.WebViewYouTubePlayer$c) self)._youTubePlayer;
        return o0;
    }

    /** onWindowVisibilityChanged(I)V */
    public static void onWindowVisibilityChanged(Object self, int visibility) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.y6.WebViewYouTubePlayer$c) self).isBackgroundPlaybackEnabled2;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i0 = 8;
                    if (visibility == i0) { block = 3; continue; }
                case 2:
                    i0 = 4;
                    if (visibility != i0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    ((api.android.webkit.WebView) self).$parent$onWindowVisibilityChanged(visibility);
                    return;
            }
        }
    }

    /** setBackgroundPlaybackEnabled$core_release(Z)V */
    public static void setIsBackgroundPlaybackEnabled(Object self, int arg1) throws Throwable {
        ((api.y6.WebViewYouTubePlayer$c) self).isBackgroundPlaybackEnabled2 = arg1;
        return;
    }
}
