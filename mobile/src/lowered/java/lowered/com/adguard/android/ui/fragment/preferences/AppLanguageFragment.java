package lowered.com.adguard.android.ui.fragment.preferences;

/** AppLanguageFragment.kt (com.adguard.android.ui.fragment.preferences.AppLanguageFragment) */
public final class AppLanguageFragment {
    /** Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$a; */
    public static Object v;
    /** Le7/g; */
    public Object bus;
    /** Le7/g; */
    public Object localeSwitchAssistant;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public Object searchView;
    /** LN4/Q; */
    public Object assistant;
    public String cachedLanguageCode;
    /** Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView; */
    public Object collapsingView;
    /** Le7/g; */
    public Object s;
    /** Le7/g; */
    public Object localization;
    /** Lg5/q; */
    public Object softInputModeAssistant;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment$a) o0).$init(o1);
        api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment.v = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$init();
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment$f.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment$f) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment) self).bus = o0;
        o0 = api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment$g.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment$g) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment) self).localeSwitchAssistant = o0;
        o0 = api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment$i.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment$i) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment$j.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment$j) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment$k.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment$k) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.J2.AppLanguageViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment$l.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment$l) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment$m.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment$m) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment) self).s = o0;
        o0 = api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment$h.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment$h) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment) self).localization = o0;
        o0 = api.g5.SoftInputModeAssistant.$allocate();
        ((api.g5.SoftInputModeAssistant) o0).$init(self);
        ((api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment) self).softInputModeAssistant = o0;
        return;
    }

    /** A()Lm3/e; */
    public static Object getBus(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment) self).bus;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.Bus$e.class);
        return o0;
    }

    /** B(Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;)LN4/Q; */
    public static Object B(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment) arg1).assistant;
        return arg1;
    }

    /** C(Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;)Lm3/e; */
    public static Object C(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment) arg1).getBus();
        return arg1;
    }

    /** D(Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;)Ljava/lang/String; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment) arg1).cachedLanguageCode;
        return arg1;
    }

    /** E(Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;)LC2/c; */
    public static Object E(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment) arg1).getLocaleSwitchAssistant();
        return arg1;
    }

    /** F(Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;)LF5/f; */
    public static Object F(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment) arg1).getLocalization();
        return arg1;
    }

    /** G(Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public static Object G(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment) arg1).searchView;
        return arg1;
    }

    /** H(Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;)LJ2/a; */
    public static Object H(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment) arg1).getVm();
        return arg1;
    }

    /** I(Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;LN4/Q;)V */
    public static void I(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment) arg1).assistant = arg2;
        return;
    }

    /** J(Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;Ljava/lang/String;)V */
    public static void J(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment) arg1).cachedLanguageCode = arg2;
        return;
    }

    /** K(Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;Landroidx/recyclerview/widget/RecyclerView;LJ2/a$a;)LN4/Q; */
    public static Object K(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment) arg1).O(arg2, arg3);
        return arg1;
    }

    /** M()LF5/f; */
    public static Object getLocalization(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment) self).localization;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.F5.Localization.class);
        return o0;
    }

    /** L()LC2/c; */
    public static Object getLocaleSwitchAssistant(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment) self).localeSwitchAssistant;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.C2.LocaleSwitchAssistant$c.class);
        return o0;
    }

    /** N()LJ2/a; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment) self).s;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.J2.AppLanguageViewModel.class);
        return o0;
    }

    /** O(Landroidx/recyclerview/widget/RecyclerView;LJ2/a$a;)LN4/Q; */
    public static Object O(Object self, Object view, Object configuration) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA2 = 0;
        o0 = api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment$e.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment$e) o0).$init(self, configuration);
        iA2 = 2;
        i1 = 0;
        o1 = null;
        view = api.N4.LinearRecyclerPackager$K.d(view, o1, o0, iA2, o1);
        return view;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.g(inflater, savedInstanceState);
        iA3 = api.e.g.i0;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onDestroyView()V */
    public static void onDestroyView(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
        i0 = 0;
        o0 = null;
        ((api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment) self).collapsingView = o0;
        ((api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment) self).assistant = o0;
        return;
    }

    /** onSaveInstanceState(Landroid/os/Bundle;)V */
    public static void onSaveInstanceState(Object self, Object outState) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "outState";
                    api.kotlin.jvm.internal.Intrinsics.g(outState, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onSaveInstanceState(outState);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment) self).collapsingView;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) o0).o();
                    i2 = 1;
                    if (i0 != i2) { block = 3; continue; }
                case 2:
                    i1 = i2;
                case 3:
                    o0 = "IS_COLLAPSING_VIEW_COLLAPSED_KEY";
                    ((api.android.os.BaseBundle) outState).putBoolean(o0, i1);
                    return;
            }
        }
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    ((api.P1.BackButtonTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment) self).softInputModeAssistant;
                    i1 = api.e.f.U7;
                    o1 = ((api.android.view.View) view).findViewById(i1);
                    o2 = "findViewById(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    o1 = bridge.Runtime.cast(o1, api.androidx.recyclerview.widget.RecyclerView.class);
                    ((api.g5.SoftInputModeAssistant) o0).A(o1);
                    i0 = api.e.f.z8;
                    o0 = ((api.android.view.View) view).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    ((api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment) self).searchView = o0;
                    i0 = api.e.f.U7;
                    o0 = ((api.android.view.View) view).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.androidx.recyclerview.widget.RecyclerView.class);
                    i1 = api.e.f.k2;
                    o1 = ((api.android.view.View) view).findViewById(i1);
                    o5 = o1;
                    o5 = bridge.Runtime.cast(o5, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    i1 = api.e.f.m2;
                    o1 = ((api.android.view.View) view).findViewById(i1);
                    o1 = bridge.Runtime.cast(o1, api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView.class);
                    ((api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment) self).collapsingView = o1;
                    if (savedInstanceState == null) { block = 4; continue; }
                case 1:
                    o1 = "IS_COLLAPSING_VIEW_COLLAPSED_KEY";
                    iA2 = ((api.android.os.BaseBundle) savedInstanceState).getBoolean(o1);
                    i1 = 1;
                    if (iA2 != i1) { block = 4; continue; }
                case 2:
                    savedInstanceState = ((api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment) self).collapsingView;
                    if (savedInstanceState == null) { block = 4; continue; }
                case 3:
                    i1 = 0;
                    o1 = null;
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) savedInstanceState).setExpanded(i1, i1);
                case 4:
                    savedInstanceState = ((api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment) self).getVm();
                    o1 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o2 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    o1 = api.com.adguard.mobile.multikit.common.ui.extension.LifecycleOwnerExtensions.a(o1);
                    o2 = api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment$d.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment$d) o2).$init(self, o0, view);
                    ((api.M5.UiStateViewModel) savedInstanceState).i(o1, o2);
                    view = ((api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment) self).getVm();
                    ((api.J2.AppLanguageViewModel) view).o();
                    o2 = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingViewOrchestrator.a;
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment) self).collapsingView;
                    o4 = ((api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment) self).searchView;
                    view = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$FadeStrategy.FadeInFadeOut;
                    iA2 = api.e.f.z9;
                    savedInstanceState = api.java.lang.Integer.valueOf(iA2);
                    i0 = api.e.f.V5;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    i1 = api.e.f.z8;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    savedInstanceState = new api.java.lang.Integer[] {(api.java.lang.Integer) savedInstanceState, (api.java.lang.Integer) o0, (api.java.lang.Integer) o1};
                    savedInstanceState = api.f7.q.p(savedInstanceState);
                    savedInstanceState = api.e7.Tuples$t.a(view, savedInstanceState);
                    o6 = api.f7.L.e(savedInstanceState);
                    iA2 = api.e.f.k2;
                    savedInstanceState = api.java.lang.Integer.valueOf(iA2);
                    i0 = api.e.f.l2;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    savedInstanceState = new api.java.lang.Integer[] {(api.java.lang.Integer) savedInstanceState, (api.java.lang.Integer) o0};
                    savedInstanceState = api.f7.q.p(savedInstanceState);
                    view = api.e7.Tuples$t.a(view, savedInstanceState);
                    o7 = api.f7.L.e(view);
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingViewOrchestrator) o2).a(o3, o4, o5, o6, o7);
                    return;
            }
        }
    }
}
