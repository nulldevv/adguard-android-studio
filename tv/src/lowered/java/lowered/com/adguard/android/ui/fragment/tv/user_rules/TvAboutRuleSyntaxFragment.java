package lowered.com.adguard.android.ui.fragment.tv.user_rules;

/** com.adguard.android.ui.fragment.tv.user_rules.TvAboutRuleSyntaxFragment */
public final class TvAboutRuleSyntaxFragment {
    /** Lcom/adguard/android/ui/fragment/tv/user_rules/TvAboutRuleSyntaxFragment$a; */
    public static Object k;
    /** Lm6/g; */
    public Object j;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.tv.user_rules.TvAboutRuleSyntaxFragment$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAboutRuleSyntaxFragment$a) o0).$init(o1);
        api.com.adguard.android.ui.fragment.tv.user_rules.TvAboutRuleSyntaxFragment.k = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.G3.b) self).$init();
        o0 = api.y2.d.a;
        o0 = api.com.adguard.android.ui.fragment.tv.user_rules.TvAboutRuleSyntaxFragment$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAboutRuleSyntaxFragment$c) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAboutRuleSyntaxFragment) self).j = o0;
        return;
    }

    /** r()Ls1/h; */
    public static Object r(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAboutRuleSyntaxFragment) self).j;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.s1.h.class);
        return o0;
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
        iA3 = api.e.f.G;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
        return arg1;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i0 = 0, i1 = 0, i6 = 0, i7 = 0, i8 = 0, iA1 = 0, iA2 = 0;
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
                    o1 = "tv_about_user_rule_syntax_mode";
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
                    i0 = api.e.e.F1;
                    o0 = ((api.android.view.View) arg1).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.TextView.class);
                    o1 = api.com.adguard.android.ui.fragment.tv.user_rules.TvAboutRuleSyntaxFragment$b.a;
                    iA2 = ((api.java.lang.Enum) arg2).ordinal();
                    iA2 = ((int[]) o1)[iA2];
                    i1 = 1;
                    o2 = "findViewById(...)";
                    if (iA2 == i1) { block = 12; continue; }
                case 9:
                    i1 = 2;
                    if (iA2 == i1) { block = 11; continue; }
                case 10:
                    block = 13; continue;
                case 11:
                    arg2 = ((api.android.view.View) arg1).getContext();
                    i1 = api.e.j.K2;
                    arg2 = ((api.android.content.Context) arg2).getString(i1);
                    ((api.android.widget.TextView) o0).setText(arg2);
                    o3 = api.c4.g.a;
                    iA2 = api.e.e.h1;
                    arg1 = ((api.android.view.View) arg1).findViewById(iA2);
                    api.kotlin.jvm.internal.p.e(arg1, o2);
                    o4 = arg1;
                    o4 = bridge.Runtime.cast(o4, api.android.widget.ImageView.class);
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAboutRuleSyntaxFragment) self).r();
                    o5 = ((api.s1.h) arg1).A();
                    i7 = 4;
                    i8 = 0;
                    o8 = null;
                    i6 = 0;
                    o6 = null;
                    api.c4.g.d(o3, o4, o5, i6, i7, o8);
                    block = 13; continue;
                case 12:
                    arg2 = ((api.android.view.View) arg1).getContext();
                    i1 = api.e.j.O2;
                    arg2 = ((api.android.content.Context) arg2).getString(i1);
                    ((api.android.widget.TextView) o0).setText(arg2);
                    o3 = api.c4.g.a;
                    iA2 = api.e.e.h1;
                    arg1 = ((api.android.view.View) arg1).findViewById(iA2);
                    api.kotlin.jvm.internal.p.e(arg1, o2);
                    o4 = arg1;
                    o4 = bridge.Runtime.cast(o4, api.android.widget.ImageView.class);
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAboutRuleSyntaxFragment) self).r();
                    o5 = ((api.s1.h) arg1).a();
                    i7 = 4;
                    i8 = 0;
                    o8 = null;
                    i6 = 0;
                    o6 = null;
                    api.c4.g.d(o3, o4, o5, i6, i7, o8);
                case 13:
                    return;
            }
        }
    }
}
