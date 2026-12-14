package lowered.Z2;

/** Z2.f$b */
public final class f$b {
    /** Ljava/lang/Throwable; */
    public Object e;

    /** <init>(Ljava/lang/Throwable;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.Z2.f$b) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.Z2.f$b) self).invoke();
        o0 = api.m6.E.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Z2.f$b) self).e;
        o0 = api.p2.F.b(o0);
        throw (Throwable) o0;
    }
}
