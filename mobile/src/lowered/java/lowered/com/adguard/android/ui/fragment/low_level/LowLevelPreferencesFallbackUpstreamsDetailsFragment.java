package lowered.com.adguard.android.ui.fragment.low_level;

/** LowLevelPreferencesFallbackUpstreamsDetailsFragment.kt (com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment) */
public final class LowLevelPreferencesFallbackUpstreamsDetailsFragment {
    /** Le7/g; */
    public Object m;
    /** LN4/Q; */
    public Object recyclerAssistant;
    public String inputText;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public Object inputView;
    /** LA2/b; */
    public Object transitiveWarningHandler;
    /** Lg5/q; */
    public Object softInputModeAssistant;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$p.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$p) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$q.$allocate();
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$q) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$r.$allocate();
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$r) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.P2.LowLevelPreferencesFallbackUpstreamsViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$s.$allocate();
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$s) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$t.$allocate();
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$t) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment) self).m = o0;
        o0 = api.g5.SoftInputModeAssistant.$allocate();
        ((api.g5.SoftInputModeAssistant) o0).$init(self);
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment) self).softInputModeAssistant = o0;
        return;
    }

    /** B(Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFallbackUpstreamsDetailsFragment;)Ljava/lang/String; */
    public static Object B(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment) arg1).inputText;
        return arg1;
    }

    /** C(Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFallbackUpstreamsDetailsFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public static Object C(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment) arg1).inputView;
        return arg1;
    }

    /** D(Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFallbackUpstreamsDetailsFragment;)LN4/Q; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment) arg1).recyclerAssistant;
        return arg1;
    }

    /** E(Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFallbackUpstreamsDetailsFragment;)LA2/b; */
    public static Object E(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment) arg1).transitiveWarningHandler;
        return arg1;
    }

    /** F(Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFallbackUpstreamsDetailsFragment;)LP2/c; */
    public static Object F(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment) arg1).getVm();
        return arg1;
    }

    /** G(Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFallbackUpstreamsDetailsFragment;Ljava/lang/String;)V */
    public static void G(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment) arg1).N(arg2);
        return;
    }

    /** H(Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFallbackUpstreamsDetailsFragment;Ljava/lang/String;)V */
    public static void H(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment) arg1).inputText = arg2;
        return;
    }

    /** I(Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFallbackUpstreamsDetailsFragment;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)V */
    public static void I(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment) arg1).inputView = arg2;
        return;
    }

    /** J(Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFallbackUpstreamsDetailsFragment;LN4/Q;)V */
    public static void J(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment) arg1).recyclerAssistant = arg2;
        return;
    }

    /** K(Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFallbackUpstreamsDetailsFragment;Landroid/view/View;LC5/b;)LN4/Q; */
    public static Object K(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment) arg1).O(arg2, arg3);
        return arg1;
    }

    /** L(Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFallbackUpstreamsDetailsFragment;Landroid/view/View;LC5/b;)V */
    public static void L(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment) arg1).P(arg2, arg3);
        return;
    }

    /** O(Landroid/view/View;LC5/b;)LN4/Q; */
    public static Object O(Object self, Object view, Object configurationHolder) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o5 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0;
        i1 = api.e.f.U7;
        o3 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$g.$allocate();
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$g) o3).$init(configurationHolder, self);
        i4 = 4;
        i5 = 0;
        o5 = null;
        i2 = 0;
        o2 = null;
        o0 = view;
        view = api.N4.LinearRecyclerPackager$K.c(o0, i1, o2, o3, i4, o5);
        return view;
    }

    /** P(Landroid/view/View;LC5/b;)V */
    public static void P(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null, o29 = null, o30 = null, o31 = null, o32 = null, o33 = null, o35 = null, o36 = null, o37 = null;
        int i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0, i22 = 0, i29 = 0, i30 = 0, i31 = 0, i32 = 0, i33 = 0, i34 = 0, i35 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    o3 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment) o0).transitiveWarningHandler;
                    if (o3 == null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o8 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$h.$allocate();
                    ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$h) o8).$init(o1);
                    o3 = api.A2.TransitiveWarningBundle.$allocate();
                    o4 = ((api.android.view.View) arg1).getContext();
                    o5 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o5);
                    i6 = api.e.l.ym;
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
                    i6 = api.e.l.xm;
                    o11 = ((api.android.content.Context) o4).getText(i6);
                    o12 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$i.$allocate();
                    ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$i) o12).$init(o0);
                    o13 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$j.$allocate();
                    ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$j) o13).$init(o0);
                    o14 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$k.$allocate();
                    ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$k) o14).$init(o2);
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
                    o4 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$l.$allocate();
                    ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$l) o4).$init(o0);
                    o9 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$m.$allocate();
                    ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$m) o9).$init(o0);
                    o10 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$n.$allocate();
                    ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$n) o10).$init(o2);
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
                    i5 = api.e.l.Cm;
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
                    i6 = api.e.l.Dm;
                    o6 = ((api.android.content.Context) o4).getText(i6);
                    o9 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$o.$allocate();
                    ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$o) o9).$init(o2);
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
                    ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment) o0).transitiveWarningHandler = o3;
                    return;
            }
        }
    }

    /** M()LP2/c; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment) self).m;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.P2.LowLevelPreferencesFallbackUpstreamsViewModel.class);
        return o0;
    }

    /** N(Ljava/lang/String;)V */
    public static void N(Object self, Object text) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment) self).inputText = text;
        o0 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment) self).getVm();
        ((api.P2.LowLevelPreferencesFallbackUpstreamsViewModel) o0).q(text);
        return;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.g(inflater, savedInstanceState);
        iA3 = api.e.g.F1;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onDestroyView()V */
    public static void onDestroyView(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
                    o0 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment) self).transitiveWarningHandler;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.A2.TransitiveWarningHandler) o0).b();
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment) self).transitiveWarningHandler = o0;
                    ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment) self).recyclerAssistant = o0;
                    ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment) self).inputView = o0;
                    o0 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment) self).getVm();
                    o1 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment) self).inputText;
                    ((api.P2.LowLevelPreferencesFallbackUpstreamsViewModel) o0).o(o1);
                    return;
            }
        }
    }

    /** onPause()V */
    public static void onPause(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.fragment.app.Fragment) self).$parent$onPause();
        o0 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment) self).softInputModeAssistant;
        ((api.g5.SoftInputModeAssistant) o0).p();
        return;
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
        o0 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment) self).getVm();
        ((api.P2.LowLevelPreferencesFallbackUpstreamsViewModel) o0).l();
        o0 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment) self).softInputModeAssistant;
        ((api.g5.SoftInputModeAssistant) o0).k();
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(view, o0);
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
        savedInstanceState = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment) self).softInputModeAssistant;
        i0 = api.e.f.U7;
        o0 = ((api.android.view.View) view).findViewById(i0);
        ((api.g5.SoftInputModeAssistant) savedInstanceState).q(o0);
        savedInstanceState = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment) self).getVm();
        savedInstanceState = ((api.P2.LowLevelPreferencesFallbackUpstreamsViewModel) savedInstanceState).getConfigurationLiveData();
        o0 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o1 = "getViewLifecycleOwner(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        o2 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$d.$allocate();
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$d) o2).$init(self, view);
        view = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$f.$allocate();
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$f) view).$init(o2);
        ((api.g5.RealTimeLiveData) savedInstanceState).observe(o0, view);
        view = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment) self).getVm();
        view = ((api.P2.LowLevelPreferencesFallbackUpstreamsViewModel) view).getValidationLiveData();
        savedInstanceState = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        api.kotlin.jvm.internal.Intrinsics.f(savedInstanceState, o1);
        o0 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$e.$allocate();
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$e) o0).$init(self);
        o1 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$f.$allocate();
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$f) o1).$init(o0);
        ((api.g5.RealTimeLiveData) view).observe(savedInstanceState, o1);
        return;
    }
}
