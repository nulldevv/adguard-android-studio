package lowered.com.adguard.android.ui.fragment.onboarding;

/** com.adguard.android.ui.fragment.onboarding.OnboardingSearchAdsFragment */
public final class OnboardingSearchAdsFragment {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.e.g.g1;
        ((api.U1.a) self).$init(i0);
        return;
    }

    /** L(Lcom/adguard/android/ui/fragment/onboarding/OnboardingSearchAdsFragment;Landroid/view/View;)V */
    public static void L(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.onboarding.OnboardingSearchAdsFragment.Q(arg1, arg2);
        return;
    }

    /** M(Lcom/adguard/android/ui/fragment/onboarding/OnboardingSearchAdsFragment;Landroid/view/View;)V */
    public static void M(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.onboarding.OnboardingSearchAdsFragment.P(arg1, arg2);
        return;
    }

    /** N(Lcom/adguard/android/ui/fragment/onboarding/OnboardingSearchAdsFragment;ILandroid/os/Bundle;)V */
    public static void N(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.Z4.k) arg1).o(arg2, arg3);
        return;
    }

    /** P(Lcom/adguard/android/ui/fragment/onboarding/OnboardingSearchAdsFragment;Landroid/view/View;)V */
    public static void P(Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        arg2 = "this$0";
        api.kotlin.jvm.internal.p.g(arg1, arg2);
        iA1 = 1;
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingSearchAdsFragment) arg1).R(iA1);
        return;
    }

    /** Q(Lcom/adguard/android/ui/fragment/onboarding/OnboardingSearchAdsFragment;Landroid/view/View;)V */
    public static void Q(Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        arg2 = "this$0";
        api.kotlin.jvm.internal.p.g(arg1, arg2);
        iA1 = 0;
        arg2 = null;
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingSearchAdsFragment) arg1).R(iA1);
        return;
    }

    /** O()Lz/e; */
    public static Object O(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.z.e.TuneAppAdBlockingScreen;
        return o0;
    }

    /** R(Z)V */
    public static void R(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U1.a) self).H();
                    ((api.com.adguard.android.ui.viewmodel.onboarding.a) o0).M(arg1);
                    o0 = ((api.U1.a) self).H();
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    oA1 = api.z.d.EnableAdBlockingClick;
                    block = 3; continue;
                case 2:
                    oA1 = api.z.d.SkipAdBlockingClick;
                case 3:
                    o1 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingSearchAdsFragment) self).O();
                    ((api.M5.a) o0).a(oA1, o1);
                    oA1 = api.com.adguard.android.ui.fragment.onboarding.OnboardingSearchAdsFragment$a.$allocate();
                    ((api.com.adguard.android.ui.fragment.onboarding.OnboardingSearchAdsFragment$a) oA1).$init(self);
                    ((api.U1.a) self).I(oA1);
                    return;
            }
        }
    }

    /** c()LJ3/k; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingSearchAdsFragment) self).O();
        return o0;
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.e.k.l;
        ((api.U1.a) self).J(i0);
        ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
        return;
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
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    ((api.U1.a) self).$parent$onViewCreated(arg1, arg2);
                    arg1 = ((api.U1.a) self).F();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg2 = api.U1.j.$allocate();
                    ((api.U1.j) arg2).$init(self);
                    ((api.android.view.View) arg1).setOnClickListener(arg2);
                case 2:
                    arg1 = ((api.U1.a) self).E();
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    arg2 = api.U1.k.$allocate();
                    ((api.U1.k) arg2).$init(self);
                    ((api.android.view.View) arg1).setOnClickListener(arg2);
                case 4:
                    arg1 = ((api.U1.a) self).H();
                    iA2 = 1;
                    i0 = 0;
                    o0 = null;
                    api.com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$DefaultImpls.c(self, arg1, o0, iA2, o0);
                    return;
            }
        }
    }
}
