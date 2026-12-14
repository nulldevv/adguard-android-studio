package lowered.I2;

/** I2.u */
public final class u {
    /** LC/d; */
    public Object a;
    /** LK0/a; */
    public Object b;
    /** Lm3/e; */
    public Object c;
    /** Lg5/l; */
    public Object d;
    /** LC5/b; */
    public Object e;
    /** Lm3/L; */
    public Object f;

    /** <init>(LC/d;LK0/a;Lm3/e;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int iA2 = 0, iA3 = 0;
        o0 = "extensionsManager";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "plusManager";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        ((api.androidx.lifecycle.ViewModel) self).$init();
        ((api.I2.u) self).a = arg1;
        ((api.I2.u) self).b = arg2;
        ((api.I2.u) self).c = arg3;
        arg1 = api.g5.l.$allocate();
        ((api.g5.l) arg1).$init();
        ((api.I2.u) self).d = arg1;
        arg1 = api.C5.b.$allocate();
        iA2 = 0;
        arg2 = null;
        iA3 = 1;
        ((api.C5.b) arg1).$init(arg2, iA3, arg2);
        ((api.I2.u) self).e = arg1;
        arg1 = "extension-details-view-model";
        arg1 = ((api.m3.N) arg4).b(arg1);
        ((api.I2.u) self).f = arg1;
        return;
    }

    /** a(LI2/u;)Lm3/e; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.I2.u) arg1).c;
        return arg1;
    }

    /** b(LI2/u;)LC/d; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.I2.u) arg1).a;
        return arg1;
    }

    /** c(LI2/u;LC/a;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        ((api.I2.u) arg1).f(arg2);
        return;
    }

    /** d(LI2/u;Ljava/lang/String;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        ((api.I2.u) arg1).h(arg2);
        return;
    }

    /** e()Lg5/l; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.u) self).d;
        return o0;
    }

    /** f(LC/a;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.C.a) arg1).d();
                    arg1 = ((api.C.c) arg1).j();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.I2.u) self).h(arg1);
                    block = 3; continue;
                case 2:
                    arg1 = ((api.I2.u) self).e;
                    ((api.C5.b) arg1).d();
                    arg1 = ((api.I2.u) self).d;
                    o0 = ((api.I2.u) self).e;
                    ((api.androidx.lifecycle.MutableLiveData) arg1).postValue(o0);
                case 3:
                    return;
            }
        }
    }

    /** g(Ljava/lang/String;)V */
    public static void g(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "name";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.I2.u) self).f;
        o1 = api.I2.u$c.$allocate();
        ((api.I2.u$c) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** h(Ljava/lang/String;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.u) self).a;
                    o0 = ((api.C.d) o0).U8();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o3 = o1;
                    o3 = bridge.Runtime.cast(o3, api.C.a.class);
                    o3 = ((api.C.a) o3).d();
                    o3 = ((api.C.c) o3).j();
                    i3 = api.kotlin.jvm.internal.p.b(o3, arg1);
                    if (i3 == 0) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o1 = o2;
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.C.a.class);
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    arg1 = ((api.I2.u) self).a;
                    iA1 = ((api.C.d) arg1).V0();
                    o0 = api.I2.u$a.$allocate();
                    o3 = ((api.I2.u) self).b;
                    i4 = 3;
                    o2 = api.K0.a$b.a(o3, o2, o2, i4, o2);
                    i2 = api.M0.a.a(o2);
                    o3 = api.X4.b.j(iA1);
                    ((api.I2.u$a) o0).$init(o1, i2, iA1, o3);
                    arg1 = ((api.I2.u) self).e;
                    ((api.C5.b) arg1).e(o0);
                    arg1 = ((api.I2.u) self).d;
                    o0 = ((api.I2.u) self).e;
                    ((api.androidx.lifecycle.MutableLiveData) arg1).postValue(o0);
                    return;
                case 7:
                    arg1 = ((api.I2.u) self).e;
                    ((api.C5.b) arg1).d();
                    arg1 = ((api.I2.u) self).d;
                    o0 = ((api.I2.u) self).e;
                    ((api.androidx.lifecycle.MutableLiveData) arg1).postValue(o0);
                    return;
            }
        }
    }

    /** i(LC/a;)V */
    public static void i(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "extension";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.I2.u) self).f;
        o1 = api.I2.u$d.$allocate();
        ((api.I2.u$d) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** j(LC/a;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "extension";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.I2.u) self).f;
        o1 = api.I2.u$e.$allocate();
        ((api.I2.u$e) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** k(LC/a;Z)V */
    public static void k(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "extension";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.I2.u) self).f;
        o1 = api.I2.u$f.$allocate();
        ((api.I2.u$f) o1).$init(self, arg1, arg2);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** l(LC/a;)V */
    public static void l(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "extension";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.I2.u) self).f;
        o1 = api.I2.u$g.$allocate();
        ((api.I2.u$g) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }
}
