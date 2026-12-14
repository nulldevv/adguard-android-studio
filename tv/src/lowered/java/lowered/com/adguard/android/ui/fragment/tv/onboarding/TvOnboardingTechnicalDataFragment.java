package lowered.com.adguard.android.ui.fragment.tv.onboarding;

/** com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingTechnicalDataFragment */
public final class TvOnboardingTechnicalDataFragment {
    /** Landroid/view/View; */
    public Object j;
    /** Landroid/view/View; */
    public Object k;
    /** Landroid/widget/ScrollView; */
    public Object l;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.W3.e) self).$init();
        return;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        arg3 = "inflater";
        api.kotlin.jvm.internal.p.f(arg1, arg3);
        iA3 = api.e.f.a0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
        return arg1;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(arg1, arg2);
                    iA2 = api.e.e.G1;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingTechnicalDataFragment) self).j = arg2;
                    iA2 = api.e.e.L;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingTechnicalDataFragment) self).k = arg2;
                    iA2 = api.e.e.q1;
                    arg1 = ((api.android.view.View) arg1).findViewById(iA2);
                    arg1 = bridge.Runtime.cast(arg1, api.android.widget.ScrollView.class);
                    ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingTechnicalDataFragment) self).l = arg1;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingTechnicalDataFragment) self).j;
                    o0 = ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingTechnicalDataFragment) self).k;
                    api.com.adguard.mobile.multikit.common.ui.extension.o.k(arg1, arg2, o0);
                case 2:
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingTechnicalDataFragment) self).l;
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    iA2 = 22;
                    i0 = 21;
                    arg2 = new int[] {iA2, i0};
                    api.com.adguard.mobile.multikit.common.ui.extension.o.f(arg1, arg2);
                case 4:
                    return;
            }
        }
    }
}
