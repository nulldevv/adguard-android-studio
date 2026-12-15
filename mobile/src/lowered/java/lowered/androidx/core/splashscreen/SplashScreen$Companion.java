package lowered.androidx.core.splashscreen;

/** SplashScreen.kt (androidx.core.splashscreen.SplashScreen$Companion) */
public final class SplashScreen$Companion {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.core.splashscreen.SplashScreen$Companion) self).$init();
        return;
    }

    /** installSplashScreen(Landroid/app/Activity;)Landroidx/core/splashscreen/SplashScreen; */
    public static Object installSplashScreen(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.androidx.core.splashscreen.SplashScreen.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.core.splashscreen.SplashScreen) o0).$init(arg1, o1);
        api.androidx.core.splashscreen.SplashScreen.access$install(o0);
        return o0;
    }
}
