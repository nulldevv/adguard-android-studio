package lowered.com.adguard.android.ui.fragment.tv.onboarding;

/** TvOnboardingTrackingProtectionFragment.kt (com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingTrackingProtectionFragment) */
public final class TvOnboardingTrackingProtectionFragment {
    /** Landroid/widget/Button; */
    public Object button;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.G1.TvFocusableNavigationFragment) self).$init();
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
        api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
        iA1 = api.e.e.k;
        i0 = 0;
        o0 = null;
        i1 = 2;
        api.W3.NavigationFragment.i(arg1, iA1, o0, i1, o0);
        return;
    }

    /** m()Landroid/view/View; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingTrackingProtectionFragment) self).button;
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.f(inflater, savedInstanceState);
        iA3 = api.e.f.b0;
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
                    iA2 = api.e.e.N;
                    view = ((api.android.view.View) view).findViewById(iA2);
                    view = bridge.Runtime.cast(view, api.android.widget.Button.class);
                    ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingTrackingProtectionFragment) self).button = view;
                    if (view == null) { block = 2; continue; }
                case 1:
                    savedInstanceState = api.J1.c.$allocate();
                    ((api.J1.c) savedInstanceState).$init(self);
                    ((api.android.view.View) view).setOnClickListener(savedInstanceState);
                case 2:
                    return;
            }
        }
    }
}
