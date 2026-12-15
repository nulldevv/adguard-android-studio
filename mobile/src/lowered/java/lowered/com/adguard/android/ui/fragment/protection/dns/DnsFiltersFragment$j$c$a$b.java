package lowered.com.adguard.android.ui.fragment.protection.dns;

/** DnsFiltersFragment.kt (com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$j$c$a$b) */
public final class DnsFiltersFragment$j$c$a$b {
    /** Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment; */
    public Object e;
    /** Lkotlin/jvm/internal/E; */
    public Object i;
    /** Lkotlin/jvm/internal/G; */
    public Object j;

    /** <init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;Lkotlin/jvm/internal/E;Lkotlin/jvm/internal/G;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$j$c$a$b) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$j$c$a$b) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$j$c$a$b) self).j = arg3;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LN4/S;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$action";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = (arg1 instanceof api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$c ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$c.class);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$j$c$a$b) self).e;
                    o1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$j$c$a$b) self).i;
                    o2 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$j$c$a$b) self).j;
                    o0 = api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment.C(o0);
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$c) arg1).j();
                    arg1 = ((api.L2.DnsFilterViewModel) o0).u(arg1);
                    i0 = ((api.D.FilterRemovalResult) arg1).b();
                    ((api.kotlin.jvm.internal.Ref$E) o1).e = i0;
                    arg1 = ((api.D.FilterRemovalResult) arg1).a();
                    ((api.kotlin.jvm.internal.Ref$G) o2).e = arg1;
                case 5:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.RecyclerEntities$S.class);
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$j$c$a$b) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
