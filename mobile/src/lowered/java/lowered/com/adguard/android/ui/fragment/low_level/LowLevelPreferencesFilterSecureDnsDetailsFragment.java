package lowered.com.adguard.android.ui.fragment.low_level;

/** LowLevelPreferencesFilterSecureDnsDetailsFragment.kt (com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment) */
public final class LowLevelPreferencesFilterSecureDnsDetailsFragment {
    /** Le7/g; */
    public Object viewModel;
    /** LA2/b; */
    public Object transitiveWarningHandler;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment$m.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment$m) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment$n.$allocate();
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment$n) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment$o.$allocate();
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment$o) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.P2.LowLevelPreferencesFilterSecureDnsViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment$p.$allocate();
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment$p) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment$q.$allocate();
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment$q) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment) self).viewModel = o0;
        return;
    }

    /** B(Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFilterSecureDnsDetailsFragment;)LA2/b; */
    public static Object B(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment) arg1).transitiveWarningHandler;
        return arg1;
    }

    /** C(Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFilterSecureDnsDetailsFragment;)LP2/d; */
    public static Object C(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment) arg1).getViewModel();
        return arg1;
    }

    /** D(Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFilterSecureDnsDetailsFragment;Landroid/view/View;LC5/b;)V */
    public static void D(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment) arg1).I(arg2, arg3);
        return;
    }

    /** E(Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFilterSecureDnsDetailsFragment;Landroid/view/View;LC5/b;)V */
    public static void E(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment) arg1).J(arg2, arg3);
        return;
    }

    /** I(Landroid/view/View;LC5/b;)V */
    public static void I(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null, o29 = null, o30 = null, o31 = null, o32 = null, o33 = null, o35 = null, o36 = null, o37 = null;
        int i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0, i22 = 0, i29 = 0, i30 = 0, i31 = 0, i32 = 0, i33 = 0, i34 = 0, i35 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    o3 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment) o0).transitiveWarningHandler;
                    if (o3 == null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o8 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment$d.$allocate();
                    ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment$d) o8).$init(o1);
                    o3 = api.A2.TransitiveWarningBundle.$allocate();
                    o4 = ((api.android.view.View) arg1).getContext();
                    o5 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o5);
                    i6 = api.e.l.Vo;
                    i7 = 0;
                    o7 = null;
                    o9 = new api.java.lang.Object[i7];
                    i15 = 63;
                    i22 = 0;
                    o22 = null;
                    if (i6 != 0) { block = 4; continue; }
                case 3:
                    o10 = o22;
                    block = 5; continue;
                case 4:
                    o9 = api.java.util.Arrays.copyOf(o9, i7);
                    o4 = ((api.android.content.Context) o4).getString(i6, o9);
                    o4 = api.androidx.core.text.HtmlCompat.fromHtml(o4, i15);
                    o10 = o4;
                case 5:
                    o4 = ((api.android.view.View) arg1).getContext();
                    i6 = api.e.l.Wo;
                    o11 = ((api.android.content.Context) o4).getText(i6);
                    o12 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment$e.$allocate();
                    ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment$e) o12).$init(o0);
                    o13 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment$f.$allocate();
                    ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment$f) o13).$init(o0);
                    o14 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment$g.$allocate();
                    ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment$g) o14).$init(o2);
                    i20 = 992;
                    i21 = 0;
                    o21 = null;
                    i4 = 0;
                    o4 = null;
                    i16 = 0;
                    o16 = null;
                    i17 = 0;
                    o17 = null;
                    i18 = 0;
                    o18 = null;
                    i19 = 0;
                    o19 = null;
                    o9 = o3;
                    i6 = i15;
                    o15 = o4;
                    ((api.A2.TransitiveWarningBundle) o9).$init(o10, o11, o12, o13, o14, o15, o16, i17, i18, i19, i20, o21);
                    o15 = api.A2.TransitiveWarningBundle.$allocate();
                    o4 = ((api.android.view.View) arg1).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o5);
                    i9 = api.e.l.Em;
                    o10 = new api.java.lang.Object[i7];
                    if (i9 != 0) { block = 7; continue; }
                case 6:
                    o24 = o22;
                    block = 8; continue;
                case 7:
                    o10 = api.java.util.Arrays.copyOf(o10, i7);
                    o4 = ((api.android.content.Context) o4).getString(i9, o10);
                    o4 = api.androidx.core.text.HtmlCompat.fromHtml(o4, i6);
                    o24 = o4;
                case 8:
                    o4 = ((api.android.view.View) arg1).getContext();
                    i9 = api.e.l.Fm;
                    o25 = ((api.android.content.Context) o4).getText(i9);
                    o4 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment$h.$allocate();
                    ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment$h) o4).$init(o0);
                    o9 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment$i.$allocate();
                    ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment$i) o9).$init(o0);
                    o10 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment$j.$allocate();
                    ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment$j) o10).$init(o2);
                    i34 = 992;
                    i35 = 0;
                    o35 = null;
                    i29 = 0;
                    o29 = null;
                    i30 = 0;
                    o30 = null;
                    i31 = 0;
                    o31 = null;
                    i32 = 0;
                    o32 = null;
                    i33 = 0;
                    o33 = null;
                    o23 = o15;
                    o26 = o4;
                    o27 = o9;
                    o28 = o10;
                    ((api.A2.TransitiveWarningBundle) o23).$init(o24, o25, o26, o27, o28, o29, o30, i31, i32, i33, i34, o35);
                    o14 = api.A2.TransitiveWarningBundle.$allocate();
                    o4 = ((api.android.view.View) arg1).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o5);
                    i5 = api.e.l.ap;
                    o9 = new api.java.lang.Object[i7];
                    if (i5 != 0) { block = 10; continue; }
                case 9:
                    o5 = o22;
                    block = 11; continue;
                case 10:
                    o7 = api.java.util.Arrays.copyOf(o9, i7);
                    o4 = ((api.android.content.Context) o4).getString(i5, o7);
                    o4 = api.androidx.core.text.HtmlCompat.fromHtml(o4, i6);
                    o5 = o4;
                case 11:
                    o4 = ((api.android.view.View) arg1).getContext();
                    i6 = api.e.l.Zo;
                    o6 = ((api.android.content.Context) o4).getText(i6);
                    o9 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment$k.$allocate();
                    ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment$k) o9).$init(o2);
                    i2 = 992;
                    i16 = 0;
                    o16 = null;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    i12 = 0;
                    o12 = null;
                    i13 = 0;
                    o13 = null;
                    i17 = 0;
                    o17 = null;
                    o4 = o14;
                    o7 = o8;
                    o36 = o14;
                    i14 = i17;
                    o37 = o15;
                    i15 = i2;
                    ((api.A2.TransitiveWarningBundle) o4).$init(o5, o6, o7, o8, o9, o10, o11, i12, i13, i14, i15, o16);
                    o4 = o36;
                    o2 = o37;
                    o2 = new api.A2.TransitiveWarningBundle[] {(api.A2.TransitiveWarningBundle) o3, (api.A2.TransitiveWarningBundle) o2, (api.A2.TransitiveWarningBundle) o4};
                    o2 = api.f7.q.p(o2);
                    o3 = api.A2.TransitiveWarningHandler.$allocate();
                    ((api.A2.TransitiveWarningHandler) o3).$init(o1, o2);
                    ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment) o0).transitiveWarningHandler = o3;
                    return;
            }
        }
    }

    /** F()LP2/d; */
    public static Object getViewModel(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment) self).viewModel;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.P2.LowLevelPreferencesFilterSecureDnsViewModel.class);
        return o0;
    }

    /** G(Landroid/view/View;)V */
    public static void G(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment) self).getViewModel();
        o0 = ((api.P2.LowLevelPreferencesFilterSecureDnsViewModel) o0).getConfigurationLiveData();
        o1 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o2 = "getViewLifecycleOwner(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
        o2 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment$a.$allocate();
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment$a) o2).$init(self, view);
        view = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment$b.$allocate();
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment$b) view).$init(o2);
        ((api.g5.RealTimeLiveData) o0).observe(o1, view);
        return;
    }

    /** H(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;Lcom/adguard/android/storage/FilterSecureDnsType;ZLX4/a;)V */
    public static void H(Object self, Object view, Object type, int selected, Object colorStrategy) throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment$c.$allocate();
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment$c) o0).$init(self, type);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI) view).v(selected, o0);
        api.X4.ViewColorStrategyExtensions.e(view, colorStrategy);
        return;
    }

    /** J(Landroid/view/View;LC5/b;)V */
    public static void J(Object self, Object view, Object holder) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i8 = 0, i9 = 0, i10 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                    holder = ((api.C5.OptionalHolder) holder).a();
                    holder = bridge.Runtime.cast(holder, api.P2.LowLevelPreferencesFilterSecureDnsViewModel$b.class);
                    if (holder != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i2 = api.e.f.A6;
                    o2 = ((api.android.view.View) view).findViewById(i2);
                    o2 = bridge.Runtime.cast(o2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS.class);
                    i3 = api.e.l.dp;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) o2).setMiddleTitle(i3);
                    i3 = api.e.l.dp;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) o2).setSwitchTalkback(i3);
                    i3 = ((api.P2.LowLevelPreferencesFilterSecureDnsViewModel$b) holder).c();
                    o4 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment$l.$allocate();
                    ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment$l) o4).$init(self);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) o2).w(i3, o4);
                    api.kotlin.jvm.internal.Intrinsics.d(o2);
                    o3 = ((api.P2.LowLevelPreferencesFilterSecureDnsViewModel$b) holder).a();
                    api.X4.ViewColorStrategyExtensions.h(o2, o3);
                    i3 = api.e.f.L3;
                    o3 = ((api.android.view.View) view).findViewById(i3);
                    o3 = bridge.Runtime.cast(o3, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI.class);
                    i4 = api.e.f.V7;
                    o4 = ((api.android.view.View) view).findViewById(i4);
                    o4 = bridge.Runtime.cast(o4, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI.class);
                    i5 = api.e.f.x7;
                    view = ((api.android.view.View) view).findViewById(i5);
                    o6 = view;
                    o6 = bridge.Runtime.cast(o6, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
                    api.kotlin.jvm.internal.Intrinsics.d(o3);
                    view = api.com.adguard.android.storage.FilterSecureDnsType.FilterOnTheFly;
                    o5 = ((api.P2.LowLevelPreferencesFilterSecureDnsViewModel$b) holder).d();
                    if (o5 != view) { block = 4; continue; }
                case 3:
                    i5 = i0;
                    block = 5; continue;
                case 4:
                    i5 = i1;
                case 5:
                    o7 = ((api.P2.LowLevelPreferencesFilterSecureDnsViewModel$b) holder).a();
                    ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment) self).H(o3, view, i5, o7);
                    api.kotlin.jvm.internal.Intrinsics.d(o4);
                    view = api.com.adguard.android.storage.FilterSecureDnsType.RedirectToDnsProxy;
                    o5 = ((api.P2.LowLevelPreferencesFilterSecureDnsViewModel$b) holder).d();
                    if (o5 != view) { block = 7; continue; }
                case 6:
                    i5 = i0;
                    block = 8; continue;
                case 7:
                    i5 = i1;
                case 8:
                    holder = ((api.P2.LowLevelPreferencesFilterSecureDnsViewModel$b) holder).a();
                    ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment) self).H(o4, view, i5, holder);
                    o5 = api.h5.Animation.a;
                    api.kotlin.jvm.internal.Intrinsics.d(o6);
                    iA1 = 3;
                    o7 = new api.android.view.View[iA1];
                    ((Object[]) o7)[i1] = o3;
                    ((Object[]) o7)[i0] = o4;
                    iA1 = 2;
                    ((Object[]) o7)[iA1] = o2;
                    i9 = 4;
                    i10 = 0;
                    o10 = null;
                    i8 = 0;
                    o8 = null;
                    api.h5.Animation.q(o5, o6, o7, o8, i9, o10);
                    return;
            }
        }
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.g(inflater, savedInstanceState);
        iA3 = api.e.g.H1;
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
                    o0 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment) self).transitiveWarningHandler;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.A2.TransitiveWarningHandler) o0).b();
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment) self).transitiveWarningHandler = o0;
                    return;
            }
        }
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
        o0 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment) self).getViewModel();
        ((api.P2.LowLevelPreferencesFilterSecureDnsViewModel) o0).g();
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(view, o0);
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
        iA2 = api.e.f.z9;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.android.widget.TextView.class);
        i0 = api.e.l.dp;
        ((api.android.widget.TextView) savedInstanceState).setText(i0);
        iA2 = api.e.f.m9;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.android.widget.TextView.class);
        i0 = api.e.l.cp;
        ((api.android.widget.TextView) savedInstanceState).setText(i0);
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment) self).G(view);
        return;
    }
}
