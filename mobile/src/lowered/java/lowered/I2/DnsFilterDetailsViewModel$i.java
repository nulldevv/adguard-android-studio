package lowered.I2;

/** DnsFilterDetailsViewModel.kt (I2.t$i) */
public final class DnsFilterDetailsViewModel$i {
    /** LI2/t; */
    public Object e;
    /** Lo1/b; */
    public Object i;
    public boolean j;

    /** <init>(LI2/t;Lo1/b;Z)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int iA1 = 0;
        ((api.I2.DnsFilterDetailsViewModel$i) self).e = arg1;
        ((api.I2.DnsFilterDetailsViewModel$i) self).i = arg2;
        ((api.I2.DnsFilterDetailsViewModel$i) self).j = arg3;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.DnsFilterDetailsViewModel$i) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        o0 = ((api.I2.DnsFilterDetailsViewModel$i) self).e;
        o0 = api.I2.DnsFilterDetailsViewModel.a(o0);
        o1 = ((api.I2.DnsFilterDetailsViewModel$i) self).i;
        i2 = ((api.I2.DnsFilterDetailsViewModel$i) self).j;
        ((api.y.DnsFilteringManager) o0).Q7(o1, i2);
        o0 = ((api.I2.DnsFilterDetailsViewModel$i) self).e;
        o1 = ((api.I2.DnsFilterDetailsViewModel$i) self).i;
        i1 = ((api.o1.DnsFilterWithMeta) o1).b();
        i2 = 0;
        o2 = null;
        i3 = 2;
        api.I2.DnsFilterDetailsViewModel.o(o0, i1, o2, i3, o2);
        return;
    }
}
