package lowered.com.adguard.android.ui.fragment.tv.onboarding;

/** TvOnboardingTechnicalDataFragment.kt (com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingTechnicalDataFragment) */
public final class TvOnboardingTechnicalDataFragment {
    /** Landroid/view/View; */
    public Object topShadow;
    /** Landroid/view/View; */
    public Object bottomShadow;
    /** Landroid/widget/ScrollView; */
    public Object scrollView;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.W3.NavigationFragment) self).$init();
        return;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.f(inflater, savedInstanceState);
        iA3 = api.e.f.a0;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.f(view, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(view, savedInstanceState);
                    iA2 = api.e.e.G1;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingTechnicalDataFragment) self).topShadow = savedInstanceState;
                    iA2 = api.e.e.L;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingTechnicalDataFragment) self).bottomShadow = savedInstanceState;
                    iA2 = api.e.e.q1;
                    view = ((api.android.view.View) view).findViewById(iA2);
                    view = bridge.Runtime.cast(view, api.android.widget.ScrollView.class);
                    ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingTechnicalDataFragment) self).scrollView = view;
                    if (view == null) { block = 2; continue; }
                case 1:
                    savedInstanceState = ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingTechnicalDataFragment) self).topShadow;
                    o0 = ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingTechnicalDataFragment) self).bottomShadow;
                    api.com.adguard.mobile.multikit.common.ui.extension.TvExtensions.k(view, savedInstanceState, o0);
                case 2:
                    view = ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingTechnicalDataFragment) self).scrollView;
                    if (view == null) { block = 4; continue; }
                case 3:
                    iA2 = 22;
                    i0 = 21;
                    savedInstanceState = new int[] {iA2, i0};
                    api.com.adguard.mobile.multikit.common.ui.extension.TvExtensions.f(view, savedInstanceState);
                case 4:
                    return;
            }
        }
    }
}
