package lowered.com.adguard.android.ui.fragment.protection.dns;

/** DnsModuleFragment.kt (com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment) */
public final class DnsModuleFragment {
    /** Le7/g; */
    public Object links;
    /** Le7/g; */
    public Object localization;
    /** Le7/g; */
    public Object o;
    /** LA2/b; */
    public Object transitiveWarningHandler;
    /** Landroid/widget/ImageView; */
    public Object dnsIcon;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$init();
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment$j.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment$j) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment) self).links = o0;
        o0 = api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment$k.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment$k) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment) self).localization = o0;
        o0 = api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment$l.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment$l) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment) self).o = o0;
        return;
    }

    /** B(Landroid/view/View;Lcom/adguard/android/ui/fragment/protection/dns/DnsModuleFragment;Landroid/view/View;)V */
    public static void B(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment.N(arg1, arg2, arg3);
        return;
    }

    /** C(Lcom/adguard/android/ui/fragment/protection/dns/DnsModuleFragment;)Landroid/widget/ImageView; */
    public static Object C(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment) arg1).dnsIcon;
        return arg1;
    }

    /** D(Lcom/adguard/android/ui/fragment/protection/dns/DnsModuleFragment;)LA2/b; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment) arg1).transitiveWarningHandler;
        return arg1;
    }

    /** E(Lcom/adguard/android/ui/fragment/protection/dns/DnsModuleFragment;)LL2/d; */
    public static Object E(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment) arg1).getVm();
        return arg1;
    }

    /** F(Lcom/adguard/android/ui/fragment/protection/dns/DnsModuleFragment;[IILandroid/os/Bundle;)V */
    public static void F(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        ((api.Z4.NavigationFragment) arg1).s(arg2, arg3, arg4);
        return;
    }

    /** G(Lcom/adguard/android/ui/fragment/protection/dns/DnsModuleFragment;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LL2/d$c;)V */
    public static void G(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment) arg1).O(arg2, arg3);
        return;
    }

    /** H(Lcom/adguard/android/ui/fragment/protection/dns/DnsModuleFragment;Landroid/view/View;LC5/b;)V */
    public static void H(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment) arg1).P(arg2, arg3);
        return;
    }

    /** J()LD1/h; */
    public static Object getLinks(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment) self).links;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.D1.Links.class);
        return o0;
    }

    /** K()LF5/f; */
    public static Object getLocalization(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment) self).localization;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.F5.Localization.class);
        return o0;
    }

    /** N(Landroid/view/View;Lcom/adguard/android/ui/fragment/protection/dns/DnsModuleFragment;Landroid/view/View;)V */
    public static void N(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        arg3 = "$view";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg3);
        arg3 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg3);
        o0 = api.g5.Navigation.a;
        o1 = ((api.android.view.View) arg1).getContext();
        arg1 = "getContext(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o1, arg1);
        arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment) arg2).getLinks();
        arg2 = "screen_dns_main";
        o2 = ((api.D1.Links) arg1).S(arg2);
        i5 = 12;
        i6 = 0;
        o6 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.g5.Navigation.F(o0, o1, o2, o3, i4, i5, o6);
        return;
    }

    /** I()Lz/e; */
    public static Object I(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.z.EventRefererPage.DnsProtectionScreen;
        return o0;
    }

    /** L()LL2/d; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment) self).o;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.L2.DnsModuleViewModel.class);
        return o0;
    }

    /** M(Landroid/view/View;)V */
    public static void M(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment) self).getVm();
        o0 = ((api.L2.DnsModuleViewModel) o0).getConfigurationLiveData();
        o1 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o2 = "getViewLifecycleOwner(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
        o2 = api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment$a.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment$a) o2).$init(self, arg1);
        arg1 = api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment$b.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment$b) arg1).$init(o2);
        ((api.g5.RealTimeLiveData) o0).observe(o1, arg1);
        return;
    }

    /** O(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LL2/d$c;)V */
    public static void O(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg2 instanceof api.L2.DnsModuleViewModel$c$a ? 1 : 0);
                    o1 = ")";
                    o2 = " (";
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.L2.DnsModuleViewModel$c$a.class);
                    o0 = ((api.L2.DnsModuleViewModel$c$a) arg2).a();
                    o0 = ((api.I3.DnsServer) o0).getName();
                    o3 = ((api.android.view.View) arg1).getContext();
                    arg2 = ((api.L2.DnsModuleViewModel$c$a) arg2).a();
                    arg2 = ((api.I3.DnsServer) arg2).getType();
                    iA2 = api.h2.DnsServerTypeExtensions.getNameId(arg2);
                    arg2 = ((api.android.content.Context) o3).getString(iA2);
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    ((api.java.lang.StringBuilder) o3).append(arg2);
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    arg2 = ((api.java.lang.StringBuilder) o3).$toString();
                    block = 6; continue;
                case 2:
                    i0 = (arg2 instanceof api.L2.DnsModuleViewModel$c$b ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg2 = bridge.Runtime.cast(arg2, api.L2.DnsModuleViewModel$c$b.class);
                    o0 = ((api.L2.DnsModuleViewModel$c$b) arg2).a();
                    o3 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment) self).getLocalization();
                    o0 = ((api.I3.DnsProvider) o0).f(o3);
                    o3 = ((api.android.view.View) arg1).getContext();
                    arg2 = ((api.L2.DnsModuleViewModel$c$b) arg2).b();
                    arg2 = ((api.I3.DnsServer) arg2).getType();
                    iA2 = api.h2.DnsServerTypeExtensions.getNameId(arg2);
                    arg2 = ((api.android.content.Context) o3).getString(iA2);
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    ((api.java.lang.StringBuilder) o3).append(arg2);
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    arg2 = ((api.java.lang.StringBuilder) o3).$toString();
                    block = 6; continue;
                case 4:
                    o0 = api.L2.DnsModuleViewModel$c$c.a;
                    iA2 = api.kotlin.jvm.internal.Intrinsics.b(arg2, o0);
                    if (iA2 == 0) { block = 7; continue; }
                case 5:
                    arg2 = ((api.android.view.View) arg1).getContext();
                    i0 = api.e.l.Et;
                    arg2 = ((api.android.content.Context) arg2).getString(i0);
                    o0 = "getString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                case 6:
                    i1 = api.e.l.Zu;
                    o2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2};
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    i3 = 0;
                    o3 = null;
                    o0 = self;
                    arg2 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o0, i1, o2, o3, i4, o5);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg1).setMiddleSummary(arg2);
                    return;
                case 7:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** P(Landroid/view/View;LC5/b;)V */
    public static void P(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o26 = null, o27 = null, o28 = null;
        int i1 = 0, i4 = 0, i5 = 0, i6 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0, i22 = 0, i23 = 0, i24 = 0, i25 = 0, i26 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    o3 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment) o0).transitiveWarningHandler;
                    if (o3 == null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o8 = api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment$d.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment$d) o8).$init(o0);
                    o13 = api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment$e.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment$e) o13).$init(o1);
                    o3 = api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment$c.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment$c) o3).$init(o0, o2);
                    o7 = api.A2.TransitiveWarningBundle.$allocate();
                    o4 = ((api.android.view.View) arg1).getContext();
                    o6 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o6);
                    i5 = api.e.l.ev;
                    o9 = ((api.android.view.View) arg1).getContext();
                    i10 = api.e.l.gv;
                    o9 = ((api.android.content.Context) o9).getString(i10);
                    o9 = new api.java.lang.Object[] {(api.java.lang.Object) o9};
                    i15 = 1;
                    i14 = 63;
                    i22 = 0;
                    o22 = null;
                    if (i5 != 0) { block = 4; continue; }
                case 3:
                    o10 = o22;
                    block = 5; continue;
                case 4:
                    o9 = api.java.util.Arrays.copyOf(o9, i15);
                    o4 = ((api.android.content.Context) o4).getString(i5, o9);
                    o4 = api.androidx.core.text.HtmlCompat.fromHtml(o4, i14);
                    o10 = o4;
                case 5:
                    o4 = ((api.android.view.View) arg1).getContext();
                    i5 = api.e.l.cv;
                    o11 = ((api.android.content.Context) o4).getText(i5);
                    o4 = api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment$f.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment$f) o4).$init(o2);
                    i20 = 992;
                    i21 = 0;
                    o21 = null;
                    i5 = 0;
                    o5 = null;
                    i16 = 0;
                    o16 = null;
                    i17 = 0;
                    o17 = null;
                    i18 = 0;
                    o18 = null;
                    i19 = 0;
                    o19 = null;
                    o9 = o7;
                    o12 = o13;
                    i1 = i14;
                    o14 = o4;
                    i4 = i15;
                    o15 = o5;
                    ((api.A2.TransitiveWarningBundle) o9).$init(o10, o11, o12, o13, o14, o15, o16, i17, i18, i19, i20, o21);
                    o15 = api.A2.TransitiveWarningBundle.$allocate();
                    o5 = ((api.android.view.View) arg1).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o5, o6);
                    i9 = api.e.l.ev;
                    o10 = ((api.android.view.View) arg1).getContext();
                    i11 = api.e.l.fv;
                    o10 = ((api.android.content.Context) o10).getString(i11);
                    o10 = new api.java.lang.Object[] {(api.java.lang.Object) o10};
                    if (i9 != 0) { block = 7; continue; }
                case 6:
                    o5 = o22;
                    block = 8; continue;
                case 7:
                    o4 = api.java.util.Arrays.copyOf(o10, i4);
                    o4 = ((api.android.content.Context) o5).getString(i9, o4);
                    o4 = api.androidx.core.text.HtmlCompat.fromHtml(o4, i1);
                    o5 = o4;
                case 8:
                    o4 = ((api.android.view.View) arg1).getContext();
                    i9 = api.e.l.bv;
                    o9 = ((api.android.content.Context) o4).getText(i9);
                    o10 = api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment$g.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment$g) o10).$init(o2);
                    i16 = 992;
                    i17 = 0;
                    o17 = null;
                    i11 = 0;
                    o11 = null;
                    i12 = 0;
                    o12 = null;
                    i13 = 0;
                    o13 = null;
                    i14 = 0;
                    o14 = null;
                    i18 = 0;
                    o18 = null;
                    o4 = o15;
                    o1 = o6;
                    o6 = o9;
                    o9 = o7;
                    o7 = o8;
                    o27 = o9;
                    o9 = o10;
                    o10 = o11;
                    o11 = o12;
                    i12 = i13;
                    i13 = i14;
                    i14 = i18;
                    o28 = o15;
                    i15 = i16;
                    o16 = o17;
                    ((api.A2.TransitiveWarningBundle) o4).$init(o5, o6, o7, o8, o9, o10, o11, i12, i13, i14, i15, o16);
                    o4 = api.A2.TransitiveWarningBundle.$allocate();
                    o5 = ((api.android.view.View) arg1).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o5, o1);
                    i1 = api.e.l.dv;
                    i6 = 0;
                    o6 = null;
                    o7 = new api.java.lang.Object[i6];
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    o15 = o22;
                    block = 11; continue;
                case 10:
                    o6 = api.java.util.Arrays.copyOf(o7, i6);
                    o1 = ((api.android.content.Context) o5).getString(i1, o6);
                    i5 = 63;
                    o1 = api.androidx.core.text.HtmlCompat.fromHtml(o1, i5);
                    o15 = o1;
                case 11:
                    o1 = ((api.android.view.View) arg1).getContext();
                    i5 = api.e.l.av;
                    o16 = ((api.android.content.Context) o1).getText(i5);
                    o1 = api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment$h.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment$h) o1).$init(o0);
                    o5 = api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment$i.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment$i) o5).$init(o2);
                    i25 = 992;
                    i26 = 0;
                    o26 = null;
                    i20 = 0;
                    o20 = null;
                    i21 = 0;
                    o21 = null;
                    i22 = 0;
                    o22 = null;
                    i23 = 0;
                    o23 = null;
                    i24 = 0;
                    o24 = null;
                    o14 = o4;
                    o17 = o1;
                    o18 = o3;
                    o19 = o5;
                    ((api.A2.TransitiveWarningBundle) o14).$init(o15, o16, o17, o18, o19, o20, o21, i22, i23, i24, i25, o26);
                    o1 = o27;
                    o2 = o28;
                    o1 = new api.A2.TransitiveWarningBundle[] {(api.A2.TransitiveWarningBundle) o1, (api.A2.TransitiveWarningBundle) o2, (api.A2.TransitiveWarningBundle) o4};
                    o1 = api.f7.q.p(o1);
                    o2 = api.A2.TransitiveWarningHandler.$allocate();
                    o3 = arg1;
                    ((api.A2.TransitiveWarningHandler) o2).$init(o3, o1);
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment) o0).transitiveWarningHandler = o2;
                    return;
            }
        }
    }

    /** c()LJ3/k; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment) self).I();
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.g(inflater, savedInstanceState);
        iA3 = api.e.g.D0;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onDestroyView()V */
    public static void onDestroyView(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
                    o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment) self).transitiveWarningHandler;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.A2.TransitiveWarningHandler) o0).b();
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment) self).transitiveWarningHandler = o0;
                    return;
            }
        }
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
        o0 = ((api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment) self).getVm();
        ((api.L2.DnsModuleViewModel) o0).k();
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(view, o0);
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
        iA2 = api.e.f.E3;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        o0 = api.h2.E.$allocate();
        ((api.h2.E) o0).$init(view, self);
        ((api.android.view.View) savedInstanceState).setOnClickListener(o0);
        iA2 = api.e.f.e3;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.android.widget.ImageView.class);
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment) self).dnsIcon = savedInstanceState;
        ((api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment) self).M(view);
        view = ((api.com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment) self).getVm();
        iA2 = 0;
        savedInstanceState = null;
        i0 = 1;
        api.com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$DefaultImpls.c(self, view, savedInstanceState, i0, savedInstanceState);
        return;
    }
}
