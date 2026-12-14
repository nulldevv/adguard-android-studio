package lowered.com.adguard.android.ui.fragment.tv.onboarding;

/** com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingTabsFragment */
public final class TvOnboardingTabsFragment {
    /** Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView; */
    public Object j;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.G1.J) self).$init();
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
                    o0 = ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingTabsFragment) self).j;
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
        o0 = ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingTabsFragment) self).j;
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        arg3 = "inflater";
        api.kotlin.jvm.internal.p.f(arg1, arg3);
        iA3 = api.e.f.Z;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
        return arg1;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(arg1, arg2);
                    iA2 = api.e.e.C1;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView.class);
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingTabsFragment) self).j = arg2;
                    iA2 = api.e.e.Y0;
                    arg1 = ((api.android.view.View) arg1).findViewById(iA2);
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    arg1 = api.T3.g.a(arg1);
                    if (arg1 != null) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    iA2 = api.e.g.B;
                    ((api.androidx.navigation.NavController) arg1).setGraph(iA2);
                    arg2 = ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingTabsFragment) self).j;
                    if (arg2 == null) { block = 8; continue; }
                case 7:
                    ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) arg2).x(arg1);
                case 8:
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingTabsFragment) self).j;
                    if (arg1 == null) { block = 10; continue; }
                case 9:
                    ((api.android.view.View) arg1).requestFocus();
                case 10:
                    return;
            }
        }
    }
}
