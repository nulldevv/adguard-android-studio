package lowered.com.adguard.android.ui.fragment.onboarding;

/** OnboardingSecurityFragment.kt (com.adguard.android.ui.fragment.onboarding.OnboardingSecurityFragment) */
public final class OnboardingSecurityFragment {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.e.g.h1;
        ((api.U1.AnimationOnboardingFragment) self).$init(i0);
        return;
    }

    /** L(Lcom/adguard/android/ui/fragment/onboarding/OnboardingSecurityFragment;Landroid/view/View;)V */
    public static void L(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.onboarding.OnboardingSecurityFragment.S(arg1, arg2);
        return;
    }

    /** M(Lcom/adguard/android/ui/fragment/onboarding/OnboardingSecurityFragment;ZLandroid/view/View;)V */
    public static void M(Object arg1, int arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.onboarding.OnboardingSecurityFragment.V(arg1, arg2, arg3);
        return;
    }

    /** N(Lcom/adguard/android/ui/fragment/onboarding/OnboardingSecurityFragment;)V */
    public static void N(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingSecurityFragment) arg1).R();
        return;
    }

    /** O(Lcom/adguard/android/ui/fragment/onboarding/OnboardingSecurityFragment;Z)V */
    public static void O(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingSecurityFragment) arg1).U(arg2);
        return;
    }

    /** P(Lcom/adguard/android/ui/fragment/onboarding/OnboardingSecurityFragment;Landroid/widget/TextView;Z)V */
    public static void P(Object arg1, Object arg2, int arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingSecurityFragment) arg1).W(arg2, arg3);
        return;
    }

    /** R()V */
    public static void R(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        o0 = api.g5.Navigation.a;
        o1 = ((api.androidx.fragment.app.Fragment) self).getContext();
        o2 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o2).$init();
        o3 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingSecurityFragment) self).Q();
        o3 = api.x3.BundleExtensions.i(o2, o3);
        i7 = 56;
        i8 = 0;
        o8 = null;
        o2 = api.com.adguard.android.ui.activity.PromoActivity.class;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        api.g5.Navigation.x(o0, o1, o2, o3, o4, o5, i6, i7, o8);
        return;
    }

    /** S(Lcom/adguard/android/ui/fragment/onboarding/OnboardingSecurityFragment;Landroid/view/View;)V */
    public static void S(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        arg2 = ((api.U1.AnimationOnboardingFragment) arg1).getSharedVm();
        o0 = api.z.EventName.SkipDangerousWebsitesBlockingClick;
        o1 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingSecurityFragment) arg1).Q();
        ((api.M5.TelemetryViewModel) arg2).a(o0, o1);
        iA1 = 0;
        arg2 = null;
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingSecurityFragment) arg1).T(iA1);
        return;
    }

    /** U(Z)V */
    public static void U(Object self, int functionalityAvailable) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U1.AnimationOnboardingFragment) self).getPositiveButton();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.U1.m.$allocate();
                    ((api.U1.m) o1).$init(self, functionalityAvailable);
                    ((api.android.view.View) o0).setOnClickListener(o1);
                    functionalityAvailable = api.e.l.zg;
                    ((api.android.widget.TextView) o0).setText(functionalityAvailable);
                case 2:
                    return;
            }
        }
    }

    /** V(Lcom/adguard/android/ui/fragment/onboarding/OnboardingSecurityFragment;ZLandroid/view/View;)V */
    public static void V(Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, arg3);
                    arg3 = ((api.U1.AnimationOnboardingFragment) arg1).getSharedVm();
                    o0 = api.z.EventName.EnableDangerousWebsitesBlockingClick;
                    o1 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingSecurityFragment) arg1).Q();
                    ((api.M5.TelemetryViewModel) arg3).a(o0, o1);
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg2 = 1;
                    ((api.com.adguard.android.ui.fragment.onboarding.OnboardingSecurityFragment) arg1).T(arg2);
                    block = 3; continue;
                case 2:
                    ((api.com.adguard.android.ui.fragment.onboarding.OnboardingSecurityFragment) arg1).R();
                case 3:
                    return;
            }
        }
    }

    /** Q()Lz/e; */
    public static Object Q(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.z.EventRefererPage.TuneAppDangerousWebsitesBlockingScreen;
        return o0;
    }

    /** T(Z)V */
    public static void T(Object self, int browsingSecurity) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.U1.AnimationOnboardingFragment) self).getSharedVm();
        ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) o0).setBrowsingSecurity(browsingSecurity);
        oA1 = ((api.U1.AnimationOnboardingFragment) self).getSharedVm();
        ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) oA1).j();
        oA1 = api.com.adguard.android.ui.fragment.onboarding.OnboardingSecurityFragment$c.$allocate();
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingSecurityFragment$c) oA1).$init(self);
        ((api.U1.AnimationOnboardingFragment) self).I(oA1);
        return;
    }

    /** W(Landroid/widget/TextView;Z)V */
    public static void W(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) arg1).getContext();
                    o1 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    i1 = api.e.l.Ag;
                    o2 = "showPromoActivity";
                    o2 = new api.java.lang.Object[] {(api.java.lang.Object) o2};
                    i3 = 1;
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o2 = api.java.util.Arrays.copyOf(o2, i3);
                    o0 = ((api.android.content.Context) o0).getString(i1, o2);
                    i1 = 63;
                    o0 = api.androidx.core.text.HtmlCompat.fromHtml(o0, i1);
                case 3:
                    ((api.android.widget.TextView) arg1).setText(o0);
                    if (arg2 == 0) { block = 5; continue; }
                case 4:
                    api.W4.VisibilityExtensions.a(arg1, i3);
                    block = 6; continue;
                case 5:
                    api.W4.VisibilityExtensions.c(arg1);
                case 6:
                    return;
            }
        }
    }

    /** c()LJ3/k; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingSecurityFragment) self).Q();
        return o0;
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = api.e.k.m;
        ((api.U1.AnimationOnboardingFragment) self).J(i0);
        ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
        o0 = ((api.U1.AnimationOnboardingFragment) self).getSharedVm();
        ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) o0).C();
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    ((api.U1.AnimationOnboardingFragment) self).onViewCreated(view, savedInstanceState);
                    iA2 = api.e.f.X6;
                    view = ((api.android.view.View) view).findViewById(iA2);
                    view = bridge.Runtime.cast(view, api.android.widget.TextView.class);
                    savedInstanceState = ((api.U1.AnimationOnboardingFragment) self).getSharedVm();
                    iA2 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) savedInstanceState).getFunctionalityAvailable();
                    ((api.com.adguard.android.ui.fragment.onboarding.OnboardingSecurityFragment) self).U(iA2);
                    savedInstanceState = ((api.U1.AnimationOnboardingFragment) self).getNegativeButton();
                    if (savedInstanceState == null) { block = 2; continue; }
                case 1:
                    o0 = api.U1.l.$allocate();
                    ((api.U1.l) o0).$init(self);
                    ((api.android.view.View) savedInstanceState).setOnClickListener(o0);
                case 2:
                    savedInstanceState = ((api.U1.AnimationOnboardingFragment) self).getSharedVm();
                    savedInstanceState = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) savedInstanceState).getFunctionalityAvailableLiveData();
                    o0 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o1 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o1 = api.com.adguard.android.ui.fragment.onboarding.OnboardingSecurityFragment$a.$allocate();
                    ((api.com.adguard.android.ui.fragment.onboarding.OnboardingSecurityFragment$a) o1).$init(self, view);
                    view = api.com.adguard.android.ui.fragment.onboarding.OnboardingSecurityFragment$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.onboarding.OnboardingSecurityFragment$b) view).$init(o1);
                    ((api.g5.RealTimeLiveData) savedInstanceState).observe(o0, view);
                    view = ((api.U1.AnimationOnboardingFragment) self).getSharedVm();
                    iA2 = 1;
                    i0 = 0;
                    o0 = null;
                    api.com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$DefaultImpls.c(self, view, o0, iA2, o0);
                    return;
            }
        }
    }
}
