package lowered.Q1;

/** Q1.h */
public final class h {
    /** Le7/g; */
    public Object k;
    /** Le7/g; */
    public Object l;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0;
        ((api.Q1.i) self).$init();
        o0 = api.Q1.h$f.$allocate();
        i1 = 0;
        o1 = null;
        ((api.Q1.h$f) o0).$init(o1);
        o2 = api.I2.m.class;
        o2 = api.kotlin.jvm.internal.H.b(o2);
        o3 = api.Q1.h$g.$allocate();
        ((api.Q1.h$g) o3).$init(self);
        o4 = api.Q1.h$h.$allocate();
        ((api.Q1.h$h) o4).$init(o1, self);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o2, o3, o4, o0);
        ((api.Q1.h) self).k = o0;
        o0 = api.v3.d.a;
        o0 = api.Q1.h$i.$allocate();
        ((api.Q1.h$i) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.Q1.h) self).l = o0;
        return;
    }

    /** A(LQ1/h;ILandroid/os/Bundle;)V */
    public static void A(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.Z4.k) arg1).o(arg2, arg3);
        return;
    }

    /** B(LQ1/h;Landroidx/recyclerview/widget/RecyclerView;Ljava/util/List;)LN4/Q; */
    public static Object B(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.Q1.h) arg1).E(arg2, arg3);
        return arg1;
    }

    /** C()Lx5/n; */
    public static Object C(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Q1.h) self).l;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.x5.n.class);
        return o0;
    }

    /** D()LI2/m; */
    public static Object D(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Q1.h) self).k;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.m.class);
        return o0;
    }

    /** y(LQ1/h;)Lx5/n; */
    public static Object y(Object arg1) throws Throwable {
        arg1 = ((api.Q1.h) arg1).C();
        return arg1;
    }

    /** z(LQ1/h;)LI2/m; */
    public static Object z(Object arg1) throws Throwable {
        arg1 = ((api.Q1.h) arg1).D();
        return arg1;
    }

    /** E(Landroidx/recyclerview/widget/RecyclerView;Ljava/util/List;)LN4/Q; */
    public static Object E(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA2 = 0;
        o0 = api.Q1.h$e.$allocate();
        ((api.Q1.h$e) o0).$init(arg2, self);
        iA2 = 2;
        i1 = 0;
        o1 = null;
        arg1 = api.N4.K.d(arg1, o1, o0, iA2, o1);
        return arg1;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        arg3 = "inflater";
        api.kotlin.jvm.internal.p.g(arg1, arg3);
        iA3 = api.e.g.o0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
        return arg1;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, iA2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.Z4.m) self).$parent$onViewCreated(arg1, arg2);
        iA2 = api.e.f.U7;
        arg2 = ((api.android.view.View) arg1).findViewById(iA2);
        arg2 = bridge.Runtime.cast(arg2, api.androidx.recyclerview.widget.RecyclerView.class);
        i0 = api.e.f.x7;
        o0 = ((api.android.view.View) arg1).findViewById(i0);
        o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
        o1 = ((api.Q1.h) self).D();
        o1 = ((api.I2.m) o1).t();
        o2 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o3 = "getViewLifecycleOwner(...)";
        api.kotlin.jvm.internal.p.f(o2, o3);
        o3 = api.Q1.h$c.$allocate();
        ((api.Q1.h$c) o3).$init(self, o0, arg2);
        arg2 = api.Q1.h$d.$allocate();
        ((api.Q1.h$d) arg2).$init(o3);
        ((api.g5.l) o1).observe(o2, arg2);
        arg2 = ((api.Q1.h) self).D();
        ((api.I2.m) arg2).D();
        arg2 = ((api.android.view.View) arg1).getContext();
        o0 = "getContext(...)";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        i0 = api.e.b.c;
        iA2 = Float.floatToRawIntBits(api.y3.f.b(arg2, i0));
        o0 = api.W4.l.Bottom;
        api.W4.g.b(arg1, Float.intBitsToFloat(iA2), o0);
        return;
    }
}
