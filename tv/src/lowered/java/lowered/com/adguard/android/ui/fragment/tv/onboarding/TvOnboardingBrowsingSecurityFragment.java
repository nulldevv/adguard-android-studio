package lowered.com.adguard.android.ui.fragment.tv.onboarding;

/** TvOnboardingBrowsingSecurityFragment.kt (com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingBrowsingSecurityFragment) */
public final class TvOnboardingBrowsingSecurityFragment {
    /** Landroid/widget/Button; */
    public Object button;
    /** Lm6/g; */
    public Object k;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.G1.TvFocusableNavigationFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingBrowsingSecurityFragment$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingBrowsingSecurityFragment$a) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingBrowsingSecurityFragment$b.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingBrowsingSecurityFragment$b) o2).$init(self);
        o3 = api.m6.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingBrowsingSecurityFragment$c.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingBrowsingSecurityFragment$c) o4).$init(o2);
        o2 = api.m6.h.b(o3, o4);
        o3 = api.b2.TvOnboardingBrowsingSecurityViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingBrowsingSecurityFragment$d.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingBrowsingSecurityFragment$d) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingBrowsingSecurityFragment$e.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingBrowsingSecurityFragment$e) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingBrowsingSecurityFragment) self).k = o0;
        return;
    }

    /** n(Lcom/adguard/android/ui/fragment/tv/onboarding/TvOnboardingBrowsingSecurityFragment;Landroid/view/View;)V */
    public static void n(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingBrowsingSecurityFragment.p(arg1, arg2);
        return;
    }

    /** p(Lcom/adguard/android/ui/fragment/tv/onboarding/TvOnboardingBrowsingSecurityFragment;Landroid/view/View;)V */
    public static void p(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
                    arg2 = ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingBrowsingSecurityFragment) arg1).getVm();
                    ((api.b2.TvOnboardingBrowsingSecurityViewModel) arg2).b();
                    o0 = api.c4.Navigation.a;
                    o1 = ((api.androidx.fragment.app.Fragment) arg1).getActivity();
                    i7 = 60;
                    i8 = 0;
                    o8 = null;
                    o2 = api.com.adguard.android.ui.activity.tv.TvAuthActivity.class;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    api.c4.Navigation.i(o0, o1, o2, o3, o4, o5, i6, i7, o8);
                    arg1 = ((api.androidx.fragment.app.Fragment) arg1).getActivity();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.android.app.Activity) arg1).finish();
                case 2:
                    return;
            }
        }
    }

    /** m()Landroid/view/View; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingBrowsingSecurityFragment) self).button;
        return o0;
    }

    /** o()Lb2/z; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingBrowsingSecurityFragment) self).k;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.b2.TvOnboardingBrowsingSecurityViewModel.class);
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.f(inflater, savedInstanceState);
        iA3 = api.e.f.W;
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
                    ((api.com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingBrowsingSecurityFragment) self).button = view;
                    if (view == null) { block = 2; continue; }
                case 1:
                    savedInstanceState = api.J1.b.$allocate();
                    ((api.J1.b) savedInstanceState).$init(self);
                    ((api.android.view.View) view).setOnClickListener(savedInstanceState);
                case 2:
                    return;
            }
        }
    }
}
