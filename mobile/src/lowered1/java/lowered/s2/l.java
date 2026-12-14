package lowered.s2;

/** s2.l */
public final class l {
    /** Ls2/l$a; */
    public static Object l;
    /** Le7/g; */
    public Object j;
    /** Lz/e; */
    public Object k;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.s2.l$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.s2.l$a) o0).$init(o1);
        api.s2.l.l = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.Z4.k) self).$init();
        o0 = api.v3.d.a;
        o0 = api.s2.l$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.s2.l$b) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.s2.l) self).j = o0;
        o0 = api.z.e.StatisticsTrackersBlockedStory;
        ((api.s2.l) self).k = o0;
        return;
    }

    /** w(Ls2/l;Landroid/view/View;)V */
    public static void w(Object arg1, Object arg2) throws Throwable {
        api.s2.l.z(arg1, arg2);
        return;
    }

    /** x()LF5/f; */
    public static Object x(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.s2.l) self).j;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.F5.f.class);
        return o0;
    }

    /** z(Ls2/l;Landroid/view/View;)V */
    public static void z(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        arg2 = "this$0";
        api.kotlin.jvm.internal.p.g(arg1, arg2);
        iA1 = api.e.f.A0;
        o0 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o0).$init();
        o1 = ((api.s2.l) arg1).c();
        o0 = api.x3.c.i(o0, o1);
        ((api.Z4.k) arg1).o(iA1, o0);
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
        o0 = ((api.s2.l) self).y();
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
        iA3 = api.e.g.h2;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
        arg2 = "inflate(...)";
        api.kotlin.jvm.internal.p.f(arg1, arg2);
        return arg1;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o7 = null;
        int i5 = 0, i6 = 0, i7 = 0, iA2 = 0;
        long l0 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(arg1, arg2);
                    arg2 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    if (arg2 == null) { block = 3; continue; }
                case 1:
                    o0 = "arg_count";
                    l0 = ((api.android.os.BaseBundle) arg2).getLong(o0);
                case 2:
                    l3 = l0;
                    block = 4; continue;
                case 3:
                    l0 = 0L;
                    block = 2; continue;
                case 4:
                    iA2 = api.e.f.Z6;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    arg2 = bridge.Runtime.cast(arg2, api.android.widget.TextView.class);
                    o0 = api.Z2.a.a;
                    o1 = ((api.s2.l) self).x();
                    o2 = api.Z2.a$a.SinceMillions;
                    o2 = ((api.Z2.a) o0).a(o1, o2);
                    i6 = 2;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    o0 = api.y5.b.b(o2, l3, i5, i6, o7);
                    o1 = ((api.androidx.fragment.app.Fragment) self).requireContext();
                    o2 = "requireContext(...)";
                    api.kotlin.jvm.internal.p.f(o1, o2);
                    o0 = api.g.q.b(o0, o1);
                    ((api.android.widget.TextView) arg2).setText(o0);
                    iA2 = api.e.f.e9;
                    arg1 = ((api.android.view.View) arg1).findViewById(iA2);
                    arg1 = bridge.Runtime.cast(arg1, api.android.widget.Button.class);
                    arg2 = api.s2.k.$allocate();
                    ((api.s2.k) arg2).$init(self);
                    ((api.android.view.View) arg1).setOnClickListener(arg2);
                    return;
            }
        }
    }

    /** y()Lz/e; */
    public static Object y(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.s2.l) self).k;
        return o0;
    }
}
