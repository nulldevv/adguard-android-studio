package lowered.com.adguard.android.ui.fragment.tv.user_rules;

/** TvRemoveUserRuleFragment.kt (com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment) */
public final class TvRemoveUserRuleFragment {
    /** Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment$a; */
    public static Object m;
    /** Lm6/g; */
    public Object j;
    /** LL3/o; */
    public Object recyclerAssistant;
    /** Landroid/widget/Button; */
    public Object closeButton;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$a) o0).$init(o1);
        api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment.m = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.G3.TvDialogFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$f.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$f) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$g.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$g) o2).$init(self);
        o3 = api.m6.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$h.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$h) o4).$init(o2);
        o2 = api.m6.h.b(o3, o4);
        o3 = api.b2.TvRemoveUserRuleViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$i.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$i) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$j.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$j) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment) self).j = o0;
        return;
    }

    /** r(Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment;Landroid/view/View;)V */
    public static void r(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment.y(arg1, arg2);
        return;
    }

    /** s(Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment;)V */
    public static void s(Object arg1) throws Throwable {
        ((api.G3.TvDialogFragment) arg1).n();
        return;
    }

    /** t(Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment;)LL3/o; */
    public static Object t(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment) arg1).recyclerAssistant;
        return arg1;
    }

    /** u(Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment;)Lb2/C; */
    public static Object u(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment) arg1).getVm();
        return arg1;
    }

    /** v(Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment;LL3/o;)V */
    public static void v(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment) arg1).recyclerAssistant = arg2;
        return;
    }

    /** w(Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment;Landroid/view/View;Ly4/b;Lc2/a;)LL3/o; */
    public static Object w(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment) arg1).z(arg2, arg3, arg4);
        return arg1;
    }

    /** y(Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment;Landroid/view/View;)V */
    public static void y(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
        ((api.G3.TvDialogFragment) arg1).n();
        return;
    }

    /** m()Landroid/view/View; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment) self).closeButton;
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.f(inflater, savedInstanceState);
        iA3 = api.e.f.e0;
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
        ((api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment) self).recyclerAssistant = o0;
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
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
                    o1 = "tv_remove_user_filter_mode";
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
                    i0 = api.e.e.V;
                    o0 = ((api.android.view.View) view).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.Button.class);
                    o1 = api.M1.c.$allocate();
                    ((api.M1.c) o1).$init(self);
                    ((api.android.view.View) o0).setOnClickListener(o1);
                    ((api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment) self).closeButton = o0;
                    o0 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment) self).getVm();
                    o0 = ((api.b2.TvRemoveUserRuleViewModel) o0).d();
                    o1 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o2 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    o2 = api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$c.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$c) o2).$init(self, view, savedInstanceState);
                    view = api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$d.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$d) view).$init(o2);
                    ((api.c4.RealTimeLiveData) o0).observe(o1, view);
                    view = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment) self).getVm();
                    ((api.b2.TvRemoveUserRuleViewModel) view).e(savedInstanceState);
                    return;
            }
        }
    }

    /** x()Lb2/C; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment) self).j;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.b2.TvRemoveUserRuleViewModel.class);
        return o0;
    }

    /** z(Landroid/view/View;Ly4/b;Lc2/a;)LL3/o; */
    public static Object z(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0, iA3 = 0;
        i0 = api.e.e.m1;
        arg1 = ((api.android.view.View) arg1).findViewById(i0);
        o0 = "findViewById(...)";
        api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.recyclerview.widget.RecyclerView.class);
        o0 = api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$e.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$e) o0).$init(self, arg2, arg3);
        iA2 = 2;
        iA3 = 0;
        arg3 = null;
        arg1 = api.L3.LinearRecyclerPackager$l.b(arg1, arg3, o0, iA2, arg3);
        return arg1;
    }
}
