package lowered.androidx.window.core;

/** androidx.window.core.BuildConfig */
public final class BuildConfig {
    /** Landroidx/window/core/BuildConfig; */
    public static Object INSTANCE;
    /** Landroidx/window/core/SpecificationComputer$VerificationMode; */
    public static Object verificationMode;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.window.core.BuildConfig.$allocate();
        ((api.androidx.window.core.BuildConfig) o0).$init();
        api.androidx.window.core.BuildConfig.INSTANCE = o0;
        o0 = api.androidx.window.core.SpecificationComputer$VerificationMode.QUIET;
        api.androidx.window.core.BuildConfig.verificationMode = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** getVerificationMode()Landroidx/window/core/SpecificationComputer$VerificationMode; */
    public static Object getVerificationMode(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.window.core.BuildConfig.verificationMode;
        return o0;
    }
}
