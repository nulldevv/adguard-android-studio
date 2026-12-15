package lowered.com.adguard.android.ui.fragment.protection.dns;

/** DnsProviderDetailsFragment.kt (com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$t$a) */
public final class DnsProviderDetailsFragment$t$a {
    /** LL2/e$b; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment; */
    public Object i;

    /** <init>(LL2/e$b;Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$t$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$t$a) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LD4/q;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$recycler";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$t$a) self).e;
                    o0 = ((api.L2.DnsProviderDetailsViewModel$b) o0).h();
                    o0 = ((api.I3.DnsProvider) o0).getServers();
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.I3.FeaturedDnsServer.class);
                    o2 = ((api.I3.DnsServer) o2).getType();
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 3:
                    ((api.D4.Recycler$q) arg1).setValues(o1);
                    o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$t$a) self).e;
                    o0 = ((api.L2.DnsProviderDetailsViewModel$b) o0).e();
                    o0 = ((api.I3.DnsServer) o0).getType();
                    ((api.D4.Recycler$q) arg1).setSelected(o0);
                    o0 = api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$t$a$a.e;
                    ((api.D4.Recycler$q) arg1).c(o0);
                    o0 = api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$t$a$b.$allocate();
                    o1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$t$a) self).e;
                    o2 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$t$a) self).i;
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$t$a$b) o0).$init(o1, o2);
                    ((api.D4.Recycler$q) arg1).d(o0);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.D4.Recycler$q.class);
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$t$a) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
