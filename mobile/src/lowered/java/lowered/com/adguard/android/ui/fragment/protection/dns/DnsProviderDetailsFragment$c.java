package lowered.com.adguard.android.ui.fragment.protection.dns;

/** DnsProviderDetailsFragment.kt (com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$c) */
public final class DnsProviderDetailsFragment$c {
    /** LX4/a; */
    public Object colorStrategy;
    /** Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment; */
    public Object h;

    /** <init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;Ljava/lang/String;Ljava/lang/String;LX4/a;I)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i2 = 0, i4 = 0, i7 = 0, i8 = 0, i9 = 0;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "description";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        o0 = "colorStrategy";
        api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$c) self).h = arg1;
        i2 = api.e.g.g3;
        o0 = api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$c$a.$allocate();
        o3 = o0;
        o4 = arg2;
        o5 = arg3;
        o6 = arg1;
        i7 = arg5;
        o8 = arg4;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$c$a) o3).$init(o4, o5, o6, i7, o8);
        o5 = api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$c$b.e;
        o6 = api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$c$c.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$c$c) o6).$init(arg4);
        i8 = 36;
        i9 = 0;
        o9 = null;
        i4 = 0;
        o4 = null;
        i7 = 0;
        o7 = null;
        o1 = self;
        ((api.N4.RecyclerEntities$S) o1).$init(i2, o3, o4, o5, o6, i7, i8, o9);
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$c) self).colorStrategy = arg4;
        return;
    }

    /** i()LX4/a; */
    public static Object getColorStrategy(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$c) self).colorStrategy;
        return o0;
    }
}
