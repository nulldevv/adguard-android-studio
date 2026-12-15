package lowered.y6;

/** LegacyYouTubePlayerView.kt (y6.a) */
public final class LegacyYouTubePlayerView {
    /** Ly6/c; */
    public Object webViewYouTubePlayer;
    /** Lx6/b; */
    public Object networkObserver;
    /** Lx6/e; */
    public Object playbackResumer;
    public boolean isYouTubePlayerReady;
    /** Lt7/a; */
    public Object initialize;
    /** Ljava/util/Set; */
    public Object youTubePlayerCallbacks;
    public boolean canPlay;

    /** <init>(Landroid/content/Context;Lv6/b;Landroid/util/AttributeSet;I)V */
    public static void initialize(Object self, Object context, Object listener, Object attrs, int defStyleAttr) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, oA4 = null;
        int i0 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = "listener";
        api.kotlin.jvm.internal.Intrinsics.g(listener, o0);
        ((api.y6.SixteenByNineFrameLayout) self).$init(context, attrs, defStyleAttr);
        attrs = api.y6.WebViewYouTubePlayer$c.$allocate();
        i6 = 12;
        i7 = 0;
        o7 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        o1 = attrs;
        o2 = context;
        o3 = listener;
        ((api.y6.WebViewYouTubePlayer$c) o1).$init(o2, o3, o4, i5, i6, o7);
        ((api.y6.LegacyYouTubePlayerView) self).webViewYouTubePlayer = attrs;
        listener = api.x6.b.$allocate();
        context = ((api.android.content.Context) context).getApplicationContext();
        oA4 = "getApplicationContext(...)";
        api.kotlin.jvm.internal.Intrinsics.f(context, oA4);
        ((api.x6.b) listener).$init(context);
        ((api.y6.LegacyYouTubePlayerView) self).networkObserver = listener;
        context = api.x6.PlaybackResumer.$allocate();
        ((api.x6.PlaybackResumer) context).$init();
        ((api.y6.LegacyYouTubePlayerView) self).playbackResumer = context;
        oA4 = api.y6.LegacyYouTubePlayerView$d.e;
        ((api.y6.LegacyYouTubePlayerView) self).initialize = oA4;
        oA4 = api.java.util.LinkedHashSet.$allocate();
        ((api.java.util.LinkedHashSet) oA4).$init();
        ((api.y6.LegacyYouTubePlayerView) self).youTubePlayerCallbacks = oA4;
        defStyleAttr = 1;
        ((api.y6.LegacyYouTubePlayerView) self).canPlay = defStyleAttr;
        oA4 = api.android.widget.FrameLayout$LayoutParams.$allocate();
        i0 = -1;
        ((api.android.widget.FrameLayout$LayoutParams) oA4).$init(i0, i0);
        ((api.android.view.ViewGroup) self).addView(attrs, oA4);
        ((api.y6.WebViewYouTubePlayer$c) attrs).c(context);
        context = api.y6.LegacyYouTubePlayerView$a.$allocate();
        ((api.y6.LegacyYouTubePlayerView$a) context).$init(self);
        ((api.y6.WebViewYouTubePlayer$c) attrs).c(context);
        context = api.y6.LegacyYouTubePlayerView$b.$allocate();
        ((api.y6.LegacyYouTubePlayerView$b) context).$init(self);
        ((api.y6.WebViewYouTubePlayer$c) attrs).c(context);
        context = ((api.x6.b) listener).c();
        listener = api.y6.LegacyYouTubePlayerView$c.$allocate();
        ((api.y6.LegacyYouTubePlayerView$c) listener).$init(self);
        ((api.java.util.List) context).add(listener);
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
                    ((api.y6.LegacyYouTubePlayerView) self).$init(arg1, arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** a(Ly6/a;)Lt7/a; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.y6.LegacyYouTubePlayerView) arg1).initialize;
        return arg1;
    }

    /** b(Ly6/a;)Lx6/e; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.y6.LegacyYouTubePlayerView) arg1).playbackResumer;
        return arg1;
    }

    /** c(Ly6/a;)Ljava/util/Set; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.y6.LegacyYouTubePlayerView) arg1).youTubePlayerCallbacks;
        return arg1;
    }

    /** d(Z)V */
    public static void d(Object self, int enable) throws Throwable {
        Object o0 = null;
        o0 = ((api.y6.LegacyYouTubePlayerView) self).webViewYouTubePlayer;
        ((api.y6.WebViewYouTubePlayer$c) o0).setIsBackgroundPlaybackEnabled(enable);
        return;
    }

    /** e(Lv6/c;)V */
    public static void e(Object self, Object youTubePlayerCallback) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "youTubePlayerCallback";
                    api.kotlin.jvm.internal.Intrinsics.g(youTubePlayerCallback, o0);
                    i0 = ((api.y6.LegacyYouTubePlayerView) self).isYouTubePlayerReady;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.y6.LegacyYouTubePlayerView) self).webViewYouTubePlayer;
                    o0 = ((api.y6.WebViewYouTubePlayer$c) o0).getYoutubePlayer();
                    ((api.v6.YouTubePlayerCallback) youTubePlayerCallback).a(o0);
                    block = 3; continue;
                case 2:
                    o0 = ((api.y6.LegacyYouTubePlayerView) self).youTubePlayerCallbacks;
                    ((api.java.util.Set) o0).add(youTubePlayerCallback);
                case 3:
                    return;
            }
        }
    }

    /** f(Lv6/d;ZLw6/a;)V */
    public static void f(Object self, Object youTubePlayerListener, int handleNetworkEvents, Object playerOptions) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "youTubePlayerListener";
                    api.kotlin.jvm.internal.Intrinsics.g(youTubePlayerListener, o0);
                    o0 = "playerOptions";
                    api.kotlin.jvm.internal.Intrinsics.g(playerOptions, o0);
                    i0 = ((api.y6.LegacyYouTubePlayerView) self).isYouTubePlayerReady;
                    if (i0 != 0) { block = 6; continue; }
                case 1:
                    if (handleNetworkEvents == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.y6.LegacyYouTubePlayerView) self).networkObserver;
                    ((api.x6.b) o0).d();
                case 3:
                    o0 = api.y6.LegacyYouTubePlayerView$e.$allocate();
                    ((api.y6.LegacyYouTubePlayerView$e) o0).$init(self, playerOptions, youTubePlayerListener);
                    ((api.y6.LegacyYouTubePlayerView) self).initialize = o0;
                    if (handleNetworkEvents != 0) { block = 5; continue; }
                case 4:
                    ((api.t7.Functions$a) o0).invoke();
                case 5:
                    return;
                case 6:
                    youTubePlayerListener = api.java.lang.IllegalStateException.$allocate();
                    oA2 = "This YouTubePlayerView has already been initialized.";
                    ((api.java.lang.IllegalStateException) youTubePlayerListener).$init(oA2);
                    throw (Throwable) youTubePlayerListener;
            }
        }
    }

    /** g()Z */
    public static int g(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.y6.LegacyYouTubePlayerView) self).canPlay;
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.y6.LegacyYouTubePlayerView) self).webViewYouTubePlayer;
                    i0 = ((api.y6.WebViewYouTubePlayer$c) o0).isBackgroundPlaybackEnabled();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }

    /** getWebViewYouTubePlayer$core_release()Ly6/c; */
    public static Object getWebViewYouTubePlayer(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y6.LegacyYouTubePlayerView) self).webViewYouTubePlayer;
        return o0;
    }

    /** h()Z */
    public static int isYouTubePlayerReady(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.y6.LegacyYouTubePlayerView) self).isYouTubePlayerReady;
        return i0;
    }

    /** i()V */
    public static void i(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.y6.LegacyYouTubePlayerView) self).canPlay = i0;
        return;
    }

    /** j()V */
    public static void j(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y6.LegacyYouTubePlayerView) self).webViewYouTubePlayer;
                    i0 = ((api.y6.WebViewYouTubePlayer$c) o0).isBackgroundPlaybackEnabled();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.y6.LegacyYouTubePlayerView) self).webViewYouTubePlayer;
                    o0 = ((api.y6.WebViewYouTubePlayer$c) o0).getYoutubePlayer();
                    ((api.u6.YouTubePlayer) o0).a();
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.y6.LegacyYouTubePlayerView) self).canPlay = i0;
                    return;
            }
        }
    }

    /** k()V */
    public static void k(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y6.LegacyYouTubePlayerView) self).networkObserver;
        ((api.x6.b) o0).a();
        o0 = ((api.y6.LegacyYouTubePlayerView) self).webViewYouTubePlayer;
        ((api.android.view.ViewGroup) self).removeView(o0);
        o0 = ((api.y6.LegacyYouTubePlayerView) self).webViewYouTubePlayer;
        ((api.android.view.ViewGroup) o0).removeAllViews();
        o0 = ((api.y6.LegacyYouTubePlayerView) self).webViewYouTubePlayer;
        ((api.y6.WebViewYouTubePlayer$c) o0).destroy();
        return;
    }

    /** setCustomPlayerUi(Landroid/view/View;)V */
    public static void setCustomPlayerUi(Object self, Object view) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(view, o0);
        i0 = ((api.android.view.ViewGroup) self).getChildCount();
        i1 = 1;
        i0 = i0 - i1;
        ((api.android.view.ViewGroup) self).removeViews(i1, i0);
        ((api.android.view.ViewGroup) self).addView(view);
        return;
    }

    /** setYouTubePlayerReady$core_release(Z)V */
    public static void setIsYouTubePlayerReady(Object self, int arg1) throws Throwable {
        ((api.y6.LegacyYouTubePlayerView) self).isYouTubePlayerReady = arg1;
        return;
    }
}
