package lowered.kotlin.jvm.internal;

/** kotlin.jvm.internal.M */
public final class M {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/lang/Object;)Ljava/util/Collection; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.u7.a ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = (arg1 instanceof api.u7.b ? 1 : 0);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = "kotlin.collections.MutableCollection";
                    api.kotlin.jvm.internal.M.r(arg1, o0);
                case 3:
                    arg1 = api.kotlin.jvm.internal.M.g(arg1);
                    return arg1;
            }
        }
    }

    /** b(Ljava/lang/Object;)Ljava/lang/Iterable; */
    public static Object b(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.u7.a ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = (arg1 instanceof api.u7.c ? 1 : 0);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = "kotlin.collections.MutableIterable";
                    api.kotlin.jvm.internal.M.r(arg1, o0);
                case 3:
                    arg1 = api.kotlin.jvm.internal.M.h(arg1);
                    return arg1;
            }
        }
    }

    /** c(Ljava/lang/Object;)Ljava/util/List; */
    public static Object c(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.u7.a ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = (arg1 instanceof api.u7.d ? 1 : 0);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = "kotlin.collections.MutableList";
                    api.kotlin.jvm.internal.M.r(arg1, o0);
                case 3:
                    arg1 = api.kotlin.jvm.internal.M.i(arg1);
                    return arg1;
            }
        }
    }

    /** d(Ljava/lang/Object;)Ljava/util/Map; */
    public static Object d(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.u7.a ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = (arg1 instanceof api.u7.e ? 1 : 0);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = "kotlin.collections.MutableMap";
                    api.kotlin.jvm.internal.M.r(arg1, o0);
                case 3:
                    arg1 = api.kotlin.jvm.internal.M.j(arg1);
                    return arg1;
            }
        }
    }

    /** e(Ljava/lang/Object;)Ljava/util/Set; */
    public static Object e(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.u7.a ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = (arg1 instanceof api.u7.f ? 1 : 0);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = "kotlin.collections.MutableSet";
                    api.kotlin.jvm.internal.M.r(arg1, o0);
                case 3:
                    arg1 = api.kotlin.jvm.internal.M.k(arg1);
                    return arg1;
            }
        }
    }

    /** f(Ljava/lang/Object;I)Ljava/lang/Object; */
    public static Object f(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    i0 = api.kotlin.jvm.internal.M.m(arg1, arg2);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "kotlin.jvm.functions.Function";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    oA1 = ((api.java.lang.StringBuilder) o0).$toString();
                    api.kotlin.jvm.internal.M.r(arg1, oA1);
                case 3:
                    return arg1;
            }
        }
    }

    /** g(Ljava/lang/Object;)Ljava/util/Collection; */
    public static Object g(Object arg1) throws Throwable {
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = bridge.Runtime.cast(arg1, api.java.util.Collection.class);
                    } catch (caught.api.java.lang.ClassCastException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    arg1 = caughtError;
                    arg1 = api.kotlin.jvm.internal.M.q(arg1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** h(Ljava/lang/Object;)Ljava/lang/Iterable; */
    public static Object h(Object arg1) throws Throwable {
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Iterable.class);
                    } catch (caught.api.java.lang.ClassCastException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    arg1 = caughtError;
                    arg1 = api.kotlin.jvm.internal.M.q(arg1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** i(Ljava/lang/Object;)Ljava/util/List; */
    public static Object i(Object arg1) throws Throwable {
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
                    } catch (caught.api.java.lang.ClassCastException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    arg1 = caughtError;
                    arg1 = api.kotlin.jvm.internal.M.q(arg1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** j(Ljava/lang/Object;)Ljava/util/Map; */
    public static Object j(Object arg1) throws Throwable {
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = bridge.Runtime.cast(arg1, api.java.util.Map.class);
                    } catch (caught.api.java.lang.ClassCastException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    arg1 = caughtError;
                    arg1 = api.kotlin.jvm.internal.M.q(arg1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** k(Ljava/lang/Object;)Ljava/util/Set; */
    public static Object k(Object arg1) throws Throwable {
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = bridge.Runtime.cast(arg1, api.java.util.Set.class);
                    } catch (caught.api.java.lang.ClassCastException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    arg1 = caughtError;
                    arg1 = api.kotlin.jvm.internal.M.q(arg1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** l(Ljava/lang/Object;)I */
    public static int l(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.kotlin.jvm.internal.l ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.kotlin.jvm.internal.l.class);
                    iA0 = ((api.kotlin.jvm.internal.l) arg1).getArity();
                    return iA0;
                case 2:
                    i0 = (arg1 instanceof api.t7.a ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
                case 4:
                    i0 = (arg1 instanceof api.kotlin.jvm.functions.Function1 ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    iA0 = 1;
                    return iA0;
                case 6:
                    i0 = (arg1 instanceof api.kotlin.jvm.functions.Function2 ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    iA0 = 2;
                    return iA0;
                case 8:
                    i0 = (arg1 instanceof api.t7.o ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    iA0 = 3;
                    return iA0;
                case 10:
                    i0 = (arg1 instanceof api.t7.p ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    iA0 = 4;
                    return iA0;
                case 12:
                    i0 = (arg1 instanceof api.t7.q ? 1 : 0);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    iA0 = 5;
                    return iA0;
                case 14:
                    i0 = (arg1 instanceof api.t7.r ? 1 : 0);
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    iA0 = 6;
                    return iA0;
                case 16:
                    i0 = (arg1 instanceof api.t7.s ? 1 : 0);
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    iA0 = 7;
                    return iA0;
                case 18:
                    i0 = (arg1 instanceof api.t7.t ? 1 : 0);
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    iA0 = 8;
                    return iA0;
                case 20:
                    i0 = (arg1 instanceof api.t7.u ? 1 : 0);
                    if (i0 == 0) { block = 22; continue; }
                case 21:
                    iA0 = 9;
                    return iA0;
                case 22:
                    i0 = (arg1 instanceof api.t7.b ? 1 : 0);
                    if (i0 == 0) { block = 24; continue; }
                case 23:
                    iA0 = 10;
                    return iA0;
                case 24:
                    i0 = (arg1 instanceof api.t7.c ? 1 : 0);
                    if (i0 == 0) { block = 26; continue; }
                case 25:
                    iA0 = 11;
                    return iA0;
                case 26:
                    i0 = (arg1 instanceof api.t7.d ? 1 : 0);
                    if (i0 == 0) { block = 28; continue; }
                case 27:
                    iA0 = 12;
                    return iA0;
                case 28:
                    i0 = (arg1 instanceof api.t7.e ? 1 : 0);
                    if (i0 == 0) { block = 30; continue; }
                case 29:
                    iA0 = 13;
                    return iA0;
                case 30:
                    i0 = (arg1 instanceof api.t7.f ? 1 : 0);
                    if (i0 == 0) { block = 32; continue; }
                case 31:
                    iA0 = 14;
                    return iA0;
                case 32:
                    i0 = (arg1 instanceof api.t7.g ? 1 : 0);
                    if (i0 == 0) { block = 34; continue; }
                case 33:
                    iA0 = 15;
                    return iA0;
                case 34:
                    i0 = (arg1 instanceof api.t7.h ? 1 : 0);
                    if (i0 == 0) { block = 36; continue; }
                case 35:
                    iA0 = 16;
                    return iA0;
                case 36:
                    i0 = (arg1 instanceof api.t7.i ? 1 : 0);
                    if (i0 == 0) { block = 38; continue; }
                case 37:
                    iA0 = 17;
                    return iA0;
                case 38:
                    i0 = (arg1 instanceof api.t7.j ? 1 : 0);
                    if (i0 == 0) { block = 40; continue; }
                case 39:
                    iA0 = 18;
                    return iA0;
                case 40:
                    i0 = (arg1 instanceof api.t7.k ? 1 : 0);
                    if (i0 == 0) { block = 42; continue; }
                case 41:
                    iA0 = 19;
                    return iA0;
                case 42:
                    i0 = (arg1 instanceof api.t7.l ? 1 : 0);
                    if (i0 == 0) { block = 44; continue; }
                case 43:
                    iA0 = 20;
                    return iA0;
                case 44:
                    i0 = (arg1 instanceof api.t7.m ? 1 : 0);
                    if (i0 == 0) { block = 46; continue; }
                case 45:
                    iA0 = 21;
                    return iA0;
                case 46:
                    iA0 = (arg1 instanceof api.t7.n ? 1 : 0);
                    if (iA0 == 0) { block = 48; continue; }
                case 47:
                    iA0 = 22;
                    return iA0;
                case 48:
                    iA0 = -1;
                    return iA0;
            }
        }
    }

    /** m(Ljava/lang/Object;I)Z */
    public static int m(Object arg1, int arg2) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.kotlin.Function ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    iA0 = api.kotlin.jvm.internal.M.l(arg1);
                    if (iA0 != arg2) { block = 3; continue; }
                case 2:
                    iA0 = 1;
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                case 4:
                    return iA0;
            }
        }
    }

    /** n(Ljava/lang/Object;)Z */
    public static int n(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.java.util.List ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i0 = (arg1 instanceof api.u7.a ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    iA0 = (arg1 instanceof api.u7.d ? 1 : 0);
                    if (iA0 == 0) { block = 4; continue; }
                case 3:
                    iA0 = 1;
                    block = 5; continue;
                case 4:
                    iA0 = 0;
                    arg1 = null;
                case 5:
                    return iA0;
            }
        }
    }

    /** o(Ljava/lang/Object;)Z */
    public static int o(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.java.util.Map ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i0 = (arg1 instanceof api.u7.a ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    iA0 = (arg1 instanceof api.u7.e ? 1 : 0);
                    if (iA0 == 0) { block = 4; continue; }
                case 3:
                    iA0 = 1;
                    block = 5; continue;
                case 4:
                    iA0 = 0;
                    arg1 = null;
                case 5:
                    return iA0;
            }
        }
    }

    /** p(Ljava/lang/Throwable;)Ljava/lang/Throwable; */
    public static Object p(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.kotlin.jvm.internal.M.class;
        o0 = ((api.java.lang.Class) o0).getName();
        arg1 = api.kotlin.jvm.internal.p.o(arg1, o0);
        return arg1;
    }

    /** q(Ljava/lang/ClassCastException;)Ljava/lang/ClassCastException; */
    public static Object q(Object arg1) throws Throwable {
        arg1 = api.kotlin.jvm.internal.M.p(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.ClassCastException.class);
        throw (Throwable) arg1;
    }

    /** r(Ljava/lang/Object;Ljava/lang/String;)V */
    public static void r(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = "null";
                    block = 3; continue;
                case 2:
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    arg1 = ((api.java.lang.Class) arg1).getName();
                case 3:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = " cannot be cast to ";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    api.kotlin.jvm.internal.M.s(arg1);
                    return;
            }
        }
    }

    /** s(Ljava/lang/String;)V */
    public static void s(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.ClassCastException.$allocate();
        ((api.java.lang.ClassCastException) o0).$init(arg1);
        arg1 = api.kotlin.jvm.internal.M.q(o0);
        throw (Throwable) arg1;
    }
}
