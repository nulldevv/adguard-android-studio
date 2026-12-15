package lowered.I2;

/** DnsFilterDetailsViewModel.kt (I2.t$h) */
public final class DnsFilterDetailsViewModel$h {
    /** LI2/t; */
    public Object e;

    /** <init>(LI2/t;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.I2.DnsFilterDetailsViewModel$h) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.DnsFilterDetailsViewModel$h) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.DnsFilterDetailsViewModel$h) self).e;
                    o0 = api.I2.DnsFilterDetailsViewModel.a(o0);
                    i1 = 1;
                    ((api.y.DnsFilteringManager) o0).L6(i1);
                    o0 = ((api.I2.DnsFilterDetailsViewModel$h) self).e;
                    o0 = api.I2.DnsFilterDetailsViewModel.b(o0);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.I2.DnsFilterDetailsViewModel$h) self).e;
                    i0 = ((api.java.lang.Number) o0).intValue();
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    api.I2.DnsFilterDetailsViewModel.o(o1, i0, o3, i2, o3);
                case 2:
                    return;
            }
        }
    }
}
