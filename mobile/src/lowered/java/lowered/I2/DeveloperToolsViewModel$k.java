package lowered.I2;

/** DeveloperToolsViewModel.kt (I2.s$k) */
public final class DeveloperToolsViewModel$k {
    /** LI2/s; */
    public Object e;
    /** Lcom/adguard/android/storage/LogLevel; */
    public Object i;

    /** <init>(LI2/s;Lcom/adguard/android/storage/LogLevel;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.I2.DeveloperToolsViewModel$k) self).e = arg1;
        ((api.I2.DeveloperToolsViewModel$k) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.DeveloperToolsViewModel$k) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.DeveloperToolsViewModel$k) self).e;
        o0 = api.I2.DeveloperToolsViewModel.g(o0);
        o1 = ((api.I2.DeveloperToolsViewModel$k) self).i;
        ((api.h.LogLevelManager) o0).a(o1);
        return;
    }
}
