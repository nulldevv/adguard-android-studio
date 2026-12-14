package lowered.com.adguard.android.ui.fragment.protection;

/** com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment */
public final class AnnoyancesBlockingFragment {
    /** Le7/g; */
    public Object m;
    /** Le7/g; */
    public Object n;
    /** Le7/g; */
    public Object o;
    /** LN4/Q; */
    public Object p;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.P1.j) self).$init();
        o0 = api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$j.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$j) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$k.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$k) o2).$init(self);
        o3 = api.e7.k.NONE;
        o4 = api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$l.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$l) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.I2.h.class;
        o3 = api.kotlin.jvm.internal.H.b(o3);
        o4 = api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$m.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$m) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$n.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$n) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment) self).m = o0;
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$h.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$h) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment) self).n = o0;
        o0 = api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$i.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$i) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment) self).o = o0;
        return;
    }

    /** B(Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment;)LD1/h; */
    public static Object B(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment) arg1).J();
        return arg1;
    }

    /** C(Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment;)Lp0/a; */
    public static Object C(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment) arg1).K();
        return arg1;
    }

    /** D(Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment;)LN4/Q; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment) arg1).p;
        return arg1;
    }

    /** E(Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment;)LI2/h; */
    public static Object E(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment) arg1).L();
        return arg1;
    }

    /** F(Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment;[IILandroid/os/Bundle;)V */
    public static void F(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        ((api.Z4.k) arg1).s(arg2, arg3, arg4);
        return;
    }

    /** G(Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment;LN4/Q;)V */
    public static void G(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment) arg1).p = arg2;
        return;
    }

    /** H(Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment;Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q; */
    public static Object H(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment) arg1).M(arg2, arg3);
        return arg1;
    }

    /** J()LD1/h; */
    public static Object J(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment) self).n;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.D1.h.class);
        return o0;
    }

    /** K()Lp0/a; */
    public static Object K(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment) self).o;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.p0.a.class);
        return o0;
    }

    /** M(Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q; */
    public static Object M(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA2 = 0;
        o0 = api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$g.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$g) o0).$init(arg2, self);
        iA2 = 2;
        i1 = 0;
        o1 = null;
        arg1 = api.N4.K.d(arg1, o1, o0, iA2, o1);
        return arg1;
    }

    /** I()Lz/e; */
    public static Object I(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.z.e.AnnoyanceBlockingScreen;
        return o0;
    }

    /** L()LI2/h; */
    public static Object L(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment) self).m;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.h.class);
        return o0;
    }

    /** c()LJ3/k; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment) self).I();
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        arg3 = "inflater";
        api.kotlin.jvm.internal.p.g(arg1, arg3);
        iA3 = api.e.g.h0;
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
        ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment) self).p = o0;
        return;
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
        o0 = ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment) self).L();
        ((api.I2.h) o0).h();
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0, i4 = 0, i6 = 0, i8 = 0, i9 = 0, i10 = 0, iA1 = 0, iA2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.P1.j) self).$parent$onViewCreated(arg1, arg2);
        iA2 = api.e.f.U7;
        arg2 = ((api.android.view.View) arg1).findViewById(iA2);
        arg2 = bridge.Runtime.cast(arg2, api.androidx.recyclerview.widget.RecyclerView.class);
        i0 = api.e.f.x7;
        o0 = ((api.android.view.View) arg1).findViewById(i0);
        o5 = o0;
        o5 = bridge.Runtime.cast(o5, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
        i0 = api.e.f.m2;
        arg1 = ((api.android.view.View) arg1).findViewById(i0);
        o7 = arg1;
        o7 = bridge.Runtime.cast(o7, api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView.class);
        iA1 = api.e.f.V0;
        arg1 = ((api.android.view.View) o7).findViewById(iA1);
        o1 = arg1;
        o1 = bridge.Runtime.cast(o1, api.android.widget.ImageView.class);
        iA1 = api.e.f.X6;
        arg1 = ((api.android.view.View) o7).findViewById(iA1);
        o2 = arg1;
        o2 = bridge.Runtime.cast(o2, api.android.widget.TextView.class);
        iA1 = api.e.f.U0;
        arg1 = ((api.android.view.View) o7).findViewById(iA1);
        o3 = arg1;
        o3 = bridge.Runtime.cast(o3, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS.class);
        arg1 = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$FadeStrategy.FadeInFadeOut;
        i0 = api.e.f.l2;
        o0 = api.java.lang.Integer.valueOf(i0);
        o0 = api.f7.q.e(o0);
        o0 = api.e7.t.a(arg1, o0);
        o0 = api.f7.L.e(o0);
        i4 = api.e.f.V0;
        o4 = api.java.lang.Integer.valueOf(i4);
        i6 = api.e.f.z9;
        o6 = api.java.lang.Integer.valueOf(i6);
        i8 = api.e.f.m9;
        o8 = api.java.lang.Integer.valueOf(i8);
        i9 = api.e.f.X6;
        o9 = api.java.lang.Integer.valueOf(i9);
        i10 = api.e.f.U0;
        o10 = api.java.lang.Integer.valueOf(i10);
        o4 = new api.java.lang.Integer[] {(api.java.lang.Integer) o4, (api.java.lang.Integer) o6, (api.java.lang.Integer) o8, (api.java.lang.Integer) o9, (api.java.lang.Integer) o10};
        o4 = api.f7.q.p(o4);
        arg1 = api.e7.t.a(arg1, o4);
        arg1 = api.f7.L.e(arg1);
        ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) o7).i(o0, arg1);
        arg1 = ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment) self).L();
        arg1 = ((api.I2.h) arg1).f();
        o8 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o9 = api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$d.$allocate();
        o0 = o9;
        o4 = self;
        o6 = arg2;
        ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$d) o0).$init(o1, o2, o3, o4, o5, o6, o7);
        o0 = api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$f.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$f) o0).$init(o9);
        ((api.androidx.lifecycle.LiveData) arg1).observe(o8, o0);
        arg1 = ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment) self).L();
        arg1 = ((api.I2.h) arg1).g();
        o0 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o1 = api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$e.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$e) o1).$init(self, arg2);
        arg2 = api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$f.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$f) arg2).$init(o1);
        ((api.androidx.lifecycle.LiveData) arg1).observe(o0, arg2);
        arg1 = ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment) self).L();
        iA2 = 0;
        arg2 = null;
        i0 = 1;
        api.com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$DefaultImpls.c(self, arg1, arg2, i0, arg2);
        return;
    }
}
