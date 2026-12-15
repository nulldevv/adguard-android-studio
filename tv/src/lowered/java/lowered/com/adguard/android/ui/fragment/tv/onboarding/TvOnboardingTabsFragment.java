package lowered.com.adguard.android.ui.fragment.tv.onboarding;

/** TvOnboardingTabsFragment.kt (com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingTabsFragment) */
public final class TvOnboardingTabsFragment {
    /** Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView; */
    public Object tabNavigation;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.G1.TvFocusableNavigationFragment) self).$init();
        return;
    }

    /** l()Z */
    public static int l(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingTabsFragment) self).tabNavigation;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) o0).y();
                    i2 = 1;
                    if (i0 != i2) { block = 3; continue; }
                case 2:
                    i1 = i2;
                case 3:
                    return i1;
            }
        }
    }

    /** m()Landroid/view/View; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingTabsFragment) self).tabNavigation;
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.f(inflater, savedInstanceState);
        iA3 = api.e.f.Z;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.f(view, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(view, savedInstanceState);
                    iA2 = api.e.e.C1;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView.class);
                    if (savedInstanceState != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingTabsFragment) self).tabNavigation = savedInstanceState;
                    iA2 = api.e.e.Y0;
                    view = ((api.android.view.View) view).findViewById(iA2);
                    if (view != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    view = api.T3.NavigationExtensions.a(view);
                    if (view != null) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    iA2 = api.e.g.B;
                    ((api.androidx.navigation.NavController) view).setGraph(iA2);
                    savedInstanceState = ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingTabsFragment) self).tabNavigation;
                    if (savedInstanceState == null) { block = 8; continue; }
                case 7:
                    ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) savedInstanceState).x(view);
                case 8:
                    view = ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingTabsFragment) self).tabNavigation;
                    if (view == null) { block = 10; continue; }
                case 9:
                    ((api.android.view.View) view).requestFocus();
                case 10:
                    return;
            }
        }
    }
}
