package lowered.s2;

/** s2.c */
public final class c {
    /** Le7/g; */
    public Object j;
    /** Landroidx/activity/result/ActivityResultLauncher; */
    public Object k;
    /** Lz/e; */
    public Object l;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.Z4.k) self).$init();
        o0 = api.s2.c$d.$allocate();
        i1 = 0;
        o1 = null;
        ((api.s2.c$d) o0).$init(o1);
        o2 = api.s2.c$e.$allocate();
        ((api.s2.c$e) o2).$init(self);
        o3 = api.e7.k.NONE;
        o4 = api.s2.c$f.$allocate();
        ((api.s2.c$f) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.I2.n.class;
        o3 = api.kotlin.jvm.internal.H.b(o3);
        o4 = api.s2.c$g.$allocate();
        ((api.s2.c$g) o4).$init(o2);
        o5 = api.s2.c$h.$allocate();
        ((api.s2.c$h) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.s2.c) self).j = o0;
        o0 = api.androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult.$allocate();
        ((api.androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult) o0).$init();
        o1 = api.s2.a.$allocate();
        ((api.s2.a) o1).$init(self);
        o0 = ((api.androidx.fragment.app.Fragment) self).registerForActivityResult(o0, o1);
        o1 = "registerForActivityResult(...)";
        api.kotlin.jvm.internal.p.f(o0, o1);
        ((api.s2.c) self).k = o0;
        o0 = api.z.e.StayAlwaysProtectedStory;
        ((api.s2.c) self).l = o0;
        return;
    }

    /** B(Ls2/c;Landroid/view/View;)V */
    public static void B(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = "this$0";
                    api.kotlin.jvm.internal.p.g(arg1, arg2);
                    arg2 = api.k3.b.Companion;
                    iA1 = ((api.k3.b$a) arg2).c();
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    iA1 = api.e.f.B0;
                    o0 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o0).$init();
                    o1 = ((api.s2.c) arg1).c();
                    o0 = api.x3.c.i(o0, o1);
                    ((api.Z4.k) arg1).o(iA1, o0);
                    block = 4; continue;
                case 2:
                    arg2 = ((api.androidx.fragment.app.Fragment) arg1).getActivity();
                    if (arg2 == null) { block = 4; continue; }
                case 3:
                    o0 = api.g5.k.a;
                    arg1 = ((api.s2.c) arg1).k;
                    o1 = api.s2.c$b.e;
                    ((api.g5.k) o0).k(arg2, arg1, o1);
                case 4:
                    return;
            }
        }
    }

    /** w(Ls2/c;Landroid/view/View;)V */
    public static void w(Object arg1, Object arg2) throws Throwable {
        api.s2.c.B(arg1, arg2);
        return;
    }

    /** x(Ls2/c;Landroidx/activity/result/ActivityResult;)V */
    public static void x(Object arg1, Object arg2) throws Throwable {
        api.s2.c.y(arg1, arg2);
        return;
    }

    /** y(Ls2/c;Landroidx/activity/result/ActivityResult;)V */
    public static void y(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.p.g(arg1, arg2);
        arg1 = ((api.s2.c) arg1).A();
        ((api.I2.n) arg1).f();
        return;
    }

    /** A()LI2/n; */
    public static Object A(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.s2.c) self).j;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.n.class);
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
        o0 = ((api.s2.c) self).z();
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
        iA3 = api.e.g.q0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
        arg2 = "inflate(...)";
        api.kotlin.jvm.internal.p.f(arg1, arg2);
        return arg1;
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
        o0 = ((api.s2.c) self).A();
        ((api.I2.n) o0).g();
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(arg1, arg2);
        arg2 = ((api.s2.c) self).A();
        arg2 = ((api.I2.n) arg2).e();
        o0 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o1 = "getViewLifecycleOwner(...)";
        api.kotlin.jvm.internal.p.f(o0, o1);
        o1 = api.s2.c$a.$allocate();
        ((api.s2.c$a) o1).$init(self);
        o2 = api.s2.c$c.$allocate();
        ((api.s2.c$c) o2).$init(o1);
        ((api.g5.l) arg2).observe(o0, o2);
        iA2 = api.e.f.e9;
        arg1 = ((api.android.view.View) arg1).findViewById(iA2);
        arg1 = bridge.Runtime.cast(arg1, api.android.widget.Button.class);
        arg2 = api.s2.b.$allocate();
        ((api.s2.b) arg2).$init(self);
        ((api.android.view.View) arg1).setOnClickListener(arg2);
        return;
    }

    /** z()Lz/e; */
    public static Object z(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.s2.c) self).l;
        return o0;
    }
}
