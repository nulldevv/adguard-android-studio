package lowered.com.adguard.android.ui.fragment.private_browser_onboarding;

/** PrivateBrowserOnboardingYouTubeAdFree.kt (com.adguard.android.ui.fragment.private_browser_onboarding.PrivateBrowserOnboardingYouTubeAdFree) */
public final class PrivateBrowserOnboardingYouTubeAdFree {
    /** Le7/g; */
    public Object m;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0;
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.private_browser_onboarding.PrivateBrowserOnboardingYouTubeAdFree$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.private_browser_onboarding.PrivateBrowserOnboardingYouTubeAdFree$a) o0).$init(o1);
        o2 = api.I2.PrivateBrowserOnboardingViewModel.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o3 = api.com.adguard.android.ui.fragment.private_browser_onboarding.PrivateBrowserOnboardingYouTubeAdFree$b.$allocate();
        ((api.com.adguard.android.ui.fragment.private_browser_onboarding.PrivateBrowserOnboardingYouTubeAdFree$b) o3).$init(self);
        o4 = api.com.adguard.android.ui.fragment.private_browser_onboarding.PrivateBrowserOnboardingYouTubeAdFree$c.$allocate();
        ((api.com.adguard.android.ui.fragment.private_browser_onboarding.PrivateBrowserOnboardingYouTubeAdFree$c) o4).$init(o1, self);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o2, o3, o4, o0);
        ((api.com.adguard.android.ui.fragment.private_browser_onboarding.PrivateBrowserOnboardingYouTubeAdFree) self).m = o0;
        return;
    }

    /** B(Lcom/adguard/android/ui/fragment/private_browser_onboarding/PrivateBrowserOnboardingYouTubeAdFree;Landroid/view/View;)V */
    public static void B(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.private_browser_onboarding.PrivateBrowserOnboardingYouTubeAdFree.G(arg1, arg2);
        return;
    }

    /** C(Lcom/adguard/android/ui/fragment/private_browser_onboarding/PrivateBrowserOnboardingYouTubeAdFree;Landroid/view/View;)V */
    public static void C(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.private_browser_onboarding.PrivateBrowserOnboardingYouTubeAdFree.F(arg1, arg2);
        return;
    }

    /** E()LI2/Q; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.private_browser_onboarding.PrivateBrowserOnboardingYouTubeAdFree) self).m;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.PrivateBrowserOnboardingViewModel.class);
        return o0;
    }

    /** F(Lcom/adguard/android/ui/fragment/private_browser_onboarding/PrivateBrowserOnboardingYouTubeAdFree;Landroid/view/View;)V */
    public static void F(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        arg2 = ((api.androidx.fragment.app.Fragment) arg1).getActivity();
        o0 = ((api.com.adguard.android.ui.fragment.private_browser_onboarding.PrivateBrowserOnboardingYouTubeAdFree) arg1).getVm();
        o1 = ((api.com.adguard.android.ui.fragment.private_browser_onboarding.PrivateBrowserOnboardingYouTubeAdFree) arg1).D();
        api.v2.RelatedToPrivateBrowserOnboardingExtensions.a(arg1, arg2, o0, o1);
        return;
    }

    /** G(Lcom/adguard/android/ui/fragment/private_browser_onboarding/PrivateBrowserOnboardingYouTubeAdFree;Landroid/view/View;)V */
    public static void G(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        iA1 = api.e.f.g5;
        i0 = 0;
        o0 = null;
        i1 = 2;
        api.Z4.NavigationFragment.p(arg1, iA1, o0, i1, o0);
        return;
    }

    /** D()Lz/e; */
    public static Object D(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.z.EventRefererPage.PrivateBrowserOnboardingScreen;
        return o0;
    }

    /** c()LJ3/k; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.private_browser_onboarding.PrivateBrowserOnboardingYouTubeAdFree) self).D();
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.g(inflater, savedInstanceState);
        iA3 = api.e.g.T1;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    ((api.P1.BackButtonTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
                    iA2 = api.e.f.i2;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    o0 = "findViewById(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(savedInstanceState, o0);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.android.widget.ImageView.class);
                    i1 = api.e.f.t7;
                    o1 = ((api.android.view.View) view).findViewById(i1);
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o0);
                    o1 = bridge.Runtime.cast(o1, api.android.widget.Button.class);
                    i2 = api.e.f.m9;
                    view = ((api.android.view.View) view).findViewById(i2);
                    api.kotlin.jvm.internal.Intrinsics.f(view, o0);
                    view = bridge.Runtime.cast(view, api.android.widget.TextView.class);
                    o0 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    i2 = 0;
                    o2 = null;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i3 = api.e.l.bt;
                    i4 = 0;
                    o4 = null;
                    o5 = new api.java.lang.Object[i4];
                    if (i3 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o2 = api.java.util.Arrays.copyOf(o5, i4);
                    o0 = ((api.android.content.Context) o0).getString(i3, o2);
                    i2 = 63;
                    o2 = api.androidx.core.text.HtmlCompat.fromHtml(o0, i2);
                case 4:
                    ((api.android.widget.TextView) view).setText(o2);
                    view = api.c2.e.$allocate();
                    ((api.c2.e) view).$init(self);
                    ((api.android.view.View) savedInstanceState).setOnClickListener(view);
                    view = api.c2.f.$allocate();
                    ((api.c2.f) view).$init(self);
                    ((api.android.view.View) o1).setOnClickListener(view);
                    return;
            }
        }
    }
}
