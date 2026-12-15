package lowered.com.adguard.android.ui.fragment.protection.dns;

/** DnsProviderDetailsFragment.kt (com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$d$a) */
public final class DnsProviderDetailsFragment$d$a {
    /** LL2/e$b; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment; */
    public Object i;

    /** <init>(LL2/e$b;Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$d$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$d$a) self).i = arg2;
        iA1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;LL2/e$b;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$d$a.c(arg1, arg2, arg3);
        return;
    }

    /** c(Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;LL2/e$b;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "$configuration";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        api.kotlin.jvm.internal.Intrinsics.d(arg3);
        api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment.E(arg1, arg2, arg3);
        return;
    }

    /** b(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA3 = 0;
        o0 = "$this$null";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
        arg1 = "<anonymous parameter 1>";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, arg1);
        iA1 = api.e.e.W1;
        iA3 = 0;
        arg3 = null;
        i0 = 2;
        i1 = 0;
        o1 = null;
        api.p5.StartImage$a.a(arg2, iA1, iA3, i0, o1);
        arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$d$a) self).e;
        arg1 = ((api.L2.DnsProviderDetailsViewModel$b) arg1).a();
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg2).setStartIconTintByColorStrategy(arg1);
        iA1 = api.e.l.yu;
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg2).setMiddleTitle(iA1);
        arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$d$a) self).e;
        arg1 = ((api.L2.DnsProviderDetailsViewModel$b) arg1).e();
        arg1 = ((api.I3.DnsServer) arg1).getType();
        iA1 = api.h2.DnsServerTypeExtensions.getNameId(arg1);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg2).setMiddleSummary(iA1);
        iA1 = api.e.e.j0;
        api.p5.EndImage$a.a(arg2, iA1, iA3, i0, o1);
        arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$d$a) self).i;
        arg3 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$d$a) self).e;
        o0 = api.h2.G.$allocate();
        ((api.h2.G) o0).$init(arg1, arg3);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg2).setOnClickListener(o0);
        return;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsProviderDetailsFragment$d$a) self).b(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
