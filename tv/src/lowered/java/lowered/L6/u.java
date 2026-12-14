package lowered.L6;

/** L6.u */
public final class u {
    /** [LI6/k; */
    public static Object[] m;
    /** LL6/j; */
    public Object e;
    public int i;
    /** LI6/j$a; */
    public Object j;
    /** LL6/H$a; */
    public Object k;
    /** LL6/H$a; */
    public Object l;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        o0 = api.kotlin.jvm.internal.B.$allocate();
        o1 = api.L6.u.class;
        o2 = api.kotlin.jvm.internal.G.b(o1);
        o3 = "descriptor";
        o4 = "getDescriptor()Lorg/jetbrains/kotlin/descriptors/ParameterDescriptor;";
        ((api.kotlin.jvm.internal.B) o0).$init(o2, o3, o4);
        o0 = api.kotlin.jvm.internal.G.h(o0);
        o2 = api.kotlin.jvm.internal.B.$allocate();
        o1 = api.kotlin.jvm.internal.G.b(o1);
        o3 = "annotations";
        o4 = "getAnnotations()Ljava/util/List;";
        ((api.kotlin.jvm.internal.B) o2).$init(o1, o3, o4);
        o1 = api.kotlin.jvm.internal.G.h(o2);
        i2 = 2;
        o2 = new api.I6.k[i2];
        i3 = 0;
        o3 = null;
        ((Object[]) o2)[i3] = o0;
        i0 = 1;
        ((Object[]) o2)[i0] = o1;
        api.L6.u.m = o2;
        return;
    }

    /** <init>(LL6/j;ILI6/j$a;LB6/a;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = "callable";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "kind";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = "computeDescriptor";
        api.kotlin.jvm.internal.p.f(arg4, o0);
        ((api.java.lang.Object) self).$init();
        ((api.L6.u) self).e = arg1;
        ((api.L6.u) self).i = arg2;
        ((api.L6.u) self).j = arg3;
        arg1 = api.L6.H.b(arg4);
        ((api.L6.u) self).k = arg1;
        arg1 = api.L6.u$b.$allocate();
        ((api.L6.u$b) arg1).$init(self);
        arg1 = api.L6.H.b(arg1);
        ((api.L6.u) self).l = arg1;
        return;
    }

    /** i(LL6/u;[Ljava/lang/reflect/Type;)Ljava/lang/reflect/Type; */
    public static Object i(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.L6.u) arg1).n(arg2);
        return arg1;
    }

    /** m(LL6/u;)LR6/S; */
    public static Object m(Object arg1) throws Throwable {
        arg1 = ((api.L6.u) arg1).u();
        return arg1;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.L6.u ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.L6.u) self).e;
                    arg1 = bridge.Runtime.cast(arg1, api.L6.u.class);
                    o1 = ((api.L6.u) arg1).e;
                    i0 = api.kotlin.jvm.internal.p.a(o0, o1);
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    i0 = ((api.L6.u) self).f();
                    iA1 = ((api.L6.u) arg1).f();
                    if (i0 != iA1) { block = 4; continue; }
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

    /** f()I */
    public static int f(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.L6.u) self).i;
        return i0;
    }

    /** getAnnotations()Ljava/util/List; */
    public static Object getAnnotations(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = ((api.L6.u) self).l;
        o1 = api.L6.u.m;
        i2 = 1;
        o1 = ((Object[]) o1)[i2];
        o0 = ((api.L6.H$b) o0).b(self, o1);
        o1 = "getValue(...)";
        api.kotlin.jvm.internal.p.e(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        return o0;
    }

    /** getName()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L6.u) self).u();
                    i1 = (o0 instanceof api.R6.k0 ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.R6.k0.class);
                    block = 3; continue;
                case 2:
                    o0 = o2;
                case 3:
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    return o2;
                case 5:
                    o1 = ((api.R6.k0) o0).b();
                    i1 = ((api.R6.a) o1).C();
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    return o2;
                case 7:
                    o0 = ((api.R6.J) o0).getName();
                    o1 = "getName(...)";
                    api.kotlin.jvm.internal.p.e(o0, o1);
                    i1 = ((api.q7.f) o0).k();
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    o2 = ((api.q7.f) o0).e();
                case 10:
                    return o2;
            }
        }
    }

    /** getType()LI6/n; */
    public static Object getType(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.L6.C.$allocate();
        o1 = ((api.L6.u) self).u();
        o1 = ((api.R6.j0) o1).getType();
        o2 = "getType(...)";
        api.kotlin.jvm.internal.p.e(o1, o2);
        o2 = api.L6.u$c.$allocate();
        ((api.L6.u$c) o2).$init(self);
        ((api.L6.C) o0).$init(o1, o2);
        return o0;
    }

    /** h()Z */
    public static int h(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L6.u) self).u();
                    i1 = (o0 instanceof api.R6.k0 ? 1 : 0);
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.R6.k0.class);
                    o0 = ((api.R6.k0) o0).g0();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.L6.u) self).e;
        i0 = ((api.java.lang.Object) o0).$hashCode();
        i0 = i0 * 31;
        i1 = ((api.L6.u) self).f();
        i1 = api.java.lang.Integer.$hashCode(i1);
        i0 = i0 + i1;
        return i0;
    }

    /** j()LI6/j$a; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L6.u) self).j;
        return o0;
    }

    /** n([Ljava/lang/reflect/Type;)Ljava/lang/reflect/Type; */
    public static Object n(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    i1 = 1;
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    o0 = api.L6.u$a.$allocate();
                    ((api.L6.u$a) o0).$init(arg1);
                    block = 4; continue;
                case 3:
                    arg1 = api.n6.i.h0(arg1);
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.java.lang.reflect.Type.class);
                case 4:
                    return o0;
                case 5:
                    arg1 = api.A6.c.$allocate();
                    o0 = "Expected at least 1 type for compound type";
                    ((api.A6.c) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** s()Z */
    public static int s(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L6.u) self).u();
                    i1 = (o0 instanceof api.R6.k0 ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.R6.k0.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    i0 = api.y7.c.c(o0);
                    block = 6; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                case 6:
                    return i0;
            }
        }
    }

    /** t()LL6/j; */
    public static Object t(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L6.u) self).e;
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.L6.J.a;
        o0 = ((api.L6.J) o0).f(self);
        return o0;
    }

    /** u()LR6/S; */
    public static Object u(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = ((api.L6.u) self).k;
        o1 = api.L6.u.m;
        i2 = 0;
        o2 = null;
        o1 = ((Object[]) o1)[i2];
        o0 = ((api.L6.H$b) o0).b(self, o1);
        o1 = "getValue(...)";
        api.kotlin.jvm.internal.p.e(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.R6.S.class);
        return o0;
    }
}
