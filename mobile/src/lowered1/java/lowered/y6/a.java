package lowered.y6;

/** y6.a */
public final class a {
    /** Ly6/c; */
    public Object e;
    /** Lx6/b; */
    public Object i;
    /** Lx6/e; */
    public Object j;
    public boolean k;
    /** Lt7/a; */
    public Object l;
    /** Ljava/util/Set; */
    public Object m;
    public boolean n;

    /** <init>(Landroid/content/Context;Lv6/b;Landroid/util/AttributeSet;I)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, oA4 = null;
        int i0 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "listener";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        ((api.y6.b) self).$init(arg1, arg3, arg4);
        arg3 = api.y6.c.$allocate();
        i6 = 12;
        i7 = 0;
        o7 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        o1 = arg3;
        o2 = arg1;
        o3 = arg2;
        ((api.y6.c) o1).$init(o2, o3, o4, i5, i6, o7);
        ((api.y6.a) self).e = arg3;
        arg2 = api.x6.b.$allocate();
        arg1 = ((api.android.content.Context) arg1).getApplicationContext();
        oA4 = "getApplicationContext(...)";
        api.kotlin.jvm.internal.p.f(arg1, oA4);
        ((api.x6.b) arg2).$init(arg1);
        ((api.y6.a) self).i = arg2;
        arg1 = api.x6.e.$allocate();
        ((api.x6.e) arg1).$init();
        ((api.y6.a) self).j = arg1;
        oA4 = api.y6.a$d.e;
        ((api.y6.a) self).l = oA4;
        oA4 = api.java.util.LinkedHashSet.$allocate();
        ((api.java.util.LinkedHashSet) oA4).$init();
        ((api.y6.a) self).m = oA4;
        arg4 = 1;
        ((api.y6.a) self).n = arg4;
        oA4 = api.android.widget.FrameLayout$LayoutParams.$allocate();
        i0 = -1;
        ((api.android.widget.FrameLayout$LayoutParams) oA4).$init(i0, i0);
        ((api.android.view.ViewGroup) self).addView(arg3, oA4);
        ((api.y6.c) arg3).c(arg1);
        arg1 = api.y6.a$a.$allocate();
        ((api.y6.a$a) arg1).$init(self);
        ((api.y6.c) arg3).c(arg1);
        arg1 = api.y6.a$b.$allocate();
        ((api.y6.a$b) arg1).$init(self);
        ((api.y6.c) arg3).c(arg1);
        arg1 = ((api.x6.b) arg2).c();
        arg2 = api.y6.a$c.$allocate();
        ((api.y6.a$c) arg2).$init(self);
        ((api.java.util.List) arg1).add(arg2);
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
                    ((api.y6.a) self).$init(arg1, arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** a(Ly6/a;)Lt7/a; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.y6.a) arg1).l;
        return arg1;
    }

    /** b(Ly6/a;)Lx6/e; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.y6.a) arg1).j;
        return arg1;
    }

    /** c(Ly6/a;)Ljava/util/Set; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.y6.a) arg1).m;
        return arg1;
    }

    /** d(Z)V */
    public static void d(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.y6.a) self).e;
        ((api.y6.c) o0).setBackgroundPlaybackEnabled$core_release(arg1);
        return;
    }

    /** e(Lv6/c;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "youTubePlayerCallback";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    i0 = ((api.y6.a) self).k;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.y6.a) self).e;
                    o0 = ((api.y6.c) o0).getYoutubePlayer$core_release();
                    ((api.v6.c) arg1).a(o0);
                    block = 3; continue;
                case 2:
                    o0 = ((api.y6.a) self).m;
                    ((api.java.util.Set) o0).add(arg1);
                case 3:
                    return;
            }
        }
    }

    /** f(Lv6/d;ZLw6/a;)V */
    public static void f(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "youTubePlayerListener";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "playerOptions";
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                    i0 = ((api.y6.a) self).k;
                    if (i0 != 0) { block = 6; continue; }
                case 1:
                    if (arg2 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.y6.a) self).i;
                    ((api.x6.b) o0).d();
                case 3:
                    o0 = api.y6.a$e.$allocate();
                    ((api.y6.a$e) o0).$init(self, arg3, arg1);
                    ((api.y6.a) self).l = o0;
                    if (arg2 != 0) { block = 5; continue; }
                case 4:
                    ((api.t7.a) o0).invoke();
                case 5:
                    return;
                case 6:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    oA2 = "This YouTubePlayerView has already been initialized.";
                    ((api.java.lang.IllegalStateException) arg1).$init(oA2);
                    throw (Throwable) arg1;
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
                    i0 = ((api.y6.a) self).n;
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.y6.a) self).e;
                    i0 = ((api.y6.c) o0).f();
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
    public static Object getWebViewYouTubePlayer$core_release(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y6.a) self).e;
        return o0;
    }

    /** h()Z */
    public static int h(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.y6.a) self).k;
        return i0;
    }

    /** i()V */
    public static void i(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.y6.a) self).n = i0;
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
                    o0 = ((api.y6.a) self).e;
                    i0 = ((api.y6.c) o0).f();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.y6.a) self).e;
                    o0 = ((api.y6.c) o0).getYoutubePlayer$core_release();
                    ((api.u6.e) o0).a();
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.y6.a) self).n = i0;
                    return;
            }
        }
    }

    /** k()V */
    public static void k(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y6.a) self).i;
        ((api.x6.b) o0).a();
        o0 = ((api.y6.a) self).e;
        ((api.android.view.ViewGroup) self).removeView(o0);
        o0 = ((api.y6.a) self).e;
        ((api.android.view.ViewGroup) o0).removeAllViews();
        o0 = ((api.y6.a) self).e;
        ((api.y6.c) o0).destroy();
        return;
    }

    /** setCustomPlayerUi(Landroid/view/View;)V */
    public static void setCustomPlayerUi(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        i0 = ((api.android.view.ViewGroup) self).getChildCount();
        i1 = 1;
        i0 = i0 - i1;
        ((api.android.view.ViewGroup) self).removeViews(i1, i0);
        ((api.android.view.ViewGroup) self).addView(arg1);
        return;
    }

    /** setYouTubePlayerReady$core_release(Z)V */
    public static void setYouTubePlayerReady$core_release(Object self, int arg1) throws Throwable {
        ((api.y6.a) self).k = arg1;
        return;
    }
}
