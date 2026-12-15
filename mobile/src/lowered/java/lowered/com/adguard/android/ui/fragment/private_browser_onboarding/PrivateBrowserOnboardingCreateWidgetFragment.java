package lowered.com.adguard.android.ui.fragment.private_browser_onboarding;

/** PrivateBrowserOnboardingCreateWidgetFragment.kt (com.adguard.android.ui.fragment.private_browser_onboarding.PrivateBrowserOnboardingCreateWidgetFragment) */
public final class PrivateBrowserOnboardingCreateWidgetFragment {
    /** Le7/g; */
    public Object m;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0;
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.private_browser_onboarding.PrivateBrowserOnboardingCreateWidgetFragment$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.private_browser_onboarding.PrivateBrowserOnboardingCreateWidgetFragment$a) o0).$init(o1);
        o2 = api.I2.PrivateBrowserOnboardingViewModel.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o3 = api.com.adguard.android.ui.fragment.private_browser_onboarding.PrivateBrowserOnboardingCreateWidgetFragment$b.$allocate();
        ((api.com.adguard.android.ui.fragment.private_browser_onboarding.PrivateBrowserOnboardingCreateWidgetFragment$b) o3).$init(self);
        o4 = api.com.adguard.android.ui.fragment.private_browser_onboarding.PrivateBrowserOnboardingCreateWidgetFragment$c.$allocate();
        ((api.com.adguard.android.ui.fragment.private_browser_onboarding.PrivateBrowserOnboardingCreateWidgetFragment$c) o4).$init(o1, self);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o2, o3, o4, o0);
        ((api.com.adguard.android.ui.fragment.private_browser_onboarding.PrivateBrowserOnboardingCreateWidgetFragment) self).m = o0;
        return;
    }

    /** B(Lcom/adguard/android/ui/fragment/private_browser_onboarding/PrivateBrowserOnboardingCreateWidgetFragment;Landroid/view/View;)V */
    public static void B(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.private_browser_onboarding.PrivateBrowserOnboardingCreateWidgetFragment.G(arg1, arg2);
        return;
    }

    /** C(Lcom/adguard/android/ui/fragment/private_browser_onboarding/PrivateBrowserOnboardingCreateWidgetFragment;Landroid/view/View;)V */
    public static void C(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.private_browser_onboarding.PrivateBrowserOnboardingCreateWidgetFragment.F(arg1, arg2);
        return;
    }

    /** F(Lcom/adguard/android/ui/fragment/private_browser_onboarding/PrivateBrowserOnboardingCreateWidgetFragment;Landroid/view/View;)V */
    public static void F(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        arg2 = ((api.androidx.fragment.app.Fragment) arg1).getActivity();
        o0 = ((api.com.adguard.android.ui.fragment.private_browser_onboarding.PrivateBrowserOnboardingCreateWidgetFragment) arg1).getVm();
        o1 = ((api.com.adguard.android.ui.fragment.private_browser_onboarding.PrivateBrowserOnboardingCreateWidgetFragment) arg1).D();
        api.v2.RelatedToPrivateBrowserOnboardingExtensions.a(arg1, arg2, o0, o1);
        return;
    }

    /** G(Lcom/adguard/android/ui/fragment/private_browser_onboarding/PrivateBrowserOnboardingCreateWidgetFragment;Landroid/view/View;)V */
    public static void G(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        arg2 = ((api.androidx.fragment.app.Fragment) arg1).getActivity();
        o0 = ((api.com.adguard.android.ui.fragment.private_browser_onboarding.PrivateBrowserOnboardingCreateWidgetFragment) arg1).getVm();
        o1 = ((api.com.adguard.android.ui.fragment.private_browser_onboarding.PrivateBrowserOnboardingCreateWidgetFragment) arg1).D();
        api.v2.RelatedToPrivateBrowserOnboardingExtensions.a(arg1, arg2, o0, o1);
        return;
    }

    /** D()Lz/e; */
    public static Object D(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.z.EventRefererPage.PrivateBrowserOnboardingScreen;
        return o0;
    }

    /** E()LI2/Q; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.private_browser_onboarding.PrivateBrowserOnboardingCreateWidgetFragment) self).m;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.PrivateBrowserOnboardingViewModel.class);
        return o0;
    }

    /** c()LJ3/k; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.private_browser_onboarding.PrivateBrowserOnboardingCreateWidgetFragment) self).D();
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.g(inflater, savedInstanceState);
        iA3 = api.e.g.R1;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0, iA2 = 0;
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
                    o2 = ((api.android.view.View) view).findViewById(i2);
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o0);
                    o2 = bridge.Runtime.cast(o2, api.android.widget.TextView.class);
                    view = ((api.android.view.View) view).getContext();
                    o0 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(view, o0);
                    i0 = api.e.l.at;
                    i3 = 0;
                    o3 = null;
                    o4 = new api.java.lang.Object[i3];
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    view = null;
                    block = 3; continue;
                case 2:
                    o3 = api.java.util.Arrays.copyOf(o4, i3);
                    view = ((api.android.content.Context) view).getString(i0, o3);
                    i0 = 63;
                    view = api.androidx.core.text.HtmlCompat.fromHtml(view, i0);
                case 3:
                    ((api.android.widget.TextView) o2).setText(view);
                    view = api.c2.a.$allocate();
                    ((api.c2.a) view).$init(self);
                    ((api.android.view.View) savedInstanceState).setOnClickListener(view);
                    view = api.c2.b.$allocate();
                    ((api.c2.b) view).$init(self);
                    ((api.android.view.View) o1).setOnClickListener(view);
                    return;
            }
        }
    }
}
