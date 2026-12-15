package lowered.com.adguard.android.ui.fragment.tv;

/** TvHomeFragment.kt (com.adguard.android.ui.fragment.tv.TvHomeFragment) */
public final class TvHomeFragment {
    /** Lm6/g; */
    public Object j;
    /** Lm6/g; */
    public Object localization;
    /** Lcom/adguard/android/ui/fragment/tv/TvHomeFragment$a; */
    public Object protectionsStatusViewsWrapper;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.G1.TvFocusableNavigationFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$j.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$j) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$k.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$k) o2).$init(self);
        o3 = api.m6.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$l.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$l) o4).$init(o2);
        o2 = api.m6.h.b(o3, o4);
        o3 = api.b2.TvHomeViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$m.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$m) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$n.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$n) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment) self).j = o0;
        o0 = api.y2.d.a;
        o0 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$i.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$i) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment) self).localization = o0;
        return;
    }

    /** n(Lcom/adguard/android/ui/fragment/tv/TvHomeFragment;)LB4/f; */
    public static Object n(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment) arg1).getLocalization();
        return arg1;
    }

    /** o(Lcom/adguard/android/ui/fragment/tv/TvHomeFragment;)Lcom/adguard/android/ui/fragment/tv/TvHomeFragment$a; */
    public static Object o(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment) arg1).protectionsStatusViewsWrapper;
        return arg1;
    }

    /** p(Lcom/adguard/android/ui/fragment/tv/TvHomeFragment;)Lb2/w; */
    public static Object p(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment) arg1).getVm();
        return arg1;
    }

    /** q(Lcom/adguard/android/ui/fragment/tv/TvHomeFragment;Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity$b;)V */
    public static void q(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment) arg1).u(arg2);
        return;
    }

    /** r(Lcom/adguard/android/ui/fragment/tv/TvHomeFragment;I)V */
    public static void r(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment) arg1).v(arg2);
        return;
    }

    /** s()LB4/f; */
    public static Object getLocalization(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment) self).localization;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.B4.Localization.class);
        return o0;
    }

    /** m()Landroid/view/View; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment) self).protectionsStatusViewsWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$a) o0).getMainSwitch();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.f(inflater, savedInstanceState);
        iA3 = api.e.f.T;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment) self).getVm();
        ((api.b2.TvHomeViewModel) o0).t();
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment) self).getVm();
        ((api.b2.TvHomeViewModel) o0).u();
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment) self).getVm();
        ((api.b2.TvHomeViewModel) o0).s();
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.f(view, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(view, savedInstanceState);
                    savedInstanceState = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$c.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$c) savedInstanceState).$init(self, view);
                    o0 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$a.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$a) o0).$init(self, view);
                    ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment) self).protectionsStatusViewsWrapper = o0;
                    view = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment) self).getVm();
                    view = ((api.b2.TvHomeViewModel) view).getStatisticsConfigurationLiveData();
                    o0 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o1 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    o2 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$d.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$d) o2).$init(savedInstanceState);
                    savedInstanceState = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$h.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$h) savedInstanceState).$init(o2);
                    ((api.c4.RealTimeLiveData) view).observe(o0, savedInstanceState);
                    view = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment) self).getVm();
                    view = ((api.b2.TvHomeViewModel) view).getFullFunctionalityStrategyLiveData();
                    savedInstanceState = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    api.kotlin.jvm.internal.Intrinsics.e(savedInstanceState, o1);
                    o0 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$e.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$e) o0).$init(self);
                    o2 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$h.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$h) o2).$init(o0);
                    ((api.c4.RealTimeLiveData) view).observe(savedInstanceState, o2);
                    view = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment) self).protectionsStatusViewsWrapper;
                    if (view == null) { block = 2; continue; }
                case 1:
                    savedInstanceState = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment) self).getVm();
                    savedInstanceState = ((api.b2.TvHomeViewModel) savedInstanceState).k();
                    ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$a) view).e(savedInstanceState);
                case 2:
                    view = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment) self).getVm();
                    view = ((api.b2.TvHomeViewModel) view).getStateInfoLiveData();
                    savedInstanceState = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    api.kotlin.jvm.internal.Intrinsics.e(savedInstanceState, o1);
                    o0 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$f.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$f) o0).$init(self);
                    o2 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$h.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$h) o2).$init(o0);
                    ((api.c4.RealTimeLiveData) view).observe(savedInstanceState, o2);
                    view = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment) self).getVm();
                    ((api.b2.TvHomeViewModel) view).r();
                    view = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment) self).getVm();
                    view = ((api.b2.TvHomeViewModel) view).getUiEffectLiveData();
                    savedInstanceState = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    api.kotlin.jvm.internal.Intrinsics.e(savedInstanceState, o1);
                    o0 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$g.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$g) o0).$init(self);
                    o1 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment$h.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$h) o1).$init(o0);
                    ((api.c4.RealTimeLiveData) view).observe(savedInstanceState, o1);
                    return;
            }
        }
    }

    /** t()Lb2/w; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment) self).j;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.b2.TvHomeViewModel.class);
        return o0;
    }

    /** u(Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity$b;)V */
    public static void u(Object self, Object expiredType) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.c4.Navigation.a;
                    o1 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    o3 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o3).$init();
                    o2 = "expired_type_key";
                    ((api.android.os.Bundle) o3).putSerializable(o2, expiredType);
                    expiredType = api.m6.Unit.a;
                    i7 = 56;
                    i8 = 0;
                    o8 = null;
                    o2 = api.com.adguard.android.ui.activity.tv.TvLicenseOrTrialExpiredActivity.class;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    api.c4.Navigation.i(o0, o1, o2, o3, o4, o5, i6, i7, o8);
                    expiredType = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment) self).getVm();
                    ((api.b2.TvHomeViewModel) expiredType).w();
                    expiredType = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (expiredType == null) { block = 2; continue; }
                case 1:
                    ((api.android.app.Activity) expiredType).finish();
                case 2:
                    return;
            }
        }
    }

    /** v(I)V */
    public static void v(Object self, int navGraphId) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i0 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment) self).getVm();
                    i0 = ((api.b2.TvHomeViewModel) o0).j();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o2 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o3 = ((api.androidx.fragment.app.Fragment) self).getLifecycle();
                    o0 = "<get-lifecycle>(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o3, o0);
                    o7 = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment) self).m();
                    i8 = 48;
                    i9 = 0;
                    o9 = null;
                    o1 = "Stale integration update";
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i4 = navGraphId;
                    api.G3.TvDialog$d.d(o1, o2, o3, i4, i5, o6, o7, i8, o9);
                    return;
            }
        }
    }
}
