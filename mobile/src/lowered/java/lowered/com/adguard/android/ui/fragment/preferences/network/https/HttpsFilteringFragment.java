package lowered.com.adguard.android.ui.fragment.preferences.network.https;

/** com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment */
public final class HttpsFilteringFragment {
    /** Lo2/u; */
    public Object m;
    /** Le7/g; */
    public Object n;
    /** LN4/Q; */
    public Object o;
    /** Landroid/widget/ImageView; */
    public Object p;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        ((api.P1.j) self).$init();
        o7 = api.o2.u.$allocate();
        o4 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment$a.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment$a) o4).$init(self);
        i5 = 6;
        i6 = 0;
        o6 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        o0 = o7;
        o1 = self;
        ((api.o2.u) o0).$init(o1, o2, o3, o4, i5, o6);
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment) self).m = o7;
        o0 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment$d.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment$d) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment$e.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment$e) o2).$init(self);
        o3 = api.e7.k.NONE;
        o4 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment$f.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment$f) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.S2.d.class;
        o3 = api.kotlin.jvm.internal.H.b(o3);
        o4 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment$g.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment$g) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment$h.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment$h) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment) self).n = o0;
        return;
    }

    /** B(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteringFragment;)Lo2/u; */
    public static Object B(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment) arg1).m;
        return arg1;
    }

    /** C(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteringFragment;)LN4/Q; */
    public static Object C(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment) arg1).o;
        return arg1;
    }

    /** D(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteringFragment;)Landroid/widget/ImageView; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment) arg1).p;
        return arg1;
    }

    /** E(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteringFragment;ILandroid/os/Bundle;)V */
    public static void E(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.Z4.k) arg1).o(arg2, arg3);
        return;
    }

    /** F(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteringFragment;LN4/Q;)V */
    public static void F(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment) arg1).o = arg2;
        return;
    }

    /** G()LS2/d; */
    public static Object G(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment) self).n;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.S2.d.class);
        return o0;
    }

    /** onActivityResult(IILandroid/content/Intent;)V */
    public static void onActivityResult(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        ((api.androidx.fragment.app.Fragment) self).$parent$onActivityResult(arg1, arg2, arg3);
        api.b2.v.a(self, arg1, arg2);
        return;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        arg3 = "inflater";
        api.kotlin.jvm.internal.p.g(arg1, arg3);
        iA3 = api.e.g.B1;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
        return arg1;
    }

    /** onDestroyView()V */
    public static void onDestroyView(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
        i0 = 0;
        o0 = null;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment) self).o = o0;
        return;
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
        o0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment) self).G();
        ((api.I2.p) o0).f();
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.P1.j) self).$parent$onViewCreated(arg1, arg2);
        iA2 = api.e.f.V5;
        arg2 = ((api.android.view.View) arg1).findViewById(iA2);
        arg2 = bridge.Runtime.cast(arg2, api.android.widget.ImageView.class);
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment) self).p = arg2;
        iA2 = api.e.f.m2;
        arg2 = ((api.android.view.View) arg1).findViewById(iA2);
        o4 = arg2;
        o4 = bridge.Runtime.cast(o4, api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView.class);
        iA2 = 1;
        ((api.com.google.android.material.appbar.AppBarLayout) o4).setExpanded(iA2);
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
        ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) o4).i(o0, arg2);
        iA2 = api.e.f.U7;
        arg2 = ((api.android.view.View) arg1).findViewById(iA2);
        o5 = arg2;
        o5 = bridge.Runtime.cast(o5, api.androidx.recyclerview.widget.RecyclerView.class);
        iA2 = api.e.f.u7;
        arg2 = ((api.android.view.View) arg1).findViewById(iA2);
        o3 = arg2;
        o3 = bridge.Runtime.cast(o3, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
        arg2 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment) self).G();
        arg2 = ((api.S2.d) arg2).g();
        o6 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o0 = "getViewLifecycleOwner(...)";
        api.kotlin.jvm.internal.p.f(o6, o0);
        o7 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment$b.$allocate();
        o0 = o7;
        o1 = self;
        o2 = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment$b) o0).$init(o1, o2, o3, o4, o5);
        arg1 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment$c.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment$c) arg1).$init(o7);
        ((api.g5.l) arg2).observe(o6, arg1);
        return;
    }
}
