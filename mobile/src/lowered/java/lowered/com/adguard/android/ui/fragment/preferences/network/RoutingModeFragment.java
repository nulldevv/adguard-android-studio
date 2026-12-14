package lowered.com.adguard.android.ui.fragment.preferences.network;

/** com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment */
public final class RoutingModeFragment {
    /** Le7/g; */
    public Object m;
    /** Le7/g; */
    public Object n;
    /** LN4/Q; */
    public Object o;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.P1.j) self).$init();
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$g.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$g) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment) self).m = o0;
        o0 = api.com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$h.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$h) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$i.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$i) o2).$init(self);
        o3 = api.e7.k.NONE;
        o4 = api.com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$j.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$j) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.S2.h.class;
        o3 = api.kotlin.jvm.internal.H.b(o3);
        o4 = api.com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$k.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$k) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$l.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$l) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment) self).n = o0;
        return;
    }

    /** B(Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment;)LD1/h; */
    public static Object B(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment) arg1).I();
        return arg1;
    }

    /** C(Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment;)LN4/Q; */
    public static Object C(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment) arg1).o;
        return arg1;
    }

    /** D(Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment;)LS2/h; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment) arg1).J();
        return arg1;
    }

    /** E(Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment;)V */
    public static void E(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.a) arg1).y();
        return;
    }

    /** F(Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment;LN4/Q;)V */
    public static void F(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment) arg1).o = arg2;
        return;
    }

    /** G(Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment;Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q; */
    public static Object G(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment) arg1).K(arg2, arg3);
        return arg1;
    }

    /** H(Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment;ILandroid/view/View;)V */
    public static void H(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment) arg1).L(arg2, arg3);
        return;
    }

    /** I()LD1/h; */
    public static Object I(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment) self).m;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.D1.h.class);
        return o0;
    }

    /** K(Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q; */
    public static Object K(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA2 = 0;
        o0 = api.com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$e.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$e) o0).$init(arg2, self);
        iA2 = 2;
        i1 = 0;
        o1 = null;
        arg1 = api.N4.K.d(arg1, o1, o0, iA2, o1);
        return arg1;
    }

    /** J()LS2/h; */
    public static Object J(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment) self).n;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.S2.h.class);
        return o0;
    }

    /** L(ILandroid/view/View;)V */
    public static void L(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i2 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o4 = api.com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$f.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$f) o4).$init(arg1, self);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Save a local proxy port";
                    i2 = 0;
                    o2 = null;
                    o3 = arg2;
                    api.C4.c.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        arg3 = "inflater";
        api.kotlin.jvm.internal.p.g(arg1, arg3);
        iA3 = api.e.g.M1;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
        return arg1;
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
        o0 = ((api.com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment) self).J();
        ((api.S2.h) o0).e();
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.P1.j) self).$parent$onViewCreated(arg1, arg2);
        iA2 = api.e.f.u7;
        arg2 = ((api.android.view.View) arg1).findViewById(iA2);
        i0 = api.e.f.U7;
        arg1 = ((api.android.view.View) arg1).findViewById(i0);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.recyclerview.widget.RecyclerView.class);
        o0 = ((api.com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment) self).J();
        o0 = ((api.S2.h) o0).d();
        o1 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o2 = "getViewLifecycleOwner(...)";
        api.kotlin.jvm.internal.p.f(o1, o2);
        o2 = api.com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$d.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$d) o2).$init(self, arg1, arg2);
        arg1 = api.Y1.f.$allocate();
        ((api.Y1.f) arg1).$init(o2);
        ((api.g5.l) o0).observe(o1, arg1);
        return;
    }
}
