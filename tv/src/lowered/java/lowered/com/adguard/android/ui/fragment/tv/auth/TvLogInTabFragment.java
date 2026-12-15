package lowered.com.adguard.android.ui.fragment.tv.auth;

/** TvLogInTabFragment.kt (com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment) */
public final class TvLogInTabFragment {
    /** Lcom/adguard/android/ui/fragment/tv/auth/TvLogInTabFragment$a; */
    public static Object l;
    /** Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView; */
    public Object tabNavigation;
    /** Lm6/g; */
    public Object k;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment$a) o0).$init(o1);
        api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment.l = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.G1.TvFocusableNavigationFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment$e.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment$e) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment$f.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment$f) o2).$init(self);
        o3 = api.m6.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment$g.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment$g) o4).$init(o2);
        o2 = api.m6.h.b(o3, o4);
        o3 = api.b2.TvLogInViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment$h.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment$h) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment$i.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment$i) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment) self).k = o0;
        return;
    }

    /** n(Landroid/view/View;Z)V */
    public static void n(Object arg1, int arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment.r(arg1, arg2);
        return;
    }

    /** o(Lcom/adguard/android/ui/fragment/tv/auth/TvLogInTabFragment;)Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView; */
    public static Object o(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment) arg1).tabNavigation;
        return arg1;
    }

    /** p(Lcom/adguard/android/ui/fragment/tv/auth/TvLogInTabFragment;)Lb2/y; */
    public static Object p(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment) arg1).getVm();
        return arg1;
    }

    /** r(Landroid/view/View;Z)V */
    public static void r(Object arg1, int arg2) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 8; continue; }
                case 1:
                    arg2 = (arg1 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (arg2 == 0) { block = 3; continue; }
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup.class);
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                case 4:
                    if (arg1 == null) { block = 8; continue; }
                case 5:
                    arg1 = api.androidx.core.view.ViewGroupKt.getChildren(arg1);
                    if (arg1 == null) { block = 8; continue; }
                case 6:
                    arg1 = api.U7.k.r(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.View.class);
                    if (arg1 == null) { block = 8; continue; }
                case 7:
                    ((api.android.view.View) arg1).requestFocus();
                case 8:
                    return;
            }
        }
    }

    /** l()Z */
    public static int l(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment) self).tabNavigation;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) o0).y();
                    i2 = 1;
                    if (i0 != i2) { block = 3; continue; }
                case 2:
                    i1 = i2;
                case 3:
                    return i1;
            }
        }
    }

    /** m()Landroid/view/View; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment) self).tabNavigation;
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.f(inflater, savedInstanceState);
        iA3 = api.e.f.z0;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onPause()V */
    public static void onPause(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.fragment.app.Fragment) self).$parent$onPause();
        o0 = ((api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment) self).getVm();
        ((api.b2.TvLogInViewModel) o0).i();
        return;
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
        o0 = ((api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment) self).getVm();
        i1 = 0;
        o1 = null;
        i2 = 1;
        api.b2.TvLogInViewModel.n(o0, o1, i2, o1);
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.f(view, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(view, savedInstanceState);
                    iA2 = api.e.e.Y0;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    i0 = 3;
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    if (savedInstanceState != null) { block = 2; continue; }
                case 1:
                    api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.c(self, i1, o2, i0, o2);
                    return;
                case 2:
                    o4 = api.T3.NavigationExtensions.a(savedInstanceState);
                    if (o4 != null) { block = 4; continue; }
                case 3:
                    api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.c(self, i1, o2, i0, o2);
                    return;
                case 4:
                    o0 = ((api.androidx.navigation.NavController) o4).getCurrentBackStackEntry();
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    i0 = api.e.g.y;
                    ((api.androidx.navigation.NavController) o4).setGraph(i0);
                case 6:
                    i0 = api.e.e.i1;
                    o0 = ((api.android.view.View) view).findViewById(i0);
                    o5 = o0;
                    o5 = bridge.Runtime.cast(o5, api.android.widget.ImageView.class);
                    i0 = api.e.e.k1;
                    o0 = ((api.android.view.View) view).findViewById(i0);
                    o6 = o0;
                    o6 = bridge.Runtime.cast(o6, api.android.widget.TextView.class);
                    i0 = api.e.e.e1;
                    o7 = ((api.android.view.View) view).findViewById(i0);
                    o0 = api.H1.c.$allocate();
                    ((api.H1.c) o0).$init();
                    ((api.android.view.View) savedInstanceState).setOnFocusChangeListener(o0);
                    iA2 = api.e.e.C1;
                    view = ((api.android.view.View) view).findViewById(iA2);
                    view = bridge.Runtime.cast(view, api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView.class);
                    ((api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment) self).tabNavigation = view;
                    if (view == null) { block = 8; continue; }
                case 7:
                    ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) view).x(o4);
                case 8:
                    view = ((api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment) self).tabNavigation;
                    if (view == null) { block = 10; continue; }
                case 9:
                    ((api.android.view.View) view).requestFocus();
                case 10:
                    view = ((api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment) self).tabNavigation;
                    if (view == null) { block = 12; continue; }
                case 11:
                    savedInstanceState = api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment$b) savedInstanceState).$init(o5, o6, o7, self);
                    ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) view).s(savedInstanceState);
                case 12:
                    view = ((api.androidx.navigation.NavController) o4).getCurrentBackStackEntry();
                    if (view == null) { block = 31; continue; }
                case 13:
                    view = ((api.androidx.navigation.NavController) o4).getCurrentBackStackEntry();
                    if (view == null) { block = 16; continue; }
                case 14:
                    view = ((api.androidx.navigation.NavBackStackEntry) view).getDestination();
                    if (view == null) { block = 16; continue; }
                case 15:
                    iA1 = ((api.androidx.navigation.NavDestination) view).getId();
                    o2 = api.java.lang.Integer.valueOf(iA1);
                case 16:
                    iA1 = api.e.e.Q1;
                    if (o2 != null) { block = 18; continue; }
                case 17:
                    block = 21; continue;
                case 18:
                    iA2 = ((api.java.lang.Integer) o2).intValue();
                    if (iA2 != iA1) { block = 21; continue; }
                case 19:
                    view = ((api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment) self).tabNavigation;
                    if (view == null) { block = 31; continue; }
                case 20:
                    ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) view).y();
                    block = 31; continue;
                case 21:
                    iA1 = api.e.e.P1;
                    if (o2 != null) { block = 23; continue; }
                case 22:
                    block = 26; continue;
                case 23:
                    iA2 = ((api.java.lang.Integer) o2).intValue();
                    if (iA2 != iA1) { block = 26; continue; }
                case 24:
                    view = ((api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment) self).tabNavigation;
                    if (view == null) { block = 31; continue; }
                case 25:
                    iA2 = 1;
                    ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) view).z(iA2);
                    block = 31; continue;
                case 26:
                    iA1 = api.e.e.R1;
                    if (o2 != null) { block = 28; continue; }
                case 27:
                    block = 31; continue;
                case 28:
                    iA2 = ((api.java.lang.Integer) o2).intValue();
                    if (iA2 != iA1) { block = 31; continue; }
                case 29:
                    view = ((api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment) self).tabNavigation;
                    if (view == null) { block = 31; continue; }
                case 30:
                    iA2 = 2;
                    ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) view).z(iA2);
                case 31:
                    view = ((api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment) self).getVm();
                    view = ((api.b2.TvLogInViewModel) view).getConfigurationLiveData();
                    savedInstanceState = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o0 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(savedInstanceState, o0);
                    o0 = api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment$c.$allocate();
                    o3 = o0;
                    o8 = self;
                    ((api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment$c) o3).$init(o4, o5, o6, o7, o8);
                    o1 = api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment$d.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment$d) o1).$init(o0);
                    ((api.c4.RealTimeLiveData) view).observe(savedInstanceState, o1);
                    return;
            }
        }
    }

    /** q()Lb2/y; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment) self).k;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.b2.TvLogInViewModel.class);
        return o0;
    }
}
