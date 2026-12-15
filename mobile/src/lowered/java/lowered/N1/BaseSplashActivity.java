package lowered.N1;

/** BaseSplashActivity.kt (N1.c) */
public abstract class BaseSplashActivity {
    /** LN1/c$a; */
    public static Object l;
    /** LC3/n; */
    public static Object m;
    /** Le7/g; */
    public Object viewModel;
    /** Le7/g; */
    public Object redirector;
    /** Le7/g; */
    public Object threading;
    public boolean stepExecuted;

    /** A()Z */
    public abstract boolean getSystemSplashShown();

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.N1.BaseSplashActivity$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.N1.BaseSplashActivity$a) o0).$init(o1);
        api.N1.BaseSplashActivity.l = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = "SplashActivity";
        o0 = ((api.C3.LoggerFactory) o0).a(o1);
        api.N1.BaseSplashActivity.m = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.androidx.appcompat.app.AppCompatActivity) self).$init();
        o0 = api.v3.d.a;
        o0 = api.N1.c$g.$allocate();
        i1 = 0;
        o1 = null;
        ((api.N1.c$g) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.N1.BaseSplashActivity) self).viewModel = o0;
        o0 = api.N1.c$h.$allocate();
        ((api.N1.c$h) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.N1.BaseSplashActivity) self).redirector = o0;
        o0 = api.N1.c$i.$allocate();
        ((api.N1.c$i) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.N1.BaseSplashActivity) self).threading = o0;
        return;
    }

    /** E(Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView;)Z */
    public static int E(Object arg1) throws Throwable {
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

    /** F(Lkotlin/jvm/internal/G;Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView;Landroidx/core/splashscreen/SplashScreenViewProvider;)V */
    public static void F(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "$splashScreenView";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "it";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        arg3 = ((api.androidx.core.splashscreen.SplashScreenViewProvider) arg3).getView();
        ((api.kotlin.jvm.internal.Ref$G) arg1).e = arg3;
        ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) arg2).H();
        return;
    }

    /** q(Lkotlin/jvm/internal/G;Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView;Landroidx/core/splashscreen/SplashScreenViewProvider;)V */
    public static void q(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.N1.BaseSplashActivity.F(arg1, arg2, arg3);
        return;
    }

    /** r(Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView;)Z */
    public static int r(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = api.N1.BaseSplashActivity.E(arg1);
        return iA0;
    }

    /** s(LN1/c;LU2/b;Z)V */
    public static void s(Object arg1, Object arg2, int arg3) throws Throwable {
        ((api.N1.BaseSplashActivity) arg1).x(arg2, arg3);
        return;
    }

    /** t(LN1/c;LU2/a;)V */
    public static void t(Object arg1, Object arg2) throws Throwable {
        ((api.N1.BaseSplashActivity) arg1).y(arg2);
        return;
    }

    /** u()LC3/n; */
    public static Object u() throws Throwable {
        Object o0 = null;
        o0 = api.N1.BaseSplashActivity.m;
        return o0;
    }

    /** v(LN1/c;)LO1/c; */
    public static Object v(Object arg1) throws Throwable {
        arg1 = ((api.N1.BaseSplashActivity) arg1).getRedirector();
        return arg1;
    }

    /** w(LN1/c;)LU2/b; */
    public static Object w(Object arg1) throws Throwable {
        arg1 = ((api.N1.BaseSplashActivity) arg1).getViewModel();
        return arg1;
    }

    /** B()Lm3/N; */
    public static Object getThreading(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N1.BaseSplashActivity) self).threading;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.Threading.class);
        return o0;
    }

    /** C()LU2/b; */
    public static Object getViewModel(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N1.BaseSplashActivity) self).viewModel;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.U2.StartupViewModel.class);
        return o0;
    }

    /** D()Landroid/os/Bundle; */
    public static Object D(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** onCreate(Landroid/os/Bundle;)V */
    public static void onCreate(Object self, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.k3.AndroidVersion.a;
                    i1 = ((api.k3.AndroidVersion) o0).isAndroidSOrNewer();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = api.androidx.core.splashscreen.SplashScreen.Companion;
                    o1 = ((api.androidx.core.splashscreen.SplashScreen$Companion) o1).installSplashScreen(self);
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    ((api.androidx.fragment.app.FragmentActivity) self).$parent$onCreate(savedInstanceState);
                    i2 = api.e.g.h;
                    ((api.androidx.appcompat.app.AppCompatActivity) self).setContentView(i2);
                    o2 = api.kotlin.jvm.internal.Ref$G.$allocate();
                    ((api.kotlin.jvm.internal.Ref$G) o2).$init();
                    i3 = api.e.f.y6;
                    o3 = ((api.androidx.appcompat.app.AppCompatActivity) self).findViewById(i3);
                    o3 = bridge.Runtime.cast(o3, api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView.class);
                    i4 = api.e.k.o;
                    ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) o3).setAnimation(i4);
                    o4 = api.N1.BaseSplashActivity$d.$allocate();
                    ((api.N1.BaseSplashActivity$d) o4).$init(o2);
                    ((api.com.airbnb.lottie.LottieAnimationView) o3).g(o4);
                    i4 = ((api.N1.BaseSplashActivity) self).getSystemSplashShown();
                    if (i4 == 0) { block = 9; continue; }
                case 4:
                    if (o1 != null) { block = 6; continue; }
                case 5:
                    block = 9; continue;
                case 6:
                    i0 = ((api.k3.AndroidVersion) o0).isAndroidTOrNewer();
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    o0 = api.N1.a.$allocate();
                    ((api.N1.a) o0).$init(o3);
                    ((api.androidx.core.splashscreen.SplashScreen) o1).setKeepOnScreenCondition(o0);
                    ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) o3).H();
                    block = 10; continue;
                case 8:
                    o0 = api.N1.b.$allocate();
                    ((api.N1.b) o0).$init(o2, o3);
                    ((api.androidx.core.splashscreen.SplashScreen) o1).setOnExitAnimationListener(o0);
                    block = 10; continue;
                case 9:
                    ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) o3).H();
                case 10:
                    o0 = ((api.N1.BaseSplashActivity) self).getThreading();
                    o0 = ((api.m3.Threading) o0).getBackground();
                    o1 = api.N1.BaseSplashActivity$e.$allocate();
                    ((api.N1.BaseSplashActivity$e) o1).$init(self, savedInstanceState);
                    ((api.m3.WorkExecutor$P) o0).d(o1);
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

    /** x(LU2/b;Z)V */
    public static void x(Object self, Object viewModel, int recreated) throws Throwable {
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
                    o0 = ((api.U2.StartupViewModel) viewModel).getStepLiveData();
                    o1 = api.N1.BaseSplashActivity$b.$allocate();
                    ((api.N1.BaseSplashActivity$b) o1).$init(self);
                    o2 = api.N1.BaseSplashActivity$f.$allocate();
                    ((api.N1.BaseSplashActivity$f) o2).$init(o1);
                    ((api.g5.RealTimeLiveData) o0).observe(self, o2);
                    if (recreated == 0) { block = 7; continue; }
                case 4:
                    recreated = ((api.U2.StartupViewModel) viewModel).getFlowStarted();
                    if (recreated == 0) { block = 7; continue; }
                case 5:
                    viewModel = ((api.U2.StartupViewModel) viewModel).getLastStep();
                    if (viewModel == null) { block = 8; continue; }
                case 6:
                    ((api.N1.BaseSplashActivity) self).y(viewModel);
                    block = 8; continue;
                case 7:
                    ((api.U2.StartupViewModel) viewModel).u();
                case 8:
                    return;
            }
        }
    }

    /** y(LU2/a;)V */
    public static void y(Object self, Object step) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.N1.BaseSplashActivity) self).stepExecuted;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 1;
                    ((api.N1.BaseSplashActivity) self).stepExecuted = i0;
                    o0 = ((api.N1.BaseSplashActivity) self).getThreading();
                    o0 = ((api.m3.Threading) o0).getBackground();
                    o1 = api.N1.BaseSplashActivity$c.$allocate();
                    ((api.N1.BaseSplashActivity$c) o1).$init(step, self);
                    ((api.m3.WorkExecutor$P) o0).d(o1);
                    return;
            }
        }
    }

    /** z()LO1/c; */
    public static Object getRedirector(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N1.BaseSplashActivity) self).redirector;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.O1.StartupRedirector.class);
        return o0;
    }
}
