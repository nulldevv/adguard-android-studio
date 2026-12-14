package lowered.com.adguard.android.ui.fragment.protection.dns;

/** com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$d */
public final class DnsServersListFragment$d {
    /** LI3/b; */
    public Object g;
    /** LC5/a; */
    public Object h;
    public boolean i;
    /** LX4/a; */
    public Object j;
    /** Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment; */
    public Object k;

    /** <init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;LI3/b;LC5/a;ZLX4/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i2 = 0, i4 = 0, i7 = 0, i8 = 0, i9 = 0;
        o0 = "server";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "selectedHolder";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "colorStrategy";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$d) self).k = arg1;
        i2 = api.e.g.b3;
        o0 = api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$d$a.$allocate();
        o3 = o0;
        o4 = arg2;
        o5 = arg3;
        o6 = arg5;
        o7 = arg1;
        i8 = arg4;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$d$a) o3).$init(o4, o5, o6, o7, i8);
        o5 = api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$d$b.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$d$b) o5).$init(arg2);
        o6 = api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$d$c.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$d$c) o6).$init(arg2, arg3, arg5);
        i8 = 36;
        i9 = 0;
        o9 = null;
        i4 = 0;
        o4 = null;
        i7 = 0;
        o7 = null;
        o1 = self;
        ((api.N4.E) o1).$init(i2, o3, o4, o5, o6, i7, i8, o9);
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$d) self).g = arg2;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$d) self).h = arg3;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$d) self).i = arg4;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$d) self).j = arg5;
        return;
    }

    /** i(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$d;)LX4/a; */
    public static Object i(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$d) arg1).j;
        return arg1;
    }

    /** j(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$d;)LC5/a; */
    public static Object j(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$d) arg1).h;
        return arg1;
    }

    /** k()LI3/b; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$d) self).g;
        return o0;
    }
}
