package lowered.com.adguard.android.ui.fragment.tv.auth;

/** TvSuccessLicenseOrTrialActivatedFragment.kt (com.adguard.android.ui.fragment.tv.auth.TvSuccessLicenseOrTrialActivatedFragment) */
public final class TvSuccessLicenseOrTrialActivatedFragment {
    /** Lcom/adguard/android/ui/fragment/tv/auth/TvSuccessLicenseOrTrialActivatedFragment$a; */
    public static Object l;
    /** Landroid/widget/Button; */
    public Object greatButton;
    /** Lm6/g; */
    public Object k;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.tv.auth.TvSuccessLicenseOrTrialActivatedFragment$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.auth.TvSuccessLicenseOrTrialActivatedFragment$a) o0).$init(o1);
        api.com.adguard.android.ui.fragment.tv.auth.TvSuccessLicenseOrTrialActivatedFragment.l = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.G1.TvFocusableNavigationFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.tv.auth.TvSuccessLicenseOrTrialActivatedFragment$d.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.auth.TvSuccessLicenseOrTrialActivatedFragment$d) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.tv.auth.TvSuccessLicenseOrTrialActivatedFragment$e.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.auth.TvSuccessLicenseOrTrialActivatedFragment$e) o2).$init(self);
        o3 = api.m6.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.tv.auth.TvSuccessLicenseOrTrialActivatedFragment$f.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.auth.TvSuccessLicenseOrTrialActivatedFragment$f) o4).$init(o2);
        o2 = api.m6.h.b(o3, o4);
        o3 = api.b2.TvSuccessLicenseOrTrialActivatedViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.tv.auth.TvSuccessLicenseOrTrialActivatedFragment$g.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.auth.TvSuccessLicenseOrTrialActivatedFragment$g) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.tv.auth.TvSuccessLicenseOrTrialActivatedFragment$h.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.auth.TvSuccessLicenseOrTrialActivatedFragment$h) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.tv.auth.TvSuccessLicenseOrTrialActivatedFragment) self).k = o0;
        return;
    }

    /** n(Lcom/adguard/android/ui/fragment/tv/auth/TvSuccessLicenseOrTrialActivatedFragment;Landroid/view/View;)V */
    public static void n(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.auth.TvSuccessLicenseOrTrialActivatedFragment.r(arg1, arg2);
        return;
    }

    /** o(Lcom/adguard/android/ui/fragment/tv/auth/TvSuccessLicenseOrTrialActivatedFragment;Landroid/view/View;)V */
    public static void o(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.auth.TvSuccessLicenseOrTrialActivatedFragment.s(arg1, arg2);
        return;
    }

    /** p(Lcom/adguard/android/ui/fragment/tv/auth/TvSuccessLicenseOrTrialActivatedFragment;)Landroid/widget/Button; */
    public static Object p(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.auth.TvSuccessLicenseOrTrialActivatedFragment) arg1).greatButton;
        return arg1;
    }

    /** r(Lcom/adguard/android/ui/fragment/tv/auth/TvSuccessLicenseOrTrialActivatedFragment;Landroid/view/View;)V */
    public static void r(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.androidx.fragment.app.Fragment) arg1).getActivity();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.androidx.fragment.app.Fragment) arg1).getLifecycle();
                    o2 = "<get-lifecycle>(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    api.kotlin.jvm.internal.Intrinsics.c(arg2);
                    api.G1.RelatedToTvLicenseExtensions.d(arg1, o0, o1, arg2);
                    return;
            }
        }
    }

    /** s(Lcom/adguard/android/ui/fragment/tv/auth/TvSuccessLicenseOrTrialActivatedFragment;Landroid/view/View;)V */
    public static void s(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
        ((api.com.adguard.android.ui.fragment.tv.auth.TvSuccessLicenseOrTrialActivatedFragment) arg1).t();
        return;
    }

    /** l()Z */
    public static int l(Object self) throws Throwable {
        int i0 = 0;
        ((api.com.adguard.android.ui.fragment.tv.auth.TvSuccessLicenseOrTrialActivatedFragment) self).t();
        i0 = 1;
        return i0;
    }

    /** m()Landroid/view/View; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.auth.TvSuccessLicenseOrTrialActivatedFragment) self).greatButton;
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.f(inflater, savedInstanceState);
        iA3 = api.e.f.B0;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.f(view, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(view, savedInstanceState);
                    savedInstanceState = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    i0 = 0;
                    o0 = null;
                    if (savedInstanceState == null) { block = 4; continue; }
                case 1:
                    savedInstanceState = ((api.android.app.Activity) savedInstanceState).getIntent();
                    if (savedInstanceState == null) { block = 4; continue; }
                case 2:
                    savedInstanceState = ((api.android.content.Intent) savedInstanceState).getExtras();
                    if (savedInstanceState == null) { block = 4; continue; }
                case 3:
                    o1 = "activation_type_key";
                    savedInstanceState = ((api.android.os.Bundle) savedInstanceState).getSerializable(o1);
                    block = 5; continue;
                case 4:
                    savedInstanceState = o0;
                case 5:
                    i1 = (savedInstanceState instanceof api.P1.ActivationStrategy ? 1 : 0);
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.P1.ActivationStrategy.class);
                    block = 8; continue;
                case 7:
                    savedInstanceState = o0;
                case 8:
                    if (savedInstanceState != null) { block = 10; continue; }
                case 9:
                    iA1 = 0;
                    view = null;
                    iA2 = 3;
                    api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.c(self, iA1, o0, iA2, o0);
                    return;
                case 10:
                    i0 = api.e.e.F1;
                    o0 = ((api.android.view.View) view).findViewById(i0);
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.android.widget.TextView.class);
                    i0 = api.e.e.y1;
                    o0 = ((api.android.view.View) view).findViewById(i0);
                    o4 = o0;
                    o4 = bridge.Runtime.cast(o4, api.android.widget.TextView.class);
                    i0 = api.e.e.Z;
                    o0 = ((api.android.view.View) view).findViewById(i0);
                    o7 = o0;
                    o7 = bridge.Runtime.cast(o7, api.android.view.ViewGroup.class);
                    i0 = api.e.e.c1;
                    o6 = ((api.android.view.View) view).findViewById(i0);
                    i0 = api.e.e.Q;
                    o0 = ((api.android.view.View) view).findViewById(i0);
                    o5 = o0;
                    o5 = bridge.Runtime.cast(o5, api.android.widget.Button.class);
                    o0 = api.H1.d.$allocate();
                    ((api.H1.d) o0).$init(self);
                    ((api.android.view.View) o5).setOnClickListener(o0);
                    i0 = api.e.e.B0;
                    view = ((api.android.view.View) view).findViewById(i0);
                    view = bridge.Runtime.cast(view, api.android.widget.Button.class);
                    o0 = api.H1.e.$allocate();
                    ((api.H1.e) o0).$init(self);
                    ((api.android.view.View) view).setOnClickListener(o0);
                    ((api.com.adguard.android.ui.fragment.tv.auth.TvSuccessLicenseOrTrialActivatedFragment) self).greatButton = view;
                    view = ((api.com.adguard.android.ui.fragment.tv.auth.TvSuccessLicenseOrTrialActivatedFragment) self).getVm();
                    view = ((api.b2.TvSuccessLicenseOrTrialActivatedViewModel) view).d();
                    o0 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o1 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    o8 = api.com.adguard.android.ui.fragment.tv.auth.TvSuccessLicenseOrTrialActivatedFragment$b.$allocate();
                    o1 = o8;
                    o3 = self;
                    ((api.com.adguard.android.ui.fragment.tv.auth.TvSuccessLicenseOrTrialActivatedFragment$b) o1).$init(o2, o3, o4, o5, o6, o7);
                    o1 = api.com.adguard.android.ui.fragment.tv.auth.TvSuccessLicenseOrTrialActivatedFragment$c.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.auth.TvSuccessLicenseOrTrialActivatedFragment$c) o1).$init(o8);
                    ((api.c4.RealTimeLiveData) view).observe(o0, o1);
                    view = ((api.com.adguard.android.ui.fragment.tv.auth.TvSuccessLicenseOrTrialActivatedFragment) self).getVm();
                    ((api.b2.TvSuccessLicenseOrTrialActivatedViewModel) view).e(savedInstanceState);
                    return;
            }
        }
    }

    /** q()Lb2/E; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.auth.TvSuccessLicenseOrTrialActivatedFragment) self).k;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.b2.TvSuccessLicenseOrTrialActivatedViewModel.class);
        return o0;
    }

    /** t()V */
    public static void t(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, o9 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o9 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o9 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.c4.Navigation.a;
                    i7 = 60;
                    i8 = 0;
                    o8 = null;
                    o2 = api.com.adguard.android.ui.activity.tv.TvMainActivity.class;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    o1 = o9;
                    api.c4.Navigation.i(o0, o1, o2, o3, o4, o5, i6, i7, o8);
                    ((api.android.app.Activity) o9).finish();
                    return;
            }
        }
    }
}
