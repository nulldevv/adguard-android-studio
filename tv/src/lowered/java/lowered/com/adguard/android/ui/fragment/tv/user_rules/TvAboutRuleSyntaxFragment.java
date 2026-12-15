package lowered.com.adguard.android.ui.fragment.tv.user_rules;

/** TvAboutRuleSyntaxFragment.kt (com.adguard.android.ui.fragment.tv.user_rules.TvAboutRuleSyntaxFragment) */
public final class TvAboutRuleSyntaxFragment {
    /** Lcom/adguard/android/ui/fragment/tv/user_rules/TvAboutRuleSyntaxFragment$a; */
    public static Object k;
    /** Lm6/g; */
    public Object links;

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
        ((api.G3.TvDialogFragment) self).$init();
        o0 = api.y2.d.a;
        o0 = api.com.adguard.android.ui.fragment.tv.user_rules.TvAboutRuleSyntaxFragment$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAboutRuleSyntaxFragment$c) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAboutRuleSyntaxFragment) self).links = o0;
        return;
    }

    /** r()Ls1/h; */
    public static Object getLinks(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAboutRuleSyntaxFragment) self).links;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.s1.Links.class);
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
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.f(inflater, savedInstanceState);
        iA3 = api.e.f.G;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i0 = 0, i1 = 0, i6 = 0, i7 = 0, i8 = 0, iA1 = 0, iA2 = 0;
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
                    o1 = "tv_about_user_rule_syntax_mode";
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
                    i0 = api.e.e.F1;
                    o0 = ((api.android.view.View) view).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.TextView.class);
                    o1 = api.com.adguard.android.ui.fragment.tv.user_rules.TvAboutRuleSyntaxFragment$b.a;
                    iA2 = ((api.java.lang.Enum) savedInstanceState).ordinal();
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
                    savedInstanceState = ((api.android.view.View) view).getContext();
                    i1 = api.e.j.K2;
                    savedInstanceState = ((api.android.content.Context) savedInstanceState).getString(i1);
                    ((api.android.widget.TextView) o0).setText(savedInstanceState);
                    o3 = api.c4.QRCodeGenerator.a;
                    iA2 = api.e.e.h1;
                    view = ((api.android.view.View) view).findViewById(iA2);
                    api.kotlin.jvm.internal.Intrinsics.e(view, o2);
                    o4 = view;
                    o4 = bridge.Runtime.cast(o4, api.android.widget.ImageView.class);
                    view = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAboutRuleSyntaxFragment) self).getLinks();
                    o5 = ((api.s1.Links) view).A();
                    i7 = 4;
                    i8 = 0;
                    o8 = null;
                    i6 = 0;
                    o6 = null;
                    api.c4.QRCodeGenerator.d(o3, o4, o5, i6, i7, o8);
                    block = 13; continue;
                case 12:
                    savedInstanceState = ((api.android.view.View) view).getContext();
                    i1 = api.e.j.O2;
                    savedInstanceState = ((api.android.content.Context) savedInstanceState).getString(i1);
                    ((api.android.widget.TextView) o0).setText(savedInstanceState);
                    o3 = api.c4.QRCodeGenerator.a;
                    iA2 = api.e.e.h1;
                    view = ((api.android.view.View) view).findViewById(iA2);
                    api.kotlin.jvm.internal.Intrinsics.e(view, o2);
                    o4 = view;
                    o4 = bridge.Runtime.cast(o4, api.android.widget.ImageView.class);
                    view = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvAboutRuleSyntaxFragment) self).getLinks();
                    o5 = ((api.s1.Links) view).a();
                    i7 = 4;
                    i8 = 0;
                    o8 = null;
                    i6 = 0;
                    o6 = null;
                    api.c4.QRCodeGenerator.d(o3, o4, o5, i6, i7, o8);
                case 13:
                    return;
            }
        }
    }
}
