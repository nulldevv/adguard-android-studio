package lowered.com.adguard.android.ui.fragment.tv.onboarding;

/** TvOnboardingWelcomeFragment.kt (com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment) */
public final class TvOnboardingWelcomeFragment {
    /** Lm6/g; */
    public Object settingsManager;
    /** Lm6/g; */
    public Object eventsManager;
    /** Landroid/widget/Button; */
    public Object button;
    /** Landroid/view/View; */
    public Object topShadow;
    /** Landroid/view/View; */
    public Object bottomShadow;
    /** Landroid/widget/ScrollView; */
    public Object scrollView;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITC; */
    public Object privacyPolicy;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITC; */
    public Object technicalData;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITC; */
    public Object crashReports;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.W3.NavigationFragment) self).$init();
        o0 = api.y2.d.a;
        o0 = api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment$d.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment$d) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment) self).settingsManager = o0;
        o0 = api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment$e.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment$e) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment) self).eventsManager = o0;
        return;
    }

    /** m(Lcom/adguard/android/ui/fragment/tv/onboarding/TvOnboardingWelcomeFragment;Landroid/view/View;)V */
    public static void m(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment.u(arg1, arg2);
        return;
    }

    /** n(Lcom/adguard/android/ui/fragment/tv/onboarding/TvOnboardingWelcomeFragment;)LM2/s; */
    public static Object n(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment) arg1).getEventsManager();
        return arg1;
    }

    /** o(Lcom/adguard/android/ui/fragment/tv/onboarding/TvOnboardingWelcomeFragment;)LU0/a; */
    public static Object o(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment) arg1).getSettingsManager();
        return arg1;
    }

    /** r()LM2/s; */
    public static Object getEventsManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment) self).eventsManager;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.M2.EventsManager.class);
        return o0;
    }

    /** s()LU0/a; */
    public static Object getSettingsManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment) self).settingsManager;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.U0.SettingsManager.class);
        return o0;
    }

    /** u(Lcom/adguard/android/ui/fragment/tv/onboarding/TvOnboardingWelcomeFragment;Landroid/view/View;)V */
    public static void u(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        api.kotlin.jvm.internal.Intrinsics.c(arg2);
        i0 = api.e.e.j;
        ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment) arg1).q(arg2, i0);
        return;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.f(inflater, savedInstanceState);
        iA3 = api.e.f.c0;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.f(view, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(view, savedInstanceState);
                    iA2 = api.e.e.G1;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment) self).topShadow = savedInstanceState;
                    iA2 = api.e.e.L;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment) self).bottomShadow = savedInstanceState;
                    iA2 = api.e.e.q1;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.android.widget.ScrollView.class);
                    ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment) self).scrollView = savedInstanceState;
                    iA2 = api.e.e.d1;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITC.class);
                    ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment) self).privacyPolicy = savedInstanceState;
                    iA2 = api.e.e.E1;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITC.class);
                    ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment) self).technicalData = savedInstanceState;
                    iA2 = api.e.e.e0;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITC.class);
                    ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment) self).crashReports = savedInstanceState;
                    savedInstanceState = ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment) self).t(view);
                    ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment) self).button = savedInstanceState;
                    savedInstanceState = ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment) self).scrollView;
                    if (savedInstanceState == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment) self).topShadow;
                    o1 = ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment) self).bottomShadow;
                    api.com.adguard.mobile.multikit.common.ui.extension.TvExtensions.k(savedInstanceState, o0, o1);
                case 2:
                    savedInstanceState = ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment) self).scrollView;
                    if (savedInstanceState == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment) self).privacyPolicy;
                    o1 = ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment) self).crashReports;
                    api.com.adguard.mobile.multikit.common.ui.extension.TvExtensions.h(savedInstanceState, o0, o1);
                case 4:
                    savedInstanceState = ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment) self).button;
                    ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment) self).w(view, savedInstanceState);
                    ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment) self).x(view);
                    ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment) self).v(view);
                    return;
            }
        }
    }

    /** p(Landroid/view/View;Landroidx/navigation/NavController;I)V */
    public static void p(Object self, Object view, Object currentNavController, int destinationId) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    view = ((api.android.view.View) view).getParent();
                    i0 = (view instanceof api.android.view.View ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    view = bridge.Runtime.cast(view, api.android.view.View.class);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    view = null;
                case 3:
                    if (view == null) { block = 6; continue; }
                case 4:
                    o0 = api.androidx.navigation.Navigation.findNavController(view);
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(currentNavController, o0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment) self).p(view, currentNavController, destinationId);
                    block = 7; continue;
                case 6:
                    currentNavController = "null cannot be cast to non-null type android.view.View";
                    api.kotlin.jvm.internal.Intrinsics.d(view, currentNavController);
                    view = api.androidx.navigation.Navigation.findNavController(view);
                    ((api.androidx.navigation.NavController) view).navigate(destinationId);
                case 7:
                    return;
            }
        }
    }

    /** q(Landroid/view/View;I)V */
    public static void q(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.navigation.Navigation.findNavController(arg1);
        ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment) self).p(arg1, o0, arg2);
        return;
    }

    /** t(Landroid/view/View;)Landroid/widget/Button; */
    public static Object t(Object self, Object view) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = api.e.e.N;
        view = ((api.android.view.View) view).findViewById(i0);
        view = bridge.Runtime.cast(view, api.android.widget.Button.class);
        o0 = ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment) self).getSettingsManager();
        i0 = ((api.U0.SettingsManager) o0).T();
        ((api.android.view.View) view).setEnabled(i0);
        o0 = ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment) self).getSettingsManager();
        i0 = ((api.U0.SettingsManager) o0).T();
        ((api.android.view.View) view).setFocusable(i0);
        o0 = api.J1.d.$allocate();
        ((api.J1.d) o0).$init(self);
        ((api.android.view.View) view).setOnClickListener(o0);
        return view;
    }

    /** v(Landroid/view/View;)Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITC; */
    public static Object v(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = api.e.e.e0;
        view = ((api.android.view.View) view).findViewById(i0);
        view = bridge.Runtime.cast(view, api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITC.class);
        o0 = ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment) self).getSettingsManager();
        i0 = ((api.U0.SettingsManager) o0).f();
        o1 = api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment$a.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment$a) o1).$init(self);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITC) view).m(i0, o1);
        return view;
    }

    /** w(Landroid/view/View;Landroid/widget/Button;)Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITC; */
    public static Object w(Object self, Object view, Object continueButton) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = api.e.e.d1;
        view = ((api.android.view.View) view).findViewById(i0);
        view = bridge.Runtime.cast(view, api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITC.class);
        o0 = ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment) self).getSettingsManager();
        i0 = ((api.U0.SettingsManager) o0).T();
        o1 = api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment$b.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment$b) o1).$init(continueButton, self);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITC) view).m(i0, o1);
        return view;
    }

    /** x(Landroid/view/View;)Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITC; */
    public static Object x(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = api.e.e.E1;
        view = ((api.android.view.View) view).findViewById(i0);
        view = bridge.Runtime.cast(view, api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITC.class);
        o0 = ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment) self).getSettingsManager();
        i0 = ((api.U0.SettingsManager) o0).m();
        o1 = api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment$c.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment$c) o1).$init(self);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITC) view).m(i0, o1);
        return view;
    }
}
