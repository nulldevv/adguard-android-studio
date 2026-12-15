package lowered.com.adguard.android.ui.fragment.protection.tracking_protection;

/** TrackingProtectionClientHelloFragment.kt (com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment) */
public final class TrackingProtectionClientHelloFragment {
    /** Le7/g; */
    public Object m;
    /** LN4/Q; */
    public Object assistant;
    /** LA2/b; */
    public Object transitiveWarningHandler;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$n.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$n) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$o.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$o) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$p.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$p) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.I2.TrackingProtectionClientHelloViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$q.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$q) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$r.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$r) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment) self).m = o0;
        return;
    }

    /** B(Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionClientHelloFragment;)LN4/Q; */
    public static Object B(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment) arg1).assistant;
        return arg1;
    }

    /** C(Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionClientHelloFragment;Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;)Ljava/lang/String; */
    public static Object C(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment) arg1).I(arg2);
        return arg1;
    }

    /** D(Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionClientHelloFragment;)LA2/b; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment) arg1).transitiveWarningHandler;
        return arg1;
    }

    /** E(Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionClientHelloFragment;)LI2/Z; */
    public static Object E(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment) arg1).getVm();
        return arg1;
    }

    /** F(Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionClientHelloFragment;LN4/Q;)V */
    public static void F(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment) arg1).assistant = arg2;
        return;
    }

    /** G(Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionClientHelloFragment;Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q; */
    public static Object G(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment) arg1).K(arg2, arg3);
        return arg1;
    }

    /** H(Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionClientHelloFragment;Landroid/view/View;LC5/b;)V */
    public static void H(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment) arg1).L(arg2, arg3);
        return;
    }

    /** K(Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q; */
    public static Object K(Object self, Object recyclerView, Object configurationHolder) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA2 = 0;
        o0 = api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$g.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$g) o0).$init(configurationHolder, self);
        iA2 = 2;
        i1 = 0;
        o1 = null;
        recyclerView = api.N4.LinearRecyclerPackager$K.d(recyclerView, o1, o0, iA2, o1);
        return recyclerView;
    }

    /** L(Landroid/view/View;LC5/b;)V */
    public static void L(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null, o29 = null, o30 = null, o31 = null, o32 = null, o34 = null;
        int i5 = 0, i6 = 0, i7 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i28 = 0, i29 = 0, i30 = 0, i31 = 0, i32 = 0, i33 = 0, i34 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    o3 = ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment) o0).transitiveWarningHandler;
                    if (o3 == null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o3 = api.A2.TransitiveWarningBundle.$allocate();
                    o4 = ((api.android.view.View) arg1).getContext();
                    o15 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o15);
                    i5 = api.e.l.UB;
                    i14 = 0;
                    o14 = null;
                    o6 = new api.java.lang.Object[i14];
                    i13 = 63;
                    i17 = 0;
                    o17 = null;
                    if (i5 != 0) { block = 4; continue; }
                case 3:
                    o5 = o17;
                    block = 5; continue;
                case 4:
                    o6 = api.java.util.Arrays.copyOf(o6, i14);
                    o4 = ((api.android.content.Context) o4).getString(i5, o6);
                    o4 = api.androidx.core.text.HtmlCompat.fromHtml(o4, i13);
                    o5 = o4;
                case 5:
                    o4 = ((api.android.view.View) arg1).getContext();
                    i6 = api.e.l.zC;
                    o6 = ((api.android.content.Context) o4).getText(i6);
                    o7 = api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$h.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$h) o7).$init(o2, o0, o1);
                    o8 = api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$i.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$i) o8).$init(o0);
                    o9 = api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$j.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$j) o9).$init(o2);
                    i16 = 992;
                    i18 = 0;
                    o18 = null;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    i12 = 0;
                    o12 = null;
                    i19 = 0;
                    o19 = null;
                    i20 = 0;
                    o20 = null;
                    o4 = o3;
                    i13 = i19;
                    i14 = i20;
                    o21 = o15;
                    i15 = i16;
                    o16 = o18;
                    ((api.A2.TransitiveWarningBundle) o4).$init(o5, o6, o7, o8, o9, o10, o11, i12, i13, i14, i15, o16);
                    o4 = api.A2.TransitiveWarningBundle.$allocate();
                    o5 = ((api.android.view.View) arg1).getContext();
                    o6 = o21;
                    api.kotlin.jvm.internal.Intrinsics.f(o5, o6);
                    i6 = api.e.l.dC;
                    i7 = 0;
                    o7 = null;
                    o8 = new api.java.lang.Object[i7];
                    if (i6 != 0) { block = 7; continue; }
                case 6:
                    o23 = o17;
                    block = 8; continue;
                case 7:
                    o7 = api.java.util.Arrays.copyOf(o8, i7);
                    o5 = ((api.android.content.Context) o5).getString(i6, o7);
                    i6 = 63;
                    o17 = api.androidx.core.text.HtmlCompat.fromHtml(o5, i6);
                    block = 6; continue;
                case 8:
                    o5 = ((api.android.view.View) arg1).getContext();
                    i6 = api.e.l.zC;
                    o24 = ((api.android.content.Context) o5).getText(i6);
                    o5 = api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$k.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$k) o5).$init(o2, o0, o1);
                    o6 = api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$l.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$l) o6).$init(o0);
                    o7 = api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$m.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$m) o7).$init(o2);
                    i33 = 992;
                    i34 = 0;
                    o34 = null;
                    i28 = 0;
                    o28 = null;
                    i29 = 0;
                    o29 = null;
                    i30 = 0;
                    o30 = null;
                    i31 = 0;
                    o31 = null;
                    i32 = 0;
                    o32 = null;
                    o22 = o4;
                    o25 = o5;
                    o26 = o6;
                    o27 = o7;
                    ((api.A2.TransitiveWarningBundle) o22).$init(o23, o24, o25, o26, o27, o28, o29, i30, i31, i32, i33, o34);
                    o2 = new api.A2.TransitiveWarningBundle[] {(api.A2.TransitiveWarningBundle) o3, (api.A2.TransitiveWarningBundle) o4};
                    o2 = api.f7.q.p(o2);
                    o3 = api.A2.TransitiveWarningHandler.$allocate();
                    ((api.A2.TransitiveWarningHandler) o3).$init(o1, o2);
                    ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment) o0).transitiveWarningHandler = o3;
                    return;
            }
        }
    }

    /** I(Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;)Ljava/lang/String; */
    public static Object I(Object self, Object strategy) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o5 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$d.a;
                    iA1 = ((api.java.lang.Enum) strategy).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    switch (iA1) {
                        case 1: block = 8; continue;
                        case 2: block = 7; continue;
                        case 3: block = 6; continue;
                        case 4: block = 5; continue;
                        case 5: block = 4; continue;
                        case 6: block = 2; continue;
                    }
                case 1:
                    strategy = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) strategy).$init();
                    throw (Throwable) strategy;
                case 2:
                    iA1 = api.e.l.PB;
                case 3:
                    i1 = iA1;
                    block = 9; continue;
                case 4:
                    iA1 = api.e.l.OB;
                    block = 3; continue;
                case 5:
                    iA1 = api.e.l.NB;
                    block = 3; continue;
                case 6:
                    iA1 = api.e.l.QB;
                    block = 3; continue;
                case 7:
                    iA1 = api.e.l.MB;
                    block = 3; continue;
                case 8:
                    iA1 = api.e.l.RB;
                    block = 3; continue;
                case 9:
                    iA1 = 0;
                    strategy = null;
                    o2 = new api.java.lang.Object[iA1];
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    i3 = 0;
                    o3 = null;
                    o0 = self;
                    strategy = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o0, i1, o2, o3, i4, o5);
                    return strategy;
            }
        }
    }

    /** J()LI2/Z; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment) self).m;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.TrackingProtectionClientHelloViewModel.class);
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.g(inflater, savedInstanceState);
        iA3 = api.e.g.k2;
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
                    o0 = ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment) self).getVm();
                    ((api.I2.TrackingProtectionClientHelloViewModel) o0).e();
                    o0 = ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment) self).transitiveWarningHandler;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.A2.TransitiveWarningHandler) o0).b();
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment) self).transitiveWarningHandler = o0;
                    ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment) self).assistant = o0;
                    return;
            }
        }
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
        o0 = ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment) self).getVm();
        ((api.I2.TrackingProtectionClientHelloViewModel) o0).g();
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, iA2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(view, o0);
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
        iA2 = api.e.f.U7;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.androidx.recyclerview.widget.RecyclerView.class);
        i0 = api.e.f.u7;
        o0 = ((api.android.view.View) view).findViewById(i0);
        o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
        o1 = ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment) self).getVm();
        o1 = ((api.I2.TrackingProtectionClientHelloViewModel) o1).f();
        o2 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o3 = "getViewLifecycleOwner(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
        o3 = api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$e.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$e) o3).$init(self, view, savedInstanceState, o0);
        view = api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$f.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$f) view).$init(o3);
        ((api.g5.RealTimeLiveData) o1).observe(o2, view);
        return;
    }
}
