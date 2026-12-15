package lowered.C1;

/** BaseSplashActivity.kt (C1.c) */
public abstract class BaseSplashActivity {
    /** LC1/c$a; */
    public static Object l;
    /** LF2/n; */
    public static Object m;
    /** Lm6/g; */
    public Object viewModel;
    /** Lm6/g; */
    public Object redirector;
    /** Lm6/g; */
    public Object threading;
    public boolean stepExecuted;

    /** t()Z */
    public abstract boolean getSystemSplashShown();

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.C1.BaseSplashActivity$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.C1.BaseSplashActivity$a) o0).$init(o1);
        api.C1.BaseSplashActivity.l = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = "SplashActivity";
        o0 = ((api.F2.LoggerFactory) o0).a(o1);
        api.C1.BaseSplashActivity.m = o0;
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
        ((api.C1.BaseSplashActivity) self).viewModel = o0;
        o0 = api.C1.c$h.$allocate();
        ((api.C1.c$h) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.C1.BaseSplashActivity) self).redirector = o0;
        o0 = api.C1.c$i.$allocate();
        ((api.C1.c$i) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.C1.BaseSplashActivity) self).threading = o0;
        return;
    }

    /** j(Lkotlin/jvm/internal/F;Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView;Landroidx/core/splashscreen/SplashScreenViewProvider;)V */
    public static void j(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.C1.BaseSplashActivity.y(arg1, arg2, arg3);
        return;
    }

    /** k(Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView;)Z */
    public static int k(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = api.C1.BaseSplashActivity.x(arg1);
        return iA0;
    }

    /** l(LC1/c;LZ1/b;Z)V */
    public static void l(Object arg1, Object arg2, int arg3) throws Throwable {
        ((api.C1.BaseSplashActivity) arg1).q(arg2, arg3);
        return;
    }

    /** m(LC1/c;LZ1/a;)V */
    public static void m(Object arg1, Object arg2) throws Throwable {
        ((api.C1.BaseSplashActivity) arg1).r(arg2);
        return;
    }

    /** n()LF2/n; */
    public static Object n() throws Throwable {
        Object o0 = null;
        o0 = api.C1.BaseSplashActivity.m;
        return o0;
    }

    /** o(LC1/c;)LD1/b; */
    public static Object o(Object arg1) throws Throwable {
        arg1 = ((api.C1.BaseSplashActivity) arg1).getRedirector();
        return arg1;
    }

    /** p(LC1/c;)LZ1/b; */
    public static Object p(Object arg1) throws Throwable {
        arg1 = ((api.C1.BaseSplashActivity) arg1).getViewModel();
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
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "it";
        api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
        arg3 = ((api.androidx.core.splashscreen.SplashScreenViewProvider) arg3).getView();
        ((api.kotlin.jvm.internal.Ref$F) arg1).e = arg3;
        ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) arg2).G();
        return;
    }

    /** onCreate(Landroid/os/Bundle;)V */
    public static void onCreate(Object self, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.n2.AndroidVersion.a;
                    i1 = ((api.n2.AndroidVersion) o0).isAndroidSOrNewer();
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
                    i2 = api.e.f.a;
                    ((api.androidx.appcompat.app.AppCompatActivity) self).setContentView(i2);
                    o2 = api.kotlin.jvm.internal.Ref$F.$allocate();
                    ((api.kotlin.jvm.internal.Ref$F) o2).$init();
                    i3 = api.e.e.T0;
                    o3 = ((api.androidx.appcompat.app.AppCompatActivity) self).findViewById(i3);
                    o3 = bridge.Runtime.cast(o3, api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView.class);
                    i4 = api.e.i.b;
                    ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) o3).setAnimation(i4);
                    o4 = api.C1.BaseSplashActivity$d.$allocate();
                    ((api.C1.BaseSplashActivity$d) o4).$init(o2);
                    ((api.com.airbnb.lottie.LottieAnimationView) o3).g(o4);
                    i4 = ((api.C1.BaseSplashActivity) self).getSystemSplashShown();
                    if (i4 == 0) { block = 9; continue; }
                case 4:
                    if (o1 != null) { block = 6; continue; }
                case 5:
                    block = 9; continue;
                case 6:
                    i0 = ((api.n2.AndroidVersion) o0).isAndroidTOrNewer();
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
                    o0 = ((api.C1.BaseSplashActivity) self).getThreading();
                    o0 = ((api.p2.Threading) o0).getBackground();
                    o1 = api.C1.BaseSplashActivity$e.$allocate();
                    ((api.C1.BaseSplashActivity$e) o1).$init(self, savedInstanceState);
                    ((api.p2.WorkExecutor$O) o0).a(o1);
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
    public static void q(Object self, Object viewModel, int recreated) throws Throwable {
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
                    o0 = ((api.Z1.StartupViewModel) viewModel).getStepLiveData();
                    o1 = api.C1.BaseSplashActivity$b.$allocate();
                    ((api.C1.BaseSplashActivity$b) o1).$init(self);
                    o2 = api.C1.BaseSplashActivity$f.$allocate();
                    ((api.C1.BaseSplashActivity$f) o2).$init(o1);
                    ((api.c4.RealTimeLiveData) o0).observe(self, o2);
                    if (recreated == 0) { block = 7; continue; }
                case 4:
                    recreated = ((api.Z1.StartupViewModel) viewModel).getFlowStarted();
                    if (recreated == 0) { block = 7; continue; }
                case 5:
                    viewModel = ((api.Z1.StartupViewModel) viewModel).getLastStep();
                    if (viewModel == null) { block = 8; continue; }
                case 6:
                    ((api.C1.BaseSplashActivity) self).r(viewModel);
                    block = 8; continue;
                case 7:
                    ((api.Z1.StartupViewModel) viewModel).u();
                case 8:
                    return;
            }
        }
    }

    /** r(LZ1/a;)V */
    public static void r(Object self, Object step) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.C1.BaseSplashActivity) self).stepExecuted;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 1;
                    ((api.C1.BaseSplashActivity) self).stepExecuted = i0;
                    o0 = ((api.C1.BaseSplashActivity) self).getThreading();
                    o0 = ((api.p2.Threading) o0).getBackground();
                    o1 = api.C1.BaseSplashActivity$c.$allocate();
                    ((api.C1.BaseSplashActivity$c) o1).$init(step, self);
                    ((api.p2.WorkExecutor$O) o0).a(o1);
                    return;
            }
        }
    }

    /** s()LD1/b; */
    public static Object getRedirector(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.C1.BaseSplashActivity) self).redirector;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.D1.StartupRedirector.class);
        return o0;
    }

    /** u()Lp2/M; */
    public static Object getThreading(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.C1.BaseSplashActivity) self).threading;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.p2.Threading.class);
        return o0;
    }

    /** v()LZ1/b; */
    public static Object getViewModel(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.C1.BaseSplashActivity) self).viewModel;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.Z1.StartupViewModel.class);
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
