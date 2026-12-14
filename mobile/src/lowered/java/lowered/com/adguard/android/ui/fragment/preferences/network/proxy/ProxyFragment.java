package lowered.com.adguard.android.ui.fragment.preferences.network.proxy;

/** com.adguard.android.ui.fragment.preferences.network.proxy.ProxyFragment */
public final class ProxyFragment {
    /** Lo2/u; */
    public Object m;
    /** Le7/g; */
    public Object n;
    /** Le7/g; */
    public Object o;
    /** LA2/b; */
    public Object p;
    /** LN4/Q; */
    public Object q;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i3 = 0, i5 = 0, i6 = 0;
        ((api.P1.j) self).$init();
        o7 = api.o2.u.$allocate();
        o2 = api.p2.d.$allocate();
        ((api.p2.d) o2).$init(self);
        o4 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyFragment$a.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyFragment$a) o4).$init(self);
        i5 = 4;
        i6 = 0;
        o6 = null;
        i3 = 0;
        o3 = null;
        o0 = o7;
        o1 = self;
        ((api.o2.u) o0).$init(o1, o2, o3, o4, i5, o6);
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyFragment) self).m = o7;
        o0 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyFragment$h.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyFragment$h) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyFragment$i.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyFragment$i) o2).$init(self);
        o3 = api.e7.k.NONE;
        o4 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyFragment$j.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyFragment$j) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.S2.g.class;
        o3 = api.kotlin.jvm.internal.H.b(o3);
        o4 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyFragment$k.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyFragment$k) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyFragment$l.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyFragment$l) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyFragment) self).n = o0;
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyFragment$g.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyFragment$g) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyFragment) self).o = o0;
        return;
    }

    /** B(Landroid/view/View;Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment;Landroid/view/View;)V */
    public static void B(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyFragment.K(arg1, arg2, arg3);
        return;
    }

    /** C(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment;)Lo2/u; */
    public static Object C(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyFragment) arg1).m;
        return arg1;
    }

    /** D(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment;)LN4/Q; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyFragment) arg1).q;
        return arg1;
    }

    /** E(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment;)LA2/b; */
    public static Object E(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyFragment) arg1).p;
        return arg1;
    }

    /** F(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment;ILandroid/os/Bundle;)V */
    public static void F(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.Z4.k) arg1).o(arg2, arg3);
        return;
    }

    /** G(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment;LN4/Q;)V */
    public static void G(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyFragment) arg1).q = arg2;
        return;
    }

    /** H(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment;LC5/b;)V */
    public static void H(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyFragment) arg1).L(arg2);
        return;
    }

    /** I()LD1/h; */
    public static Object I(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyFragment) self).o;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.D1.h.class);
        return o0;
    }

    /** K(Landroid/view/View;Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment;Landroid/view/View;)V */
    public static void K(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i4 = 0, i5 = 0, i6 = 0;
        arg3 = "$view";
        api.kotlin.jvm.internal.p.g(arg1, arg3);
        arg3 = "this$0";
        api.kotlin.jvm.internal.p.g(arg2, arg3);
        o0 = api.g5.k.a;
        o1 = ((api.android.view.View) arg1).getContext();
        arg3 = "getContext(...)";
        api.kotlin.jvm.internal.p.f(o1, arg3);
        arg2 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyFragment) arg2).I();
        o2 = ((api.D1.h) arg2).y();
        i5 = 8;
        i6 = 0;
        o6 = null;
        i4 = 0;
        o4 = null;
        o3 = arg1;
        api.g5.k.F(o0, o1, o2, o3, i4, i5, o6);
        return;
    }

    /** L(LC5/b;)V */
    public static void L(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o14 = null, o15 = null;
        int i2 = 0, i3 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyFragment) o0).p;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o15 = api.A2.a.$allocate();
                    i2 = api.e.l.Tq;
                    o3 = ((api.android.content.Context) o1).getText(i2);
                    i2 = api.e.l.Sq;
                    o4 = ((api.android.content.Context) o1).getText(i2);
                    o5 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyFragment$d.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyFragment$d) o5).$init(o0);
                    o6 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyFragment$e.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyFragment$e) o6).$init(o0);
                    o7 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyFragment$f.$allocate();
                    o1 = arg1;
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyFragment$f) o7).$init(o1);
                    i13 = 992;
                    i14 = 0;
                    o14 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    i12 = 0;
                    o12 = null;
                    o2 = o15;
                    ((api.A2.a) o2).$init(o3, o4, o5, o6, o7, o8, o9, i10, i11, i12, i13, o14);
                    o1 = api.f7.q.e(o15);
                    o2 = ((api.androidx.fragment.app.Fragment) self).getView();
                    if (o2 == null) { block = 6; continue; }
                case 5:
                    o3 = api.A2.b.$allocate();
                    ((api.A2.b) o3).$init(o2, o1);
                    block = 7; continue;
                case 6:
                    i3 = 0;
                    o3 = null;
                case 7:
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyFragment) o0).p = o3;
                    return;
            }
        }
    }

    /** J()LS2/g; */
    public static Object J(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyFragment) self).n;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.S2.g.class);
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        arg3 = "inflater";
        api.kotlin.jvm.internal.p.g(arg1, arg3);
        iA3 = api.e.g.J1;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
        return arg1;
    }

    /** onDestroyView()V */
    public static void onDestroyView(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyFragment) self).p;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.A2.b) o0).b();
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyFragment) self).p = o0;
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyFragment) self).q = o0;
                    return;
            }
        }
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
        o0 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyFragment) self).J();
        ((api.I2.p) o0).f();
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.P1.j) self).$parent$onViewCreated(arg1, arg2);
        iA2 = api.e.f.m2;
        arg2 = ((api.android.view.View) arg1).findViewById(iA2);
        o5 = arg2;
        o5 = bridge.Runtime.cast(o5, api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView.class);
        iA2 = 1;
        ((api.com.google.android.material.appbar.AppBarLayout) o5).setExpanded(iA2);
        arg2 = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$FadeStrategy.FadeInFadeOut;
        i0 = api.e.f.l2;
        o0 = api.java.lang.Integer.valueOf(i0);
        o0 = api.f7.q.e(o0);
        o0 = api.e7.t.a(arg2, o0);
        o0 = api.f7.L.e(o0);
        i1 = api.e.f.V5;
        o1 = api.java.lang.Integer.valueOf(i1);
        i2 = api.e.f.z9;
        o2 = api.java.lang.Integer.valueOf(i2);
        i3 = api.e.f.m9;
        o3 = api.java.lang.Integer.valueOf(i3);
        o1 = new api.java.lang.Integer[] {(api.java.lang.Integer) o1, (api.java.lang.Integer) o2, (api.java.lang.Integer) o3};
        o1 = api.f7.q.p(o1);
        arg2 = api.e7.t.a(arg2, o1);
        arg2 = api.f7.L.e(arg2);
        ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) o5).i(o0, arg2);
        iA2 = api.e.f.x7;
        arg2 = ((api.android.view.View) arg1).findViewById(iA2);
        o4 = arg2;
        o4 = bridge.Runtime.cast(o4, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
        iA2 = api.e.f.V5;
        arg2 = ((api.android.view.View) arg1).findViewById(iA2);
        o0 = "findViewById(...)";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o2 = arg2;
        o2 = bridge.Runtime.cast(o2, api.android.widget.ImageView.class);
        iA2 = api.e.f.U7;
        arg2 = ((api.android.view.View) arg1).findViewById(iA2);
        o3 = arg2;
        o3 = bridge.Runtime.cast(o3, api.androidx.recyclerview.widget.RecyclerView.class);
        iA2 = api.e.f.c6;
        arg2 = ((api.android.view.View) arg1).findViewById(iA2);
        arg2 = bridge.Runtime.cast(arg2, api.android.widget.ImageView.class);
        o0 = api.a2.e.$allocate();
        ((api.a2.e) o0).$init(arg1, self);
        ((api.android.view.View) arg2).setOnClickListener(o0);
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyFragment) self).J();
        arg1 = ((api.S2.g) arg1).g();
        arg2 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o0 = "getViewLifecycleOwner(...)";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o6 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyFragment$b.$allocate();
        o0 = o6;
        o1 = self;
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyFragment$b) o0).$init(o1, o2, o3, o4, o5);
        o0 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyFragment$c.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyFragment$c) o0).$init(o6);
        ((api.g5.l) arg1).observe(arg2, o0);
        return;
    }
}
