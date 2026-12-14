package lowered.D7;

/** D7.D */
public final class D {
    /** [LA7/k; */
    public static Object[] k;
    /** LJ7/g0; */
    public Object e;
    /** LD7/H$a; */
    public Object i;
    /** LD7/E; */
    public Object j;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        o0 = api.kotlin.jvm.internal.B.$allocate();
        o1 = api.D7.D.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o2 = "upperBounds";
        o3 = "getUpperBounds()Ljava/util/List;";
        ((api.kotlin.jvm.internal.B) o0).$init(o1, o2, o3);
        o0 = api.kotlin.jvm.internal.H.h(o0);
        i1 = 1;
        o1 = new api.A7.k[i1];
        i2 = 0;
        o2 = null;
        ((Object[]) o1)[i2] = o0;
        api.D7.D.k = o1;
        return;
    }

    /** <init>(LD7/E;LJ7/g0;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "descriptor";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.D7.D) self).e = arg2;
                    arg2 = api.D7.D$b.$allocate();
                    ((api.D7.D$b) arg2).$init(self);
                    arg2 = api.D7.H.c(arg2);
                    ((api.D7.D) self).i = arg2;
                    if (arg1 != null) { block = 15; continue; }
                case 1:
                    arg1 = ((api.D7.D) self).f();
                    arg1 = ((api.J7.n) arg1).b();
                    arg2 = "getContainingDeclaration(...)";
                    api.kotlin.jvm.internal.p.f(arg1, arg2);
                    i0 = (arg1 instanceof api.J7.e ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.J7.e.class);
                    arg1 = ((api.D7.D) self).h(arg1);
                    block = 12; continue;
                case 3:
                    i0 = (arg1 instanceof api.J7.b ? 1 : 0);
                    if (i0 == 0) { block = 14; continue; }
                case 4:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.J7.b.class);
                    o0 = ((api.J7.n) o0).b();
                    api.kotlin.jvm.internal.p.f(o0, arg2);
                    iA2 = (o0 instanceof api.J7.e ? 1 : 0);
                    if (iA2 == 0) { block = 6; continue; }
                case 5:
                    o0 = bridge.Runtime.cast(o0, api.J7.e.class);
                    arg2 = ((api.D7.D) self).h(o0);
                    block = 11; continue;
                case 6:
                    iA2 = (arg1 instanceof api.y8.g ? 1 : 0);
                    if (iA2 == 0) { block = 8; continue; }
                case 7:
                    arg2 = arg1;
                    arg2 = bridge.Runtime.cast(arg2, api.y8.g.class);
                    block = 9; continue;
                case 8:
                    iA2 = 0;
                    arg2 = null;
                case 9:
                    if (arg2 == null) { block = 13; continue; }
                case 10:
                    arg2 = ((api.D7.D) self).e(arg2);
                    arg2 = api.s7.a.e(arg2);
                    o0 = "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<*>";
                    api.kotlin.jvm.internal.p.e(arg2, o0);
                    arg2 = bridge.Runtime.cast(arg2, api.D7.k.class);
                case 11:
                    o0 = api.D7.e.$allocate();
                    ((api.D7.e) o0).$init(arg2);
                    arg2 = api.e7.E.a;
                    arg1 = ((api.J7.m) arg1).p0(o0, arg2);
                case 12:
                    api.kotlin.jvm.internal.p.d(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.D7.E.class);
                    block = 15; continue;
                case 13:
                    arg2 = api.D7.F.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Non-class callable descriptor must be deserialized: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.D7.F) arg2).$init(arg1);
                    throw (Throwable) arg2;
                case 14:
                    arg2 = api.D7.F.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Unknown type parameter container: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.D7.F) arg2).$init(arg1);
                    throw (Throwable) arg2;
                case 15:
                    ((api.D7.D) self).j = arg1;
                    return;
            }
        }
    }

    /** b()LJ7/h; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D7.D) self).f();
        return o0;
    }

    /** e(Ly8/g;)Ljava/lang/Class; */
    public static Object e(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y8.g) arg1).X();
                    i1 = (o0 instanceof api.b8.n ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.b8.n.class);
                    block = 3; continue;
                case 2:
                    o0 = o2;
                case 3:
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o0 = ((api.b8.n) o0).g();
                    block = 6; continue;
                case 5:
                    o0 = o2;
                case 6:
                    i1 = (o0 instanceof api.O7.f ? 1 : 0);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.O7.f.class);
                case 8:
                    if (o2 == null) { block = 11; continue; }
                case 9:
                    o0 = ((api.O7.f) o2).d();
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    return o0;
                case 11:
                    o0 = api.D7.F.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Container of deserialized member is not resolved: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.D7.F) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.D7.D ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.D7.D) self).j;
                    arg1 = bridge.Runtime.cast(arg1, api.D7.D.class);
                    o1 = ((api.D7.D) arg1).j;
                    i0 = api.kotlin.jvm.internal.p.b(o0, o1);
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.D7.D) self).getName();
                    arg1 = ((api.D7.D) arg1).getName();
                    iA1 = api.kotlin.jvm.internal.p.b(o0, arg1);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    iA1 = 1;
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                case 5:
                    return iA1;
            }
        }
    }

    /** f()LJ7/g0; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D7.D) self).e;
        return o0;
    }

    /** getName()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.D7.D) self).f();
        o0 = ((api.J7.J) o0).getName();
        o0 = ((api.i8.f) o0).d();
        o1 = "asString(...)";
        api.kotlin.jvm.internal.p.f(o0, o1);
        return o0;
    }

    /** getUpperBounds()Ljava/util/List; */
    public static Object getUpperBounds(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = ((api.D7.D) self).i;
        o1 = api.D7.D.k;
        i2 = 0;
        o2 = null;
        o1 = ((Object[]) o1)[i2];
        o0 = ((api.D7.H$b) o0).b(self, o1);
        o1 = "getValue(...)";
        api.kotlin.jvm.internal.p.f(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        return o0;
    }

    /** h(LJ7/e;)LD7/k; */
    public static Object h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.D7.N.s(arg1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = api.s7.a.e(o0);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.D7.k.class);
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    return o0;
                case 5:
                    o0 = api.D7.F.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Type parameter container is not resolved: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    arg1 = ((api.J7.e) arg1).b();
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.D7.F) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.D7.D) self).j;
        i0 = ((api.java.lang.Object) o0).$hashCode();
        i0 = i0 * 31;
        o1 = ((api.D7.D) self).getName();
        i1 = ((api.java.lang.String) o1).$hashCode();
        i0 = i0 + i1;
        return i0;
    }

    /** n()LA7/q; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.D7.D) self).f();
                    o0 = ((api.J7.g0) o0).n();
                    o1 = api.D7.D$a.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                    i1 = 1;
                    if (i0 == i1) { block = 6; continue; }
                case 1:
                    i1 = 2;
                    if (i0 == i1) { block = 5; continue; }
                case 2:
                    i1 = 3;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    o0 = api.A7.q.OUT;
                    block = 7; continue;
                case 4:
                    o0 = api.e7.l.$allocate();
                    ((api.e7.l) o0).$init();
                    throw (Throwable) o0;
                case 5:
                    o0 = api.A7.q.IN;
                    block = 7; continue;
                case 6:
                    o0 = api.A7.q.INVARIANT;
                case 7:
                    return o0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.kotlin.jvm.internal.N.e;
        o0 = ((api.kotlin.jvm.internal.N$a) o0).a(self);
        return o0;
    }
}
