package lowered.o2;

/** o2.f0 */
public final class f0 {
    /** Lo2/f0; */
    public static Object a;
    /** Le7/g; */
    public static Object b;
    /** Le7/g; */
    public static Object c;
    /** Le7/g; */
    public static Object d;
    /** Ljava/lang/ref/WeakReference; */
    public static Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.o2.f0.$allocate();
        ((api.o2.f0) o0).$init();
        api.o2.f0.a = o0;
        o0 = api.v3.d.a;
        o0 = api.o2.f0$e.$allocate();
        i1 = 0;
        o1 = null;
        ((api.o2.f0$e) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        api.o2.f0.b = o0;
        o0 = api.o2.f0$f.$allocate();
        ((api.o2.f0$f) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        api.o2.f0.c = o0;
        o0 = api.o2.f0$g.$allocate();
        ((api.o2.f0$g) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        api.o2.f0.d = o0;
        o0 = api.java.lang.ref.WeakReference.$allocate();
        ((api.java.lang.ref.WeakReference) o0).$init(o1);
        api.o2.f0.e = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lo2/f0;)Lm3/e; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.o2.f0) arg1).g();
        return arg1;
    }

    /** b(Lo2/f0;)LI0/d; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.o2.f0) arg1).h();
        return arg1;
    }

    /** c(Lo2/f0;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        ((api.o2.f0) arg1).l(arg2);
        return;
    }

    /** d(Lo2/f0;Lo2/z0;LI0/b$b;)V */
    public static void d(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.o2.f0) arg1).m(arg2, arg3);
        return;
    }

    /** e(Ljava/lang/ref/WeakReference;)V */
    public static void e(Object arg1) throws Throwable {
        api.o2.f0.e = arg1;
        return;
    }

    /** f(Lo2/f0;Lo2/z0;I)V */
    public static void f(Object arg1, Object arg2, int arg3) throws Throwable {
        ((api.o2.f0) arg1).p(arg2, arg3);
        return;
    }

    /** g()Lm3/e; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.o2.f0.c;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.e.class);
        return o0;
    }

    /** h()LI0/d; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.o2.f0.b;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I0.d.class);
        return o0;
    }

    /** i()Lm3/N; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.o2.f0.d;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.N.class);
        return o0;
    }

    /** j(Lo2/z0;Landroid/view/View;)V */
    public static void j(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "host";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.o2.z0) arg1).k();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.o2.z0) arg1).a();
                    if (o1 == null) { block = 5; continue; }
                case 3:
                    o1 = ((api.p2.c) o1).a();
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    o2 = api.o2.A0$d.$allocate();
                    o3 = api.o2.K0.ProxyIntegrateWithTor;
                    ((api.o2.A0$d) o2).$init(o3);
                    ((api.o2.b) o1).e(o2, arg2);
                case 5:
                    arg2 = ((api.o2.f0) self).i();
                    arg2 = ((api.m3.N) arg2).getBackground();
                    o1 = api.o2.f0$a.$allocate();
                    ((api.o2.f0$a) o1).$init(arg2, o0, arg1);
                    ((api.m3.P) arg2).d(o1);
                    return;
            }
        }
    }

    /** k(Lo2/z0;ZLandroid/view/View;)V */
    public static void k(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "host";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    ((api.o2.f0) self).j(arg1, arg3);
                    block = 3; continue;
                case 2:
                    ((api.o2.f0) self).n(arg1, arg3);
                case 3:
                    return;
            }
        }
    }

    /** l(Landroid/view/View;)V */
    public static void l(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.android.view.View) arg1).getContext();
                        o0 = ((api.android.content.Context) o0).getPackageManager();
                        o1 = "org.torproject.android";
                        o0 = ((api.android.content.pm.PackageManager) o0).getLaunchIntentForPackage(o1);
                        if (o0 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 1:
                    try {
                        arg1 = ((api.android.view.View) arg1).getContext();
                        ((api.android.content.Context) arg1).startActivity(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = caughtError;
                    o0 = api.o2.h0.a();
                    o1 = "Failed to redirect user to Orbot application";
                    ((api.C3.a) o0).error(o1, arg1);
                case 4:
                    return;
            }
        }
    }

    /** m(Lo2/z0;LI0/b$b;)V */
    public static void m(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I0.b$b) arg2).c();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.I0.b$b) arg2).b();
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    arg2 = ((api.I0.b$b) arg2).d();
                    if (arg2 == null) { block = 6; continue; }
                case 5:
                    iA2 = ((api.java.lang.Integer) arg2).intValue();
                    o2 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$d.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$d) o2).$init(o0, o1, iA2);
                    arg2 = api.o2.B0.$allocate();
                    i0 = api.e.f.D4;
                    o1 = api.o2.f0$b.$allocate();
                    ((api.o2.f0$b) o1).$init(o2);
                    ((api.o2.B0) arg2).$init(i0, o1);
                    ((api.o2.z0) arg1).f(arg2);
                case 6:
                    return;
            }
        }
    }

    /** n(Lo2/z0;Landroid/view/View;)V */
    public static void n(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i2 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.o2.z0) arg1).k();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.o2.z0) arg1).i();
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    if (arg2 != null) { block = 6; continue; }
                case 5:
                    o3 = o1;
                    block = 7; continue;
                case 6:
                    o3 = arg2;
                case 7:
                    o4 = api.o2.f0$c.$allocate();
                    ((api.o2.f0$c) o4).$init(arg1, o1);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Propose Orbot installation";
                    i2 = 0;
                    o2 = null;
                    api.C4.c.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** o(Lo2/z0;Z)V */
    public static void o(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "host";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.o2.f0.e;
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    if (o0 == arg1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.o2.f0.e;
                    ((api.java.lang.ref.Reference) o0).clear();
                    if (arg2 != 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    arg2 = 0;
                    oA2 = null;
                    ((api.o2.f0) self).j(arg1, oA2);
                    return;
            }
        }
    }

    /** p(Lo2/z0;I)V */
    public static void p(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.o2.z0) arg1).i();
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.a5.h.$allocate();
                    ((api.a5.h) o0).$init(arg1);
                    oA2 = ((api.a5.b) o0).r(arg2);
                    oA2 = bridge.Runtime.cast(oA2, api.a5.h.class);
                    i0 = api.e.l.Yq;
                    o1 = api.o2.f0$d.$allocate();
                    ((api.o2.f0$d) o1).$init(arg1);
                    arg1 = ((api.a5.e) oA2).D(i0, o1);
                    arg1 = bridge.Runtime.cast(arg1, api.a5.h.class);
                    ((api.a5.b) arg1).y();
                    return;
            }
        }
    }
}
