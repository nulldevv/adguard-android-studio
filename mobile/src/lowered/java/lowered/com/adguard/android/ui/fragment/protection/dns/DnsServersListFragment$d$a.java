package lowered.com.adguard.android.ui.fragment.protection.dns;

/** DnsServersListFragment.kt (com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$d$a) */
public final class DnsServersListFragment$d$a {
    /** LI3/b; */
    public Object e;
    /** LC5/a; */
    public Object i;
    /** LX4/a; */
    public Object j;
    /** Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment; */
    public Object k;
    public boolean l;

    /** <init>(LI3/b;LC5/a;LX4/a;Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;Z)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$d$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$d$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$d$a) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$d$a) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$d$a) self).l = arg5;
        iA1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LI3/b;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$d$a.c(arg1, arg2, arg3, arg4);
        return;
    }

    /** c(LI3/b;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = "$server";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, arg4);
                    arg4 = "$view";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg4);
                    arg4 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, arg4);
                    arg4 = ((api.I3.DnsServer) arg1).getUpstreams();
                    if (arg4 == null) { block = 3; continue; }
                case 1:
                    iA3 = ((api.java.util.List) arg4).isEmpty();
                    i0 = 1;
                    if (iA3 != i0) { block = 3; continue; }
                case 2:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI) arg2).setChecked(i0);
                    return;
                case 3:
                    iA1 = api.e.f.o;
                    arg4 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) arg4).$init();
                    o0 = "server_id";
                    iA0 = ((api.I3.DnsServer) arg1).getId();
                    ((api.android.os.BaseBundle) arg4).putInt(o0, iA0);
                    arg1 = api.e7.Unit.a;
                    api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment.H(arg3, iA1, arg4);
                    return;
            }
        }
    }

    /** b(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;LN4/P$b;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA1 = 0, iA3 = 0;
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
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$d$a) self).e;
                    arg1 = ((api.I3.DnsServer) arg1).getName();
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI) arg2).setMiddleTitle2(arg1);
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$d$a) self).e;
                    o0 = ((api.I3.DnsServer) arg1).getUpstreams();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i7 = 62;
                    i8 = 0;
                    o8 = null;
                    o1 = "\n";
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    arg1 = api.f7.q.u0(o0, o1, o2, o3, i4, o5, o6, i7, o8);
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    arg1 = "";
                case 3:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI) arg2).setMiddleSummary(arg1);
                    iA1 = api.e.e.j0;
                    iA3 = 2;
                    i0 = 0;
                    o0 = null;
                    i1 = 0;
                    o1 = null;
                    api.p5.EndImage$a.a(arg2, iA1, i1, iA3, o0);
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$d$a) self).i;
                    arg1 = ((api.C5.Holder) arg1).a();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                    iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
                    arg3 = api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$d$a$a.$allocate();
                    o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$d$a) self).i;
                    o1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$d$a) self).k;
                    o2 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$d$a) self).e;
                    i3 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$d$a) self).l;
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$d$a$a) arg3).$init(o0, o1, o2, i3);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI) arg2).v(iA1, arg3);
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$d$a) self).e;
                    arg1 = ((api.I3.DnsServer) arg1).getName();
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI) arg2).setCompoundButtonTalkback(arg1);
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$d$a) self).e;
                    arg3 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$d$a) self).k;
                    o0 = api.h2.O.$allocate();
                    ((api.h2.O) o0).$init(arg1, arg2, arg3);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg2).setOnClickListener(o0);
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$d$a) self).j;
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
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$d$a) self).b(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
