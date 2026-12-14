package lowered.C1;

/** C1.c */
public abstract class c {
    /** LC1/c$a; */
    public static Object l;
    /** LF2/n; */
    public static Object m;
    /** Lm6/g; */
    public Object e;
    /** Lm6/g; */
    public Object i;
    /** Lm6/g; */
    public Object j;
    public boolean k;

    /** t()Z */
    public abstract boolean t();

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.C1.c$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.C1.c$a) o0).$init(o1);
        api.C1.c.l = o0;
        o0 = api.F2.q.a;
        o1 = "SplashActivity";
        o0 = ((api.F2.q) o0).a(o1);
        api.C1.c.m = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.androidx.appcompat.app.AppCompatActivity) self).$init();
        o0 = api.y2.d.a;
        o0 = api.C1.c$g.$allocate();
        i1 = 0;
        o1 = null;
        ((api.C1.c$g) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.C1.c) self).e = o0;
        o0 = api.C1.c$h.$allocate();
        ((api.C1.c$h) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.C1.c) self).i = o0;
        o0 = api.C1.c$i.$allocate();
        ((api.C1.c$i) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.C1.c) self).j = o0;
        return;
    }

    /** j(Lkotlin/jvm/internal/F;Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView;Landroidx/core/splashscreen/SplashScreenViewProvider;)V */
    public static void j(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.C1.c.y(arg1, arg2, arg3);
        return;
    }

    /** k(Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView;)Z */
    public static int k(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = api.C1.c.x(arg1);
        return iA0;
    }

    /** l(LC1/c;LZ1/b;Z)V */
    public static void l(Object arg1, Object arg2, int arg3) throws Throwable {
        ((api.C1.c) arg1).q(arg2, arg3);
        return;
    }

    /** m(LC1/c;LZ1/a;)V */
    public static void m(Object arg1, Object arg2) throws Throwable {
        ((api.C1.c) arg1).r(arg2);
        return;
    }

    /** n()LF2/n; */
    public static Object n() throws Throwable {
        Object o0 = null;
        o0 = api.C1.c.m;
        return o0;
    }

    /** o(LC1/c;)LD1/b; */
    public static Object o(Object arg1) throws Throwable {
        arg1 = ((api.C1.c) arg1).s();
        return arg1;
    }

    /** p(LC1/c;)LZ1/b; */
    public static Object p(Object arg1) throws Throwable {
        arg1 = ((api.C1.c) arg1).v();
        return arg1;
    }

    /** x(Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView;)Z */
    public static int x(Object arg1) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.airbnb.lottie.LottieAnimationView) arg1).getComposition();
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA0 = 1;
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return iA0;
            }
        }
    }

    /** y(Lkotlin/jvm/internal/F;Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView;Landroidx/core/splashscreen/SplashScreenViewProvider;)V */
    public static void y(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "$splashScreenView";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "it";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        arg3 = ((api.androidx.core.splashscreen.SplashScreenViewProvider) arg3).getView();
        ((api.kotlin.jvm.internal.F) arg1).e = arg3;
        ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) arg2).G();
        return;
    }

    /** onCreate(Landroid/os/Bundle;)V */
    public static void onCreate(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.n2.a.a;
                    i1 = ((api.n2.a) o0).h();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = api.androidx.core.splashscreen.SplashScreen.Companion;
                    o1 = ((api.androidx.core.splashscreen.SplashScreen$Companion) o1).installSplashScreen(self);
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    ((api.androidx.fragment.app.FragmentActivity) self).$parent$onCreate(arg1);
                    i2 = api.e.f.a;
                    ((api.androidx.appcompat.app.AppCompatActivity) self).setContentView(i2);
                    o2 = api.kotlin.jvm.internal.F.$allocate();
                    ((api.kotlin.jvm.internal.F) o2).$init();
                    i3 = api.e.e.T0;
                    o3 = ((api.androidx.appcompat.app.AppCompatActivity) self).findViewById(i3);
                    o3 = bridge.Runtime.cast(o3, api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView.class);
                    i4 = api.e.i.b;
                    ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) o3).setAnimation(i4);
                    o4 = api.C1.c$d.$allocate();
                    ((api.C1.c$d) o4).$init(o2);
                    ((api.com.airbnb.lottie.LottieAnimationView) o3).g(o4);
                    i4 = ((api.C1.c) self).t();
                    if (i4 == 0) { block = 9; continue; }
                case 4:
                    if (o1 != null) { block = 6; continue; }
                case 5:
                    block = 9; continue;
                case 6:
                    i0 = ((api.n2.a) o0).i();
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    o0 = api.C1.a.$allocate();
                    ((api.C1.a) o0).$init(o3);
                    ((api.androidx.core.splashscreen.SplashScreen) o1).setKeepOnScreenCondition(o0);
                    ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) o3).G();
                    block = 10; continue;
                case 8:
                    o0 = api.C1.b.$allocate();
                    ((api.C1.b) o0).$init(o2, o3);
                    ((api.androidx.core.splashscreen.SplashScreen) o1).setOnExitAnimationListener(o0);
                    block = 10; continue;
                case 9:
                    ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) o3).G();
                case 10:
                    o0 = ((api.C1.c) self).u();
                    o0 = ((api.p2.M) o0).getBackground();
                    o1 = api.C1.c$e.$allocate();
                    ((api.C1.c$e) o1).$init(self, arg1);
                    ((api.p2.O) o0).a(o1);
                    return;
            }
        }
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.androidx.fragment.app.FragmentActivity) self).$parent$onResume();
        o0 = ((api.android.app.Activity) self).getWindow();
        i1 = 0;
        o1 = null;
        api.androidx.core.view.WindowCompat.setDecorFitsSystemWindows(o0, i1);
        return;
    }

    /** q(LZ1/b;Z)V */
    public static void q(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.app.Activity) self).isFinishing();
                    if (i0 != 0) { block = 8; continue; }
                case 1:
                    i0 = ((api.android.app.Activity) self).isDestroyed();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 8; continue;
                case 3:
                    o0 = ((api.Z1.b) arg1).o();
                    o1 = api.C1.c$b.$allocate();
                    ((api.C1.c$b) o1).$init(self);
                    o2 = api.C1.c$f.$allocate();
                    ((api.C1.c$f) o2).$init(o1);
                    ((api.c4.h) o0).observe(self, o2);
                    if (arg2 == 0) { block = 7; continue; }
                case 4:
                    arg2 = ((api.Z1.b) arg1).m();
                    if (arg2 == 0) { block = 7; continue; }
                case 5:
                    arg1 = ((api.Z1.b) arg1).n();
                    if (arg1 == null) { block = 8; continue; }
                case 6:
                    ((api.C1.c) self).r(arg1);
                    block = 8; continue;
                case 7:
                    ((api.Z1.b) arg1).u();
                case 8:
                    return;
            }
        }
    }

    /** r(LZ1/a;)V */
    public static void r(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.C1.c) self).k;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 1;
                    ((api.C1.c) self).k = i0;
                    o0 = ((api.C1.c) self).u();
                    o0 = ((api.p2.M) o0).getBackground();
                    o1 = api.C1.c$c.$allocate();
                    ((api.C1.c$c) o1).$init(arg1, self);
                    ((api.p2.O) o0).a(o1);
                    return;
            }
        }
    }

    /** s()LD1/b; */
    public static Object s(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.C1.c) self).i;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.D1.b.class);
        return o0;
    }

    /** u()Lp2/M; */
    public static Object u(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.C1.c) self).j;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.p2.M.class);
        return o0;
    }

    /** v()LZ1/b; */
    public static Object v(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.C1.c) self).e;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.Z1.b.class);
        return o0;
    }

    /** w()Landroid/os/Bundle; */
    public static Object w(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }
}
