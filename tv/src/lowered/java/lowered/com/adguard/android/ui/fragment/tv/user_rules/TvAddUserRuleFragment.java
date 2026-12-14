package lowered.com.adguard.android.ui.fragment.tv.user_rules;

/** com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment */
public final class TvAddUserRuleFragment {
    /** Lcom/adguard/android/ui/fragment/tv/user_rules/TvAddUserRuleFragment$a; */
    public static Object o;
    /** Lm6/g; */
    public Object j;
    /** Lf4/e; */
    public Object k;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT; */
    public Object l;
    /** Landroid/widget/Button; */
    public Object m;
    /** Landroid/widget/Button; */
    public Object n;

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
        ((api.G3.b) self).$init();
        o0 = api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment$e.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment$e) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment$f.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment$f) o2).$init(self);
        o3 = api.m6.k.NONE;
        o4 = api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment$g.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment$g) o4).$init(o2);
        o2 = api.m6.h.b(o3, o4);
        o3 = api.b2.d.class;
        o3 = api.kotlin.jvm.internal.G.b(o3);
        o4 = api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment$h.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment$h) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment$i.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment$i) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment) self).j = o0;
        o0 = api.f4.e.$allocate();
        ((api.f4.e) o0).$init(self);
        ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment) self).k = o0;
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
        arg1 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment) arg1).m;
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
                    api.kotlin.jvm.internal.p.f(arg1, arg3);
                    arg3 = "$userFilterType";
                    api.kotlin.jvm.internal.p.f(arg2, arg3);
                    arg3 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment) arg1).v();
                    o0 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment) arg1).l;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).getTrimmedText();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    arg2 = ((api.b2.d) arg3).e(o0, arg2);
                    arg3 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment) arg1).l;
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
        api.kotlin.jvm.internal.p.f(arg1, arg3);
        arg3 = "$userFilterType";
        api.kotlin.jvm.internal.p.f(arg2, arg3);
        ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment) arg1).z();
        iA2 = api.e.e.f;
        o0 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o0).$init();
        o1 = "tv_about_user_rule_syntax_mode";
        ((api.android.os.Bundle) o0).putSerializable(o1, arg2);
        arg2 = api.m6.E.a;
        ((api.W3.e) arg1).h(iA2, o0);
        return;
    }

    /** y(Landroid/os/Bundle;)V */
    public static void y(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "user_rule";
                    i1 = 0;
                    o1 = null;
                    arg1 = ((api.android.os.BaseBundle) arg1).getString(o0, o1);
                    o0 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment) self).l;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    api.kotlin.jvm.internal.p.c(arg1);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).setText(arg1);
                case 2:
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment) self).v();
                    ((api.b2.d) arg1).f();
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
                    o0 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment) self).v();
                    o1 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment) self).l;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o1).getTrimmedText();
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    o2 = "user_rule";
                    o1 = api.m6.t.a(o2, o1);
                    o1 = new api.m6.n[] {(api.m6.n) o1};
                    o1 = api.androidx.core.os.BundleKt.bundleOf(o1);
                    ((api.b2.d) o0).i(o1);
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
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        arg3 = "inflater";
        api.kotlin.jvm.internal.p.f(arg1, arg3);
        iA3 = api.e.f.I;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
        return arg1;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0, iA2 = 0;
        long l1 = 0L;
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
                    o1 = "tv_add_user_filter_mode";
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
                    o1 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment) self).k;
                    i2 = api.e.e.q1;
                    o2 = ((api.android.view.View) arg1).findViewById(i2);
                    o3 = "findViewById(...)";
                    api.kotlin.jvm.internal.p.e(o2, o3);
                    ((api.f4.e) o1).g(o2);
                    i1 = api.e.e.F0;
                    o1 = ((api.android.view.View) arg1).findViewById(i1);
                    o1 = bridge.Runtime.cast(o1, api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TVConstructLEIT.class);
                    ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment) self).l = o1;
                    i1 = api.e.e.f0;
                    o1 = ((api.android.view.View) arg1).findViewById(i1);
                    o1 = bridge.Runtime.cast(o1, api.android.widget.Button.class);
                    ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment) self).m = o1;
                    i1 = api.e.e.B1;
                    arg1 = ((api.android.view.View) arg1).findViewById(i1);
                    arg1 = bridge.Runtime.cast(arg1, api.android.widget.Button.class);
                    ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment) self).n = arg1;
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment) self).m;
                    if (arg1 == null) { block = 10; continue; }
                case 9:
                    o1 = api.M1.a.$allocate();
                    ((api.M1.a) o1).$init(self, arg2);
                    ((api.android.view.View) arg1).setOnClickListener(o1);
                case 10:
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment) self).n;
                    if (arg1 == null) { block = 12; continue; }
                case 11:
                    o1 = api.M1.b.$allocate();
                    ((api.M1.b) o1).$init(self, arg2);
                    ((api.android.view.View) arg1).setOnClickListener(o1);
                case 12:
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment) self).l;
                    if (arg1 == null) { block = 14; continue; }
                case 13:
                    arg2 = api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment$c.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment$c) arg2).$init(self);
                    api.T3.b.a(arg1, arg2);
                    arg2 = api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment$d.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment$d) arg2).$init(arg1);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg1).setEndIconClickListener(arg2);
                case 14:
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment) self).v();
                    arg1 = ((api.b2.d) arg1).g();
                    if (arg1 == null) { block = 18; continue; }
                case 15:
                    ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment) self).y(arg1);
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment) self).n;
                    if (arg1 == null) { block = 17; continue; }
                case 16:
                    iA1 = ((api.android.view.View) arg1).requestFocus();
                    o0 = api.java.lang.Boolean.valueOf(iA1);
                case 17:
                    if (o0 != null) { block = 21; continue; }
                case 18:
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment) self).l;
                    if (arg1 == null) { block = 21; continue; }
                case 19:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg1).getEditTextView();
                    if (o0 == null) { block = 21; continue; }
                case 20:
                    i4 = 3;
                    i5 = 0;
                    o5 = null;
                    l1 = 0L;
                    i3 = 0;
                    o3 = null;
                    api.T3.j.e(o0, l1, i3, i4, o5);
                    arg1 = api.m6.E.a;
                case 21:
                    return;
            }
        }
    }

    /** u(Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT;Lb2/d$a;)V */
    public static void u(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 9; continue; }
                case 1:
                    i0 = (arg2 instanceof api.b2.d$a$b ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    ((api.G3.b) self).n();
                    api.com.adguard.mobile.multikit.common.ui.extension.f.g(self);
                    block = 9; continue;
                case 3:
                    i0 = (arg2 instanceof api.b2.d$a$a ? 1 : 0);
                    if (i0 == 0) { block = 9; continue; }
                case 4:
                    arg2 = bridge.Runtime.cast(arg2, api.b2.d$a$a.class);
                    arg2 = ((api.b2.d$a$a) arg2).a();
                    o0 = api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment$b.a;
                    iA2 = ((api.java.lang.Enum) arg2).ordinal();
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
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg1).o(iA2, i0);
                    block = 9; continue;
                case 8:
                    iA2 = api.e.j.P2;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg1).o(iA2, i0);
                case 9:
                    return;
            }
        }
    }

    /** v()Lb2/d; */
    public static Object v(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAddUserRuleFragment) self).j;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.b2.d.class);
        return o0;
    }
}
