package lowered.com.adguard.android.ui.fragment.protection.dns;

/** DnsProviderDetailsFragment.kt (com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$i$a) */
public final class DnsProviderDetailsFragment$i$a {
    /** LC5/b; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment; */
    public Object i;
    /** Landroid/view/View; */
    public Object j;

    /** <init>(LC5/b;Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;Landroid/view/View;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$i$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$i$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$i$a) self).j = arg3;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;LL2/e$b;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$i$a.b(arg1, arg2, arg3);
        return;
    }

    /** b(Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;LL2/e$b;Landroid/view/View;)V */
    public static void b(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg3 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg3);
        arg3 = "$configuration";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg3);
        arg3 = api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment.z(arg1);
        arg2 = ((api.L2.DnsProviderDetailsViewModel$b) arg2).e();
        ((api.L2.DnsProviderDetailsViewModel) arg3).n(arg2);
        api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.h(arg1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$i$a) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o13 = null;
        int i1 = 0, i2 = 0, i5 = 0, i7 = 0, i9 = 0, i11 = 0, i12 = 0, i13 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$entities";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$i$a) self).e;
                    o0 = ((api.C5.OptionalHolder) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.L2.DnsProviderDetailsViewModel$b.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$i$a) self).i;
                    o1 = api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment.y(o1);
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    ((api.A2.TransitiveWarningHandler) o1).c();
                case 4:
                    o1 = ((api.L2.DnsProviderDetailsViewModel$b) o0).h();
                    o8 = api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$c.$allocate();
                    o3 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$i$a) self).i;
                    o2 = api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment.w(o3);
                    o4 = ((api.I3.DnsProvider) o1).f(o2);
                    o2 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$i$a) self).i;
                    o2 = api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment.w(o2);
                    o5 = ((api.I3.DnsProvider) o1).e(o2);
                    o6 = ((api.L2.DnsProviderDetailsViewModel$b) o0).a();
                    i7 = ((api.I3.DnsProvider) o1).getId();
                    o2 = o8;
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$c) o2).$init(o3, o4, o5, o6, i7);
                    ((api.java.util.List) arg1).add(o8);
                    o1 = ((api.I3.DnsProvider) o1).getHomepage();
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    o2 = api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$f.$allocate();
                    o3 = ((api.L2.DnsProviderDetailsViewModel$b) o0).a();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$f) o2).$init(o1, o3);
                    ((api.java.util.List) arg1).add(o2);
                case 6:
                    o1 = api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$d.$allocate();
                    o2 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$i$a) self).i;
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$d) o1).$init(o2, o0);
                    ((api.java.util.List) arg1).add(o1);
                    o1 = api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$e.$allocate();
                    o2 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$i$a) self).i;
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$e) o1).$init(o2);
                    ((api.java.util.List) arg1).add(o1);
                    o1 = ((api.L2.DnsProviderDetailsViewModel$b) o0).f();
                    o2 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$i$a) self).i;
                    o3 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$i$a) self).j;
                    o4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o4).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 7:
                    i5 = ((api.java.util.Iterator) o1).hasNext();
                    if (i5 == 0) { block = 9; continue; }
                case 8:
                    o5 = ((api.java.util.Iterator) o1).next();
                    o5 = bridge.Runtime.cast(o5, api.I3.Feature.class);
                    o6 = api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment.w(o2);
                    o6 = ((api.I3.Feature) o5).b(o6);
                    o7 = api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment.w(o2);
                    o7 = ((api.I3.Feature) o5).a(o7);
                    o10 = ((api.I3.Feature) o5).c();
                    o8 = ((api.android.view.View) o3).getContext();
                    o5 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o8, o5);
                    i11 = api.e.e.T;
                    i12 = 1;
                    i13 = 0;
                    o13 = null;
                    i9 = 0;
                    o9 = null;
                    i5 = api.y3.DrawableExtensions.b(o8, o9, o10, i11, i12, o13);
                    o8 = api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$b.$allocate();
                    o9 = ((api.L2.DnsProviderDetailsViewModel$b) o0).a();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$b) o8).$init(o6, o7, i5, o9);
                    ((api.java.util.Collection) o4).add(o8);
                    block = 7; continue;
                case 9:
                    ((api.java.util.List) arg1).addAll(o4);
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$i$a) self).j;
                    i1 = api.e.f.F8;
                    arg1 = ((api.android.view.View) arg1).findViewById(i1);
                    o1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$i$a) self).i;
                    arg1 = bridge.Runtime.cast(arg1, api.android.widget.Button.class);
                    i2 = ((api.L2.DnsProviderDetailsViewModel$b) o0).i();
                    if (i2 == 0) { block = 11; continue; }
                case 10:
                    i2 = api.e.l.uu;
                    block = 12; continue;
                case 11:
                    i2 = api.e.l.vu;
                case 12:
                    ((api.android.widget.TextView) arg1).setText(i2);
                    i2 = ((api.L2.DnsProviderDetailsViewModel$b) o0).i();
                    i2 = i2 ^ 1;
                    ((api.android.view.View) arg1).setEnabled(i2);
                    o2 = api.h2.I.$allocate();
                    ((api.h2.I) o2).$init(o1, o0);
                    ((api.android.view.View) arg1).setOnClickListener(o2);
                    return;
            }
        }
    }
}
