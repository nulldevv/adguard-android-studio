package lowered.com.adguard.android.ui.fragment.private_browser_onboarding;

/** com.adguard.android.ui.fragment.private_browser_onboarding.PrivateBrowserOnboardingCreateWidgetFragment */
public final class PrivateBrowserOnboardingCreateWidgetFragment {
    /** Le7/g; */
    public Object m;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0;
        ((api.P1.j) self).$init();
        o0 = api.com.adguard.android.ui.fragment.private_browser_onboarding.PrivateBrowserOnboardingCreateWidgetFragment$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.private_browser_onboarding.PrivateBrowserOnboardingCreateWidgetFragment$a) o0).$init(o1);
        o2 = api.I2.Q.class;
        o2 = api.kotlin.jvm.internal.H.b(o2);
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
        api.kotlin.jvm.internal.p.g(arg1, arg2);
        arg2 = ((api.androidx.fragment.app.Fragment) arg1).getActivity();
        o0 = ((api.com.adguard.android.ui.fragment.private_browser_onboarding.PrivateBrowserOnboardingCreateWidgetFragment) arg1).E();
        o1 = ((api.com.adguard.android.ui.fragment.private_browser_onboarding.PrivateBrowserOnboardingCreateWidgetFragment) arg1).D();
        api.v2.y.a(arg1, arg2, o0, o1);
        return;
    }

    /** G(Lcom/adguard/android/ui/fragment/private_browser_onboarding/PrivateBrowserOnboardingCreateWidgetFragment;Landroid/view/View;)V */
    public static void G(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        arg2 = "this$0";
        api.kotlin.jvm.internal.p.g(arg1, arg2);
        arg2 = ((api.androidx.fragment.app.Fragment) arg1).getActivity();
        o0 = ((api.com.adguard.android.ui.fragment.private_browser_onboarding.PrivateBrowserOnboardingCreateWidgetFragment) arg1).E();
        o1 = ((api.com.adguard.android.ui.fragment.private_browser_onboarding.PrivateBrowserOnboardingCreateWidgetFragment) arg1).D();
        api.v2.y.a(arg1, arg2, o0, o1);
        return;
    }

    /** D()Lz/e; */
    public static Object D(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.z.e.PrivateBrowserOnboardingScreen;
        return o0;
    }

    /** E()LI2/Q; */
    public static Object E(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.private_browser_onboarding.PrivateBrowserOnboardingCreateWidgetFragment) self).m;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.Q.class);
        return o0;
    }

    /** c()LJ3/k; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.private_browser_onboarding.PrivateBrowserOnboardingCreateWidgetFragment) self).D();
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        arg3 = "inflater";
        api.kotlin.jvm.internal.p.g(arg1, arg3);
        iA3 = api.e.g.R1;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
        return arg1;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    ((api.P1.j) self).$parent$onViewCreated(arg1, arg2);
                    iA2 = api.e.f.i2;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    o0 = "findViewById(...)";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    arg2 = bridge.Runtime.cast(arg2, api.android.widget.ImageView.class);
                    i1 = api.e.f.t7;
                    o1 = ((api.android.view.View) arg1).findViewById(i1);
                    api.kotlin.jvm.internal.p.f(o1, o0);
                    o1 = bridge.Runtime.cast(o1, api.android.widget.Button.class);
                    i2 = api.e.f.m9;
                    o2 = ((api.android.view.View) arg1).findViewById(i2);
                    api.kotlin.jvm.internal.p.f(o2, o0);
                    o2 = bridge.Runtime.cast(o2, api.android.widget.TextView.class);
                    arg1 = ((api.android.view.View) arg1).getContext();
                    o0 = "getContext(...)";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    i0 = api.e.l.at;
                    i3 = 0;
                    o3 = null;
                    o4 = new api.java.lang.Object[i3];
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    o3 = api.java.util.Arrays.copyOf(o4, i3);
                    arg1 = ((api.android.content.Context) arg1).getString(i0, o3);
                    i0 = 63;
                    arg1 = api.androidx.core.text.HtmlCompat.fromHtml(arg1, i0);
                case 3:
                    ((api.android.widget.TextView) o2).setText(arg1);
                    arg1 = api.c2.a.$allocate();
                    ((api.c2.a) arg1).$init(self);
                    ((api.android.view.View) arg2).setOnClickListener(arg1);
                    arg1 = api.c2.b.$allocate();
                    ((api.c2.b) arg1).$init(self);
                    ((api.android.view.View) o1).setOnClickListener(arg1);
                    return;
            }
        }
    }
}
