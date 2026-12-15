package lowered.s4;

/** RoutingActivity.kt (s4.a) */
public abstract class RoutingActivity {
    /** Lkotlin/jvm/functions/Function1; */
    public Object layoutIdLambda;
    /** Le7/g; */
    public Object serial;
    /** Lm3/b; */
    public Object shouldCloseSpashScreenHolder;
    /** Le7/g; */
    public Object splashPreDrawListener;
    public boolean needInstallSplash;

    /** L()V */
    public abstract void L();

    /** M()V */
    public abstract void M();

    /** N()V */
    public abstract void N();

    /** <init>(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object threadName, Object layoutIdLambda) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "threadName";
        api.kotlin.jvm.internal.Intrinsics.g(threadName, o0);
        o0 = "layoutIdLambda";
        api.kotlin.jvm.internal.Intrinsics.g(layoutIdLambda, o0);
        ((api.T4.SymbioticActivity) self).$init();
        ((api.s4.RoutingActivity) self).layoutIdLambda = layoutIdLambda;
        layoutIdLambda = api.s4.RoutingActivity$b.$allocate();
        ((api.s4.RoutingActivity$b) layoutIdLambda).$init(threadName);
        threadName = api.e7.h.b(layoutIdLambda);
        ((api.s4.RoutingActivity) self).serial = threadName;
        threadName = api.m3.AtomicHolder.$allocate();
        layoutIdLambda = api.java.lang.Boolean.FALSE;
        ((api.m3.AtomicHolder) threadName).$init(layoutIdLambda);
        ((api.s4.RoutingActivity) self).shouldCloseSpashScreenHolder = threadName;
        threadName = api.s4.RoutingActivity$c.$allocate();
        ((api.s4.RoutingActivity$c) threadName).$init(self);
        threadName = api.e7.h.b(threadName);
        ((api.s4.RoutingActivity) self).splashPreDrawListener = threadName;
        iA1 = 1;
        ((api.s4.RoutingActivity) self).needInstallSplash = iA1;
        return;
    }

    /** I(Ls4/a;)Lm3/b; */
    public static Object I(Object arg1) throws Throwable {
        arg1 = ((api.s4.RoutingActivity) arg1).shouldCloseSpashScreenHolder;
        return arg1;
    }

    /** E()Lg5/s; */
    public static Object getSplashPreDrawListener(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.s4.RoutingActivity) self).splashPreDrawListener;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.g5.SplashPreDrawListener.class);
        return o0;
    }

    /** J()Z */
    public static int getNeedInstallSplash(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.s4.RoutingActivity) self).needInstallSplash;
        return i0;
    }

    /** K()Lm3/L; */
    public static Object getSerial(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.s4.RoutingActivity) self).serial;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.SerialWorkExecutor$L.class);
        return o0;
    }

    /** onCreate(Landroid/os/Bundle;)V */
    public static void onCreate(Object self, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.k3.AndroidVersion.a;
                    i0 = ((api.k3.AndroidVersion) o0).isAndroidSOrNewer();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.s4.RoutingActivity) self).getNeedInstallSplash();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = api.androidx.core.splashscreen.SplashScreen.Companion;
                    ((api.androidx.core.splashscreen.SplashScreen$Companion) o0).installSplashScreen(self);
                case 3:
                    ((api.s4.RoutingActivity) self).M();
                    ((api.T4.SymbioticActivity) self).onCreate(savedInstanceState);
                    return;
            }
        }
    }

    /** r(Landroid/os/Bundle;)V */
    public static void r(Object self, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.T4.SymbioticActivity) self).$parent$r(savedInstanceState);
                    savedInstanceState = api.k3.AndroidVersion.a;
                    iA1 = ((api.k3.AndroidVersion) savedInstanceState).isAndroidSOrNewer();
                    if (iA1 == 0) { block = 3; continue; }
                case 1:
                    iA1 = ((api.s4.RoutingActivity) self).getNeedInstallSplash();
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    savedInstanceState = ((api.s4.RoutingActivity) self).getSplashPreDrawListener();
                    ((api.g5.SplashPreDrawListener) savedInstanceState).c();
                    block = 4; continue;
                case 3:
                    savedInstanceState = ((api.s4.RoutingActivity) self).layoutIdLambda;
                    savedInstanceState = ((api.kotlin.jvm.functions.Function1) savedInstanceState).invoke(self);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.java.lang.Number.class);
                    iA1 = ((api.java.lang.Number) savedInstanceState).intValue();
                    ((api.T4.SymbioticActivity) self).setContentView(iA1);
                case 4:
                    savedInstanceState = ((api.s4.RoutingActivity) self).getSerial();
                    o0 = api.s4.RoutingActivity$a.$allocate();
                    ((api.s4.RoutingActivity$a) o0).$init(self);
                    ((api.m3.WorkExecutor$P) savedInstanceState).d(o0);
                    return;
            }
        }
    }
}
