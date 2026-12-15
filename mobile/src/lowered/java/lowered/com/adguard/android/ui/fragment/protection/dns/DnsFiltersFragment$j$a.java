package lowered.com.adguard.android.ui.fragment.protection.dns;

/** DnsFiltersFragment.kt (com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$j$a) */
public final class DnsFiltersFragment$j$a {
    /** LC5/b; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment; */
    public Object i;

    /** <init>(LC5/b;Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$j$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$j$a) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$j$a) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$entities";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$j$a) self).e;
                    o0 = ((api.C5.OptionalHolder) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.L2.DnsFilterViewModel$b.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$d.$allocate();
                    o2 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$j$a) self).i;
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$d) o1).$init(o2, o0);
                    ((api.java.util.List) arg1).add(o1);
                    o1 = api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$e.$allocate();
                    o2 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$j$a) self).i;
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$e) o1).$init(o2, o0);
                    ((api.java.util.List) arg1).add(o1);
                    o1 = api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$a.$allocate();
                    o2 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$j$a) self).i;
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$a) o1).$init(o2);
                    ((api.java.util.List) arg1).add(o1);
                    o1 = api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$f.$allocate();
                    o2 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$j$a) self).i;
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$f) o1).$init(o2, o0);
                    ((api.java.util.List) arg1).add(o1);
                    o1 = ((api.L2.DnsFilterViewModel$b) o0).c();
                    o2 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$j$a) self).i;
                    o3 = api.java.util.ArrayList.$allocate();
                    i4 = 10;
                    i4 = api.f7.q.x(o1, i4);
                    ((api.java.util.ArrayList) o3).$init(i4);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 3:
                    i4 = ((api.java.util.Iterator) o1).hasNext();
                    if (i4 == 0) { block = 5; continue; }
                case 4:
                    o4 = ((api.java.util.Iterator) o1).next();
                    o4 = bridge.Runtime.cast(o4, api.o1.DnsFilterWithMeta.class);
                    o5 = api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$c.$allocate();
                    o6 = ((api.L2.DnsFilterViewModel$b) o0).a();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$c) o5).$init(o2, o4, o6);
                    ((api.java.util.Collection) o3).add(o5);
                    block = 3; continue;
                case 5:
                    ((api.java.util.List) arg1).addAll(o3);
                    return;
            }
        }
    }
}
