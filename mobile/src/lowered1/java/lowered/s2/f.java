package lowered.s2;

/** s2.f */
public final class f {
    /** Le7/g; */
    public Object j;
    /** Le7/g; */
    public Object k;
    /** Lz/e; */
    public Object l;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.Z4.k) self).$init();
        o0 = api.v3.d.a;
        o0 = api.s2.f$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.s2.f$a) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.s2.f) self).j = o0;
        o0 = api.s2.f$b.$allocate();
        ((api.s2.f$b) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.s2.f) self).k = o0;
        o0 = api.z.e.CrossPromoStoryModal;
        ((api.s2.f) self).l = o0;
        return;
    }

    /** A(Ls2/f;Landroid/view/View;)V */
    public static void A(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        o0 = "this$0";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.s2.f) arg1).x();
        o1 = api.J3.b.$allocate();
        o2 = api.z.d.CrossPromoStoryViewAllClick;
        o2 = ((api.z.d) o2).getTitle();
        o3 = ((api.s2.f) arg1).z();
        o3 = ((api.z.e) o3).getTitle();
        ((api.J3.b) o1).$init(o2, o3);
        ((api.J3.t) o0).c(o1);
        o4 = api.g5.k.a;
        o5 = ((api.android.view.View) arg2).getContext();
        arg2 = "getContext(...)";
        api.kotlin.jvm.internal.p.f(o5, arg2);
        arg1 = ((api.s2.f) arg1).y();
        arg2 = api.z.e.MorePrivacyToolsStory;
        arg2 = ((api.z.e) arg2).getTitle();
        o6 = ((api.D1.h) arg1).q(arg2);
        i9 = 12;
        i10 = 0;
        o10 = null;
        i7 = 0;
        o7 = null;
        i8 = 0;
        o8 = null;
        api.g5.k.F(o4, o5, o6, o7, i8, i9, o10);
        return;
    }

    /** w(Ls2/f;Landroid/view/View;)V */
    public static void w(Object arg1, Object arg2) throws Throwable {
        api.s2.f.A(arg1, arg2);
        return;
    }

    /** x()LJ3/t; */
    public static Object x(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.s2.f) self).k;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.J3.t.class);
        return o0;
    }

    /** y()LD1/h; */
    public static Object y(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.s2.f) self).j;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.D1.h.class);
        return o0;
    }

    /** b(Landroidx/lifecycle/LifecycleOwner;Lm3/e;LJ3/k;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        api.s2.t$a.c(self, arg1, arg2, arg3);
        return;
    }

    /** c()LJ3/k; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.s2.t$a.a(self);
        return o0;
    }

    /** d()LJ3/k; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.s2.f) self).z();
        return o0;
    }

    /** i(LM5/a;LJ3/k;)V */
    public static void i(Object self, Object arg1, Object arg2) throws Throwable {
        api.s2.t$a.b(self, arg1, arg2);
        return;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        arg3 = "inflater";
        api.kotlin.jvm.internal.p.g(arg1, arg3);
        iA3 = api.e.g.c1;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
        arg2 = "inflate(...)";
        api.kotlin.jvm.internal.p.f(arg1, arg2);
        return arg1;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(arg1, arg2);
        iA2 = api.e.f.e9;
        arg1 = ((api.android.view.View) arg1).findViewById(iA2);
        arg1 = bridge.Runtime.cast(arg1, api.android.widget.Button.class);
        arg2 = api.s2.e.$allocate();
        ((api.s2.e) arg2).$init(self);
        ((api.android.view.View) arg1).setOnClickListener(arg2);
        return;
    }

    /** z()Lz/e; */
    public static Object z(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.s2.f) self).l;
        return o0;
    }
}
