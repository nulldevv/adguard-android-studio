package lowered.com.adguard.android.ui.fragment.onboarding;

/** com.adguard.android.ui.fragment.onboarding.OnboardingSecurityFragment */
public final class OnboardingSecurityFragment {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.e.g.h1;
        ((api.U1.a) self).$init(i0);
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
        o0 = api.g5.k.a;
        o1 = ((api.androidx.fragment.app.Fragment) self).getContext();
        o2 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o2).$init();
        o3 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingSecurityFragment) self).Q();
        o3 = api.x3.c.i(o2, o3);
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
        api.g5.k.x(o0, o1, o2, o3, o4, o5, i6, i7, o8);
        return;
    }

    /** S(Lcom/adguard/android/ui/fragment/onboarding/OnboardingSecurityFragment;Landroid/view/View;)V */
    public static void S(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        arg2 = "this$0";
        api.kotlin.jvm.internal.p.g(arg1, arg2);
        arg2 = ((api.U1.a) arg1).H();
        o0 = api.z.d.SkipDangerousWebsitesBlockingClick;
        o1 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingSecurityFragment) arg1).Q();
        ((api.M5.a) arg2).a(o0, o1);
        iA1 = 0;
        arg2 = null;
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingSecurityFragment) arg1).T(iA1);
        return;
    }

    /** U(Z)V */
    public static void U(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U1.a) self).F();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.U1.m.$allocate();
                    ((api.U1.m) o1).$init(self, arg1);
                    ((api.android.view.View) o0).setOnClickListener(o1);
                    arg1 = api.e.l.zg;
                    ((api.android.widget.TextView) o0).setText(arg1);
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
                    api.kotlin.jvm.internal.p.g(arg1, arg3);
                    arg3 = ((api.U1.a) arg1).H();
                    o0 = api.z.d.EnableDangerousWebsitesBlockingClick;
                    o1 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingSecurityFragment) arg1).Q();
                    ((api.M5.a) arg3).a(o0, o1);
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
        o0 = api.z.e.TuneAppDangerousWebsitesBlockingScreen;
        return o0;
    }

    /** T(Z)V */
    public static void T(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.U1.a) self).H();
        ((api.com.adguard.android.ui.viewmodel.onboarding.a) o0).K(arg1);
        oA1 = ((api.U1.a) self).H();
        ((api.com.adguard.android.ui.viewmodel.onboarding.a) oA1).j();
        oA1 = api.com.adguard.android.ui.fragment.onboarding.OnboardingSecurityFragment$c.$allocate();
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingSecurityFragment$c) oA1).$init(self);
        ((api.U1.a) self).I(oA1);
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
                    api.kotlin.jvm.internal.p.f(o0, o1);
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
                    api.W4.r.a(arg1, i3);
                    block = 6; continue;
                case 5:
                    api.W4.r.c(arg1);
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
        ((api.U1.a) self).J(i0);
        ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
        o0 = ((api.U1.a) self).H();
        ((api.com.adguard.android.ui.viewmodel.onboarding.a) o0).C();
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    ((api.U1.a) self).$parent$onViewCreated(arg1, arg2);
                    iA2 = api.e.f.X6;
                    arg1 = ((api.android.view.View) arg1).findViewById(iA2);
                    arg1 = bridge.Runtime.cast(arg1, api.android.widget.TextView.class);
                    arg2 = ((api.U1.a) self).H();
                    iA2 = ((api.com.adguard.android.ui.viewmodel.onboarding.a) arg2).q();
                    ((api.com.adguard.android.ui.fragment.onboarding.OnboardingSecurityFragment) self).U(iA2);
                    arg2 = ((api.U1.a) self).E();
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    o0 = api.U1.l.$allocate();
                    ((api.U1.l) o0).$init(self);
                    ((api.android.view.View) arg2).setOnClickListener(o0);
                case 2:
                    arg2 = ((api.U1.a) self).H();
                    arg2 = ((api.com.adguard.android.ui.viewmodel.onboarding.a) arg2).r();
                    o0 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o1 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    o1 = api.com.adguard.android.ui.fragment.onboarding.OnboardingSecurityFragment$a.$allocate();
                    ((api.com.adguard.android.ui.fragment.onboarding.OnboardingSecurityFragment$a) o1).$init(self, arg1);
                    arg1 = api.com.adguard.android.ui.fragment.onboarding.OnboardingSecurityFragment$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.onboarding.OnboardingSecurityFragment$b) arg1).$init(o1);
                    ((api.g5.l) arg2).observe(o0, arg1);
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
