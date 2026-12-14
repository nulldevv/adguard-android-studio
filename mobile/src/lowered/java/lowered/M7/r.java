package lowered.M7;

/** M7.r */
public final class r {
    /** [LA7/k; */
    public static Object[] o;
    /** LM7/x; */
    public Object j;
    /** Li8/c; */
    public Object k;
    /** Lz8/i; */
    public Object l;
    /** Lz8/i; */
    public Object m;
    /** Lt8/h; */
    public Object n;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        o0 = api.kotlin.jvm.internal.B.$allocate();
        o1 = api.M7.r.class;
        o2 = api.kotlin.jvm.internal.H.b(o1);
        o3 = "fragments";
        o4 = "getFragments()Ljava/util/List;";
        ((api.kotlin.jvm.internal.B) o0).$init(o2, o3, o4);
        o0 = api.kotlin.jvm.internal.H.h(o0);
        o2 = api.kotlin.jvm.internal.B.$allocate();
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o3 = "empty";
        o4 = "getEmpty()Z";
        ((api.kotlin.jvm.internal.B) o2).$init(o1, o3, o4);
        o1 = api.kotlin.jvm.internal.H.h(o2);
        i2 = 2;
        o2 = new api.A7.k[i2];
        i3 = 0;
        o3 = null;
        ((Object[]) o2)[i3] = o0;
        i0 = 1;
        ((Object[]) o2)[i0] = o1;
        api.M7.r.o = o2;
        return;
    }

    /** <init>(LM7/x;Li8/c;Lz8/n;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "module";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "fqName";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "storageManager";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = api.K7.g.a;
        o0 = ((api.K7.g$a) o0).b();
        o1 = ((api.i8.c) arg2).h();
        ((api.M7.j) self).$init(o0, o1);
        ((api.M7.r) self).j = arg1;
        ((api.M7.r) self).k = arg2;
        arg1 = api.M7.r$b.$allocate();
        ((api.M7.r$b) arg1).$init(self);
        arg1 = ((api.z8.n) arg3).f(arg1);
        ((api.M7.r) self).l = arg1;
        arg1 = api.M7.r$a.$allocate();
        ((api.M7.r$a) arg1).$init(self);
        arg1 = ((api.z8.n) arg3).f(arg1);
        ((api.M7.r) self).m = arg1;
        arg1 = api.t8.g.$allocate();
        arg2 = api.M7.r$c.$allocate();
        ((api.M7.r$c) arg2).$init(self);
        ((api.t8.g) arg1).$init(arg3, arg2);
        ((api.M7.r) self).n = arg1;
        return;
    }

    /** A0()LJ7/Q; */
    public static Object A0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.M7.r) self).d();
                    i0 = ((api.i8.c) o0).d();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = ((api.M7.r) self).H0();
                    o1 = ((api.M7.r) self).d();
                    o1 = ((api.i8.c) o1).e();
                    o2 = "parent(...)";
                    api.kotlin.jvm.internal.p.f(o1, o2);
                    o0 = ((api.M7.x) o0).n0(o1);
                case 3:
                    return o0;
            }
        }
    }

    /** G0()Z */
    public static int G0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0;
        o0 = ((api.M7.r) self).m;
        o1 = api.M7.r.o;
        i2 = 1;
        o1 = ((Object[]) o1)[i2];
        o0 = api.z8.m.a(o0, self, o1);
        o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
        i0 = ((api.java.lang.Boolean) o0).booleanValue();
        return i0;
    }

    /** H()Ljava/util/List; */
    public static Object H(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = ((api.M7.r) self).l;
        o1 = api.M7.r.o;
        i2 = 0;
        o2 = null;
        o1 = ((Object[]) o1)[i2];
        o0 = api.z8.m.a(o0, self, o1);
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        return o0;
    }

    /** H0()LM7/x; */
    public static Object H0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M7.r) self).j;
        return o0;
    }

    /** b()LJ7/m; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M7.r) self).A0();
        return o0;
    }

    /** d()Li8/c; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M7.r) self).k;
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.J7.Q ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.J7.Q.class);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    return i0;
                case 5:
                    o1 = ((api.M7.r) self).d();
                    o2 = ((api.J7.Q) arg1).d();
                    i1 = api.kotlin.jvm.internal.p.b(o1, o2);
                    if (i1 == 0) { block = 8; continue; }
                case 6:
                    o1 = ((api.M7.r) self).H0();
                    arg1 = ((api.J7.Q) arg1).o0();
                    iA1 = api.kotlin.jvm.internal.p.b(o1, arg1);
                    if (iA1 == 0) { block = 8; continue; }
                case 7:
                    i0 = 1;
                case 8:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.M7.r) self).H0();
        i0 = ((api.java.lang.Object) o0).$hashCode();
        i0 = i0 * 31;
        o1 = ((api.M7.r) self).d();
        i1 = ((api.i8.c) o1).$hashCode();
        i0 = i0 + i1;
        return i0;
    }

    /** isEmpty()Z */
    public static int isEmpty(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.M7.r) self).G0();
        return i0;
    }

    /** o0()LJ7/H; */
    public static Object o0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M7.r) self).H0();
        return o0;
    }

    /** p()Lt8/h; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M7.r) self).n;
        return o0;
    }

    /** p0(LJ7/o;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object p0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "visitor";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        arg1 = ((api.J7.o) arg1).g(self, arg2);
        return arg1;
    }
}
