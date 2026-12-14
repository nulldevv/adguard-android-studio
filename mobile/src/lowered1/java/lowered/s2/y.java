package lowered.s2;

/** s2.y */
public final class y {
    /** Lz/e; */
    public Object j;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.Z4.k) self).$init();
        o0 = api.z.e.WatchVideosAdFreeStory;
        ((api.s2.y) self).j = o0;
        return;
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
        o0 = ((api.s2.y) self).w();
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
        iA3 = api.e.g.s2;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
        arg2 = "inflate(...)";
        api.kotlin.jvm.internal.p.f(arg1, arg2);
        return arg1;
    }

    /** w()Lz/e; */
    public static Object w(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.s2.y) self).j;
        return o0;
    }
}
