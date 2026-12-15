package lowered.com.adguard.android.ui.fragment.statistics;

/** AddFilterRuleFragment.kt (com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment) */
public final class AddFilterRuleFragment {
    /** Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$a; */
    public static Object t;
    /** Le7/g; */
    public Object k;
    /** LN4/Q; */
    public Object recyclerAssistant;
    /** Landroid/widget/Button; */
    public Object button;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public Object editorView;
    /** Landroid/widget/TextView; */
    public Object headerTitle;
    /** Landroid/view/View; */
    public Object scrollContainer;
    /** LC5/c; */
    public Object configurationHolder;
    /** Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$f; */
    public Object editorListener;
    /** Lg5/q; */
    public Object softInputModeAssistant;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$a) o0).$init(o1);
        api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment.t = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0;
        ((api.Z4.NavigationTelemetryTrackingFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$i.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$i) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$j.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$j) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$k.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$k) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.I2.AddFilterRuleViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$l.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$l) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$m.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$m) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment) self).k = o0;
        o0 = api.C5.WeakHolder.$allocate();
        i2 = 1;
        ((api.C5.WeakHolder) o0).$init(o1, i2, o1);
        ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment) self).configurationHolder = o0;
        o0 = api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$f.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$f) o0).$init(self);
        ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment) self).editorListener = o0;
        o0 = api.g5.SoftInputModeAssistant.$allocate();
        ((api.g5.SoftInputModeAssistant) o0).$init(self);
        ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment) self).softInputModeAssistant = o0;
        return;
    }

    /** A(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;)Landroid/widget/Button; */
    public static Object A(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment) arg1).button;
        return arg1;
    }

    /** B(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;)LC5/c; */
    public static Object B(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment) arg1).configurationHolder;
        return arg1;
    }

    /** C(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;LT2/i;Landroid/content/Context;)Ljava/lang/String; */
    public static Object C(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment) arg1).M(arg2, arg3);
        return arg1;
    }

    /** D(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;)Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$f; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment) arg1).editorListener;
        return arg1;
    }

    /** E(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public static Object E(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment) arg1).editorView;
        return arg1;
    }

    /** F(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;)Landroid/widget/TextView; */
    public static Object F(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment) arg1).headerTitle;
        return arg1;
    }

    /** G(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;)LN4/Q; */
    public static Object G(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment) arg1).recyclerAssistant;
        return arg1;
    }

    /** H(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;)Landroid/view/View; */
    public static Object H(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment) arg1).scrollContainer;
        return arg1;
    }

    /** I(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;)LI2/f; */
    public static Object I(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment) arg1).getVm();
        return arg1;
    }

    /** J(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;LN4/Q;)V */
    public static void J(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment) arg1).recyclerAssistant = arg2;
        return;
    }

    /** K(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;LC5/c;Landroidx/recyclerview/widget/RecyclerView;)LN4/Q; */
    public static Object K(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment) arg1).Q(arg2, arg3);
        return arg1;
    }

    /** O(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;Landroid/view/View;)V */
    public static void O(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.h(arg1);
        return;
    }

    /** P(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;Landroid/view/View;)V */
    public static void P(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
                    arg2 = ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment) arg1).configurationHolder;
                    arg2 = ((api.C5.WeakHolder) arg2).a();
                    arg2 = bridge.Runtime.cast(arg2, api.I2.AddFilterRuleViewModel$a.class);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.I2.AddFilterRuleViewModel$a) arg2).getRuleType();
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg2 = null;
                case 3:
                    if (arg2 == null) { block = 8; continue; }
                case 4:
                    o0 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.c(arg1);
                    if (o0 == null) { block = 8; continue; }
                case 5:
                    o0 = ((api.androidx.navigation.NavController) o0).getPreviousBackStackEntry();
                    if (o0 == null) { block = 8; continue; }
                case 6:
                    o0 = ((api.androidx.navigation.NavBackStackEntry) o0).getSavedStateHandle();
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o1 = "filter_rule_added";
                    ((api.androidx.lifecycle.SavedStateHandle) o0).set(o1, arg2);
                case 8:
                    arg2 = ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment) arg1).getVm();
                    ((api.I2.AddFilterRuleViewModel) arg2).B();
                    api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.h(arg1);
                    return;
            }
        }
    }

    /** Q(LC5/c;Landroidx/recyclerview/widget/RecyclerView;)LN4/Q; */
    public static Object Q(Object self, Object configurationHolder, Object recyclerView) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        o0 = api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$h.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$h) o0).$init(configurationHolder, self);
        iA1 = 2;
        i1 = 0;
        o1 = null;
        configurationHolder = api.N4.LinearRecyclerPackager$K.d(recyclerView, o1, o0, iA1, o1);
        return configurationHolder;
    }

    /** x(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;Landroid/view/View;)V */
    public static void x(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment.P(arg1, arg2);
        return;
    }

    /** y(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;Landroid/view/View;)V */
    public static void y(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment.O(arg1, arg2);
        return;
    }

    /** z(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;LT2/k;)I */
    public static int z(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment) arg1).L(arg2);
        return iA0;
    }

    /** L(LT2/k;)I */
    public static int L(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$e.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 4; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 != i0) { block = 3; continue; }
                case 2:
                    iA1 = api.e.l.x0;
                    block = 5; continue;
                case 3:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 4:
                    iA1 = api.e.l.L0;
                case 5:
                    return iA1;
            }
        }
    }

    /** M(LT2/i;Landroid/content/Context;)Ljava/lang/String; */
    public static Object M(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.T2.RuleModifier$a ? 1 : 0);
                    o1 = "getString(...)";
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = api.e.l.F0;
                    arg1 = ((api.android.content.Context) arg2).getString(iA1);
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o1);
                    block = 10; continue;
                case 2:
                    i0 = (arg1 instanceof api.T2.RuleModifier$b ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i0 = api.e.l.G0;
                    arg1 = bridge.Runtime.cast(arg1, api.T2.RuleModifier$b.class);
                    arg1 = ((api.T2.RuleModifier$b) arg1).getAppName();
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                    arg1 = ((api.android.content.Context) arg2).getString(i0, arg1);
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o1);
                    block = 10; continue;
                case 4:
                    i0 = (arg1 instanceof api.T2.RuleModifier$c ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    iA1 = api.e.l.H0;
                    arg1 = ((api.android.content.Context) arg2).getString(iA1);
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o1);
                    block = 10; continue;
                case 6:
                    i0 = (arg1 instanceof api.T2.RuleModifier$d ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    iA1 = api.e.l.I0;
                    arg1 = ((api.android.content.Context) arg2).getString(iA1);
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o1);
                    block = 10; continue;
                case 8:
                    iA1 = (arg1 instanceof api.T2.RuleModifier$e ? 1 : 0);
                    if (iA1 == 0) { block = 11; continue; }
                case 9:
                    iA1 = api.e.l.J0;
                    arg1 = ((api.android.content.Context) arg2).getString(iA1);
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o1);
                case 10:
                    return arg1;
                case 11:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** N()LI2/f; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment) self).k;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.AddFilterRuleViewModel.class);
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.g(inflater, savedInstanceState);
        iA3 = api.e.g.L0;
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
                    o0 = ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment) self).editorView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment) self).editorListener;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).w(o1);
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment) self).editorView = o0;
                    ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment) self).headerTitle = o0;
                    ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment) self).scrollContainer = o0;
                    ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
                    return;
            }
        }
    }

    /** onPause()V */
    public static void onPause(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.fragment.app.Fragment) self).$parent$onPause();
        o0 = ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment) self).softInputModeAssistant;
        ((api.g5.SoftInputModeAssistant) o0).p();
        return;
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
        o0 = ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment) self).softInputModeAssistant;
        ((api.g5.SoftInputModeAssistant) o0).k();
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    ((api.Z4.NavigationTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
                    savedInstanceState = ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment) self).softInputModeAssistant;
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                    api.g5.SoftInputModeAssistant.r(savedInstanceState, o1, i0, o1);
                    iA2 = api.e.f.n1;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    if (savedInstanceState == null) { block = 2; continue; }
                case 1:
                    o0 = api.l2.a.$allocate();
                    ((api.l2.a) o0).$init(self);
                    ((api.android.view.View) savedInstanceState).setOnClickListener(o0);
                case 2:
                    iA2 = api.e.f.z9;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.android.widget.TextView.class);
                    ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment) self).headerTitle = savedInstanceState;
                    iA2 = api.e.f.l3;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment) self).editorView = savedInstanceState;
                    if (savedInstanceState == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment) self).editorListener;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) savedInstanceState).k(o0);
                case 4:
                    iA2 = api.e.f.x8;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment) self).scrollContainer = savedInstanceState;
                    iA2 = api.e.f.U7;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.androidx.recyclerview.widget.RecyclerView.class);
                    api.kotlin.jvm.internal.Intrinsics.d(savedInstanceState);
                    i0 = 0;
                    o0 = null;
                    o0 = new api.android.view.View[i0];
                    i2 = 2;
                    api.W4.ShadowExtensions$o.f(savedInstanceState, o0, o1, i2, o1);
                    i0 = api.e.f.u7;
                    o0 = ((api.android.view.View) view).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
                    i1 = api.e.f.L0;
                    view = ((api.android.view.View) view).findViewById(i1);
                    view = bridge.Runtime.cast(view, api.android.widget.Button.class);
                    ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment) self).button = view;
                    if (view == null) { block = 6; continue; }
                case 5:
                    o1 = api.l2.b.$allocate();
                    ((api.l2.b) o1).$init(self);
                    ((api.android.view.View) view).setOnClickListener(o1);
                case 6:
                    view = ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment) self).getVm();
                    o1 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o2 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    o1 = api.com.adguard.mobile.multikit.common.ui.extension.LifecycleOwnerExtensions.a(o1);
                    o2 = api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$g.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment$g) o2).$init(self, savedInstanceState, o0);
                    ((api.M5.UiStateViewModel) view).i(o1, o2);
                    view = ((api.com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment) self).getVm();
                    ((api.I2.AddFilterRuleViewModel) view).C();
                    return;
            }
        }
    }
}
