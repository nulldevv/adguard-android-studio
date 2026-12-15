package lowered.com.adguard.android.ui.fragment.tv.protection;

/** TvTrackingProtectionFragment.kt (com.adguard.android.ui.fragment.tv.protection.TvTrackingProtectionFragment) */
public final class TvTrackingProtectionFragment {
    /** Lm6/g; */
    public Object j;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.W3.NavigationFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.tv.protection.TvTrackingProtectionFragment$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.protection.TvTrackingProtectionFragment$c) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.tv.protection.TvTrackingProtectionFragment$d.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.protection.TvTrackingProtectionFragment$d) o2).$init(self);
        o3 = api.m6.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.tv.protection.TvTrackingProtectionFragment$e.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.protection.TvTrackingProtectionFragment$e) o4).$init(o2);
        o2 = api.m6.h.b(o3, o4);
        o3 = api.b2.TvTrackingProtectionViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.tv.protection.TvTrackingProtectionFragment$f.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.protection.TvTrackingProtectionFragment$f) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.tv.protection.TvTrackingProtectionFragment$g.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.protection.TvTrackingProtectionFragment$g) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.tv.protection.TvTrackingProtectionFragment) self).j = o0;
        return;
    }

    /** m(Lcom/adguard/android/ui/fragment/tv/protection/TvTrackingProtectionFragment;)Lb2/F; */
    public static Object m(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.protection.TvTrackingProtectionFragment) arg1).getVm();
        return arg1;
    }

    /** n()Lb2/F; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.protection.TvTrackingProtectionFragment) self).j;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.b2.TvTrackingProtectionViewModel.class);
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.f(inflater, savedInstanceState);
        iA3 = api.e.f.j0;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.f(view, o0);
        ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(view, savedInstanceState);
        iA2 = api.e.e.Y;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.androidx.constraintlayout.widget.ConstraintLayout.class);
        i0 = api.e.e.e1;
        o0 = ((api.android.view.View) view).findViewById(i0);
        o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
        i1 = api.e.e.J1;
        view = ((api.android.view.View) view).findViewById(i1);
        view = bridge.Runtime.cast(view, api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS.class);
        o1 = ((api.com.adguard.android.ui.fragment.tv.protection.TvTrackingProtectionFragment) self).getVm();
        o1 = ((api.b2.TvTrackingProtectionViewModel) o1).b();
        o2 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o3 = "getViewLifecycleOwner(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o2, o3);
        o3 = api.com.adguard.android.ui.fragment.tv.protection.TvTrackingProtectionFragment$a.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.protection.TvTrackingProtectionFragment$a) o3).$init(o0, savedInstanceState, view, self);
        view = api.com.adguard.android.ui.fragment.tv.protection.TvTrackingProtectionFragment$b.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.protection.TvTrackingProtectionFragment$b) view).$init(o3);
        ((api.c4.RealTimeLiveData) o1).observe(o2, view);
        view = ((api.com.adguard.android.ui.fragment.tv.protection.TvTrackingProtectionFragment) self).getVm();
        ((api.b2.TvTrackingProtectionViewModel) view).c();
        return;
    }
}
