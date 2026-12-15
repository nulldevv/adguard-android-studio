package lowered.I2;

/** DnsFilterDetailsViewModel.kt (I2.t$f) */
public final class DnsFilterDetailsViewModel$f {
    /** LI2/t; */
    public Object e;
    /** Lo1/b; */
    public Object i;

    /** <init>(LI2/t;Lo1/b;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.I2.DnsFilterDetailsViewModel$f) self).e = arg1;
        ((api.I2.DnsFilterDetailsViewModel$f) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.DnsFilterDetailsViewModel$f) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.DnsFilterDetailsViewModel$f) self).e;
        o0 = api.I2.DnsFilterDetailsViewModel.a(o0);
        o1 = ((api.I2.DnsFilterDetailsViewModel$f) self).i;
        ((api.y.DnsFilteringManager) o0).w5(o1);
        return;
    }
}
