package lowered.com.adguard.android.ui.fragment.tv.onboarding;

/** com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingEulaFragment */
public final class TvOnboardingEulaFragment {
    /** Lm6/g; */
    public Object j;
    /** Landroid/view/View; */
    public Object k;
    /** Landroid/view/View; */
    public Object l;
    /** Landroid/widget/ScrollView; */
    public Object m;
    /** Landroid/widget/TextView; */
    public Object n;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.W3.e) self).$init();
        o0 = api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingEulaFragment$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingEulaFragment$c) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingEulaFragment$d.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingEulaFragment$d) o2).$init(self);
        o3 = api.m6.k.NONE;
        o4 = api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingEulaFragment$e.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingEulaFragment$e) o4).$init(o2);
        o2 = api.m6.h.b(o3, o4);
        o3 = api.b2.A.class;
        o3 = api.kotlin.jvm.internal.G.b(o3);
        o4 = api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingEulaFragment$f.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingEulaFragment$f) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingEulaFragment$g.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingEulaFragment$g) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingEulaFragment) self).j = o0;
        return;
    }

    /** m(Lcom/adguard/android/ui/fragment/tv/onboarding/TvOnboardingEulaFragment;)Landroid/widget/TextView; */
    public static Object m(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingEulaFragment) arg1).n;
        return arg1;
    }

    /** n()Lb2/A; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingEulaFragment) self).j;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.b2.A.class);
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        arg3 = "inflater";
        api.kotlin.jvm.internal.p.f(arg1, arg3);
        iA3 = api.e.f.X;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
        return arg1;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(arg1, arg2);
                    iA2 = api.e.e.G1;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingEulaFragment) self).k = arg2;
                    iA2 = api.e.e.L;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingEulaFragment) self).l = arg2;
                    iA2 = api.e.e.q1;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    arg2 = bridge.Runtime.cast(arg2, api.android.widget.ScrollView.class);
                    ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingEulaFragment) self).m = arg2;
                    iA2 = api.e.e.z1;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    arg2 = bridge.Runtime.cast(arg2, api.android.widget.TextView.class);
                    ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingEulaFragment) self).n = arg2;
                    iA2 = api.e.e.e1;
                    arg1 = ((api.android.view.View) arg1).findViewById(iA2);
                    arg2 = "findViewById(...)";
                    api.kotlin.jvm.internal.p.e(arg1, arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
                    arg2 = ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingEulaFragment) self).m;
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingEulaFragment) self).k;
                    o1 = ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingEulaFragment) self).l;
                    api.com.adguard.mobile.multikit.common.ui.extension.o.k(arg2, o0, o1);
                case 2:
                    arg2 = ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingEulaFragment) self).m;
                    if (arg2 == null) { block = 4; continue; }
                case 3:
                    i0 = 22;
                    i1 = 21;
                    o0 = new int[] {i0, i1};
                    api.com.adguard.mobile.multikit.common.ui.extension.o.f(arg2, o0);
                case 4:
                    arg2 = ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingEulaFragment) self).n();
                    arg2 = ((api.b2.A) arg2).c();
                    o0 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o1 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.p.e(o0, o1);
                    o1 = api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingEulaFragment$a.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingEulaFragment$a) o1).$init(self, arg1);
                    arg1 = api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingEulaFragment$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingEulaFragment$b) arg1).$init(o1);
                    ((api.c4.h) arg2).observe(o0, arg1);
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingEulaFragment) self).n();
                    ((api.b2.A) arg1).d();
                    return;
            }
        }
    }
}
