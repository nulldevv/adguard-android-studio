package lowered.com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views;

/** YouTubePlayerView.kt (com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView) */
public final class YouTubePlayerView {
    /** Ljava/util/Set; */
    public Object fullscreenListeners;
    /** Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/views/YouTubePlayerView$b; */
    public Object webViewFullscreenListener;
    /** Ly6/a; */
    public Object legacyTubePlayerView;
    public boolean enableAutomaticInitialization;

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize(Object self, Object context, Object attrs) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        i0 = 0;
        o0 = null;
        ((api.com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView) self).$init(context, attrs, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$2(Object self, Object context, Object attrs, int defStyleAttr) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, oA3 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(context, o0);
                    ((api.y6.SixteenByNineFrameLayout) self).$init(context, attrs, defStyleAttr);
                    oA3 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) oA3).$init();
                    ((api.com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView) self).fullscreenListeners = oA3;
                    o2 = api.com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView$b.$allocate();
                    ((api.com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView$b) o2).$init(self);
                    ((api.com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView) self).webViewFullscreenListener = o2;
                    oA3 = api.y6.LegacyYouTubePlayerView.$allocate();
                    i5 = 12;
                    i6 = 0;
                    o6 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    o0 = oA3;
                    o1 = context;
                    ((api.y6.LegacyYouTubePlayerView) o0).$init(o1, o2, o3, i4, i5, o6);
                    ((api.com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView) self).legacyTubePlayerView = oA3;
                    o0 = api.y6.YouTubePlayerView.a();
                    ((api.android.view.ViewGroup) self).addView(oA3, o0);
                    context = ((api.android.content.Context) context).getTheme();
                    o0 = api.t6.b.a;
                    i1 = 0;
                    o1 = null;
                    context = ((api.android.content.res.Resources$Theme) context).obtainStyledAttributes(attrs, o0, i1, i1);
                    attrs = "obtainStyledAttributes(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(context, attrs);
                    iA2 = api.t6.b.c;
                    i0 = 1;
                    iA2 = ((api.android.content.res.TypedArray) context).getBoolean(iA2, i0);
                    ((api.com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView) self).enableAutomaticInitialization = iA2;
                    iA2 = api.t6.b.b;
                    iA2 = ((api.android.content.res.TypedArray) context).getBoolean(iA2, i1);
                    i1 = api.t6.b.d;
                    i0 = ((api.android.content.res.TypedArray) context).getBoolean(i1, i0);
                    i1 = api.t6.b.e;
                    o1 = ((api.android.content.res.TypedArray) context).getString(i1);
                    ((api.android.content.res.TypedArray) context).recycle();
                    if (iA2 == 0) { block = 4; continue; }
                case 1:
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    context = api.java.lang.IllegalStateException.$allocate();
                    attrs = "YouTubePlayerView: videoId is not set but autoPlay is set to true. This combination is not allowed.";
                    ((api.java.lang.IllegalStateException) context).$init(attrs);
                    throw (Throwable) context;
                case 4:
                    context = api.com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView$c.$allocate();
                    ((api.com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView$c) context).$init(o1, self, iA2);
                    iA2 = ((api.com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView) self).enableAutomaticInitialization;
                    if (iA2 == 0) { block = 6; continue; }
                case 5:
                    attrs = api.w6.IFramePlayerOptions.b;
                    attrs = ((api.w6.IFramePlayerOptions$b) attrs).a();
                    ((api.y6.LegacyYouTubePlayerView) oA3).f(context, i0, attrs);
                case 6:
                    return;
            }
        }
    }

    /** a(Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/views/YouTubePlayerView;)Ljava/util/Set; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView) arg1).fullscreenListeners;
        return arg1;
    }

    /** b(Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/views/YouTubePlayerView;)Ly6/a; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView) arg1).legacyTubePlayerView;
        return arg1;
    }

    /** h()V */
    public static void h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView) self).legacyTubePlayerView;
        ((api.y6.LegacyYouTubePlayerView) o0).j();
        return;
    }

    /** c(Lv6/b;)Z */
    public static int c(Object self, Object fullscreenListener) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "fullscreenListener";
        api.kotlin.jvm.internal.Intrinsics.g(fullscreenListener, o0);
        o0 = ((api.com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView) self).fullscreenListeners;
        iA1 = ((api.java.util.Set) o0).add(fullscreenListener);
        return iA1;
    }

    /** d(Lv6/d;)Z */
    public static int d(Object self, Object youTubePlayerListener) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "youTubePlayerListener";
        api.kotlin.jvm.internal.Intrinsics.g(youTubePlayerListener, o0);
        o0 = ((api.com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView) self).legacyTubePlayerView;
        o0 = ((api.y6.LegacyYouTubePlayerView) o0).getWebViewYouTubePlayer();
        iA1 = ((api.y6.WebViewYouTubePlayer$c) o0).c(youTubePlayerListener);
        return iA1;
    }

    /** e(Z)V */
    public static void e(Object self, int enable) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView) self).legacyTubePlayerView;
        ((api.y6.LegacyYouTubePlayerView) o0).d(enable);
        return;
    }

    /** f(Lv6/c;)V */
    public static void f(Object self, Object youTubePlayerCallback) throws Throwable {
        Object o0 = null;
        o0 = "youTubePlayerCallback";
        api.kotlin.jvm.internal.Intrinsics.g(youTubePlayerCallback, o0);
        o0 = ((api.com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView) self).legacyTubePlayerView;
        ((api.y6.LegacyYouTubePlayerView) o0).e(youTubePlayerCallback);
        return;
    }

    /** g()V */
    public static void g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView) self).legacyTubePlayerView;
        ((api.y6.LegacyYouTubePlayerView) o0).i();
        return;
    }

    /** getEnableAutomaticInitialization()Z */
    public static int getEnableAutomaticInitialization(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView) self).enableAutomaticInitialization;
        return i0;
    }

    /** i()V */
    public static void i(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView) self).legacyTubePlayerView;
        ((api.y6.LegacyYouTubePlayerView) o0).k();
        return;
    }

    /** onStateChanged(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$Event;)V */
    public static void onStateChanged(Object self, Object source, Object event) throws Throwable {
        Object o0 = null;
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "source";
                    api.kotlin.jvm.internal.Intrinsics.g(source, o0);
                    source = "event";
                    api.kotlin.jvm.internal.Intrinsics.g(event, source);
                    source = api.com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView$a.a;
                    iA2 = ((api.java.lang.Enum) event).ordinal();
                    iA1 = ((int[]) source)[iA2];
                    iA2 = 1;
                    if (iA1 == iA2) { block = 6; continue; }
                case 1:
                    iA2 = 2;
                    if (iA1 == iA2) { block = 5; continue; }
                case 2:
                    iA2 = 3;
                    if (iA1 == iA2) { block = 4; continue; }
                case 3:
                    block = 7; continue;
                case 4:
                    ((api.com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView) self).i();
                    block = 7; continue;
                case 5:
                    ((api.com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView) self).h();
                    block = 7; continue;
                case 6:
                    ((api.com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView) self).g();
                case 7:
                    return;
            }
        }
    }

    /** setCustomPlayerUi(Landroid/view/View;)V */
    public static void setCustomPlayerUi(Object self, Object view) throws Throwable {
        Object o0 = null;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(view, o0);
        o0 = ((api.com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView) self).legacyTubePlayerView;
        ((api.y6.LegacyYouTubePlayerView) o0).setCustomPlayerUi(view);
        return;
    }

    /** setEnableAutomaticInitialization(Z)V */
    public static void setEnableAutomaticInitialization(Object self, int arg1) throws Throwable {
        ((api.com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView) self).enableAutomaticInitialization = arg1;
        return;
    }
}
