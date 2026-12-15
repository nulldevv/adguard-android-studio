package lowered.com.adguard.android.ui.fragment.tv.onboarding;

/** TvOnboardingPrivacyPolicyFragment.kt (com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingPrivacyPolicyFragment) */
public final class TvOnboardingPrivacyPolicyFragment {
    /** Lm6/g; */
    public Object j;
    /** Landroid/view/View; */
    public Object topShadow;
    /** Landroid/view/View; */
    public Object bottomShadow;
    /** Landroid/widget/ScrollView; */
    public Object scrollView;
    /** Landroid/widget/TextView; */
    public Object privacyPolicySummary;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.W3.NavigationFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingPrivacyPolicyFragment$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingPrivacyPolicyFragment$c) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingPrivacyPolicyFragment$d.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingPrivacyPolicyFragment$d) o2).$init(self);
        o3 = api.m6.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingPrivacyPolicyFragment$e.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingPrivacyPolicyFragment$e) o4).$init(o2);
        o2 = api.m6.h.b(o3, o4);
        o3 = api.b2.TvOnboardingPrivacyPolicyViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingPrivacyPolicyFragment$f.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingPrivacyPolicyFragment$f) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingPrivacyPolicyFragment$g.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingPrivacyPolicyFragment$g) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingPrivacyPolicyFragment) self).j = o0;
        return;
    }

    /** m(Lcom/adguard/android/ui/fragment/tv/onboarding/TvOnboardingPrivacyPolicyFragment;)Landroid/widget/TextView; */
    public static Object m(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingPrivacyPolicyFragment) arg1).privacyPolicySummary;
        return arg1;
    }

    /** n()Lb2/B; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingPrivacyPolicyFragment) self).j;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.b2.TvOnboardingPrivacyPolicyViewModel.class);
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.f(inflater, savedInstanceState);
        iA3 = api.e.f.Y;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.f(view, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(view, savedInstanceState);
                    iA2 = api.e.e.G1;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingPrivacyPolicyFragment) self).topShadow = savedInstanceState;
                    iA2 = api.e.e.L;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingPrivacyPolicyFragment) self).bottomShadow = savedInstanceState;
                    iA2 = api.e.e.q1;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.android.widget.ScrollView.class);
                    ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingPrivacyPolicyFragment) self).scrollView = savedInstanceState;
                    iA2 = api.e.e.z1;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.android.widget.TextView.class);
                    ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingPrivacyPolicyFragment) self).privacyPolicySummary = savedInstanceState;
                    iA2 = api.e.e.e1;
                    view = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = "findViewById(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(view, savedInstanceState);
                    view = bridge.Runtime.cast(view, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
                    savedInstanceState = ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingPrivacyPolicyFragment) self).scrollView;
                    if (savedInstanceState == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingPrivacyPolicyFragment) self).topShadow;
                    o1 = ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingPrivacyPolicyFragment) self).bottomShadow;
                    api.com.adguard.mobile.multikit.common.ui.extension.TvExtensions.k(savedInstanceState, o0, o1);
                case 2:
                    savedInstanceState = ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingPrivacyPolicyFragment) self).scrollView;
                    if (savedInstanceState == null) { block = 4; continue; }
                case 3:
                    i0 = 22;
                    i1 = 21;
                    o0 = new int[] {i0, i1};
                    api.com.adguard.mobile.multikit.common.ui.extension.TvExtensions.f(savedInstanceState, o0);
                case 4:
                    savedInstanceState = ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingPrivacyPolicyFragment) self).getVm();
                    savedInstanceState = ((api.b2.TvOnboardingPrivacyPolicyViewModel) savedInstanceState).c();
                    o0 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o1 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    o1 = api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingPrivacyPolicyFragment$a.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingPrivacyPolicyFragment$a) o1).$init(self, view);
                    view = api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingPrivacyPolicyFragment$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingPrivacyPolicyFragment$b) view).$init(o1);
                    ((api.c4.RealTimeLiveData) savedInstanceState).observe(o0, view);
                    view = ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingPrivacyPolicyFragment) self).getVm();
                    ((api.b2.TvOnboardingPrivacyPolicyViewModel) view).d();
                    return;
            }
        }
    }
}
