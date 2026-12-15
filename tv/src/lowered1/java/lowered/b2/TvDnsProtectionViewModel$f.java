package lowered.b2;

/** TvDnsProtectionViewModel.kt (b2.v$f) */
public final class TvDnsProtectionViewModel$f {
    /** Lb2/v; */
    public Object e;
    public boolean i;

    /** <init>(Lb2/v;Z)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        int iA1 = 0;
        ((api.b2.TvDnsProtectionViewModel$f) self).e = arg1;
        ((api.b2.TvDnsProtectionViewModel$f) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.b2.TvDnsProtectionViewModel$f) self).invoke();
        o0 = api.m6.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.b2.TvDnsProtectionViewModel$f) self).e;
                    o0 = api.b2.TvDnsProtectionViewModel.b(o0);
                    i1 = 1;
                    o0 = ((api.w.DnsFilteringManager) o0).u0(i1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.b2.TvDnsProtectionViewModel$f) self).e;
                    i2 = ((api.b2.TvDnsProtectionViewModel$f) self).i;
                    o1 = api.b2.TvDnsProtectionViewModel.b(o1);
                    ((api.w.DnsFilteringManager) o1).F1(o0, i2);
                case 2:
                    return;
            }
        }
    }
}
