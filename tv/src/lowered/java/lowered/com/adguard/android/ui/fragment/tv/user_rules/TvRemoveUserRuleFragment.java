package lowered.com.adguard.android.ui.fragment.tv.user_rules;

/** com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment */
public final class TvRemoveUserRuleFragment {
    /** Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment$a; */
    public static Object m;
    /** Lm6/g; */
    public Object j;
    /** LL3/o; */
    public Object k;
    /** Landroid/widget/Button; */
    public Object l;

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
        ((api.G3.b) self).$init();
        o0 = api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$f.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$f) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$g.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$g) o2).$init(self);
        o3 = api.m6.k.NONE;
        o4 = api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$h.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$h) o4).$init(o2);
        o2 = api.m6.h.b(o3, o4);
        o3 = api.b2.C.class;
        o3 = api.kotlin.jvm.internal.G.b(o3);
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
        ((api.G3.b) arg1).n();
        return;
    }

    /** t(Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment;)LL3/o; */
    public static Object t(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment) arg1).k;
        return arg1;
    }

    /** u(Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment;)Lb2/C; */
    public static Object u(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment) arg1).x();
        return arg1;
    }

    /** v(Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment;LL3/o;)V */
    public static void v(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment) arg1).k = arg2;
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
        api.kotlin.jvm.internal.p.f(arg1, arg2);
        ((api.G3.b) arg1).n();
        return;
    }

    /** m()Landroid/view/View; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment) self).l;
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        arg3 = "inflater";
        api.kotlin.jvm.internal.p.f(arg1, arg3);
        iA3 = api.e.f.e0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
        return arg1;
    }

    /** onDestroyView()V */
    public static void onDestroyView(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
        i0 = 0;
        o0 = null;
        ((api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment) self).k = o0;
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(arg1, arg2);
                    arg2 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    i0 = 0;
                    o0 = null;
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    o1 = "tv_remove_user_filter_mode";
                    arg2 = ((api.android.os.Bundle) arg2).getSerializable(o1);
                    block = 3; continue;
                case 2:
                    arg2 = o0;
                case 3:
                    i1 = (arg2 instanceof api.c2.a ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    arg2 = bridge.Runtime.cast(arg2, api.c2.a.class);
                    block = 6; continue;
                case 5:
                    arg2 = o0;
                case 6:
                    if (arg2 != null) { block = 8; continue; }
                case 7:
                    iA1 = 0;
                    arg1 = null;
                    iA2 = 3;
                    api.com.adguard.mobile.multikit.common.ui.extension.f.c(self, iA1, o0, iA2, o0);
                    return;
                case 8:
                    i0 = api.e.e.V;
                    o0 = ((api.android.view.View) arg1).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.Button.class);
                    o1 = api.M1.c.$allocate();
                    ((api.M1.c) o1).$init(self);
                    ((api.android.view.View) o0).setOnClickListener(o1);
                    ((api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment) self).l = o0;
                    o0 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment) self).x();
                    o0 = ((api.b2.C) o0).d();
                    o1 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o2 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.p.e(o1, o2);
                    o2 = api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$c.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$c) o2).$init(self, arg1, arg2);
                    arg1 = api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$d.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$d) arg1).$init(o2);
                    ((api.c4.h) o0).observe(o1, arg1);
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment) self).x();
                    ((api.b2.C) arg1).e(arg2);
                    return;
            }
        }
    }

    /** x()Lb2/C; */
    public static Object x(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment) self).j;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.b2.C.class);
        return o0;
    }

    /** z(Landroid/view/View;Ly4/b;Lc2/a;)LL3/o; */
    public static Object z(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0, iA3 = 0;
        i0 = api.e.e.m1;
        arg1 = ((api.android.view.View) arg1).findViewById(i0);
        o0 = "findViewById(...)";
        api.kotlin.jvm.internal.p.e(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.recyclerview.widget.RecyclerView.class);
        o0 = api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$e.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$e) o0).$init(self, arg2, arg3);
        iA2 = 2;
        iA3 = 0;
        arg3 = null;
        arg1 = api.L3.l.b(arg1, arg3, o0, iA2, arg3);
        return arg1;
    }
}
