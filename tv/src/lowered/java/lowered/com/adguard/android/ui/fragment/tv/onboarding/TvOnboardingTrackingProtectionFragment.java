package lowered.com.adguard.android.ui.fragment.tv.onboarding;

/** com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingTrackingProtectionFragment */
public final class TvOnboardingTrackingProtectionFragment {
    /** Landroid/widget/Button; */
    public Object j;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.G1.J) self).$init();
        return;
    }

    /** n(Lcom/adguard/android/ui/fragment/tv/onboarding/TvOnboardingTrackingProtectionFragment;Landroid/view/View;)V */
    public static void n(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingTrackingProtectionFragment.o(arg1, arg2);
        return;
    }

    /** o(Lcom/adguard/android/ui/fragment/tv/onboarding/TvOnboardingTrackingProtectionFragment;Landroid/view/View;)V */
    public static void o(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        arg2 = "this$0";
        api.kotlin.jvm.internal.p.f(arg1, arg2);
        iA1 = api.e.e.k;
        i0 = 0;
        o0 = null;
        i1 = 2;
        api.W3.e.i(arg1, iA1, o0, i1, o0);
        return;
    }

    /** m()Landroid/view/View; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingTrackingProtectionFragment) self).j;
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        arg3 = "inflater";
        api.kotlin.jvm.internal.p.f(arg1, arg3);
        iA3 = api.e.f.b0;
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
                    iA2 = api.e.e.N;
                    arg1 = ((api.android.view.View) arg1).findViewById(iA2);
                    arg1 = bridge.Runtime.cast(arg1, api.android.widget.Button.class);
                    ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingTrackingProtectionFragment) self).j = arg1;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg2 = api.J1.c.$allocate();
                    ((api.J1.c) arg2).$init(self);
                    ((api.android.view.View) arg1).setOnClickListener(arg2);
                case 2:
                    return;
            }
        }
    }
}
