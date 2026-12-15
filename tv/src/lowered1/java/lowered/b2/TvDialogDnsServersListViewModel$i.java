package lowered.b2;

/** TvDialogDnsServersListViewModel.kt (b2.o$i) */
public final class TvDialogDnsServersListViewModel$i {
    /** Lb2/o; */
    public Object e;
    /** LL2/b; */
    public Object i;

    /** <init>(Lb2/o;LL2/b;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.b2.TvDialogDnsServersListViewModel$i) self).e = arg1;
        ((api.b2.TvDialogDnsServersListViewModel$i) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.b2.TvDialogDnsServersListViewModel$i) self).invoke();
        o0 = api.m6.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.b2.TvDialogDnsServersListViewModel$i) self).e;
        o0 = api.b2.TvDialogDnsServersListViewModel.b(o0);
        o1 = ((api.b2.TvDialogDnsServersListViewModel$i) self).i;
        ((api.w.DnsFilteringManager) o0).G0(o1);
        o0 = ((api.b2.TvDialogDnsServersListViewModel$i) self).e;
        api.b2.TvDialogDnsServersListViewModel.e(o0);
        return;
    }
}
