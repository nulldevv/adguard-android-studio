package lowered.com.adguard.android.ui.fragment.tv.user_rules;

/** TvAddUserRuleFragment.kt (com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment) */
public final class TvAddUserRuleFragment {
    /** Lcom/adguard/android/ui/fragment/tv/user_rules/TvAddUserRuleFragment$a; */
    public static Object o;
    /** Lm6/g; */
    public Object j;
    /** Lf4/e; */
    public Object softInputAssistant;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT; */
    public Object input;
    /** Landroid/widget/Button; */
    public Object createButton;
    /** Landroid/widget/Button; */
    public Object syntaxButton;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment$a) o0).$init(o1);
        api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment.o = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.G3.TvDialogFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment$e.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment$e) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment$f.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment$f) o2).$init(self);
        o3 = api.m6.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment$g.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment$g) o4).$init(o2);
        o2 = api.m6.h.b(o3, o4);
        o3 = api.b2.TvAddUserRuleViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment$h.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment$h) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment$i.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment$i) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment) self).j = o0;
        o0 = api.f4.TvSoftInputModeAssistant.$allocate();
        ((api.f4.TvSoftInputModeAssistant) o0).$init(self);
        ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment) self).softInputAssistant = o0;
        return;
    }

    /** r(Lcom/adguard/android/ui/fragment/tv/user_rules/TvAddUserRuleFragment;Lc2/a;Landroid/view/View;)V */
    public static void r(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment.x(arg1, arg2, arg3);
        return;
    }

    /** s(Lcom/adguard/android/ui/fragment/tv/user_rules/TvAddUserRuleFragment;Lc2/a;Landroid/view/View;)V */
    public static void s(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment.w(arg1, arg2, arg3);
        return;
    }

    /** t(Lcom/adguard/android/ui/fragment/tv/user_rules/TvAddUserRuleFragment;)Landroid/widget/Button; */
    public static Object t(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment) arg1).createButton;
        return arg1;
    }

    /** w(Lcom/adguard/android/ui/fragment/tv/user_rules/TvAddUserRuleFragment;Lc2/a;Landroid/view/View;)V */
    public static void w(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, arg3);
                    arg3 = "$userFilterType";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, arg3);
                    arg3 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment) arg1).getVm();
                    o0 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment) arg1).input;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).getTrimmedText();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    arg2 = ((api.b2.TvAddUserRuleViewModel) arg3).e(o0, arg2);
                    arg3 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment) arg1).input;
                    ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment) arg1).u(arg3, arg2);
                    return;
            }
        }
    }

    /** x(Lcom/adguard/android/ui/fragment/tv/user_rules/TvAddUserRuleFragment;Lc2/a;Landroid/view/View;)V */
    public static void x(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int iA2 = 0;
        arg3 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, arg3);
        arg3 = "$userFilterType";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, arg3);
        ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment) arg1).z();
        iA2 = api.e.e.f;
        o0 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o0).$init();
        o1 = "tv_about_user_rule_syntax_mode";
        ((api.android.os.Bundle) o0).putSerializable(o1, arg2);
        arg2 = api.m6.Unit.a;
        ((api.W3.NavigationFragment) arg1).h(iA2, o0);
        return;
    }

    /** y(Landroid/os/Bundle;)V */
    public static void y(Object self, Object bundle) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "user_rule";
                    i1 = 0;
                    o1 = null;
                    bundle = ((api.android.os.BaseBundle) bundle).getString(o0, o1);
                    o0 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment) self).input;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    api.kotlin.jvm.internal.Intrinsics.c(bundle);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).setText(bundle);
                case 2:
                    bundle = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment) self).getVm();
                    ((api.b2.TvAddUserRuleViewModel) bundle).f();
                    return;
            }
        }
    }

    /** z()V */
    public static void z(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment) self).getVm();
                    o1 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment) self).input;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o1).getTrimmedText();
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    o2 = "user_rule";
                    o1 = api.m6.Tuples$t.a(o2, o1);
                    o1 = new api.m6.Tuples$n[] {(api.m6.Tuples$n) o1};
                    o1 = api.androidx.core.os.BundleKt.bundleOf(o1);
                    ((api.b2.TvAddUserRuleViewModel) o0).i(o1);
                    return;
            }
        }
    }

    /** m()Landroid/view/View; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.f(inflater, savedInstanceState);
        iA3 = api.e.f.I;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0, iA2 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.f(view, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(view, savedInstanceState);
                    savedInstanceState = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    i0 = 0;
                    o0 = null;
                    if (savedInstanceState == null) { block = 2; continue; }
                case 1:
                    o1 = "tv_add_user_filter_mode";
                    savedInstanceState = ((api.android.os.Bundle) savedInstanceState).getSerializable(o1);
                    block = 3; continue;
                case 2:
                    savedInstanceState = o0;
                case 3:
                    i1 = (savedInstanceState instanceof api.c2.UserFilterType ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.c2.UserFilterType.class);
                    block = 6; continue;
                case 5:
                    savedInstanceState = o0;
                case 6:
                    if (savedInstanceState != null) { block = 8; continue; }
                case 7:
                    iA1 = 0;
                    view = null;
                    iA2 = 3;
                    api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.c(self, iA1, o0, iA2, o0);
                    return;
                case 8:
                    o1 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment) self).softInputAssistant;
                    i2 = api.e.e.q1;
                    o2 = ((api.android.view.View) view).findViewById(i2);
                    o3 = "findViewById(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o2, o3);
                    ((api.f4.TvSoftInputModeAssistant) o1).g(o2);
                    i1 = api.e.e.F0;
                    o1 = ((api.android.view.View) view).findViewById(i1);
                    o1 = bridge.Runtime.cast(o1, api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TVConstructLEIT.class);
                    ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment) self).input = o1;
                    i1 = api.e.e.f0;
                    o1 = ((api.android.view.View) view).findViewById(i1);
                    o1 = bridge.Runtime.cast(o1, api.android.widget.Button.class);
                    ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment) self).createButton = o1;
                    i1 = api.e.e.B1;
                    view = ((api.android.view.View) view).findViewById(i1);
                    view = bridge.Runtime.cast(view, api.android.widget.Button.class);
                    ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment) self).syntaxButton = view;
                    view = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment) self).createButton;
                    if (view == null) { block = 10; continue; }
                case 9:
                    o1 = api.M1.a.$allocate();
                    ((api.M1.a) o1).$init(self, savedInstanceState);
                    ((api.android.view.View) view).setOnClickListener(o1);
                case 10:
                    view = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment) self).syntaxButton;
                    if (view == null) { block = 12; continue; }
                case 11:
                    o1 = api.M1.b.$allocate();
                    ((api.M1.b) o1).$init(self, savedInstanceState);
                    ((api.android.view.View) view).setOnClickListener(o1);
                case 12:
                    view = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment) self).input;
                    if (view == null) { block = 14; continue; }
                case 13:
                    savedInstanceState = api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment$c.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment$c) savedInstanceState).$init(self);
                    api.T3.ConstructLEITExtensions.a(view, savedInstanceState);
                    savedInstanceState = api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment$d.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment$d) savedInstanceState).$init(view);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) view).setEndIconClickListener(savedInstanceState);
                case 14:
                    view = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment) self).getVm();
                    view = ((api.b2.TvAddUserRuleViewModel) view).getSavedInstanceState();
                    if (view == null) { block = 18; continue; }
                case 15:
                    ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment) self).y(view);
                    view = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment) self).syntaxButton;
                    if (view == null) { block = 17; continue; }
                case 16:
                    iA1 = ((api.android.view.View) view).requestFocus();
                    o0 = api.java.lang.Boolean.valueOf(iA1);
                case 17:
                    if (o0 != null) { block = 21; continue; }
                case 18:
                    view = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment) self).input;
                    if (view == null) { block = 21; continue; }
                case 19:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) view).getEditTextView();
                    if (o0 == null) { block = 21; continue; }
                case 20:
                    i4 = 3;
                    i5 = 0;
                    o5 = null;
                    l1 = 0L;
                    i3 = 0;
                    o3 = null;
                    api.T3.RequestFocusExtensions.e(o0, l1, i3, i4, o5);
                    view = api.m6.Unit.a;
                case 21:
                    return;
            }
        }
    }

    /** u(Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT;Lb2/d$a;)V */
    public static void u(Object self, Object input, Object addResult) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (input == null) { block = 9; continue; }
                case 1:
                    i0 = (addResult instanceof api.b2.TvAddUserRuleViewModel$a$b ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    ((api.G3.TvDialogFragment) self).n();
                    api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.g(self);
                    block = 9; continue;
                case 3:
                    i0 = (addResult instanceof api.b2.TvAddUserRuleViewModel$a$a ? 1 : 0);
                    if (i0 == 0) { block = 9; continue; }
                case 4:
                    addResult = bridge.Runtime.cast(addResult, api.b2.TvAddUserRuleViewModel$a$a.class);
                    addResult = ((api.b2.TvAddUserRuleViewModel$a$a) addResult).a();
                    o0 = api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment$b.a;
                    iA2 = ((api.java.lang.Enum) addResult).ordinal();
                    iA2 = ((int[]) o0)[iA2];
                    i0 = 1;
                    if (iA2 == i0) { block = 8; continue; }
                case 5:
                    i1 = 2;
                    if (iA2 == i1) { block = 7; continue; }
                case 6:
                    block = 9; continue;
                case 7:
                    iA2 = api.e.j.Q2;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) input).o(iA2, i0);
                    block = 9; continue;
                case 8:
                    iA2 = api.e.j.P2;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) input).o(iA2, i0);
                case 9:
                    return;
            }
        }
    }

    /** v()Lb2/d; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment) self).j;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.b2.TvAddUserRuleViewModel.class);
        return o0;
    }
}
