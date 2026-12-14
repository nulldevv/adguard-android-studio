package lowered.com.adguard.android.ui.fragment.onboarding;

/** com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment */
public final class OnboardingAnnoyancesFragment {
    /** Le7/g; */
    public Object s;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        i0 = api.e.g.d1;
        ((api.U1.a) self).$init(i0);
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment$e.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment$e) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment) self).s = o0;
        return;
    }

    /** L(Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment;Landroid/view/View;)V */
    public static void L(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment.R(arg1, arg2);
        return;
    }

    /** M(Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment;)Lp0/a; */
    public static Object M(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment) arg1).Q();
        return arg1;
    }

    /** N(Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment;ILandroid/os/Bundle;)V */
    public static void N(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.Z4.k) arg1).o(arg2, arg3);
        return;
    }

    /** O(Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment;Z)V */
    public static void O(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment) arg1).S(arg2);
        return;
    }

    /** R(Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment;Landroid/view/View;)V */
    public static void R(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        arg2 = "this$0";
        api.kotlin.jvm.internal.p.g(arg1, arg2);
        arg2 = ((api.U1.a) arg1).H();
        o0 = api.z.d.SkipAnnoyanceBlockingClick;
        o1 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment) arg1).P();
        ((api.M5.a) arg2).a(o0, o1);
        iA1 = 0;
        arg2 = null;
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment) arg1).S(iA1);
        return;
    }

    /** P()Lz/e; */
    public static Object P(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.z.e.TuneAppAnnoyanceBlockingScreen;
        return o0;
    }

    /** Q()Lp0/a; */
    public static Object Q(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment) self).s;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.p0.a.class);
        return o0;
    }

    /** S(Z)V */
    public static void S(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.U1.a) self).H();
        ((api.com.adguard.android.ui.viewmodel.onboarding.a) o0).J(arg1);
        oA1 = api.com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment$d.$allocate();
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment$d) oA1).$init(self);
        ((api.U1.a) self).I(oA1);
        return;
    }

    /** c()LJ3/k; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment) self).P();
        return o0;
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.e.k.a;
        ((api.U1.a) self).J(i0);
        ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    ((api.U1.a) self).$parent$onViewCreated(arg1, arg2);
                    arg1 = ((api.U1.a) self).E();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg2 = api.U1.b.$allocate();
                    ((api.U1.b) arg2).$init(self);
                    ((api.android.view.View) arg1).setOnClickListener(arg2);
                case 2:
                    arg1 = ((api.U1.a) self).H();
                    ((api.com.adguard.android.ui.viewmodel.onboarding.a) arg1).B();
                    arg1 = ((api.U1.a) self).H();
                    arg1 = ((api.com.adguard.android.ui.viewmodel.onboarding.a) arg1).r();
                    arg2 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o0 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o1 = api.com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment$a.$allocate();
                    ((api.com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment$a) o1).$init(self);
                    o2 = api.com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment$c.$allocate();
                    ((api.com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment$c) o2).$init(o1);
                    ((api.g5.l) arg1).observe(arg2, o2);
                    arg1 = ((api.U1.a) self).H();
                    arg1 = ((api.com.adguard.android.ui.viewmodel.onboarding.a) arg1).m();
                    arg2 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = api.com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment$b) o0).$init(self);
                    o1 = api.com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment$c.$allocate();
                    ((api.com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment$c) o1).$init(o0);
                    ((api.g5.l) arg1).observe(arg2, o1);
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
