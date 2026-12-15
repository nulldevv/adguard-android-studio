package lowered.com.adguard.android.ui.fragment.protection.dns;

/** AutomaticDnsFragment.kt (com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment) */
public final class AutomaticDnsFragment {
    /** Le7/g; */
    public Object m;
    /** LA2/b; */
    public Object transitiveWarningHandler;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$o.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$o) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$p.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$p) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$q.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$q) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.L2.AutomaticDnsViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$r.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$r) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$s.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$s) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment) self).m = o0;
        return;
    }

    /** B(Lcom/adguard/android/ui/fragment/protection/dns/AutomaticDnsFragment;)LA2/b; */
    public static Object B(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment) arg1).transitiveWarningHandler;
        return arg1;
    }

    /** C(Lcom/adguard/android/ui/fragment/protection/dns/AutomaticDnsFragment;)LL2/a; */
    public static Object C(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment) arg1).getVm();
        return arg1;
    }

    /** D(Lcom/adguard/android/ui/fragment/protection/dns/AutomaticDnsFragment;[IILandroid/os/Bundle;)V */
    public static void D(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        ((api.Z4.NavigationFragment) arg1).s(arg2, arg3, arg4);
        return;
    }

    /** E(Lcom/adguard/android/ui/fragment/protection/dns/AutomaticDnsFragment;Landroid/view/View;LC5/b;)V */
    public static void E(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment) arg1).J(arg2, arg3);
        return;
    }

    /** F(Lcom/adguard/android/ui/fragment/protection/dns/AutomaticDnsFragment;Ljava/util/List;Ljava/util/List;Landroid/view/View;)V */
    public static void F(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment) arg1).K(arg2, arg3, arg4);
        return;
    }

    /** G(Lcom/adguard/android/ui/fragment/protection/dns/AutomaticDnsFragment;LL2/a$d;)Lcom/adguard/android/ui/fragment/protection/dns/AutomaticDnsFragment$a; */
    public static Object G(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment) arg1).L(arg2);
        return arg1;
    }

    /** H(Lcom/adguard/android/ui/fragment/protection/dns/AutomaticDnsFragment;Ljava/util/List;)Z */
    public static int H(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment) arg1).M(arg2);
        return iA0;
    }

    /** J(Landroid/view/View;LC5/b;)V */
    public static void J(Object self, Object view, Object configurationHolder) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o28 = null, o29 = null, o30 = null, o31 = null, o32 = null;
        int i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0, i22 = 0, i23 = 0, i24 = 0, i25 = 0, i26 = 0, i27 = 0, i28 = 0, i29 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = view;
                    o2 = configurationHolder;
                    o3 = ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment) o0).transitiveWarningHandler;
                    if (o3 == null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o8 = api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$e.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$e) o8).$init(o0);
                    o3 = api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$f.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$f) o3).$init(o1);
                    o15 = api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$d.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$d) o15).$init(o0, o2);
                    o14 = api.A2.TransitiveWarningBundle.$allocate();
                    o4 = ((api.android.view.View) view).getContext();
                    o13 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o13);
                    i5 = api.e.l.B3;
                    i12 = 0;
                    o12 = null;
                    o6 = new api.java.lang.Object[i12];
                    i11 = 63;
                    i29 = 0;
                    o29 = null;
                    if (i5 != 0) { block = 4; continue; }
                case 3:
                    o17 = o29;
                    block = 5; continue;
                case 4:
                    o6 = api.java.util.Arrays.copyOf(o6, i12);
                    o4 = ((api.android.content.Context) o4).getString(i5, o6);
                    o4 = api.androidx.core.text.HtmlCompat.fromHtml(o4, i11);
                    o17 = o4;
                case 5:
                    o4 = ((api.android.view.View) view).getContext();
                    i5 = api.e.l.y3;
                    o18 = ((api.android.content.Context) o4).getText(i5);
                    o4 = api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$g.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$g) o4).$init(o0);
                    o5 = api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$h.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$h) o5).$init(o0);
                    o6 = api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$i.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$i) o6).$init(o2);
                    i27 = 992;
                    i28 = 0;
                    o28 = null;
                    i22 = 0;
                    o22 = null;
                    i23 = 0;
                    o23 = null;
                    i24 = 0;
                    o24 = null;
                    i25 = 0;
                    o25 = null;
                    i26 = 0;
                    o26 = null;
                    o16 = o14;
                    o19 = o4;
                    o20 = o5;
                    o21 = o6;
                    ((api.A2.TransitiveWarningBundle) o16).$init(o17, o18, o19, o20, o21, o22, o23, i24, i25, i26, i27, o28);
                    o10 = api.A2.TransitiveWarningBundle.$allocate();
                    o4 = ((api.android.view.View) view).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o13);
                    i5 = api.e.l.C3;
                    o6 = new api.java.lang.Object[i12];
                    if (i5 != 0) { block = 7; continue; }
                case 6:
                    o5 = o29;
                    block = 8; continue;
                case 7:
                    o6 = api.java.util.Arrays.copyOf(o6, i12);
                    o4 = ((api.android.content.Context) o4).getString(i5, o6);
                    o4 = api.androidx.core.text.HtmlCompat.fromHtml(o4, i11);
                    o5 = o4;
                case 8:
                    o4 = ((api.android.view.View) view).getContext();
                    i6 = api.e.l.z3;
                    o6 = ((api.android.content.Context) o4).getText(i6);
                    o9 = api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$j.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$j) o9).$init(o2);
                    i16 = 992;
                    i17 = 0;
                    o17 = null;
                    i18 = 0;
                    o18 = null;
                    i19 = 0;
                    o19 = null;
                    i20 = 0;
                    o20 = null;
                    i21 = 0;
                    o21 = null;
                    i22 = 0;
                    o22 = null;
                    o4 = o10;
                    o7 = o8;
                    o30 = o10;
                    o10 = o18;
                    o11 = o19;
                    i12 = i20;
                    o31 = o13;
                    i13 = i21;
                    o32 = o14;
                    i14 = i22;
                    o22 = o15;
                    i15 = i16;
                    o16 = o17;
                    ((api.A2.TransitiveWarningBundle) o4).$init(o5, o6, o7, o8, o9, o10, o11, i12, i13, i14, i15, o16);
                    o4 = api.A2.TransitiveWarningBundle.$allocate();
                    o5 = ((api.android.view.View) view).getContext();
                    o6 = o31;
                    api.kotlin.jvm.internal.Intrinsics.f(o5, o6);
                    i7 = api.e.l.D3;
                    i8 = 0;
                    o8 = null;
                    o9 = new api.java.lang.Object[i8];
                    if (i7 != 0) { block = 10; continue; }
                case 9:
                    o10 = o29;
                    i7 = 63;
                    block = 11; continue;
                case 10:
                    o9 = api.java.util.Arrays.copyOf(o9, i8);
                    o5 = ((api.android.content.Context) o5).getString(i7, o9);
                    i7 = 63;
                    o5 = api.androidx.core.text.HtmlCompat.fromHtml(o5, i7);
                    o10 = o5;
                case 11:
                    o5 = ((api.android.view.View) view).getContext();
                    i9 = api.e.l.A3;
                    o11 = ((api.android.content.Context) o5).getText(i9);
                    o14 = api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$k.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$k) o14).$init(o2);
                    i20 = 992;
                    i21 = 0;
                    o21 = null;
                    i15 = 0;
                    o15 = null;
                    i16 = 0;
                    o16 = null;
                    i17 = 0;
                    o17 = null;
                    i18 = 0;
                    o18 = null;
                    i19 = 0;
                    o19 = null;
                    o9 = o4;
                    o12 = o3;
                    o13 = o3;
                    ((api.A2.TransitiveWarningBundle) o9).$init(o10, o11, o12, o13, o14, o15, o16, i17, i18, i19, i20, o21);
                    o3 = api.A2.TransitiveWarningBundle.$allocate();
                    o5 = ((api.android.view.View) view).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o5, o6);
                    i6 = api.e.l.dv;
                    o9 = new api.java.lang.Object[i8];
                    if (i6 != 0) { block = 13; continue; }
                case 12:
                    o10 = o29;
                    block = 14; continue;
                case 13:
                    o8 = api.java.util.Arrays.copyOf(o9, i8);
                    o5 = ((api.android.content.Context) o5).getString(i6, o8);
                    o5 = api.androidx.core.text.HtmlCompat.fromHtml(o5, i7);
                    o10 = o5;
                case 14:
                    o5 = ((api.android.view.View) view).getContext();
                    i6 = api.e.l.av;
                    o11 = ((api.android.content.Context) o5).getText(i6);
                    o12 = api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$l.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$l) o12).$init(o0);
                    o14 = api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$m.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$m) o14).$init(o2);
                    i20 = 992;
                    i21 = 0;
                    o21 = null;
                    i15 = 0;
                    o15 = null;
                    i16 = 0;
                    o16 = null;
                    i17 = 0;
                    o17 = null;
                    i18 = 0;
                    o18 = null;
                    i19 = 0;
                    o19 = null;
                    o9 = o3;
                    o13 = o22;
                    ((api.A2.TransitiveWarningBundle) o9).$init(o10, o11, o12, o13, o14, o15, o16, i17, i18, i19, i20, o21);
                    o5 = o30;
                    o2 = o32;
                    o2 = new api.A2.TransitiveWarningBundle[] {(api.A2.TransitiveWarningBundle) o2, (api.A2.TransitiveWarningBundle) o5, (api.A2.TransitiveWarningBundle) o4, (api.A2.TransitiveWarningBundle) o3};
                    o2 = api.f7.q.p(o2);
                    o3 = api.A2.TransitiveWarningHandler.$allocate();
                    ((api.A2.TransitiveWarningHandler) o3).$init(o1, o2);
                    ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment) o0).transitiveWarningHandler = o3;
                    return;
            }
        }
    }

    /** I()LL2/a; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment) self).m;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.L2.AutomaticDnsViewModel.class);
        return o0;
    }

    /** K(Ljava/util/List;Ljava/util/List;Landroid/view/View;)V */
    public static void K(Object self, Object arg1, Object defaultUpstreams, Object sourceView) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i2 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = api.kotlin.jvm.internal.Ref$G.$allocate();
                    ((api.kotlin.jvm.internal.Ref$G) o1).$init();
                    o4 = api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$n.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$n) o4).$init(o1, arg1, defaultUpstreams, self);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Custom outbound proxy upstreams dialog";
                    i2 = 0;
                    o2 = null;
                    o3 = sourceView;
                    api.C4.DefaultDialogPackager$c.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** L(LL2/a$d;)Lcom/adguard/android/ui/fragment/protection/dns/AutomaticDnsFragment$a; */
    public static Object L(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.L2.AutomaticDnsViewModel$d) arg1).i();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$a.NotSelected;
                    block = 5; continue;
                case 2:
                    iA1 = ((api.L2.AutomaticDnsViewModel$d) arg1).e();
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$a.OutboundProxyOrIntegration;
                    block = 5; continue;
                case 4:
                    arg1 = api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$a.System;
                case 5:
                    return arg1;
            }
        }
    }

    /** M(Ljava/util/List;)Z */
    public static int M(Object self, Object upstreams) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    upstreams = ((api.java.lang.Iterable) upstreams).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) upstreams).hasNext();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) upstreams).next();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    o1 = api.G5.Networker.n;
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i0 = api.G5.NetworkerCommonPart.d(o1, o0, i4, i2, o3);
                    if (i0 != 0) { block = 1; continue; }
                case 3:
                    return i4;
                case 4:
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.g(inflater, savedInstanceState);
        iA3 = api.e.g.C0;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onDestroyView()V */
    public static void onDestroyView(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
                    o0 = ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment) self).transitiveWarningHandler;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.A2.TransitiveWarningHandler) o0).b();
                case 2:
                    return;
            }
        }
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
        o0 = ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment) self).getVm();
        ((api.L2.AutomaticDnsViewModel) o0).p();
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int iA2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(view, o0);
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
        iA2 = api.e.f.w8;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        o6 = savedInstanceState;
        o6 = bridge.Runtime.cast(o6, api.androidx.constraintlayout.widget.ConstraintLayout.class);
        iA2 = api.e.f.o9;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        o2 = savedInstanceState;
        o2 = bridge.Runtime.cast(o2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
        iA2 = api.e.f.m7;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        o3 = savedInstanceState;
        o3 = bridge.Runtime.cast(o3, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
        iA2 = api.e.f.x7;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        o5 = savedInstanceState;
        o5 = bridge.Runtime.cast(o5, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
        iA2 = api.e.f.C1;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        o4 = savedInstanceState;
        o4 = bridge.Runtime.cast(o4, api.android.widget.Button.class);
        savedInstanceState = ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment) self).getVm();
        savedInstanceState = ((api.L2.AutomaticDnsViewModel) savedInstanceState).l();
        o8 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o0 = "getViewLifecycleOwner(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o8, o0);
        o9 = api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$b.$allocate();
        o0 = o9;
        o1 = self;
        o7 = view;
        ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$b) o0).$init(o1, o2, o3, o4, o5, o6, o7);
        view = api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$c.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.dns.AutomaticDnsFragment$c) view).$init(o9);
        ((api.g5.RealTimeLiveData) savedInstanceState).observe(o8, view);
        return;
    }
}
