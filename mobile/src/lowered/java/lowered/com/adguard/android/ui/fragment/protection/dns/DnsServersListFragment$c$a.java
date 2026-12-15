package lowered.com.adguard.android.ui.fragment.protection.dns;

/** DnsServersListFragment.kt (com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$c$a) */
public final class DnsServersListFragment$c$a {
    /** LI3/a; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment; */
    public Object i;
    /** LC5/a; */
    public Object j;
    /** LX4/a; */
    public Object k;
    public boolean l;

    /** <init>(LI3/a;Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;LC5/a;LX4/a;Z)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$c$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$c$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$c$a) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$c$a) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$c$a) self).l = arg5;
        iA1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LI3/a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$c$a.c(arg1, arg2, arg3, arg4);
        return;
    }

    /** c(LI3/a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int iA0 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = "$provider";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, arg4);
                    arg4 = "$view";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg4);
                    arg4 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, arg4);
                    arg4 = ((api.I3.DnsProvider) arg1).getServers();
                    iA3 = ((api.java.util.List) arg4).isEmpty();
                    if (iA3 == 0) { block = 2; continue; }
                case 1:
                    iA0 = 1;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI) arg2).setChecked(iA0);
                    return;
                case 2:
                    iA1 = api.e.f.p;
                    arg4 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) arg4).$init();
                    o0 = "provider_id";
                    iA0 = ((api.I3.DnsProvider) arg1).getId();
                    ((api.android.os.BaseBundle) arg4).putInt(o0, iA0);
                    arg1 = api.e7.Unit.a;
                    api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment.H(arg3, iA1, arg4);
                    return;
            }
        }
    }

    /** b(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;LN4/P$b;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$null";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    arg1 = "assistant";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, arg1);
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$c$a) self).e;
                    arg3 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$c$a) self).i;
                    arg3 = api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment.C(arg3);
                    arg1 = ((api.I3.DnsProvider) arg1).f(arg3);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI) arg2).setMiddleTitle2(arg1);
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$c$a) self).e;
                    arg3 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$c$a) self).i;
                    arg3 = api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment.C(arg3);
                    arg1 = ((api.I3.DnsProvider) arg1).e(arg3);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI) arg2).setMiddleSummary(arg1);
                    iA1 = api.e.e.j0;
                    iA3 = 2;
                    i0 = 0;
                    o0 = null;
                    i1 = 0;
                    o1 = null;
                    api.p5.EndImage$a.a(arg2, iA1, i1, iA3, o0);
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$c$a) self).e;
                    arg1 = ((api.I3.DnsProvider) arg1).getServers();
                    iA1 = ((api.java.util.List) arg1).isEmpty();
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    i1 = 8;
                case 2:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI) arg2).setEndIconVisibility(i1);
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$c$a) self).j;
                    arg1 = ((api.C5.Holder) arg1).a();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                    iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
                    arg3 = api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$c$a$a.$allocate();
                    o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$c$a) self).j;
                    o1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$c$a) self).i;
                    o2 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$c$a) self).e;
                    i3 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$c$a) self).l;
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$c$a$a) arg3).$init(o0, o1, o2, i3);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI) arg2).v(iA1, arg3);
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$c$a) self).e;
                    arg3 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$c$a) self).i;
                    arg3 = api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment.C(arg3);
                    arg1 = ((api.I3.DnsProvider) arg1).f(arg3);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI) arg2).setCompoundButtonTalkback(arg1);
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$c$a) self).e;
                    arg3 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$c$a) self).i;
                    o0 = api.h2.N.$allocate();
                    ((api.h2.N) o0).$init(arg1, arg2, arg3);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg2).setOnClickListener(o0);
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$c$a) self).k;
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
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$c$a) self).b(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
