package lowered.com.adguard.android.ui.fragment.protection.dns;

/** DnsProviderDetailsFragment.kt (com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$t$a$b) */
public final class DnsProviderDetailsFragment$t$a$b {
    /** LL2/e$b; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment; */
    public Object i;

    /** <init>(LL2/e$b;Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$t$a$b) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$t$a$b) self).i = arg2;
        iA1 = 2;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LI3/c;Ly4/b;)V */
    public static void a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "dnsServerType";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "dialog";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$t$a$b) self).e;
                    o0 = ((api.L2.DnsProviderDetailsViewModel$b) o0).h();
                    o0 = ((api.I3.DnsProvider) o0).getServers();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.I3.FeaturedDnsServer.class);
                    o2 = ((api.I3.DnsServer) o2).getType();
                    if (o2 != arg1) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.I3.FeaturedDnsServer.class);
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$t$a$b) self).i;
                    o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$t$a$b) self).e;
                    arg1 = api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment.z(arg1);
                    o2 = ((api.L2.DnsProviderDetailsViewModel$b) o0).h();
                    i2 = ((api.I3.DnsProvider) o2).getId();
                    i0 = ((api.L2.DnsProviderDetailsViewModel$b) o0).i();
                    ((api.L2.DnsProviderDetailsViewModel) arg1).p(i2, o1, i0);
                case 7:
                    ((api.y4.DialogInterface) arg2).dismiss();
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.I3.DnsServerType.class);
        arg2 = bridge.Runtime.cast(arg2, api.y4.Dialog$b.class);
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$t$a$b) self).a(arg1, arg2);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
