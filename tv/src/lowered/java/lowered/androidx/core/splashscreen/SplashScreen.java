package lowered.androidx.core.splashscreen;

/** SplashScreen.kt (androidx.core.splashscreen.SplashScreen) */
public final class SplashScreen {
    /** Landroidx/core/splashscreen/SplashScreen$Companion; */
    public static Object Companion;
    public static final float MASK_FACTOR = 0x1.5555560000000p-1f;
    /** Landroidx/core/splashscreen/SplashScreen$Impl; */
    public Object impl;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.core.splashscreen.SplashScreen$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.core.splashscreen.SplashScreen$Companion) o0).$init(o1);
        api.androidx.core.splashscreen.SplashScreen.Companion = o0;
        return;
    }

    /** <init>(Landroid/app/Activity;)V */
    public static void initialize(Object self, Object activity) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 31;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.core.splashscreen.SplashScreen$Impl31.$allocate();
                    ((api.androidx.core.splashscreen.SplashScreen$Impl31) o0).$init(activity);
                    block = 3; continue;
                case 2:
                    o0 = api.androidx.core.splashscreen.SplashScreen$Impl.$allocate();
                    ((api.androidx.core.splashscreen.SplashScreen$Impl) o0).$init(activity);
                case 3:
                    ((api.androidx.core.splashscreen.SplashScreen) self).impl = o0;
                    return;
            }
        }
    }

    /** <init>(Landroid/app/Activity;Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.core.splashscreen.SplashScreen) self).$init(arg1);
        return;
    }

    /** access$install(Landroidx/core/splashscreen/SplashScreen;)V */
    public static void access$install(Object arg1) throws Throwable {
        ((api.androidx.core.splashscreen.SplashScreen) arg1).install();
        return;
    }

    /** install()V */
    public static void install(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.splashscreen.SplashScreen) self).impl;
        ((api.androidx.core.splashscreen.SplashScreen$Impl) o0).install();
        return;
    }

    /** installSplashScreen(Landroid/app/Activity;)Landroidx/core/splashscreen/SplashScreen; */
    public static Object installSplashScreen(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.splashscreen.SplashScreen.Companion;
        arg1 = ((api.androidx.core.splashscreen.SplashScreen$Companion) o0).installSplashScreen(arg1);
        return arg1;
    }

    /** setKeepOnScreenCondition(Landroidx/core/splashscreen/SplashScreen$KeepOnScreenCondition;)V */
    public static void setKeepOnScreenCondition(Object self, Object condition) throws Throwable {
        Object o0 = null;
        o0 = "condition";
        api.kotlin.jvm.internal.Intrinsics.f(condition, o0);
        o0 = ((api.androidx.core.splashscreen.SplashScreen) self).impl;
        ((api.androidx.core.splashscreen.SplashScreen$Impl) o0).setKeepOnScreenCondition(condition);
        return;
    }

    /** setOnExitAnimationListener(Landroidx/core/splashscreen/SplashScreen$OnExitAnimationListener;)V */
    public static void setOnExitAnimationListener(Object self, Object listener) throws Throwable {
        Object o0 = null;
        o0 = "listener";
        api.kotlin.jvm.internal.Intrinsics.f(listener, o0);
        o0 = ((api.androidx.core.splashscreen.SplashScreen) self).impl;
        ((api.androidx.core.splashscreen.SplashScreen$Impl) o0).setOnExitAnimationListener(listener);
        return;
    }
}
