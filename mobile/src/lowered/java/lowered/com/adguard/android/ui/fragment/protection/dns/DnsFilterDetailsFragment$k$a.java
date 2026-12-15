package lowered.com.adguard.android.ui.fragment.protection.dns;

/** DnsFilterDetailsFragment.kt (com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$k$a) */
public final class DnsFilterDetailsFragment$k$a {
    /** LC5/b; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment; */
    public Object i;

    /** <init>(LC5/b;Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$k$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$k$a) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$k$a) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i2 = 0, i3 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$entities";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$k$a) self).e;
                    o0 = ((api.C5.OptionalHolder) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.I2.DnsFilterDetailsViewModel$b.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.I2.DnsFilterDetailsViewModel$b) o0).b();
                    o2 = api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$b.$allocate();
                    o3 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$k$a) self).i;
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$b) o2).$init(o3, o0);
                    ((api.java.util.List) arg1).add(o2);
                    o2 = ((api.o1.DnsFilterWithMeta) o1).a();
                    o4 = ((api.p1.Filter) o2).getLastTimeDownloaded();
                    if (o4 == null) { block = 5; continue; }
                case 3:
                    o3 = api.a3.DateFormatter.a;
                    o5 = api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment.w();
                    o2 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$k$a) self).i;
                    o6 = api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment.x(o2);
                    i8 = 4;
                    i9 = 0;
                    o9 = null;
                    i7 = 0;
                    o7 = null;
                    o2 = api.a3.DateFormatter.c(o3, o4, o5, o6, o7, i8, o9);
                    if (o2 == null) { block = 5; continue; }
                case 4:
                    o3 = api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$d.$allocate();
                    o4 = ((api.I2.DnsFilterDetailsViewModel$b) o0).a();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$d) o3).$init(o2, o4);
                    ((api.java.util.List) arg1).add(o3);
                case 5:
                    o2 = ((api.I2.DnsFilterDetailsViewModel$b) o0).h();
                    if (o2 == null) { block = 7; continue; }
                case 6:
                    i2 = ((api.java.lang.Number) o2).intValue();
                    o3 = api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$e.$allocate();
                    o4 = ((api.I2.DnsFilterDetailsViewModel$b) o0).a();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$e) o3).$init(i2, o4);
                    ((api.java.util.List) arg1).add(o3);
                case 7:
                    o2 = ((api.o1.DnsFilterWithMeta) o1).a();
                    o2 = ((api.p1.Filter) o2).getHomepage();
                    o2 = api.x3.StringExtensions.e(o2);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    if (o2 == null) { block = 9; continue; }
                case 8:
                    o3 = api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$c.$allocate();
                    o4 = ((api.I2.DnsFilterDetailsViewModel$b) o0).a();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$c) o3).$init(o2, o4);
                    ((api.java.util.List) arg1).add(o3);
                case 9:
                    o1 = ((api.o1.DnsFilterWithMeta) o1).a();
                    o1 = ((api.p1.Filter) o1).getSubscriptionUrl();
                    if (o1 == null) { block = 12; continue; }
                case 10:
                    o1 = api.x3.StringExtensions.e(o1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    if (o1 == null) { block = 12; continue; }
                case 11:
                    o2 = api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$f.$allocate();
                    o3 = ((api.I2.DnsFilterDetailsViewModel$b) o0).a();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$f) o2).$init(o1, o3);
                    ((api.java.util.List) arg1).add(o2);
                case 12:
                    o1 = ((api.I2.DnsFilterDetailsViewModel$b) o0).j();
                    o1 = api.x3.MapExtensions.b(o1);
                    if (o1 != null) { block = 14; continue; }
                case 13:
                    return;
                case 14:
                    o2 = api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$g.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$g) o2).$init();
                    ((api.java.util.List) arg1).add(o2);
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = ((api.java.util.Map) o1).size();
                    ((api.java.util.ArrayList) o2).$init(i3);
                    o1 = ((api.java.util.Map) o1).entrySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                case 15:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 17; continue; }
                case 16:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.java.util.Map$Entry.class);
                    o4 = api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$h.$allocate();
                    o5 = ((api.java.util.Map$Entry) o3).getKey();
                    o5 = bridge.Runtime.cast(o5, api.p1.FilterTag.class);
                    o3 = ((api.java.util.Map$Entry) o3).getValue();
                    o3 = bridge.Runtime.cast(o3, api.q1.LocalizationInfo.class);
                    o6 = ((api.I2.DnsFilterDetailsViewModel$b) o0).a();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$h) o4).$init(o5, o3, o6);
                    ((api.java.util.Collection) o2).add(o4);
                    block = 15; continue;
                case 17:
                    ((api.java.util.List) arg1).addAll(o2);
                    return;
            }
        }
    }
}
