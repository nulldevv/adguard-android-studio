package lowered.com.adguard.android.ui.fragment.onboarding;

/** OnboardingVpnFragment.kt (com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment) */
public final class OnboardingVpnFragment {
    /** Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment$a; */
    public static Object v;
    /** LC3/n; */
    public static Object w;
    /** Le7/g; */
    public Object bus;
    /** Le7/g; */
    public Object threading;
    public boolean createVpnButtonApplied;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment$a) o0).$init(o1);
        api.com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment.v = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment.w = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        i0 = api.e.g.j1;
        ((api.U1.AnimationOnboardingFragment) self).$init(i0);
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment$g.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment$g) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment) self).bus = o0;
        o0 = api.com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment$h.$allocate();
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment$h) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment) self).threading = o0;
        return;
    }

    /** A()Lm3/e; */
    public static Object getBus(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment) self).bus;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.Bus$e.class);
        return o0;
    }

    /** L(Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;Landroid/view/View;)V */
    public static void L(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment.a0(arg1, arg2);
        return;
    }

    /** M(Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;Landroidx/fragment/app/FragmentActivity;)V */
    public static void M(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment.V(arg1, arg2);
        return;
    }

    /** N(Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;Landroid/view/View;)V */
    public static void N(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment.Z(arg1, arg2);
        return;
    }

    /** O(Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;)V */
    public static void O(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment) arg1).U();
        return;
    }

    /** P(Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;)Lm3/e; */
    public static Object P(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment) arg1).getBus();
        return arg1;
    }

    /** Q()LC3/n; */
    public static Object Q() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment.w;
        return o0;
    }

    /** R(Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;Lcom/adguard/android/ui/viewmodel/onboarding/a$b;)V */
    public static void R(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment) arg1).Y(arg2);
        return;
    }

    /** S(Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;ILandroid/os/Bundle;)V */
    public static void S(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.Z4.NavigationFragment) arg1).o(arg2, arg3);
        return;
    }

    /** T(Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;Z)V */
    public static void T(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment) arg1).createVpnButtonApplied = arg2;
        return;
    }

    /** V(Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;Landroidx/fragment/app/FragmentActivity;)V */
    public static void V(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "$activity";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o1 = api.h5.Animation.a;
        o0 = ((api.U1.AnimationOnboardingFragment) arg1).getPositiveButton();
        o2 = ((api.U1.AnimationOnboardingFragment) arg1).getNegativeButton();
        i3 = 2;
        o3 = new api.android.view.View[i3];
        i4 = 0;
        o4 = null;
        ((Object[]) o3)[i4] = o0;
        i0 = 1;
        ((Object[]) o3)[i0] = o2;
        o2 = ((api.U1.AnimationOnboardingFragment) arg1).getPositiveButtonPreloader();
        o0 = new api.android.view.View[i0];
        ((Object[]) o0)[i4] = o2;
        o6 = api.com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment$b.$allocate();
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment$b) o6).$init(arg1);
        i4 = 1;
        i5 = 0;
        o5 = null;
        o2 = o3;
        i3 = i4;
        o4 = o0;
        ((api.h5.Animation) o1).o(o2, i3, o4, i5, o6);
        arg1 = ((api.U1.AnimationOnboardingFragment) arg1).getSharedVm();
        ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) arg1).D(arg2);
        return;
    }

    /** X()Lm3/N; */
    public static Object getThreading(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment) self).threading;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.Threading.class);
        return o0;
    }

    /** Z(Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;Landroid/view/View;)V */
    public static void Z(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment) arg1).U();
        return;
    }

    /** a0(Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;Landroid/view/View;)V */
    public static void a0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        iA1 = 1;
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment) arg1).createVpnButtonApplied = iA1;
        arg2 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment) arg1).getThreading();
        arg2 = ((api.m3.Threading) arg2).getBackground();
        o0 = api.com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment$e.$allocate();
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment$e) o0).$init(arg1);
        ((api.m3.WorkExecutor$P) arg2).d(o0);
        return;
    }

    /** U()V */
    public static void U(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = api.U1.p.$allocate();
                    ((api.U1.p) o1).$init(self, o0);
                    ((api.android.app.Activity) o0).runOnUiThread(o1);
                    return;
            }
        }
    }

    /** W()Lz/e; */
    public static Object W(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.z.EventRefererPage.AllowLocalVpn;
        return o0;
    }

    /** Y(Lcom/adguard/android/ui/viewmodel/onboarding/a$b;)V */
    public static void Y(Object self, Object configuration) throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment$c.$allocate();
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment$c) o0).$init(configuration, self);
        ((api.U1.AnimationOnboardingFragment) self).I(o0);
        return;
    }

    /** c()LJ3/k; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment) self).W();
        return o0;
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.e.k.p;
                    ((api.U1.AnimationOnboardingFragment) self).J(i0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
                    i0 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment) self).createVpnButtonApplied;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment) self).U();
                case 2:
                    return;
            }
        }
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
                    view = ((api.U1.AnimationOnboardingFragment) self).getSharedVm();
                    view = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) view).getVpnLiveData();
                    savedInstanceState = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o0 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(savedInstanceState, o0);
                    o0 = api.com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment$d.$allocate();
                    ((api.com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment$d) o0).$init(self);
                    o1 = api.com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment$f.$allocate();
                    ((api.com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment$f) o1).$init(o0);
                    ((api.g5.RealTimeLiveData) view).observe(savedInstanceState, o1);
                    view = ((api.U1.AnimationOnboardingFragment) self).getNegativeButton();
                    if (view == null) { block = 2; continue; }
                case 1:
                    savedInstanceState = api.U1.q.$allocate();
                    ((api.U1.q) savedInstanceState).$init(self);
                    ((api.android.view.View) view).setOnClickListener(savedInstanceState);
                case 2:
                    view = ((api.U1.AnimationOnboardingFragment) self).getPositiveButton();
                    if (view == null) { block = 4; continue; }
                case 3:
                    savedInstanceState = api.U1.r.$allocate();
                    ((api.U1.r) savedInstanceState).$init(self);
                    ((api.android.view.View) view).setOnClickListener(savedInstanceState);
                case 4:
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
