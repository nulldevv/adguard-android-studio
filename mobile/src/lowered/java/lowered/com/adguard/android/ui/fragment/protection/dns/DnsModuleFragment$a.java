package lowered.com.adguard.android.ui.fragment.protection.dns;

/** DnsModuleFragment.kt (com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment$a) */
public final class DnsModuleFragment$a {
    /** Lcom/adguard/android/ui/fragment/protection/dns/DnsModuleFragment; */
    public Object e;
    /** Landroid/view/View; */
    public Object i;

    /** <init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsModuleFragment;Landroid/view/View;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment$a) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LC5/b;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "configurationHolder";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.C5.OptionalHolder) arg1).a();
                    o0 = bridge.Runtime.cast(o0, api.L2.DnsModuleViewModel$b.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment$a) self).e;
                    o1 = api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment.C(o1);
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    o2 = ((api.L2.DnsModuleViewModel$b) o0).a();
                    api.X4.ViewColorStrategyExtensions.g(o1, o2);
                case 4:
                    o1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment$a) self).e;
                    o2 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment$a) self).i;
                    api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment.H(o1, o2, arg1);
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment$a) self).e;
                    arg1 = api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment.D(arg1);
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    ((api.A2.TransitiveWarningHandler) arg1).c();
                case 6:
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment$a) self).i;
                    i1 = api.e.f.A6;
                    arg1 = ((api.android.view.View) arg1).findViewById(i1);
                    o1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment$a) self).e;
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS.class);
                    i2 = ((api.L2.DnsModuleViewModel$b) o0).c();
                    o3 = api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment$a$a.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment$a$a) o3).$init(o1, o0);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) arg1).w(i2, o3);
                    api.kotlin.jvm.internal.Intrinsics.d(arg1);
                    o1 = ((api.L2.DnsModuleViewModel$b) o0).a();
                    api.X4.ViewColorStrategyExtensions.h(arg1, o1);
                    i1 = api.e.e.a1;
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    api.p5.StartImage$a.a(arg1, i1, i4, i2, o3);
                    o1 = ((api.L2.DnsModuleViewModel$b) o0).a();
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) arg1).setStartIconTintByColorStrategy(o1);
                    o2 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment$a) self).e;
                    o3 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment$a) self).i;
                    i4 = api.e.f.d3;
                    i5 = api.e.f.l;
                    o7 = api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment$a$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment$a$b) o7).$init(o2);
                    i8 = 4;
                    i9 = 0;
                    o9 = null;
                    i6 = 0;
                    o6 = null;
                    arg1 = api.Z4.NavigationFragment.m(o2, o3, i4, i5, o6, o7, i8, o9);
                    o1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment$a) self).e;
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS.class);
                    i2 = ((api.L2.DnsModuleViewModel$b) o0).b();
                    o3 = api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment$a$c.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment$a$c) o3).$init(o1);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS) arg1).u(i2, o3);
                    o1 = ((api.L2.DnsModuleViewModel$b) o0).a();
                    api.X4.ViewColorStrategyExtensions.h(arg1, o1);
                    o2 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment$a) self).e;
                    o3 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment$a) self).i;
                    i4 = api.e.f.E8;
                    i5 = api.e.f.m;
                    o7 = api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment$a$d.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment$a$d) o7).$init(o2);
                    arg1 = api.Z4.NavigationFragment.m(o2, o3, i4, i5, o6, o7, i8, o9);
                    o1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment$a) self).e;
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
                    o0 = ((api.L2.DnsModuleViewModel$b) o0).h();
                    api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment.G(o1, arg1, o0);
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment$a) self).i;
                    i0 = api.e.f.x7;
                    arg1 = ((api.android.view.View) arg1).findViewById(i0);
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
                    o0 = api.h5.Animation.a;
                    api.kotlin.jvm.internal.Intrinsics.d(arg1);
                    o1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment$a) self).i;
                    i2 = api.e.f.K8;
                    o1 = ((api.android.view.View) o1).findViewById(i2);
                    o1 = new api.android.view.View[] {(api.android.view.View) o1};
                    o2 = api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment$a$e.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment$a$e) o2).$init(arg1);
                    ((api.h5.Animation) o0).n(arg1, o1, o2);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.C5.OptionalHolder.class);
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment$a) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
