package lowered.com.adguard.android.ui.fragment.protection.dns;

/** DnsFiltersFragment.kt (com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$b) */
public final class DnsFiltersFragment$u$b {
    /** Lkotlin/jvm/internal/G; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment; */
    public Object i;
    /** Lkotlin/jvm/functions/Function1; */
    public Object j;
    /** Lt7/a; */
    public Object k;
    public int l;

    /** <init>(Lkotlin/jvm/internal/G;Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;Lkotlin/jvm/functions/Function1;Lt7/a;I)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$b) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$b) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$b) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$b) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$b) self).l = arg5;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LF4/c;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i8 = 0;
        o0 = "$this$defaultAct";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.F4.DefaultActPackager) arg1).j();
        i1 = api.e.l.au;
        ((api.i5.TextLambdaHolder) o0).h(i1);
        o3 = api.kotlin.jvm.internal.Ref$G.$allocate();
        ((api.kotlin.jvm.internal.Ref$G) o3).$init();
        i0 = api.e.g.l;
        o1 = api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$b$a.$allocate();
        o2 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$b) self).e;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$b$a) o1).$init(o3, o2);
        ((api.F4.DefaultActPackager) arg1).e(i0, o1);
        o0 = api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$b$b.$allocate();
        o4 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$b) self).e;
        o5 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$b) self).i;
        o6 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$b) self).j;
        o7 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$b) self).k;
        i8 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$b) self).l;
        o2 = o0;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$b$b) o2).$init(o3, o4, o5, o6, o7, i8);
        ((api.F4.DefaultActPackager) arg1).d(o0);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.F4.DefaultActPackager.class);
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$b) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
