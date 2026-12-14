package lowered.com.adguard.android.ui.fragment.tv.auth;

/** com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment */
public final class TvLogInTabFragment {
    /** Lcom/adguard/android/ui/fragment/tv/auth/TvLogInTabFragment$a; */
    public static Object l;
    /** Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView; */
    public Object j;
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
        ((api.G1.J) self).$init();
        o0 = api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment$e.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment$e) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment$f.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment$f) o2).$init(self);
        o3 = api.m6.k.NONE;
        o4 = api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment$g.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment$g) o4).$init(o2);
        o2 = api.m6.h.b(o3, o4);
        o3 = api.b2.y.class;
        o3 = api.kotlin.jvm.internal.G.b(o3);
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
        arg1 = ((api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment) arg1).j;
        return arg1;
    }

    /** p(Lcom/adguard/android/ui/fragment/tv/auth/TvLogInTabFragment;)Lb2/y; */
    public static Object p(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment) arg1).q();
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
                    o0 = ((api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment) self).j;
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
        o0 = ((api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment) self).j;
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        arg3 = "inflater";
        api.kotlin.jvm.internal.p.f(arg1, arg3);
        iA3 = api.e.f.z0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
        return arg1;
    }

    /** onPause()V */
    public static void onPause(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.fragment.app.Fragment) self).$parent$onPause();
        o0 = ((api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment) self).q();
        ((api.b2.y) o0).i();
        return;
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
        o0 = ((api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment) self).q();
        i1 = 0;
        o1 = null;
        i2 = 1;
        api.b2.y.n(o0, o1, i2, o1);
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(arg1, arg2);
                    iA2 = api.e.e.Y0;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    i0 = 3;
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    api.com.adguard.mobile.multikit.common.ui.extension.f.c(self, i1, o2, i0, o2);
                    return;
                case 2:
                    o4 = api.T3.g.a(arg2);
                    if (o4 != null) { block = 4; continue; }
                case 3:
                    api.com.adguard.mobile.multikit.common.ui.extension.f.c(self, i1, o2, i0, o2);
                    return;
                case 4:
                    o0 = ((api.androidx.navigation.NavController) o4).getCurrentBackStackEntry();
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    i0 = api.e.g.y;
                    ((api.androidx.navigation.NavController) o4).setGraph(i0);
                case 6:
                    i0 = api.e.e.i1;
                    o0 = ((api.android.view.View) arg1).findViewById(i0);
                    o5 = o0;
                    o5 = bridge.Runtime.cast(o5, api.android.widget.ImageView.class);
                    i0 = api.e.e.k1;
                    o0 = ((api.android.view.View) arg1).findViewById(i0);
                    o6 = o0;
                    o6 = bridge.Runtime.cast(o6, api.android.widget.TextView.class);
                    i0 = api.e.e.e1;
                    o7 = ((api.android.view.View) arg1).findViewById(i0);
                    o0 = api.H1.c.$allocate();
                    ((api.H1.c) o0).$init();
                    ((api.android.view.View) arg2).setOnFocusChangeListener(o0);
                    iA2 = api.e.e.C1;
                    arg1 = ((api.android.view.View) arg1).findViewById(iA2);
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView.class);
                    ((api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment) self).j = arg1;
                    if (arg1 == null) { block = 8; continue; }
                case 7:
                    ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) arg1).x(o4);
                case 8:
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment) self).j;
                    if (arg1 == null) { block = 10; continue; }
                case 9:
                    ((api.android.view.View) arg1).requestFocus();
                case 10:
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment) self).j;
                    if (arg1 == null) { block = 12; continue; }
                case 11:
                    arg2 = api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment$b) arg2).$init(o5, o6, o7, self);
                    ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) arg1).s(arg2);
                case 12:
                    arg1 = ((api.androidx.navigation.NavController) o4).getCurrentBackStackEntry();
                    if (arg1 == null) { block = 31; continue; }
                case 13:
                    arg1 = ((api.androidx.navigation.NavController) o4).getCurrentBackStackEntry();
                    if (arg1 == null) { block = 16; continue; }
                case 14:
                    arg1 = ((api.androidx.navigation.NavBackStackEntry) arg1).getDestination();
                    if (arg1 == null) { block = 16; continue; }
                case 15:
                    iA1 = ((api.androidx.navigation.NavDestination) arg1).getId();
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
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment) self).j;
                    if (arg1 == null) { block = 31; continue; }
                case 20:
                    ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) arg1).y();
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
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment) self).j;
                    if (arg1 == null) { block = 31; continue; }
                case 25:
                    iA2 = 1;
                    ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) arg1).z(iA2);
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
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment) self).j;
                    if (arg1 == null) { block = 31; continue; }
                case 30:
                    iA2 = 2;
                    ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) arg1).z(iA2);
                case 31:
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment) self).q();
                    arg1 = ((api.b2.y) arg1).k();
                    arg2 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o0 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.p.e(arg2, o0);
                    o0 = api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment$c.$allocate();
                    o3 = o0;
                    o8 = self;
                    ((api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment$c) o3).$init(o4, o5, o6, o7, o8);
                    o1 = api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment$d.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment$d) o1).$init(o0);
                    ((api.c4.h) arg1).observe(arg2, o1);
                    return;
            }
        }
    }

    /** q()Lb2/y; */
    public static Object q(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment) self).k;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.b2.y.class);
        return o0;
    }
}
