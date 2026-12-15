package lowered.com.adguard.android.ui.fragment.tv.user_rules;

/** TvUserRulesFragment.kt (com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment) */
public final class TvUserRulesFragment {
    /** Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment$b; */
    public static Object q;
    /** Lm6/g; */
    public Object j;
    /** LL3/o; */
    public Object recyclerAssistant;
    /** Landroid/widget/Button; */
    public Object syntaxButton;
    /** Landroid/widget/Button; */
    public Object deleteButton;
    /** Landroid/widget/TextView; */
    public Object title;
    /** Lc2/a; */
    public Object userFilterType;
    /** Landroidx/recyclerview/widget/RecyclerView; */
    public Object recycler;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment$b) o0).$init(o1);
        api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment.q = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.G3.TvDialogFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment$g.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment$g) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment$h.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment$h) o2).$init(self);
        o3 = api.m6.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment$i.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment$i) o4).$init(o2);
        o2 = api.m6.h.b(o3, o4);
        o3 = api.b2.TvUserRulesViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment$j.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment$j) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment$k.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment$k) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment) self).j = o0;
        return;
    }

    /** A(Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;LL3/o;)V */
    public static void A(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment) arg1).recyclerAssistant = arg2;
        return;
    }

    /** B(Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;Landroid/view/View;Ly4/b;)LL3/o; */
    public static Object B(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment) arg1).G(arg2, arg3);
        return arg1;
    }

    /** E(Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;Landroid/view/View;)V */
    public static void E(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA1 = 0;
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
        iA1 = api.e.e.n;
        o0 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o0).$init();
        o1 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment) arg1).userFilterType;
        o2 = "tv_remove_user_filter_mode";
        ((api.android.os.Bundle) o0).putSerializable(o2, o1);
        o1 = api.m6.Unit.a;
        ((api.W3.NavigationFragment) arg1).h(iA1, o0);
        return;
    }

    /** F(Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;Landroid/view/View;)V */
    public static void F(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA1 = 0;
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
        iA1 = api.e.e.l;
        o0 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o0).$init();
        o1 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment) arg1).userFilterType;
        o2 = "tv_about_user_rule_syntax_mode";
        ((api.android.os.Bundle) o0).putSerializable(o2, o1);
        o1 = api.m6.Unit.a;
        ((api.W3.NavigationFragment) arg1).h(iA1, o0);
        return;
    }

    /** r(Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;Landroid/view/View;)V */
    public static void r(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment.E(arg1, arg2);
        return;
    }

    /** s(Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;Landroid/view/View;)V */
    public static void s(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment.F(arg1, arg2);
        return;
    }

    /** t(Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;)Landroid/widget/Button; */
    public static Object t(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment) arg1).deleteButton;
        return arg1;
    }

    /** u(Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;)LL3/o; */
    public static Object u(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment) arg1).recyclerAssistant;
        return arg1;
    }

    /** v(Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;)Landroid/widget/TextView; */
    public static Object v(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment) arg1).title;
        return arg1;
    }

    /** w(Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;)Lc2/a; */
    public static Object w(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment) arg1).userFilterType;
        return arg1;
    }

    /** x(Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;Lb2/G$a;)I */
    public static int x(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment) arg1).C(arg2);
        return iA0;
    }

    /** y(Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;)Lb2/G; */
    public static Object y(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment) arg1).getVm();
        return arg1;
    }

    /** z(Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;ILandroid/os/Bundle;)V */
    public static void z(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.W3.NavigationFragment) arg1).h(arg2, arg3);
        return;
    }

    /** C(Lb2/G$a;)I */
    public static int C(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.b2.TvUserRulesViewModel$a$b ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = api.e.j.p4;
                    block = 4; continue;
                case 2:
                    iA1 = (arg1 instanceof api.b2.TvUserRulesViewModel$a$a ? 1 : 0);
                    if (iA1 == 0) { block = 5; continue; }
                case 3:
                    iA1 = api.e.j.n3;
                case 4:
                    return iA1;
                case 5:
                    arg1 = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** D()Lb2/G; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment) self).j;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.b2.TvUserRulesViewModel.class);
        return o0;
    }

    /** G(Landroid/view/View;Ly4/b;)LL3/o; */
    public static Object G(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        i0 = api.e.e.m1;
        arg1 = ((api.android.view.View) arg1).findViewById(i0);
        o0 = "findViewById(...)";
        api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.recyclerview.widget.RecyclerView.class);
        o0 = api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment$f.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment$f) o0).$init(self, arg2);
        iA2 = 2;
        i1 = 0;
        o1 = null;
        arg1 = api.L3.LinearRecyclerPackager$l.b(arg1, o1, o0, iA2, o1);
        return arg1;
    }

    /** m()Landroid/view/View; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment) self).recycler;
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.f(inflater, savedInstanceState);
        iA3 = api.e.f.l0;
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
        ((api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment) self).recyclerAssistant = o0;
        return;
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
                    o0 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o2 = "tv_user_filter_mode";
                    o0 = ((api.android.os.Bundle) o0).getSerializable(o2);
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    i2 = (o0 instanceof api.c2.UserFilterType ? 1 : 0);
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    o0 = bridge.Runtime.cast(o0, api.c2.UserFilterType.class);
                    block = 6; continue;
                case 5:
                    o0 = o1;
                case 6:
                    ((api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment) self).userFilterType = o0;
                    o0 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment) self).getVm();
                    o2 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment) self).userFilterType;
                    if (o2 != null) { block = 8; continue; }
                case 7:
                    i0 = 0;
                    o0 = null;
                    i2 = 3;
                    api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.c(self, i0, o1, i2, o1);
                    return;
                case 8:
                    ((api.b2.TvUserRulesViewModel) o0).e(o2);
                    return;
            }
        }
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.f(view, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(view, savedInstanceState);
                    iA2 = api.e.e.B1;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.android.widget.Button.class);
                    ((api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment) self).syntaxButton = savedInstanceState;
                    iA2 = api.e.e.k0;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.android.widget.Button.class);
                    ((api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment) self).deleteButton = savedInstanceState;
                    iA2 = api.e.e.m1;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.androidx.recyclerview.widget.RecyclerView.class);
                    ((api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment) self).recycler = savedInstanceState;
                    iA2 = api.e.e.F1;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.android.widget.TextView.class);
                    ((api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment) self).title = savedInstanceState;
                    savedInstanceState = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment) self).getVm();
                    savedInstanceState = ((api.b2.TvUserRulesViewModel) savedInstanceState).d();
                    o0 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o1 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    o1 = api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment$d.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment$d) o1).$init(self, view);
                    view = api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment$e.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment$e) view).$init(o1);
                    ((api.c4.RealTimeLiveData) savedInstanceState).observe(o0, view);
                    view = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment) self).deleteButton;
                    if (view == null) { block = 2; continue; }
                case 1:
                    savedInstanceState = api.M1.e.$allocate();
                    ((api.M1.e) savedInstanceState).$init(self);
                    ((api.android.view.View) view).setOnClickListener(savedInstanceState);
                case 2:
                    view = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment) self).syntaxButton;
                    if (view == null) { block = 4; continue; }
                case 3:
                    savedInstanceState = api.M1.f.$allocate();
                    ((api.M1.f) savedInstanceState).$init(self);
                    ((api.android.view.View) view).setOnClickListener(savedInstanceState);
                case 4:
                    return;
            }
        }
    }
}
