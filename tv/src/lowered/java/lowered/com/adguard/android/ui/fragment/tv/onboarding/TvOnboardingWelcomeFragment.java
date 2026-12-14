package lowered.com.adguard.android.ui.fragment.tv.onboarding;

/** com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment */
public final class TvOnboardingWelcomeFragment {
    /** Lm6/g; */
    public Object j;
    /** Lm6/g; */
    public Object k;
    /** Landroid/widget/Button; */
    public Object l;
    /** Landroid/view/View; */
    public Object m;
    /** Landroid/view/View; */
    public Object n;
    /** Landroid/widget/ScrollView; */
    public Object o;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITC; */
    public Object p;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITC; */
    public Object q;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITC; */
    public Object r;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.W3.e) self).$init();
        o0 = api.y2.d.a;
        o0 = api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment$d.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment$d) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment) self).j = o0;
        o0 = api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment$e.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment$e) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment) self).k = o0;
        return;
    }

    /** m(Lcom/adguard/android/ui/fragment/tv/onboarding/TvOnboardingWelcomeFragment;Landroid/view/View;)V */
    public static void m(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment.u(arg1, arg2);
        return;
    }

    /** n(Lcom/adguard/android/ui/fragment/tv/onboarding/TvOnboardingWelcomeFragment;)LM2/s; */
    public static Object n(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment) arg1).r();
        return arg1;
    }

    /** o(Lcom/adguard/android/ui/fragment/tv/onboarding/TvOnboardingWelcomeFragment;)LU0/a; */
    public static Object o(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment) arg1).s();
        return arg1;
    }

    /** r()LM2/s; */
    public static Object r(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment) self).k;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.M2.s.class);
        return o0;
    }

    /** s()LU0/a; */
    public static Object s(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment) self).j;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.U0.a.class);
        return o0;
    }

    /** u(Lcom/adguard/android/ui/fragment/tv/onboarding/TvOnboardingWelcomeFragment;Landroid/view/View;)V */
    public static void u(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "this$0";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        api.kotlin.jvm.internal.p.c(arg2);
        i0 = api.e.e.j;
        ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment) arg1).q(arg2, i0);
        return;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        arg3 = "inflater";
        api.kotlin.jvm.internal.p.f(arg1, arg3);
        iA3 = api.e.f.c0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
        return arg1;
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
                    iA2 = api.e.e.G1;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment) self).m = arg2;
                    iA2 = api.e.e.L;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment) self).n = arg2;
                    iA2 = api.e.e.q1;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    arg2 = bridge.Runtime.cast(arg2, api.android.widget.ScrollView.class);
                    ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment) self).o = arg2;
                    iA2 = api.e.e.d1;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITC.class);
                    ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment) self).p = arg2;
                    iA2 = api.e.e.E1;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITC.class);
                    ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment) self).q = arg2;
                    iA2 = api.e.e.e0;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITC.class);
                    ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment) self).r = arg2;
                    arg2 = ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment) self).t(arg1);
                    ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment) self).l = arg2;
                    arg2 = ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment) self).o;
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment) self).m;
                    o1 = ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment) self).n;
                    api.com.adguard.mobile.multikit.common.ui.extension.o.k(arg2, o0, o1);
                case 2:
                    arg2 = ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment) self).o;
                    if (arg2 == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment) self).p;
                    o1 = ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment) self).r;
                    api.com.adguard.mobile.multikit.common.ui.extension.o.h(arg2, o0, o1);
                case 4:
                    arg2 = ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment) self).l;
                    ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment) self).w(arg1, arg2);
                    ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment) self).x(arg1);
                    ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment) self).v(arg1);
                    return;
            }
        }
    }

    /** p(Landroid/view/View;Landroidx/navigation/NavController;I)V */
    public static void p(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.view.View) arg1).getParent();
                    i0 = (arg1 instanceof api.android.view.View ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.View.class);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    if (arg1 == null) { block = 6; continue; }
                case 4:
                    o0 = api.androidx.navigation.Navigation.findNavController(arg1);
                    i0 = api.kotlin.jvm.internal.p.a(arg2, o0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment) self).p(arg1, arg2, arg3);
                    block = 7; continue;
                case 6:
                    arg2 = "null cannot be cast to non-null type android.view.View";
                    api.kotlin.jvm.internal.p.d(arg1, arg2);
                    arg1 = api.androidx.navigation.Navigation.findNavController(arg1);
                    ((api.androidx.navigation.NavController) arg1).navigate(arg3);
                case 7:
                    return;
            }
        }
    }

    /** q(Landroid/view/View;I)V */
    public static void q(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.navigation.Navigation.findNavController(arg1);
        ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment) self).p(arg1, o0, arg2);
        return;
    }

    /** t(Landroid/view/View;)Landroid/widget/Button; */
    public static Object t(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = api.e.e.N;
        arg1 = ((api.android.view.View) arg1).findViewById(i0);
        arg1 = bridge.Runtime.cast(arg1, api.android.widget.Button.class);
        o0 = ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment) self).s();
        i0 = ((api.U0.a) o0).T();
        ((api.android.view.View) arg1).setEnabled(i0);
        o0 = ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment) self).s();
        i0 = ((api.U0.a) o0).T();
        ((api.android.view.View) arg1).setFocusable(i0);
        o0 = api.J1.d.$allocate();
        ((api.J1.d) o0).$init(self);
        ((api.android.view.View) arg1).setOnClickListener(o0);
        return arg1;
    }

    /** v(Landroid/view/View;)Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITC; */
    public static Object v(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = api.e.e.e0;
        arg1 = ((api.android.view.View) arg1).findViewById(i0);
        arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITC.class);
        o0 = ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment) self).s();
        i0 = ((api.U0.a) o0).f();
        o1 = api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment$a.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment$a) o1).$init(self);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITC) arg1).m(i0, o1);
        return arg1;
    }

    /** w(Landroid/view/View;Landroid/widget/Button;)Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITC; */
    public static Object w(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = api.e.e.d1;
        arg1 = ((api.android.view.View) arg1).findViewById(i0);
        arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITC.class);
        o0 = ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment) self).s();
        i0 = ((api.U0.a) o0).T();
        o1 = api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment$b.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment$b) o1).$init(arg2, self);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITC) arg1).m(i0, o1);
        return arg1;
    }

    /** x(Landroid/view/View;)Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITC; */
    public static Object x(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = api.e.e.E1;
        arg1 = ((api.android.view.View) arg1).findViewById(i0);
        arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITC.class);
        o0 = ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment) self).s();
        i0 = ((api.U0.a) o0).m();
        o1 = api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment$c.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment$c) o1).$init(self);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITC) arg1).m(i0, o1);
        return arg1;
    }
}
