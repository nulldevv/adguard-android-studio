package lowered.C8;

/** C8.k */
public final class k {
    /** LC8/k; */
    public static Object a;
    /** LJ7/H; */
    public static Object b;
    /** LC8/a; */
    public static Object c;
    /** LA8/G; */
    public static Object d;
    /** LA8/G; */
    public static Object e;
    /** LJ7/V; */
    public static Object f;
    /** Ljava/util/Set; */
    public static Object g;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i3 = 0;
        o0 = api.C8.k.$allocate();
        ((api.C8.k) o0).$init();
        api.C8.k.a = o0;
        o0 = api.C8.d.e;
        api.C8.k.b = o0;
        o0 = api.C8.a.$allocate();
        o1 = api.C8.b.ERROR_CLASS;
        o1 = ((api.C8.b) o1).getDebugText();
        o2 = "unknown class";
        o2 = new api.java.lang.Object[] {(api.java.lang.Object) o2};
        i3 = 1;
        o2 = api.java.util.Arrays.copyOf(o2, i3);
        o1 = api.java.lang.String.format(o1, o2);
        o2 = "format(...)";
        api.kotlin.jvm.internal.p.f(o1, o2);
        o1 = api.i8.f.m(o1);
        o2 = "special(...)";
        api.kotlin.jvm.internal.p.f(o1, o2);
        ((api.C8.a) o0).$init(o1);
        api.C8.k.c = o0;
        o0 = api.C8.j.CYCLIC_SUPERTYPES;
        i1 = 0;
        o1 = null;
        o2 = new api.java.lang.String[i1];
        o0 = api.C8.k.d(o0, o2);
        api.C8.k.d = o0;
        o0 = api.C8.j.ERROR_PROPERTY_TYPE;
        o1 = new api.java.lang.String[i1];
        o0 = api.C8.k.d(o0, o1);
        api.C8.k.e = o0;
        o0 = api.C8.e.$allocate();
        ((api.C8.e) o0).$init();
        api.C8.k.f = o0;
        o0 = api.f7.V.c(o0);
        api.C8.k.g = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(LC8/g;Z[Ljava/lang/String;)LC8/f; */
    public static Object a(Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "kind";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "formatParams";
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    oA1 = api.C8.l.$allocate();
                    i0 = java.lang.reflect.Array.getLength(arg3);
                    arg3 = api.java.util.Arrays.copyOf(arg3, i0);
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.String[].class);
                    ((api.C8.l) oA1).$init(arg1, arg3);
                    block = 3; continue;
                case 2:
                    oA1 = api.C8.f.$allocate();
                    i0 = java.lang.reflect.Array.getLength(arg3);
                    arg3 = api.java.util.Arrays.copyOf(arg3, i0);
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.String[].class);
                    ((api.C8.f) oA1).$init(arg1, arg3);
                case 3:
                    return oA1;
            }
        }
    }

    /** b(LC8/g;[Ljava/lang/String;)LC8/f; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "kind";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "formatParams";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        i0 = java.lang.reflect.Array.getLength(arg2);
        arg2 = api.java.util.Arrays.copyOf(arg2, i0);
        arg2 = bridge.Runtime.cast(arg2, api.java.lang.String[].class);
        i0 = 0;
        o0 = null;
        arg1 = api.C8.k.a(arg1, i0, arg2);
        return arg1;
    }

    /** d(LC8/j;[Ljava/lang/String;)LC8/h; */
    public static Object d(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = "kind";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "formatParams";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = api.C8.k.a;
        o1 = api.f7.q.m();
        i2 = java.lang.reflect.Array.getLength(arg2);
        arg2 = api.java.util.Arrays.copyOf(arg2, i2);
        arg2 = bridge.Runtime.cast(arg2, api.java.lang.String[].class);
        arg1 = ((api.C8.k) o0).g(arg1, o1, arg2);
        return arg1;
    }

    /** m(LJ7/m;)Z */
    public static int m(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 5; continue; }
                case 1:
                    o0 = api.C8.k.a;
                    i1 = ((api.C8.k) o0).n(arg1);
                    if (i1 != 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.J7.m) arg1).b();
                    i0 = ((api.C8.k) o0).n(o1);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    o0 = api.C8.k.b;
                    if (arg1 != o0) { block = 5; continue; }
                case 4:
                    iA0 = 1;
                    block = 6; continue;
                case 5:
                    iA0 = 0;
                    arg1 = null;
                case 6:
                    return iA0;
            }
        }
    }

    /** o(LA8/G;)Z */
    public static int o(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    arg1 = ((api.A8.G) arg1).J0();
                    i1 = (arg1 instanceof api.C8.i ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.C8.i.class);
                    arg1 = ((api.C8.i) arg1).c();
                    o1 = api.C8.j.UNINFERRED_TYPE_VARIABLE;
                    if (arg1 != o1) { block = 5; continue; }
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }

    /** c(LC8/j;LA8/h0;[Ljava/lang/String;)LC8/h; */
    public static Object c(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = "kind";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "typeConstructor";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "formatParams";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = api.f7.q.m();
        i1 = java.lang.reflect.Array.getLength(arg3);
        arg3 = api.java.util.Arrays.copyOf(arg3, i1);
        arg3 = bridge.Runtime.cast(arg3, api.java.lang.String[].class);
        arg1 = ((api.C8.k) self).f(arg1, o0, arg2, arg3);
        return arg1;
    }

    /** e(LC8/j;[Ljava/lang/String;)LC8/i; */
    public static Object e(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = "kind";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "formatParams";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = api.C8.i.$allocate();
        i1 = java.lang.reflect.Array.getLength(arg2);
        arg2 = api.java.util.Arrays.copyOf(arg2, i1);
        arg2 = bridge.Runtime.cast(arg2, api.java.lang.String[].class);
        ((api.C8.i) o0).$init(arg1, arg2);
        return o0;
    }

    /** f(LC8/j;Ljava/util/List;LA8/h0;[Ljava/lang/String;)LC8/h; */
    public static Object f(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i6 = 0;
        o0 = "kind";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "arguments";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "typeConstructor";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "formatParams";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = api.C8.h.$allocate();
        o1 = api.C8.g.ERROR_TYPE_SCOPE;
        o2 = ((api.java.lang.Object) arg3).$toString();
        o2 = new api.java.lang.String[] {(api.java.lang.String) o2};
        o3 = api.C8.k.b(o1, o2);
        i1 = java.lang.reflect.Array.getLength(arg4);
        arg4 = api.java.util.Arrays.copyOf(arg4, i1);
        o7 = arg4;
        o7 = bridge.Runtime.cast(o7, api.java.lang.String[].class);
        i6 = 0;
        o6 = null;
        o1 = o0;
        o2 = arg3;
        o4 = arg1;
        o5 = arg2;
        ((api.C8.h) o1).$init(o2, o3, o4, o5, i6, o7);
        return o0;
    }

    /** g(LC8/j;Ljava/util/List;[Ljava/lang/String;)LC8/h; */
    public static Object g(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = "kind";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "arguments";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "formatParams";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        i0 = java.lang.reflect.Array.getLength(arg3);
        o0 = api.java.util.Arrays.copyOf(arg3, i0);
        o0 = bridge.Runtime.cast(o0, api.java.lang.String[].class);
        o0 = ((api.C8.k) self).e(arg1, o0);
        i1 = java.lang.reflect.Array.getLength(arg3);
        arg3 = api.java.util.Arrays.copyOf(arg3, i1);
        arg3 = bridge.Runtime.cast(arg3, api.java.lang.String[].class);
        arg1 = ((api.C8.k) self).f(arg1, arg2, o0, arg3);
        return arg1;
    }

    /** h()LC8/a; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.C8.k.c;
        return o0;
    }

    /** i()LJ7/H; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.C8.k.b;
        return o0;
    }

    /** j()Ljava/util/Set; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.C8.k.g;
        return o0;
    }

    /** k()LA8/G; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.C8.k.e;
        return o0;
    }

    /** l()LA8/G; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.C8.k.d;
        return o0;
    }

    /** n(LJ7/m;)Z */
    public static int n(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = (arg1 instanceof api.C8.a ? 1 : 0);
        return iA1;
    }

    /** p(LA8/G;)Ljava/lang/String; */
    public static Object p(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "type";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        api.F8.a.u(arg1);
        arg1 = ((api.A8.G) arg1).J0();
        o0 = "null cannot be cast to non-null type org.jetbrains.kotlin.types.error.ErrorTypeConstructor";
        api.kotlin.jvm.internal.p.e(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.C8.i.class);
        i0 = 0;
        o0 = null;
        arg1 = ((api.C8.i) arg1).d(i0);
        return arg1;
    }
}
