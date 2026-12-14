package lowered.com.adguard.android.ui.fragment.tv.protection;

/** com.adguard.android.ui.fragment.tv.protection.TvBrowsingSecurityFragment */
public final class TvBrowsingSecurityFragment {
    /** Lm6/g; */
    public Object j;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.W3.e) self).$init();
        o0 = api.com.adguard.android.ui.fragment.tv.protection.TvBrowsingSecurityFragment$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.protection.TvBrowsingSecurityFragment$b) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.tv.protection.TvBrowsingSecurityFragment$c.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.protection.TvBrowsingSecurityFragment$c) o2).$init(self);
        o3 = api.m6.k.NONE;
        o4 = api.com.adguard.android.ui.fragment.tv.protection.TvBrowsingSecurityFragment$d.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.protection.TvBrowsingSecurityFragment$d) o4).$init(o2);
        o2 = api.m6.h.b(o3, o4);
        o3 = api.X1.a.class;
        o3 = api.kotlin.jvm.internal.G.b(o3);
        o4 = api.com.adguard.android.ui.fragment.tv.protection.TvBrowsingSecurityFragment$e.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.protection.TvBrowsingSecurityFragment$e) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.tv.protection.TvBrowsingSecurityFragment$f.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.protection.TvBrowsingSecurityFragment$f) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.tv.protection.TvBrowsingSecurityFragment) self).j = o0;
        return;
    }

    /** m(Lcom/adguard/android/ui/fragment/tv/protection/TvBrowsingSecurityFragment;)LX1/a; */
    public static Object m(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.tv.protection.TvBrowsingSecurityFragment) arg1).n();
        return arg1;
    }

    /** n()LX1/a; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.protection.TvBrowsingSecurityFragment) self).j;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.X1.a.class);
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        arg3 = "inflater";
        api.kotlin.jvm.internal.p.f(arg1, arg3);
        iA3 = api.e.f.M;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
        return arg1;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(arg1, arg2);
        iA2 = api.e.e.M;
        arg1 = ((api.android.view.View) arg1).findViewById(iA2);
        arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS.class);
        arg2 = ((api.com.adguard.android.ui.fragment.tv.protection.TvBrowsingSecurityFragment) self).n();
        iA2 = ((api.X1.a) arg2).a();
        o0 = api.com.adguard.android.ui.fragment.tv.protection.TvBrowsingSecurityFragment$a.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.protection.TvBrowsingSecurityFragment$a) o0).$init(self);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS) arg1).k(iA2, o0);
        return;
    }
}
