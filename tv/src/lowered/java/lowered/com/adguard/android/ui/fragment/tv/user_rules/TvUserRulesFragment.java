package lowered.com.adguard.android.ui.fragment.tv.user_rules;

/** com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment */
public final class TvUserRulesFragment {
    /** Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment$b; */
    public static Object q;
    /** Lm6/g; */
    public Object j;
    /** LL3/o; */
    public Object k;
    /** Landroid/widget/Button; */
    public Object l;
    /** Landroid/widget/Button; */
    public Object m;
    /** Landroid/widget/TextView; */
    public Object n;
    /** Lc2/a; */
    public Object o;
    /** Landroidx/recyclerview/widget/RecyclerView; */
    public Object p;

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
        ((api.G3.b) self).$init();
        o0 = api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment$g.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment$g) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment$h.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment$h) o2).$init(self);
        o3 = api.m6.k.NONE;
        o4 = api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment$i.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment$i) o4).$init(o2);
        o2 = api.m6.h.b(o3, o4);
        o3 = api.b2.G.class;
        o3 = api.kotlin.jvm.internal.G.b(o3);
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
        ((api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment) arg1).k = arg2;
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
        api.kotlin.jvm.internal.p.f(arg1, arg2);
        iA1 = api.e.e.n;
        o0 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o0).$init();
        o1 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment) arg1).o;
        o2 = "tv_remove_user_filter_mode";
        ((api.android.os.Bundle) o0).putSerializable(o2, o1);
        o1 = api.m6.E.a;
        ((api.W3.e) arg1).h(iA1, o0);
        return;
    }

    /** F(Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;Landroid/view/View;)V */
    public static void F(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA1 = 0;
        arg2 = "this$0";
        api.kotlin.jvm.internal.p.f(arg1, arg2);
        iA1 = api.e.e.l;
        o0 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o0).$init();
        o1 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment) arg1).o;
        o2 = "tv_about_user_rule_syntax_mode";
        ((api.android.os.Bundle) o0).putSerializable(o2, o1);
        o1 = api.m6.E.a;
        ((api.W3.e) arg1).h(iA1, o0);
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
        arg1 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment) arg1).m;
        return arg1;
    }

    /** u(Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;)LL3/o; */
    public static Object u(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment) arg1).k;
        return arg1;
    }

    /** v(Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;)Landroid/widget/TextView; */
    public static Object v(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment) arg1).n;
        return arg1;
    }

    /** w(Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;)Lc2/a; */
    public static Object w(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment) arg1).o;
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
        arg1 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment) arg1).D();
        return arg1;
    }

    /** z(Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;ILandroid/os/Bundle;)V */
    public static void z(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.W3.e) arg1).h(arg2, arg3);
        return;
    }

    /** C(Lb2/G$a;)I */
    public static int C(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.b2.G$a$b ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = api.e.j.p4;
                    block = 4; continue;
                case 2:
                    iA1 = (arg1 instanceof api.b2.G$a$a ? 1 : 0);
                    if (iA1 == 0) { block = 5; continue; }
                case 3:
                    iA1 = api.e.j.n3;
                case 4:
                    return iA1;
                case 5:
                    arg1 = api.m6.l.$allocate();
                    ((api.m6.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** D()Lb2/G; */
    public static Object D(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment) self).j;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.b2.G.class);
        return o0;
    }

    /** G(Landroid/view/View;Ly4/b;)LL3/o; */
    public static Object G(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        i0 = api.e.e.m1;
        arg1 = ((api.android.view.View) arg1).findViewById(i0);
        o0 = "findViewById(...)";
        api.kotlin.jvm.internal.p.e(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.recyclerview.widget.RecyclerView.class);
        o0 = api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment$f.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment$f) o0).$init(self, arg2);
        iA2 = 2;
        i1 = 0;
        o1 = null;
        arg1 = api.L3.l.b(arg1, o1, o0, iA2, o1);
        return arg1;
    }

    /** m()Landroid/view/View; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment) self).p;
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        arg3 = "inflater";
        api.kotlin.jvm.internal.p.f(arg1, arg3);
        iA3 = api.e.f.l0;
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
        ((api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment) self).k = o0;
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
                    i2 = (o0 instanceof api.c2.a ? 1 : 0);
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    o0 = bridge.Runtime.cast(o0, api.c2.a.class);
                    block = 6; continue;
                case 5:
                    o0 = o1;
                case 6:
                    ((api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment) self).o = o0;
                    o0 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment) self).D();
                    o2 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment) self).o;
                    if (o2 != null) { block = 8; continue; }
                case 7:
                    i0 = 0;
                    o0 = null;
                    i2 = 3;
                    api.com.adguard.mobile.multikit.common.ui.extension.f.c(self, i0, o1, i2, o1);
                    return;
                case 8:
                    ((api.b2.G) o0).e(o2);
                    return;
            }
        }
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(arg1, arg2);
                    iA2 = api.e.e.B1;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    arg2 = bridge.Runtime.cast(arg2, api.android.widget.Button.class);
                    ((api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment) self).l = arg2;
                    iA2 = api.e.e.k0;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    arg2 = bridge.Runtime.cast(arg2, api.android.widget.Button.class);
                    ((api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment) self).m = arg2;
                    iA2 = api.e.e.m1;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    arg2 = bridge.Runtime.cast(arg2, api.androidx.recyclerview.widget.RecyclerView.class);
                    ((api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment) self).p = arg2;
                    iA2 = api.e.e.F1;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    arg2 = bridge.Runtime.cast(arg2, api.android.widget.TextView.class);
                    ((api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment) self).n = arg2;
                    arg2 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment) self).D();
                    arg2 = ((api.b2.G) arg2).d();
                    o0 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o1 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.p.e(o0, o1);
                    o1 = api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment$d.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment$d) o1).$init(self, arg1);
                    arg1 = api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment$e.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment$e) arg1).$init(o1);
                    ((api.c4.h) arg2).observe(o0, arg1);
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment) self).m;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg2 = api.M1.e.$allocate();
                    ((api.M1.e) arg2).$init(self);
                    ((api.android.view.View) arg1).setOnClickListener(arg2);
                case 2:
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment) self).l;
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    arg2 = api.M1.f.$allocate();
                    ((api.M1.f) arg2).$init(self);
                    ((api.android.view.View) arg1).setOnClickListener(arg2);
                case 4:
                    return;
            }
        }
    }
}
