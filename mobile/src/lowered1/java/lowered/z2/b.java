package lowered.z2;

/** z2.b */
public final class b {
    /** Landroid/view/View; */
    public Object a;
    /** Ljava/util/List; */
    public Object b;
    /** Lb5/a; */
    public Object c;
    /** Lz2/a; */
    public Object d;

    /** <init>(Landroid/view/View;Ljava/util/List;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "rootView";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "snacks";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        ((api.java.lang.Object) self).$init();
        ((api.z2.b) self).a = arg1;
        ((api.z2.b) self).b = arg2;
        return;
    }

    /** a(Lz2/b;)Lz2/a; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.z2.b) arg1).d;
        return arg1;
    }

    /** b()V */
    public static void b(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.z2.b) self).d;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.z2.a) o0).a();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    ((api.t7.a) o0).invoke();
                case 3:
                    i0 = 0;
                    o0 = null;
                    ((api.z2.b) self).d = o0;
                    o0 = ((api.z2.b) self).c;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    i1 = 0;
                    o1 = null;
                    ((api.b5.c) o0).c(i1);
                case 5:
                    return;
            }
        }
    }

    /** c(Lb5/a;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = ((api.b5.c) arg1).b();
        o0 = api.z2.b$a.$allocate();
        ((api.z2.b$a) o0).$init(self);
        ((api.com.google.android.material.snackbar.BaseTransientBottomBar) arg1).addCallback(o0);
        return;
    }

    /** d()Z */
    public static int d(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.z2.b) self).b;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.z2.a.class);
                    o2 = ((api.z2.a) o2).d();
                    o2 = ((api.t7.a) o2).invoke();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Boolean.class);
                    i2 = ((api.java.lang.Boolean) o2).booleanValue();
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.z2.a.class);
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 7:
                    o0 = ((api.z2.b) self).d;
                    i0 = api.kotlin.jvm.internal.p.b(o0, o1);
                    i2 = 1;
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    return i2;
                case 9:
                    o0 = api.a5.h.$allocate();
                    o3 = ((api.z2.b) self).a;
                    ((api.a5.h) o0).$init(o3);
                    o3 = ((api.z2.a) o1).g();
                    o4 = api.z2.b$b.$allocate();
                    ((api.z2.b$b) o4).$init(o1, self);
                    o0 = ((api.a5.b) o0).u(o3, o4);
                    o0 = bridge.Runtime.cast(o0, api.a5.h.class);
                    o3 = ((api.z2.a) o1).f();
                    o4 = api.z2.b$c.$allocate();
                    ((api.z2.b$c) o4).$init(o1);
                    o0 = ((api.a5.e) o0).E(o3, o4);
                    o0 = bridge.Runtime.cast(o0, api.a5.h.class);
                    o3 = api.z2.b$d.$allocate();
                    ((api.z2.b$d) o3).$init(self);
                    o0 = ((api.a5.b) o0).w(o3);
                    o0 = bridge.Runtime.cast(o0, api.a5.h.class);
                    i3 = -2;
                    o0 = ((api.a5.b) o0).k(i3);
                    o0 = bridge.Runtime.cast(o0, api.a5.h.class);
                    o0 = ((api.a5.b) o0).j();
                    o0 = bridge.Runtime.cast(o0, api.b5.a.class);
                    ((api.z2.b) self).c = o0;
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    ((api.z2.b) self).c(o0);
                case 11:
                    ((api.z2.b) self).d = o1;
                    o0 = ((api.z2.a) o1).c();
                    if (o0 == null) { block = 13; continue; }
                case 12:
                    ((api.t7.a) o0).invoke();
                case 13:
                    o0 = ((api.z2.b) self).c;
                    if (o0 == null) { block = 15; continue; }
                case 14:
                    ((api.b5.c) o0).c(i2);
                case 15:
                    return i2;
            }
        }
    }
}
