package lowered.Q1;

/** Q1.p */
public final class p {
    /** Le7/g; */
    public Object k;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0;
        ((api.Q1.i) self).$init();
        o0 = api.Q1.p$f.$allocate();
        i1 = 0;
        o1 = null;
        ((api.Q1.p$f) o0).$init(o1);
        o2 = api.I2.m.class;
        o2 = api.kotlin.jvm.internal.H.b(o2);
        o3 = api.Q1.p$g.$allocate();
        ((api.Q1.p$g) o3).$init(self);
        o4 = api.Q1.p$h.$allocate();
        ((api.Q1.p$h) o4).$init(o1, self);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o2, o3, o4, o0);
        ((api.Q1.p) self).k = o0;
        return;
    }

    /** A(LQ1/p;Landroidx/recyclerview/widget/RecyclerView;Ljava/util/List;)LN4/Q; */
    public static Object A(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.Q1.p) arg1).C(arg2, arg3);
        return arg1;
    }

    /** B()LI2/m; */
    public static Object B(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Q1.p) self).k;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.m.class);
        return o0;
    }

    /** C(Landroidx/recyclerview/widget/RecyclerView;Ljava/util/List;)LN4/Q; */
    public static Object C(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA2 = 0;
        o0 = api.Q1.p$e.$allocate();
        ((api.Q1.p$e) o0).$init(arg2, self);
        iA2 = 2;
        i1 = 0;
        o1 = null;
        arg1 = api.N4.K.d(arg1, o1, o0, iA2, o1);
        return arg1;
    }

    /** y(LQ1/p;)LI2/m; */
    public static Object y(Object arg1) throws Throwable {
        arg1 = ((api.Q1.p) arg1).B();
        return arg1;
    }

    /** z(LQ1/p;ILandroid/os/Bundle;)V */
    public static void z(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.Z4.k) arg1).o(arg2, arg3);
        return;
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
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.Z4.m) self).$parent$onViewCreated(arg1, arg2);
        iA2 = api.e.f.U7;
        arg2 = ((api.android.view.View) arg1).findViewById(iA2);
        arg2 = bridge.Runtime.cast(arg2, api.androidx.recyclerview.widget.RecyclerView.class);
        i0 = api.e.f.x7;
        arg1 = ((api.android.view.View) arg1).findViewById(i0);
        arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
        o0 = ((api.Q1.p) self).B();
        o0 = ((api.I2.m) o0).t();
        o1 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o2 = "getViewLifecycleOwner(...)";
        api.kotlin.jvm.internal.p.f(o1, o2);
        o2 = api.Q1.p$c.$allocate();
        ((api.Q1.p$c) o2).$init(self, arg2, arg1);
        arg1 = api.Q1.p$d.$allocate();
        ((api.Q1.p$d) arg1).$init(o2);
        ((api.g5.l) o0).observe(o1, arg1);
        arg1 = ((api.Q1.p) self).B();
        ((api.I2.m) arg1).D();
        return;
    }
}
