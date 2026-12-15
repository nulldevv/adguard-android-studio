package lowered.com.adguard.android.ui.fragment.protection.dns;

/** DnsFiltersFragment.kt (com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$c$a) */
public final class DnsFiltersFragment$c$a {
    /** Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment; */
    public Object e;
    /** Lo1/b; */
    public Object i;
    /** LX4/a; */
    public Object j;

    /** <init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;Lo1/b;LX4/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$c$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$c$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$c$a) self).j = arg3;
        iA1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;Lo1/b;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$c$a.c(arg1, arg2, arg3);
        return;
    }

    /** c(Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;Lo1/b;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0, iA2 = 0;
        arg3 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg3);
        arg3 = "$filterWithMeta";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg3);
        iA2 = api.e.f.j;
        o0 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o0).$init();
        o1 = "dns_filter_key";
        iA1 = ((api.o1.DnsFilterWithMeta) arg2).b();
        ((api.android.os.BaseBundle) o0).putInt(o1, iA1);
        arg2 = api.e7.Unit.a;
        api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment.D(arg1, iA2, o0);
        return;
    }

    /** b(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;LN4/P$b;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, iA1 = 0, iA3 = 0;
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
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$c$a) self).e;
                    arg1 = api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment.C(arg1);
                    arg3 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$c$a) self).i;
                    arg3 = ((api.o1.DnsFilterWithMeta) arg3).a();
                    arg1 = ((api.L2.DnsFilterViewModel) arg1).m(arg3);
                    arg3 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$c$a) self).i;
                    arg3 = ((api.o1.DnsFilterWithMeta) arg3).a();
                    arg3 = ((api.p1.Filter) arg3).getVersion();
                    iA3 = api.N8.o.y(arg3);
                    i0 = 1;
                    iA3 = iA3 ^ i0;
                    i1 = 0;
                    o1 = null;
                    if (iA3 == 0) { block = 4; continue; }
                case 1:
                    o2 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$c$a) self).e;
                    i3 = api.e.l.su;
                    arg3 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$c$a) self).i;
                    arg3 = ((api.o1.DnsFilterWithMeta) arg3).a();
                    arg3 = ((api.p1.Filter) arg3).getVersion();
                    o4 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$c$a) self).i;
                    o4 = ((api.o1.DnsFilterWithMeta) o4).a();
                    o6 = ((api.p1.Filter) o4).getLastTimeDownloaded();
                    if (o6 == null) { block = 3; continue; }
                case 2:
                    o5 = api.a3.DateFormatter.a;
                    o7 = api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment.x();
                    o1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$c$a) self).e;
                    o8 = api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment.y(o1);
                    i10 = 4;
                    i11 = 0;
                    o11 = null;
                    i9 = 0;
                    o9 = null;
                    o1 = api.a3.DateFormatter.c(o5, o6, o7, o8, o9, i10, o11);
                case 3:
                    o4 = new api.java.lang.Object[] {(api.java.lang.Object) arg3, (api.java.lang.Object) o1};
                    i6 = 4;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    arg3 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o2, i3, o4, o5, i6, o7);
                    block = 7; continue;
                case 4:
                    arg3 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$c$a) self).e;
                    i2 = api.e.l.qu;
                    o3 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$c$a) self).i;
                    o3 = ((api.o1.DnsFilterWithMeta) o3).a();
                    o5 = ((api.p1.Filter) o3).getLastTimeDownloaded();
                    if (o5 == null) { block = 6; continue; }
                case 5:
                    o4 = api.a3.DateFormatter.a;
                    o6 = api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment.x();
                    o1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$c$a) self).e;
                    o7 = api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment.y(o1);
                    i9 = 4;
                    i10 = 0;
                    o10 = null;
                    i8 = 0;
                    o8 = null;
                    o1 = api.a3.DateFormatter.c(o4, o5, o6, o7, o8, i9, o10);
                case 6:
                    o3 = new api.java.lang.Object[] {(api.java.lang.Object) o1};
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    i4 = 0;
                    o4 = null;
                    o1 = arg3;
                    arg3 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o1, i2, o3, o4, i5, o6);
                case 7:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS) arg2).t(arg1, arg3);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS) arg2).setMiddleTitleSingleLine(i0);
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$c$a) self).i;
                    arg1 = ((api.o1.DnsFilterWithMeta) arg1).a();
                    arg1 = ((api.p1.Filter) arg1).getName();
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS) arg2).setSwitchTalkback(arg1);
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$c$a) self).i;
                    arg1 = ((api.o1.DnsFilterWithMeta) arg1).c();
                    iA1 = ((api.o1.DnsFilterMeta) arg1).a();
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS) arg2).setCheckedQuietly(iA1);
                    arg1 = api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$c$a$a.$allocate();
                    arg3 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$c$a) self).e;
                    o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$c$a) self).i;
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$c$a$a) arg1).$init(arg3, o0);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS) arg2).setOnSwitchCheckedChangeListener(arg1);
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$c$a) self).e;
                    arg3 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$c$a) self).i;
                    o0 = api.h2.r.$allocate();
                    ((api.h2.r) o0).$init(arg1, arg3);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg2).setOnClickListener(o0);
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$c$a) self).j;
                    api.X4.ViewColorStrategyExtensions.h(arg2, arg1);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$c$a) self).b(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
