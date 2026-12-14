package lowered.I2;

/** I2.s$k */
public final class s$k {
    /** LI2/s; */
    public Object e;
    /** Lcom/adguard/android/storage/LogLevel; */
    public Object i;

    /** <init>(LI2/s;Lcom/adguard/android/storage/LogLevel;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.I2.s$k) self).e = arg1;
        ((api.I2.s$k) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.s$k) self).invoke();
        o0 = api.e7.E.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.s$k) self).e;
        o0 = api.I2.s.g(o0);
        o1 = ((api.I2.s$k) self).i;
        ((api.h.g) o0).a(o1);
        return;
    }
}
