package lowered.com.adguard.android.ui.fragment.protection.dns;

/** DnsServersListFragment.kt (com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$b) */
public final class DnsServersListFragment$b {
    public boolean selected;
    /** LC5/a; */
    public Object selectedHolder;
    public boolean integrationOrOutboundProxyEnabled;
    public boolean warningIsShown;
    /** LX4/a; */
    public Object colorStrategy;
    /** Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment; */
    public Object l;

    /** <init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;ZLC5/a;ZZLX4/a;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3, int arg4, int arg5, Object arg6) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, o9 = null, o10 = null, o12 = null, o14 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i6 = 0, i7 = 0, i11 = 0, i13 = 0, i14 = 0;
        o9 = self;
        o10 = arg3;
        i11 = arg4;
        o12 = arg6;
        o0 = "selectedHolder";
        api.kotlin.jvm.internal.Intrinsics.g(o10, o0);
        o0 = "colorStrategy";
        api.kotlin.jvm.internal.Intrinsics.g(o12, o0);
        o5 = arg1;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$b) o9).l = o5;
        i7 = api.e.g.e3;
        o8 = api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$b$a.$allocate();
        o0 = o8;
        i1 = arg2;
        i2 = arg4;
        o3 = arg6;
        o4 = arg3;
        i6 = arg5;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$b$a) o0).$init(i1, i2, o3, o4, o5, i6);
        o4 = api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$b$b.e;
        o5 = api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$b$c.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$b$c) o5).$init(o10, i11, o12);
        i13 = 36;
        i14 = 0;
        o14 = null;
        i3 = 0;
        o3 = null;
        i6 = 0;
        o6 = null;
        o0 = self;
        i1 = i7;
        o2 = o8;
        i7 = i13;
        o8 = o14;
        ((api.N4.RecyclerEntities$E) o0).$init(i1, o2, o3, o4, o5, i6, i7, o8);
        i0 = arg2;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$b) o9).selected = i0;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$b) o9).selectedHolder = o10;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$b) o9).integrationOrOutboundProxyEnabled = i11;
        i0 = arg5;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$b) o9).warningIsShown = i0;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$b) o9).colorStrategy = o12;
        return;
    }

    /** i(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$b;)LC5/a; */
    public static Object i(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$b) arg1).selectedHolder;
        return arg1;
    }

    /** j()LX4/a; */
    public static Object getColorStrategy(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$b) self).colorStrategy;
        return o0;
    }

    /** k()Z */
    public static int getIntegrationOrOutboundProxyEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$b) self).integrationOrOutboundProxyEnabled;
        return i0;
    }
}
