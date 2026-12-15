package lowered.com.adguard.android.ui.fragment.protection.dns;

/** DnsServersListFragment.kt (com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$b$a) */
public final class DnsServersListFragment$b$a {
    public boolean e;
    public boolean i;
    /** LX4/a; */
    public Object j;
    /** LC5/a; */
    public Object k;
    /** Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment; */
    public Object l;
    public boolean m;

    /** <init>(ZZLX4/a;LC5/a;Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;Z)V */
    public static void initialize(Object self, int arg1, int arg2, Object arg3, Object arg4, Object arg5, int arg6) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$b$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$b$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$b$a) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$b$a) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$b$a) self).l = arg5;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$b$a) self).m = arg6;
        arg1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(arg1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$b$a.c(arg1, arg2);
        return;
    }

    /** c(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        iA1 = api.e.f.n;
        i0 = 0;
        o0 = null;
        i1 = 2;
        api.Z4.NavigationFragment.p(arg1, iA1, o0, i1, o0);
        return;
    }

    /** b(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;LN4/P$b;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$null";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    arg1 = "<anonymous parameter 1>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, arg1);
                    iA1 = api.e.l.Ju;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI) arg2).setMiddleTitle(iA1);
                    iA1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$b$a) self).e;
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    iA1 = api.e.l.Iu;
                    block = 5; continue;
                case 2:
                    iA1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$b$a) self).i;
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    iA1 = api.e.l.Gu;
                    block = 5; continue;
                case 4:
                    iA1 = api.e.l.Hu;
                case 5:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI) arg2).setMiddleSummary(iA1);
                    iA1 = api.e.l.Ju;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI) arg2).setCompoundButtonTalkback(iA1);
                    iA1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$b$a) self).e;
                    arg3 = api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$b$a$a.$allocate();
                    o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$b$a) self).k;
                    o1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$b$a) self).l;
                    i2 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$b$a) self).m;
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$b$a$a) arg3).$init(o0, o1, i2);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI) arg2).v(iA1, arg3);
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$b$a) self).l;
                    arg3 = api.h2.M.$allocate();
                    ((api.h2.M) arg3).$init(arg1);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg2).setOnClickListener(arg3);
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$b$a) self).j;
                    api.X4.ViewColorStrategyExtensions.e(arg2, arg1);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$b$a) self).b(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
