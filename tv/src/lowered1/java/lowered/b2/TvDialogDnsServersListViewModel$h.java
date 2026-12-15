package lowered.b2;

/** TvDialogDnsServersListViewModel.kt (b2.o$h) */
public final class TvDialogDnsServersListViewModel$h {
    /** LL2/a; */
    public Object e;
    /** Lb2/o; */
    public Object i;

    /** <init>(LL2/a;Lb2/o;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.b2.TvDialogDnsServersListViewModel$h) self).e = arg1;
        ((api.b2.TvDialogDnsServersListViewModel$h) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.b2.TvDialogDnsServersListViewModel$h) self).invoke();
        o0 = api.m6.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.b2.TvDialogDnsServersListViewModel$h) self).e;
                    i0 = ((api.L2.DnsProvider) o0).getId();
                    i1 = 10000;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.b2.TvDialogDnsServersListViewModel$h) self).i;
                    o0 = api.b2.TvDialogDnsServersListViewModel.b(o0);
                    i1 = 0;
                    o1 = null;
                    ((api.w.DnsFilteringManager) o0).G0(o1);
                    block = 4; continue;
                case 2:
                    o0 = ((api.b2.TvDialogDnsServersListViewModel$h) self).i;
                    o0 = api.b2.TvDialogDnsServersListViewModel.c(o0);
                    o1 = ((api.b2.TvDialogDnsServersListViewModel$h) self).e;
                    o2 = ((api.b2.TvDialogDnsServersListViewModel$h) self).i;
                    o2 = api.b2.TvDialogDnsServersListViewModel.c(o2);
                    o2 = ((api.K2.DnsServersManager) o2).i();
                    o0 = ((api.K2.DnsServersManager) o0).j(o1, o2);
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.b2.TvDialogDnsServersListViewModel$h) self).i;
                    o1 = api.b2.TvDialogDnsServersListViewModel.b(o1);
                    ((api.w.DnsFilteringManager) o1).G0(o0);
                case 4:
                    o0 = ((api.b2.TvDialogDnsServersListViewModel$h) self).i;
                    api.b2.TvDialogDnsServersListViewModel.e(o0);
                    return;
            }
        }
    }
}
