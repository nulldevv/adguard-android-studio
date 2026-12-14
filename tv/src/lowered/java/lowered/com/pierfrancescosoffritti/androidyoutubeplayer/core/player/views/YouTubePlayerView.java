package lowered.com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views;

/** com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView */
public final class YouTubePlayerView {
    /** Ljava/util/Set; */
    public Object e;
    /** Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/views/YouTubePlayerView$b; */
    public Object i;
    /** LH5/a; */
    public Object j;
    public boolean k;

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        i0 = 0;
        o0 = null;
        ((api.com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, oA3 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    ((api.H5.b) self).$init(arg1, arg2, arg3);
                    oA3 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) oA3).$init();
                    ((api.com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView) self).e = oA3;
                    o2 = api.com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView$b.$allocate();
                    ((api.com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView$b) o2).$init(self);
                    ((api.com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView) self).i = o2;
                    oA3 = api.H5.a.$allocate();
                    i5 = 12;
                    i6 = 0;
                    o6 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    o0 = oA3;
                    o1 = arg1;
                    ((api.H5.a) o0).$init(o1, o2, o3, i4, i5, o6);
                    ((api.com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView) self).j = oA3;
                    o0 = api.H5.g.a();
                    ((api.android.view.ViewGroup) self).addView(oA3, o0);
                    arg1 = ((api.android.content.Context) arg1).getTheme();
                    o0 = api.C5.b.a;
                    i1 = 0;
                    o1 = null;
                    arg1 = ((api.android.content.res.Resources$Theme) arg1).obtainStyledAttributes(arg2, o0, i1, i1);
                    arg2 = "obtainStyledAttributes(...)";
                    api.kotlin.jvm.internal.p.e(arg1, arg2);
                    iA2 = api.C5.b.c;
                    i0 = 1;
                    iA2 = ((api.android.content.res.TypedArray) arg1).getBoolean(iA2, i0);
                    ((api.com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView) self).k = iA2;
                    iA2 = api.C5.b.b;
                    iA2 = ((api.android.content.res.TypedArray) arg1).getBoolean(iA2, i1);
                    i1 = api.C5.b.d;
                    i0 = ((api.android.content.res.TypedArray) arg1).getBoolean(i1, i0);
                    i1 = api.C5.b.e;
                    o1 = ((api.android.content.res.TypedArray) arg1).getString(i1);
                    ((api.android.content.res.TypedArray) arg1).recycle();
                    if (iA2 == 0) { block = 4; continue; }
                case 1:
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "YouTubePlayerView: videoId is not set but autoPlay is set to true. This combination is not allowed.";
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 4:
                    arg1 = api.com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView$c.$allocate();
                    ((api.com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView$c) arg1).$init(o1, self, iA2);
                    iA2 = ((api.com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView) self).k;
                    if (iA2 == 0) { block = 6; continue; }
                case 5:
                    arg2 = api.F5.a.b;
                    arg2 = ((api.F5.a$b) arg2).a();
                    ((api.H5.a) oA3).d(arg1, i0, arg2);
                case 6:
                    return;
            }
        }
    }

    /** a(Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/views/YouTubePlayerView;)Ljava/util/Set; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView) arg1).e;
        return arg1;
    }

    /** b(Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/views/YouTubePlayerView;)LH5/a; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView) arg1).j;
        return arg1;
    }

    /** d()V */
    public static void d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView) self).j;
        ((api.H5.a) o0).h();
        return;
    }

    /** c()V */
    public static void c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView) self).j;
        ((api.H5.a) o0).g();
        return;
    }

    /** e()V */
    public static void e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView) self).j;
        ((api.H5.a) o0).i();
        return;
    }

    /** getEnableAutomaticInitialization()Z */
    public static int getEnableAutomaticInitialization(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView) self).k;
        return i0;
    }

    /** onStateChanged(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$Event;)V */
    public static void onStateChanged(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "source";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    arg1 = "event";
                    api.kotlin.jvm.internal.p.f(arg2, arg1);
                    arg1 = api.com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView$a.a;
                    iA2 = ((api.java.lang.Enum) arg2).ordinal();
                    iA1 = ((int[]) arg1)[iA2];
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
                    ((api.com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView) self).e();
                    block = 7; continue;
                case 5:
                    ((api.com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView) self).d();
                    block = 7; continue;
                case 6:
                    ((api.com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView) self).c();
                case 7:
                    return;
            }
        }
    }

    /** setCustomPlayerUi(Landroid/view/View;)V */
    public static void setCustomPlayerUi(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "view";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView) self).j;
        ((api.H5.a) o0).setCustomPlayerUi(arg1);
        return;
    }

    /** setEnableAutomaticInitialization(Z)V */
    public static void setEnableAutomaticInitialization(Object self, int arg1) throws Throwable {
        ((api.com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView) self).k = arg1;
        return;
    }
}
