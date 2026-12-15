package lowered.m6;

/** UShortArray.kt (m6.C) */
public final class UShortArray {
    /** [S */
    public short[] storage;

    /** b([SS)Z */
    public static int b(Object arg1, int arg2) throws Throwable {
        int iA0 = 0;
        iA0 = api.n6.i.E(arg1, arg2);
        return iA0;
    }

    /** c([SLjava/util/Collection;)Z */
    public static int c(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "elements";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    i0 = ((api.java.util.Collection) arg2).isEmpty();
                    i1 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 8; continue;
                case 2:
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 3:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 8; continue; }
                case 4:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    i2 = (o0 instanceof api.m6.UShort ? 1 : 0);
                    if (i2 == 0) { block = 7; continue; }
                case 5:
                    o0 = bridge.Runtime.cast(o0, api.m6.UShort.class);
                    i0 = ((api.m6.UShort) o0).j();
                    i0 = api.n6.i.E(arg1, i0);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    block = 3; continue;
                case 7:
                    i1 = 0;
                    o1 = null;
                case 8:
                    return i1;
            }
        }
    }

    /** d([SLjava/lang/Object;)Z */
    public static int d(Object arg1, Object arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg2 instanceof api.m6.UShortArray ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    arg2 = bridge.Runtime.cast(arg2, api.m6.UShortArray.class);
                    arg2 = ((api.m6.UShortArray) arg2).n();
                    iA0 = api.kotlin.jvm.internal.Intrinsics.a(arg1, arg2);
                    if (iA0 != 0) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    iA0 = 1;
                    return iA0;
            }
        }
    }

    /** g([S)I */
    public static int getSize(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = java.lang.reflect.Array.getLength(arg1);
        return iA0;
    }

    /** h([S)I */
    public static int h(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = api.java.util.Arrays.$hashCode$5(arg1);
        return iA0;
    }

    /** j([S)Z */
    public static int j(Object arg1) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA0 = java.lang.reflect.Array.getLength(arg1);
                    if (iA0 != 0) { block = 2; continue; }
                case 1:
                    iA0 = 1;
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return iA0;
            }
        }
    }

    /** k([S)Ljava/util/Iterator; */
    public static Object k(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.m6.UShortArray$a.$allocate();
        ((api.m6.UShortArray$a) o0).$init(arg1);
        return o0;
    }

    /** l([S)Ljava/lang/String; */
    public static Object l(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA0 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "UShortArray(storage=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        arg1 = api.java.util.Arrays.$toString$6(arg1);
        ((api.java.lang.StringBuilder) o0).append(arg1);
        iA0 = 41;
        ((api.java.lang.StringBuilder) o0).append$2(iA0);
        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
        return arg1;
    }

    /** a(S)Z */
    public static int a(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.m6.UShortArray) self).storage;
        arg1 = api.m6.UShortArray.b(o0, arg1);
        return arg1;
    }

    /** add(Ljava/lang/Object;)Z */
    public static int add(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        o0 = "Operation is not supported for read-only collection";
        ((api.java.lang.UnsupportedOperationException) arg1).$init(o0);
        throw (Throwable) arg1;
    }

    /** addAll(Ljava/util/Collection;)Z */
    public static int addAll(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        o0 = "Operation is not supported for read-only collection";
        ((api.java.lang.UnsupportedOperationException) arg1).$init(o0);
        throw (Throwable) arg1;
    }

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.UnsupportedOperationException.$allocate();
        o1 = "Operation is not supported for read-only collection";
        ((api.java.lang.UnsupportedOperationException) o0).$init(o1);
        throw (Throwable) o0;
    }

    /** contains(Ljava/lang/Object;)Z */
    public static int contains(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.m6.UShort ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.m6.UShort.class);
                    iA1 = ((api.m6.UShort) arg1).j();
                    iA1 = ((api.m6.UShortArray) self).a(iA1);
                    return iA1;
            }
        }
    }

    /** containsAll(Ljava/util/Collection;)Z */
    public static int containsAll(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "elements";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = ((api.m6.UShortArray) self).storage;
        iA1 = api.m6.UShortArray.c(o0, arg1);
        return iA1;
    }

    /** e()I */
    public static int e(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.m6.UShortArray) self).storage;
        i0 = api.m6.UShortArray.getSize(o0);
        return i0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.m6.UShortArray) self).storage;
        iA1 = api.m6.UShortArray.d(o0, arg1);
        return iA1;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.m6.UShortArray) self).storage;
        i0 = api.m6.UShortArray.h(o0);
        return i0;
    }

    /** isEmpty()Z */
    public static int isEmpty(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.m6.UShortArray) self).storage;
        i0 = api.m6.UShortArray.j(o0);
        return i0;
    }

    /** iterator()Ljava/util/Iterator; */
    public static Object iterator(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.m6.UShortArray) self).storage;
        o0 = api.m6.UShortArray.k(o0);
        return o0;
    }

    /** n()[S */
    public static Object n(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.m6.UShortArray) self).storage;
        return o0;
    }

    /** remove(Ljava/lang/Object;)Z */
    public static int remove(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        o0 = "Operation is not supported for read-only collection";
        ((api.java.lang.UnsupportedOperationException) arg1).$init(o0);
        throw (Throwable) arg1;
    }

    /** removeAll(Ljava/util/Collection;)Z */
    public static int removeAll(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        o0 = "Operation is not supported for read-only collection";
        ((api.java.lang.UnsupportedOperationException) arg1).$init(o0);
        throw (Throwable) arg1;
    }

    /** retainAll(Ljava/util/Collection;)Z */
    public static int retainAll(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        o0 = "Operation is not supported for read-only collection";
        ((api.java.lang.UnsupportedOperationException) arg1).$init(o0);
        throw (Throwable) arg1;
    }

    /** size()I */
    public static int size(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.m6.UShortArray) self).e();
        return i0;
    }

    /** toArray()[Ljava/lang/Object; */
    public static Object toArray(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.kotlin.jvm.internal.CollectionToArray.a(self);
        return o0;
    }

    /** toArray([Ljava/lang/Object;)[Ljava/lang/Object; */
    public static Object toArray$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "array";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = api.kotlin.jvm.internal.CollectionToArray.b(self, arg1);
        return arg1;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.m6.UShortArray) self).storage;
        o0 = api.m6.UShortArray.l(o0);
        return o0;
    }
}
