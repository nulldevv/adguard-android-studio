package lowered.com.adguard.android.ui.fragment.tv;

/** com.adguard.android.ui.fragment.tv.TvAppsManagementFragment */
public final class TvAppsManagementFragment {
    /** Lm6/g; */
    public Object j;
    /** Lm6/g; */
    public Object k;
    /** LL3/o; */
    public Object l;
    /** Landroidx/recyclerview/widget/RecyclerView; */
    public Object m;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.G1.J) self).$init();
        o0 = api.com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$h.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$h) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$i.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$i) o2).$init(self);
        o3 = api.m6.k.NONE;
        o4 = api.com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$j.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$j) o4).$init(o2);
        o2 = api.m6.h.b(o3, o4);
        o3 = api.b2.e.class;
        o3 = api.kotlin.jvm.internal.G.b(o3);
        o4 = api.com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$k.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$k) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$l.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$l) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.tv.TvAppsManagementFragment) self).j = o0;
        o0 = api.y2.d.a;
        o0 = api.com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$g.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$g) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.android.ui.fragment.tv.TvAppsManagementFragment) self).k = o0;
        return;
    }

    /** n(Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;)Lt4/n; */
    public static Object n(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvAppsManagementFragment) arg1).t();
        return arg1;
    }

    /** o(Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;)LL3/o; */
    public static Object o(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvAppsManagementFragment) arg1).l;
        return arg1;
    }

    /** p(Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;)Landroidx/recyclerview/widget/RecyclerView; */
    public static Object p(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvAppsManagementFragment) arg1).m;
        return arg1;
    }

    /** q(Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;)Lb2/e; */
    public static Object q(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvAppsManagementFragment) arg1).u();
        return arg1;
    }

    /** r(Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;LL3/o;)V */
    public static void r(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.tv.TvAppsManagementFragment) arg1).l = arg2;
        return;
    }

    /** s(Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;Landroidx/recyclerview/widget/RecyclerView;Ly4/b;)LL3/o; */
    public static Object s(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvAppsManagementFragment) arg1).v(arg2, arg3);
        return arg1;
    }

    /** m()Landroid/view/View; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvAppsManagementFragment) self).m;
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        arg3 = "inflater";
        api.kotlin.jvm.internal.p.f(arg1, arg3);
        iA3 = api.e.f.K;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
        return arg1;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(arg1, arg2);
                    iA2 = api.e.e.m1;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    arg2 = bridge.Runtime.cast(arg2, api.androidx.recyclerview.widget.RecyclerView.class);
                    ((api.com.adguard.android.ui.fragment.tv.TvAppsManagementFragment) self).m = arg2;
                    i0 = api.e.e.e1;
                    arg1 = ((api.android.view.View) arg1).findViewById(i0);
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvAppsManagementFragment) self).u();
                    o0 = ((api.b2.e) o0).f();
                    o1 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o2 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.p.e(o1, o2);
                    o2 = api.com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$d.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$d) o2).$init(self, arg1, arg2);
                    arg1 = api.com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$e.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$e) arg1).$init(o2);
                    ((api.c4.h) o0).observe(o1, arg1);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    arg1 = api.U1.b.$allocate();
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    ((api.U1.b) arg1).$init(i2, i0, o1);
                    ((api.androidx.recyclerview.widget.RecyclerView) arg2).addOnScrollListener(arg1);
                case 2:
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.TvAppsManagementFragment) self).u();
                    ((api.b2.e) arg1).i();
                    return;
            }
        }
    }

    /** t()Lt4/n; */
    public static Object t(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvAppsManagementFragment) self).k;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.t4.n.class);
        return o0;
    }

    /** u()Lb2/e; */
    public static Object u(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvAppsManagementFragment) self).j;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.b2.e.class);
        return o0;
    }

    /** v(Landroidx/recyclerview/widget/RecyclerView;Ly4/b;)LL3/o; */
    public static Object v(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA2 = 0;
        o0 = api.com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$f.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$f) o0).$init(arg2, self);
        iA2 = 2;
        i1 = 0;
        o1 = null;
        arg1 = api.L3.l.b(arg1, o1, o0, iA2, o1);
        return arg1;
    }
}
