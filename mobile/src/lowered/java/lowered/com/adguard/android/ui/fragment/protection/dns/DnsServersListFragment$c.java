package lowered.com.adguard.android.ui.fragment.protection.dns;

/** DnsServersListFragment.kt (com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$c) */
public final class DnsServersListFragment$c {
    /** LI3/a; */
    public Object provider;
    /** LC5/a; */
    public Object selectedHolder;
    public boolean warningIsShown;
    /** LX4/a; */
    public Object colorStrategy;
    /** Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment; */
    public Object k;

    /** <init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;LI3/a;LC5/a;ZLX4/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i2 = 0, i4 = 0, i7 = 0, i8 = 0, i9 = 0;
        o0 = "provider";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "selectedHolder";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        o0 = "colorStrategy";
        api.kotlin.jvm.internal.Intrinsics.g(arg5, o0);
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$c) self).k = arg1;
        i2 = api.e.g.b3;
        o0 = api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$c$a.$allocate();
        o3 = o0;
        o4 = arg2;
        o5 = arg1;
        o6 = arg3;
        o7 = arg5;
        i8 = arg4;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$c$a) o3).$init(o4, o5, o6, o7, i8);
        o5 = api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$c$b.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$c$b) o5).$init(arg2);
        o6 = api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$c$c.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$c$c) o6).$init(arg3, arg5);
        i8 = 36;
        i9 = 0;
        o9 = null;
        i4 = 0;
        o4 = null;
        i7 = 0;
        o7 = null;
        o1 = self;
        ((api.N4.RecyclerEntities$E) o1).$init(i2, o3, o4, o5, o6, i7, i8, o9);
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$c) self).provider = arg2;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$c) self).selectedHolder = arg3;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$c) self).warningIsShown = arg4;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$c) self).colorStrategy = arg5;
        return;
    }

    /** i(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$c;)LI3/a; */
    public static Object i(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$c) arg1).provider;
        return arg1;
    }

    /** j(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$c;)LC5/a; */
    public static Object j(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$c) arg1).selectedHolder;
        return arg1;
    }

    /** k()LX4/a; */
    public static Object getColorStrategy(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$c) self).colorStrategy;
        return o0;
    }
}
