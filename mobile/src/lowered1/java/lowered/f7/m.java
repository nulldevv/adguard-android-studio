package lowered.f7;

/** _Arrays.kt (f7.m) */
public final class m {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.f7.l) self).$init();
        return;
    }

    /** A([CC)Z */
    public static int A(Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    iA0 = api.f7.m.Q(arg1, arg2);
                    if (iA0 < 0) { block = 2; continue; }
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

    /** A0([Z)Ljava/util/List; */
    public static Object A0(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i1 = 1;
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    arg1 = api.f7.m.J0(arg1);
                    block = 5; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    iA0 = ((byte[]) arg1)[i0];
                    arg1 = api.java.lang.Boolean.valueOf(iA0);
                    arg1 = api.f7.q.e(arg1);
                    block = 5; continue;
                case 4:
                    arg1 = api.f7.q.m();
                case 5:
                    return arg1;
            }
        }
    }

    /** B([II)Z */
    public static int B(Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    iA0 = api.f7.m.R(arg1, arg2);
                    if (iA0 < 0) { block = 2; continue; }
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

    /** B0([B)Ljava/util/List; */
    public static Object B0(Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 3; continue; }
                case 2:
                    i3 = ((byte[]) arg1)[i2];
                    o3 = api.java.lang.Byte.valueOf(i3);
                    ((api.java.util.ArrayList) o0).add(o3);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** C([JJ)Z */
    public static int C(Object arg1, long arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    iA0 = api.f7.m.S(arg1, arg2);
                    if (iA0 < 0) { block = 2; continue; }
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

    /** C0([C)Ljava/util/List; */
    public static Object C0(Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 3; continue; }
                case 2:
                    i3 = ((char[]) arg1)[i2];
                    o3 = api.java.lang.Character.valueOf(i3);
                    ((api.java.util.ArrayList) o0).add(o3);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** D([Ljava/lang/Object;Ljava/lang/Object;)Z */
    public static int D(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    iA0 = api.f7.i.T(arg1, arg2);
                    if (iA0 < 0) { block = 2; continue; }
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

    /** D0([D)Ljava/util/List; */
    public static Object D0(Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        long l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 3; continue; }
                case 2:
                    l3 = Double.doubleToRawLongBits(((double[]) arg1)[i2]);
                    o3 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l3));
                    ((api.java.util.ArrayList) o0).add(o3);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** E([SS)Z */
    public static int E(Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    iA0 = api.f7.m.U(arg1, arg2);
                    if (iA0 < 0) { block = 2; continue; }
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

    /** E0([F)Ljava/util/List; */
    public static Object E0(Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 3; continue; }
                case 2:
                    i3 = Float.floatToRawIntBits(((float[]) arg1)[i2]);
                    o3 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i3));
                    ((api.java.util.ArrayList) o0).add(o3);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** F([Ljava/lang/Object;I)Ljava/util/List; */
    public static Object F(Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    if (arg2 < 0) { block = 2; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i0 = i0 - arg2;
                    arg2 = 0;
                    oA1 = null;
                    arg2 = api.z7.l.c(i0, arg2);
                    arg1 = api.f7.m.p0(arg1, arg2);
                    return arg1;
                case 2:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "Requested element count ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    oA1 = " is less than zero.";
                    ((api.java.lang.StringBuilder) arg1).append(oA1);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) oA1).$init(arg1);
                    throw (Throwable) oA1;
            }
        }
    }

    /** F0([I)Ljava/util/List; */
    public static Object F0(Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 3; continue; }
                case 2:
                    i3 = ((int[]) arg1)[i2];
                    o3 = api.java.lang.Integer.valueOf(i3);
                    ((api.java.util.ArrayList) o0).add(o3);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** G([Ljava/lang/Object;)Ljava/util/List; */
    public static Object G(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        arg1 = api.f7.m.H(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        return arg1;
    }

    /** G0([J)Ljava/util/List; */
    public static Object G0(Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        long l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 3; continue; }
                case 2:
                    l3 = ((long[]) arg1)[i2];
                    o3 = api.java.lang.Long.valueOf(l3);
                    ((api.java.util.ArrayList) o0).add(o3);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** H([Ljava/lang/Object;Ljava/util/Collection;)Ljava/util/Collection; */
    public static Object H(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "destination";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 5; continue; }
                case 2:
                    o2 = ((Object[]) arg1)[i1];
                    if (o2 == null) { block = 4; continue; }
                case 3:
                    ((api.java.util.Collection) arg2).add(o2);
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    return arg2;
            }
        }
    }

    /** H0([Ljava/lang/Object;)Ljava/util/List; */
    public static Object H0(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.java.util.ArrayList.$allocate();
        arg1 = api.f7.Collections$s.i(arg1);
        ((api.java.util.ArrayList) o0).$init(arg1);
        return o0;
    }

    /** I([Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object I(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    arg1 = ((Object[]) arg1)[i0];
                    return arg1;
                case 2:
                    arg1 = api.java.util.NoSuchElementException.$allocate();
                    o0 = "Array is empty.";
                    ((api.java.util.NoSuchElementException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** I0([S)Ljava/util/List; */
    public static Object I0(Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 3; continue; }
                case 2:
                    i3 = ((short[]) arg1)[i2];
                    o3 = api.java.lang.Short.valueOf(i3);
                    ((api.java.util.ArrayList) o0).add(o3);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** J([Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object J(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                    arg1 = ((Object[]) arg1)[i0];
                case 3:
                    return arg1;
            }
        }
    }

    /** J0([Z)Ljava/util/List; */
    public static Object J0(Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 3; continue; }
                case 2:
                    i3 = ((byte[]) arg1)[i2];
                    o3 = api.java.lang.Boolean.valueOf(i3);
                    ((api.java.util.ArrayList) o0).add(o3);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** K([F)I */
    public static int getLastIndex(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        iA0 = java.lang.reflect.Array.getLength(arg1);
        iA0 = iA0 + -1;
        return iA0;
    }

    /** K0([I)Ljava/util/Set; */
    public static Object K0(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i1 = 1;
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    o0 = api.java.util.LinkedHashSet.$allocate();
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i1 = api.f7.L.d(i1);
                    ((api.java.util.LinkedHashSet) o0).$init(i1);
                    arg1 = api.f7.m.q0(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Set.class);
                    block = 5; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    iA0 = ((int[]) arg1)[i0];
                    arg1 = api.java.lang.Integer.valueOf(iA0);
                    arg1 = api.f7.V.c(arg1);
                    block = 5; continue;
                case 4:
                    arg1 = api.f7.V.d();
                case 5:
                    return arg1;
            }
        }
    }

    /** L([I)I */
    public static int getLastIndex2(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        iA0 = java.lang.reflect.Array.getLength(arg1);
        iA0 = iA0 + -1;
        return iA0;
    }

    /** L0([Ljava/lang/Object;)Ljava/util/Set; */
    public static Object L0(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i1 = 1;
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    o0 = api.java.util.LinkedHashSet.$allocate();
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i1 = api.f7.L.d(i1);
                    ((api.java.util.LinkedHashSet) o0).$init(i1);
                    arg1 = api.f7.m.r0(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Set.class);
                    block = 5; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    arg1 = ((Object[]) arg1)[i0];
                    arg1 = api.f7.V.c(arg1);
                    block = 5; continue;
                case 4:
                    arg1 = api.f7.V.d();
                case 5:
                    return arg1;
            }
        }
    }

    /** M([Ljava/lang/Object;)I */
    public static int getLastIndex3(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        iA0 = java.lang.reflect.Array.getLength(arg1);
        iA0 = iA0 + -1;
        return iA0;
    }

    /** M0([Ljava/lang/Object;)Ljava/lang/Iterable; */
    public static Object M0(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.f7.Iterables$G.$allocate();
        o1 = api.f7.m$c.$allocate();
        ((api.f7.m$c) o1).$init(arg1);
        ((api.f7.Iterables$G) o0).$init(o1);
        return o0;
    }

    /** N([II)Ljava/lang/Integer; */
    public static Object N(Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    if (arg2 < 0) { block = 3; continue; }
                case 1:
                    i0 = api.f7.m.getLastIndex(arg1);
                    if (arg2 > i0) { block = 3; continue; }
                case 2:
                    iA0 = ((int[]) arg1)[arg2];
                    arg1 = api.java.lang.Integer.valueOf(iA0);
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                case 4:
                    return arg1;
            }
        }
    }

    /** N0([Ljava/lang/Object;Ljava/lang/Iterable;)Ljava/util/List; */
    public static Object N0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "other";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(arg2, i2);
                    i2 = api.java.lang.Math.min(i2, i0);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                    i2 = 0;
                    o2 = null;
                case 1:
                    i3 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i3 == 0) { block = 4; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) arg2).next();
                    if (i2 >= i0) { block = 4; continue; }
                case 3:
                    i4 = i2 + 1;
                    o2 = ((Object[]) arg1)[i2];
                    o2 = api.e7.Tuples$t.a(o2, o3);
                    ((api.java.util.ArrayList) o1).add(o2);
                    i2 = i4;
                    block = 1; continue;
                case 4:
                    return o1;
            }
        }
    }

    /** O([Ljava/lang/Object;I)Ljava/lang/Object; */
    public static Object O(Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    if (arg2 < 0) { block = 3; continue; }
                case 1:
                    i0 = api.f7.i.M(arg1);
                    if (arg2 > i0) { block = 3; continue; }
                case 2:
                    arg1 = ((Object[]) arg1)[arg2];
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                case 4:
                    return arg1;
            }
        }
    }

    /** O0([Ljava/lang/Object;[Ljava/lang/Object;)Ljava/util/List; */
    public static Object O0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "other";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = java.lang.reflect.Array.getLength(arg2);
                    i0 = api.java.lang.Math.min(i0, i1);
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init(i0);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i0) { block = 3; continue; }
                case 2:
                    o3 = ((Object[]) arg1)[i2];
                    o4 = ((Object[]) arg2)[i2];
                    o3 = api.e7.Tuples$t.a(o3, o4);
                    ((api.java.util.ArrayList) o1).add(o3);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    return o1;
            }
        }
    }

    /** P([BB)I */
    public static int P(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 5; continue; }
                case 2:
                    i2 = ((byte[]) arg1)[i1];
                    if (arg2 != i2) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    iA0 = -1;
                    return iA0;
            }
        }
    }

    /** Q([CC)I */
    public static int Q(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 5; continue; }
                case 2:
                    i2 = ((char[]) arg1)[i1];
                    if (arg2 != i2) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    iA0 = -1;
                    return iA0;
            }
        }
    }

    /** R([II)I */
    public static int R(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 5; continue; }
                case 2:
                    i2 = ((int[]) arg1)[i1];
                    if (arg2 != i2) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    iA0 = -1;
                    return iA0;
            }
        }
    }

    /** S([JJ)I */
    public static int S(Object arg1, long arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 5; continue; }
                case 2:
                    l2 = ((long[]) arg1)[i1];
                    i2 = Long.compare(arg2, l2);
                    if (i2 != 0) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    iA0 = -1;
                    return iA0;
            }
        }
    }

    /** T([Ljava/lang/Object;Ljava/lang/Object;)I */
    public static int T(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = 0;
                    o0 = null;
                    if (arg2 != null) { block = 6; continue; }
                case 1:
                    iA1 = java.lang.reflect.Array.getLength(arg1);
                case 2:
                    if (i0 >= iA1) { block = 11; continue; }
                case 3:
                    o1 = ((Object[]) arg1)[i0];
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    return i0;
                case 5:
                    i0 = i0 + 1;
                    block = 2; continue;
                case 6:
                    i1 = java.lang.reflect.Array.getLength(arg1);
                case 7:
                    if (i0 >= i1) { block = 11; continue; }
                case 8:
                    o2 = ((Object[]) arg1)[i0];
                    i2 = api.kotlin.jvm.internal.Intrinsics.b(arg2, o2);
                    if (i2 == 0) { block = 10; continue; }
                case 9:
                    return i0;
                case 10:
                    i0 = i0 + 1;
                    block = 7; continue;
                case 11:
                    iA0 = -1;
                    return iA0;
            }
        }
    }

    /** U([SS)I */
    public static int U(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 5; continue; }
                case 2:
                    i2 = ((short[]) arg1)[i1];
                    if (arg2 != i2) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    iA0 = -1;
                    return iA0;
            }
        }
    }

    /** V([BLjava/lang/Appendable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/Appendable; */
    public static Object V(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, Object arg7, Object arg8) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "buffer";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "separator";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = "prefix";
                    api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
                    o0 = "postfix";
                    api.kotlin.jvm.internal.Intrinsics.g(arg5, o0);
                    o0 = "truncated";
                    api.kotlin.jvm.internal.Intrinsics.g(arg7, o0);
                    ((api.java.lang.Appendable) arg2).append(arg4);
                    iA3 = java.lang.reflect.Array.getLength(arg1);
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    if (i0 >= iA3) { block = 10; continue; }
                case 2:
                    i2 = ((byte[]) arg1)[i0];
                    i1 = i1 + 1;
                    i3 = 1;
                    if (i1 <= i3) { block = 4; continue; }
                case 3:
                    ((api.java.lang.Appendable) arg2).append(arg3);
                case 4:
                    if (arg6 < 0) { block = 6; continue; }
                case 5:
                    if (i1 > arg6) { block = 10; continue; }
                case 6:
                    if (arg8 == null) { block = 8; continue; }
                case 7:
                    o2 = api.java.lang.Byte.valueOf(i2);
                    o2 = ((api.kotlin.jvm.functions.Function1) arg8).invoke(o2);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.CharSequence.class);
                    ((api.java.lang.Appendable) arg2).append(o2);
                    block = 9; continue;
                case 8:
                    o2 = api.java.lang.String.valueOf(i2);
                    ((api.java.lang.Appendable) arg2).append(o2);
                case 9:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 10:
                    if (arg6 < 0) { block = 13; continue; }
                case 11:
                    if (i1 <= arg6) { block = 13; continue; }
                case 12:
                    ((api.java.lang.Appendable) arg2).append(arg7);
                case 13:
                    ((api.java.lang.Appendable) arg2).append(arg5);
                    return arg2;
            }
        }
    }

    /** W([ILjava/lang/Appendable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/Appendable; */
    public static Object W(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, Object arg7, Object arg8) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "buffer";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "separator";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = "prefix";
                    api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
                    o0 = "postfix";
                    api.kotlin.jvm.internal.Intrinsics.g(arg5, o0);
                    o0 = "truncated";
                    api.kotlin.jvm.internal.Intrinsics.g(arg7, o0);
                    ((api.java.lang.Appendable) arg2).append(arg4);
                    iA3 = java.lang.reflect.Array.getLength(arg1);
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    if (i0 >= iA3) { block = 10; continue; }
                case 2:
                    i2 = ((int[]) arg1)[i0];
                    i1 = i1 + 1;
                    i3 = 1;
                    if (i1 <= i3) { block = 4; continue; }
                case 3:
                    ((api.java.lang.Appendable) arg2).append(arg3);
                case 4:
                    if (arg6 < 0) { block = 6; continue; }
                case 5:
                    if (i1 > arg6) { block = 10; continue; }
                case 6:
                    if (arg8 == null) { block = 8; continue; }
                case 7:
                    o2 = api.java.lang.Integer.valueOf(i2);
                    o2 = ((api.kotlin.jvm.functions.Function1) arg8).invoke(o2);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.CharSequence.class);
                    ((api.java.lang.Appendable) arg2).append(o2);
                    block = 9; continue;
                case 8:
                    o2 = api.java.lang.String.valueOf(i2);
                    ((api.java.lang.Appendable) arg2).append(o2);
                case 9:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 10:
                    if (arg6 < 0) { block = 13; continue; }
                case 11:
                    if (i1 <= arg6) { block = 13; continue; }
                case 12:
                    ((api.java.lang.Appendable) arg2).append(arg7);
                case 13:
                    ((api.java.lang.Appendable) arg2).append(arg5);
                    return arg2;
            }
        }
    }

    /** X([Ljava/lang/Object;Ljava/lang/Appendable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/Appendable; */
    public static Object X(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, Object arg7, Object arg8) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "buffer";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "separator";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = "prefix";
                    api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
                    o0 = "postfix";
                    api.kotlin.jvm.internal.Intrinsics.g(arg5, o0);
                    o0 = "truncated";
                    api.kotlin.jvm.internal.Intrinsics.g(arg7, o0);
                    ((api.java.lang.Appendable) arg2).append(arg4);
                    iA3 = java.lang.reflect.Array.getLength(arg1);
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    if (i0 >= iA3) { block = 7; continue; }
                case 2:
                    o2 = ((Object[]) arg1)[i0];
                    i1 = i1 + 1;
                    i3 = 1;
                    if (i1 <= i3) { block = 4; continue; }
                case 3:
                    ((api.java.lang.Appendable) arg2).append(arg3);
                case 4:
                    if (arg6 < 0) { block = 6; continue; }
                case 5:
                    if (i1 > arg6) { block = 7; continue; }
                case 6:
                    api.N8.o.b(arg2, o2, arg8);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 7:
                    if (arg6 < 0) { block = 10; continue; }
                case 8:
                    if (i1 <= arg6) { block = 10; continue; }
                case 9:
                    ((api.java.lang.Appendable) arg2).append(arg7);
                case 10:
                    ((api.java.lang.Appendable) arg2).append(arg5);
                    return arg2;
            }
        }
    }

    /** Y([Ljava/lang/Object;Ljava/lang/Appendable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/Appendable; */
    public static Object Y(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, Object arg7, Object arg8, int arg9, Object arg10) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, oA5 = null, oA8 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, iA7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg9 & 2;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ", ";
                    block = 3; continue;
                case 2:
                    o0 = arg3;
                case 3:
                    i1 = arg9 & 4;
                    o2 = "";
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = o2;
                    block = 6; continue;
                case 5:
                    o1 = arg4;
                case 6:
                    i3 = arg9 & 8;
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    o2 = arg5;
                case 9:
                    i3 = arg9 & 16;
                    if (i3 == 0) { block = 11; continue; }
                case 10:
                    i3 = -1;
                    block = 12; continue;
                case 11:
                    i3 = arg6;
                case 12:
                    i4 = arg9 & 32;
                    if (i4 == 0) { block = 14; continue; }
                case 13:
                    o4 = "...";
                    block = 15; continue;
                case 14:
                    o4 = arg7;
                case 15:
                    i5 = arg9 & 64;
                    if (i5 == 0) { block = 17; continue; }
                case 16:
                    i5 = 0;
                    o5 = null;
                    block = 18; continue;
                case 17:
                    o5 = arg8;
                case 18:
                    arg3 = arg1;
                    arg4 = arg2;
                    arg5 = o0;
                    oA5 = o1;
                    arg7 = o2;
                    iA7 = i3;
                    oA8 = o4;
                    arg10 = o5;
                    o0 = api.f7.m.X(arg3, arg4, arg5, oA5, arg7, iA7, oA8, arg10);
                    return o0;
            }
        }
    }

    /** Z([BLjava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/String; */
    public static Object Z(Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null;
        int i6 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "separator";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "prefix";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        o0 = "postfix";
        api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
        o0 = "truncated";
        api.kotlin.jvm.internal.Intrinsics.g(arg6, o0);
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        o1 = arg1;
        o3 = arg2;
        o4 = arg3;
        o5 = arg4;
        i6 = arg5;
        o7 = arg6;
        o8 = arg7;
        arg1 = api.f7.m.V(o1, o2, o3, o4, o5, i6, o7, o8);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.StringBuilder.class);
        arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
        arg2 = "toString(...)";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
        return arg1;
    }

    /** a0([ILjava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/String; */
    public static Object a0(Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null;
        int i6 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "separator";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "prefix";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        o0 = "postfix";
        api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
        o0 = "truncated";
        api.kotlin.jvm.internal.Intrinsics.g(arg6, o0);
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        o1 = arg1;
        o3 = arg2;
        o4 = arg3;
        o5 = arg4;
        i6 = arg5;
        o7 = arg6;
        o8 = arg7;
        arg1 = api.f7.m.W(o1, o2, o3, o4, o5, i6, o7, o8);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.StringBuilder.class);
        arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
        arg2 = "toString(...)";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
        return arg1;
    }

    /** b0([Ljava/lang/Object;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/String; */
    public static Object b0(Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null;
        int i6 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "separator";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "prefix";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        o0 = "postfix";
        api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
        o0 = "truncated";
        api.kotlin.jvm.internal.Intrinsics.g(arg6, o0);
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        o1 = arg1;
        o3 = arg2;
        o4 = arg3;
        o5 = arg4;
        i6 = arg5;
        o7 = arg6;
        o8 = arg7;
        arg1 = api.f7.m.X(o1, o2, o3, o4, o5, i6, o7, o8);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.StringBuilder.class);
        arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
        arg2 = "toString(...)";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
        return arg1;
    }

    /** c0([BLjava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String; */
    public static Object c0(Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6, Object arg7, int arg8, Object arg9) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, oA4 = null, oA7 = null;
        int i1 = 0, iA2 = 0, iA6 = 0, iA8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA8 = arg8 & 1;
                    if (iA8 == 0) { block = 2; continue; }
                case 1:
                    arg2 = ", ";
                case 2:
                    iA8 = arg8 & 2;
                    o0 = "";
                    if (iA8 == 0) { block = 4; continue; }
                case 3:
                    arg9 = o0;
                    block = 5; continue;
                case 4:
                    arg9 = arg3;
                case 5:
                    iA2 = arg8 & 4;
                    if (iA2 == 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    o0 = arg4;
                case 8:
                    iA2 = arg8 & 8;
                    if (iA2 == 0) { block = 10; continue; }
                case 9:
                    arg5 = -1;
                case 10:
                    i1 = arg5;
                    iA2 = arg8 & 16;
                    if (iA2 == 0) { block = 12; continue; }
                case 11:
                    arg6 = "...";
                case 12:
                    o2 = arg6;
                    iA2 = arg8 & 32;
                    if (iA2 == 0) { block = 14; continue; }
                case 13:
                    iA6 = 0;
                    arg7 = null;
                case 14:
                    o3 = arg7;
                    arg3 = arg1;
                    arg4 = arg2;
                    oA4 = arg9;
                    arg6 = o0;
                    iA6 = i1;
                    oA7 = o2;
                    arg9 = o3;
                    arg1 = api.f7.m.Z(arg3, arg4, oA4, arg6, iA6, oA7, arg9);
                    return arg1;
            }
        }
    }

    /** d0([ILjava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String; */
    public static Object d0(Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6, Object arg7, int arg8, Object arg9) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, oA4 = null, oA7 = null;
        int i1 = 0, iA2 = 0, iA6 = 0, iA8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA8 = arg8 & 1;
                    if (iA8 == 0) { block = 2; continue; }
                case 1:
                    arg2 = ", ";
                case 2:
                    iA8 = arg8 & 2;
                    o0 = "";
                    if (iA8 == 0) { block = 4; continue; }
                case 3:
                    arg9 = o0;
                    block = 5; continue;
                case 4:
                    arg9 = arg3;
                case 5:
                    iA2 = arg8 & 4;
                    if (iA2 == 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    o0 = arg4;
                case 8:
                    iA2 = arg8 & 8;
                    if (iA2 == 0) { block = 10; continue; }
                case 9:
                    arg5 = -1;
                case 10:
                    i1 = arg5;
                    iA2 = arg8 & 16;
                    if (iA2 == 0) { block = 12; continue; }
                case 11:
                    arg6 = "...";
                case 12:
                    o2 = arg6;
                    iA2 = arg8 & 32;
                    if (iA2 == 0) { block = 14; continue; }
                case 13:
                    iA6 = 0;
                    arg7 = null;
                case 14:
                    o3 = arg7;
                    arg3 = arg1;
                    arg4 = arg2;
                    oA4 = arg9;
                    arg6 = o0;
                    iA6 = i1;
                    oA7 = o2;
                    arg9 = o3;
                    arg1 = api.f7.m.a0(arg3, arg4, oA4, arg6, iA6, oA7, arg9);
                    return arg1;
            }
        }
    }

    /** e0([Ljava/lang/Object;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String; */
    public static Object e0(Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6, Object arg7, int arg8, Object arg9) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, oA4 = null, oA7 = null;
        int i1 = 0, iA2 = 0, iA6 = 0, iA8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA8 = arg8 & 1;
                    if (iA8 == 0) { block = 2; continue; }
                case 1:
                    arg2 = ", ";
                case 2:
                    iA8 = arg8 & 2;
                    o0 = "";
                    if (iA8 == 0) { block = 4; continue; }
                case 3:
                    arg9 = o0;
                    block = 5; continue;
                case 4:
                    arg9 = arg3;
                case 5:
                    iA2 = arg8 & 4;
                    if (iA2 == 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    o0 = arg4;
                case 8:
                    iA2 = arg8 & 8;
                    if (iA2 == 0) { block = 10; continue; }
                case 9:
                    arg5 = -1;
                case 10:
                    i1 = arg5;
                    iA2 = arg8 & 16;
                    if (iA2 == 0) { block = 12; continue; }
                case 11:
                    arg6 = "...";
                case 12:
                    o2 = arg6;
                    iA2 = arg8 & 32;
                    if (iA2 == 0) { block = 14; continue; }
                case 13:
                    iA6 = 0;
                    arg7 = null;
                case 14:
                    o3 = arg7;
                    arg3 = arg1;
                    arg4 = arg2;
                    oA4 = arg9;
                    arg6 = o0;
                    iA6 = i1;
                    oA7 = o2;
                    arg9 = o3;
                    arg1 = api.f7.m.b0(arg3, arg4, oA4, arg6, iA6, oA7, arg9);
                    return arg1;
            }
        }
    }

    /** f0([Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object f0(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = api.f7.i.M(arg1);
                    arg1 = ((Object[]) arg1)[i0];
                    return arg1;
                case 2:
                    arg1 = api.java.util.NoSuchElementException.$allocate();
                    o0 = "Array is empty.";
                    ((api.java.util.NoSuchElementException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** g0([II)I */
    public static int g0(Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = -1;
                    i0 = i0 + i1;
                    if (i0 < 0) { block = 6; continue; }
                case 1:
                    i2 = i0 + -1;
                    i3 = ((int[]) arg1)[i0];
                    if (arg2 != i3) { block = 3; continue; }
                case 2:
                    return i0;
                case 3:
                    if (i2 >= 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i0 = i2;
                    block = 1; continue;
                case 6:
                    return i1;
            }
        }
    }

    /** h0([Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/util/List; */
    public static Object h0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "transform";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 3; continue; }
                case 2:
                    o3 = ((Object[]) arg1)[i2];
                    o3 = ((api.kotlin.jvm.functions.Function1) arg2).invoke(o3);
                    ((api.java.util.Collection) o0).add(o3);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** i0([Ljava/lang/Object;)V */
    public static void i0(Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i0 = i0 / 2;
                    i0 = i0 + -1;
                    if (i0 >= 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i1 = api.f7.i.M(arg1);
                    o2 = api.z7.PrimitiveRanges$h.$allocate();
                    i3 = 0;
                    o3 = null;
                    ((api.z7.PrimitiveRanges$h) o2).$init(i3, i0);
                    o0 = ((api.z7.Progressions$f) o2).e();
                case 3:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    i2 = ((api.f7.PrimitiveIterators$I) o0).nextInt();
                    o3 = ((Object[]) arg1)[i2];
                    o4 = ((Object[]) arg1)[i1];
                    ((Object[]) arg1)[i2] = o4;
                    ((Object[]) arg1)[i1] = o3;
                    i1 = i1 + -1;
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }

    /** j0([C)C */
    public static int j0(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i1 = 1;
                    if (i0 != i1) { block = 3; continue; }
                case 2:
                    i0 = 0;
                    o0 = null;
                    iA0 = ((char[]) arg1)[i0];
                    return iA0;
                case 3:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Array has more than one element.";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 4:
                    arg1 = api.java.util.NoSuchElementException.$allocate();
                    o0 = "Array is empty.";
                    ((api.java.util.NoSuchElementException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** k0([Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object k0(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i1 = 1;
                    if (i0 != i1) { block = 3; continue; }
                case 2:
                    i0 = 0;
                    o0 = null;
                    arg1 = ((Object[]) arg1)[i0];
                    return arg1;
                case 3:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Array has more than one element.";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 4:
                    arg1 = api.java.util.NoSuchElementException.$allocate();
                    o0 = "Array is empty.";
                    ((api.java.util.NoSuchElementException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** l0([Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object l0(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    arg1 = ((Object[]) arg1)[i0];
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** m0([Ljava/lang/Object;Ljava/util/Comparator;)[Ljava/lang/Object; */
    public static Object m0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "comparator";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    arg1 = api.java.util.Arrays.copyOf(arg1, i0);
                    o0 = "copyOf(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    api.f7.l.w(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** n0([Ljava/lang/Object;Ljava/util/Comparator;)Ljava/util/List; */
    public static Object n0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "comparator";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        arg1 = api.f7.m.m0(arg1, arg2);
        arg1 = api.f7.i.f(arg1);
        return arg1;
    }

    /** o0([BI)Ljava/util/List; */
    public static Object o0(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o2 = null, o5 = null, oA1 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    if (arg2 < 0) { block = 13; continue; }
                case 1:
                    if (arg2 != 0) { block = 3; continue; }
                case 2:
                    arg1 = api.f7.q.m();
                    return arg1;
                case 3:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    if (arg2 < i0) { block = 5; continue; }
                case 4:
                    arg1 = api.f7.i.s0(arg1);
                    return arg1;
                case 5:
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    if (arg2 != i1) { block = 7; continue; }
                case 6:
                    iA0 = ((byte[]) arg1)[i0];
                    arg1 = api.java.lang.Byte.valueOf(iA0);
                    arg1 = api.f7.q.e(arg1);
                    return arg1;
                case 7:
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init(arg2);
                    i3 = java.lang.reflect.Array.getLength(arg1);
                    i4 = i0;
                case 8:
                    if (i0 >= i3) { block = 12; continue; }
                case 9:
                    i5 = ((byte[]) arg1)[i0];
                    o5 = api.java.lang.Byte.valueOf(i5);
                    ((api.java.util.ArrayList) o2).add(o5);
                    i4 = i4 + i1;
                    if (i4 != arg2) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    i0 = i0 + 1;
                    block = 8; continue;
                case 12:
                    return o2;
                case 13:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "Requested element count ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    oA1 = " is less than zero.";
                    ((api.java.lang.StringBuilder) arg1).append(oA1);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) oA1).$init(arg1);
                    throw (Throwable) oA1;
            }
        }
    }

    /** p0([Ljava/lang/Object;I)Ljava/util/List; */
    public static Object p0(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    if (arg2 < 0) { block = 11; continue; }
                case 1:
                    if (arg2 != 0) { block = 3; continue; }
                case 2:
                    arg1 = api.f7.q.m();
                    return arg1;
                case 3:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    if (arg2 < i0) { block = 5; continue; }
                case 4:
                    arg1 = api.f7.i.y0(arg1);
                    return arg1;
                case 5:
                    i1 = 1;
                    if (arg2 != i1) { block = 7; continue; }
                case 6:
                    i0 = i0 - i1;
                    arg1 = ((Object[]) arg1)[i0];
                    arg1 = api.f7.q.e(arg1);
                    return arg1;
                case 7:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init(arg2);
                    arg2 = i0 - arg2;
                case 8:
                    if (arg2 >= i0) { block = 10; continue; }
                case 9:
                    o2 = ((Object[]) arg1)[arg2];
                    ((api.java.util.ArrayList) o1).add(o2);
                    arg2 = arg2 + 1;
                    block = 8; continue;
                case 10:
                    return o1;
                case 11:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "Requested element count ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    oA1 = " is less than zero.";
                    ((api.java.lang.StringBuilder) arg1).append(oA1);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) oA1).$init(arg1);
                    throw (Throwable) oA1;
            }
        }
    }

    /** q0([ILjava/util/Collection;)Ljava/util/Collection; */
    public static Object q0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "destination";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    i2 = ((int[]) arg1)[i1];
                    o2 = api.java.lang.Integer.valueOf(i2);
                    ((api.java.util.Collection) arg2).add(o2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return arg2;
            }
        }
    }

    /** r0([Ljava/lang/Object;Ljava/util/Collection;)Ljava/util/Collection; */
    public static Object r0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "destination";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((Object[]) arg1)[i1];
                    ((api.java.util.Collection) arg2).add(o2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return arg2;
            }
        }
    }

    /** s0([B)Ljava/util/List; */
    public static Object s0(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i1 = 1;
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    arg1 = api.f7.m.B0(arg1);
                    block = 5; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    iA0 = ((byte[]) arg1)[i0];
                    arg1 = api.java.lang.Byte.valueOf(iA0);
                    arg1 = api.f7.q.e(arg1);
                    block = 5; continue;
                case 4:
                    arg1 = api.f7.q.m();
                case 5:
                    return arg1;
            }
        }
    }

    /** t0([C)Ljava/util/List; */
    public static Object t0(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i1 = 1;
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    arg1 = api.f7.m.C0(arg1);
                    block = 5; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    iA0 = ((char[]) arg1)[i0];
                    arg1 = api.java.lang.Character.valueOf(iA0);
                    arg1 = api.f7.q.e(arg1);
                    block = 5; continue;
                case 4:
                    arg1 = api.f7.q.m();
                case 5:
                    return arg1;
            }
        }
    }

    /** u0([D)Ljava/util/List; */
    public static Object u0(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i1 = 1;
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    arg1 = api.f7.m.D0(arg1);
                    block = 5; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    l0 = Double.doubleToRawLongBits(((double[]) arg1)[i0]);
                    arg1 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l0));
                    arg1 = api.f7.q.e(arg1);
                    block = 5; continue;
                case 4:
                    arg1 = api.f7.q.m();
                case 5:
                    return arg1;
            }
        }
    }

    /** v0([F)Ljava/util/List; */
    public static Object v0(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i1 = 1;
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    arg1 = api.f7.m.E0(arg1);
                    block = 5; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    iA0 = Float.floatToRawIntBits(((float[]) arg1)[i0]);
                    arg1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(iA0));
                    arg1 = api.f7.q.e(arg1);
                    block = 5; continue;
                case 4:
                    arg1 = api.f7.q.m();
                case 5:
                    return arg1;
            }
        }
    }

    /** w0([I)Ljava/util/List; */
    public static Object w0(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i1 = 1;
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    arg1 = api.f7.i.F0(arg1);
                    block = 5; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    iA0 = ((int[]) arg1)[i0];
                    arg1 = api.java.lang.Integer.valueOf(iA0);
                    arg1 = api.f7.q.e(arg1);
                    block = 5; continue;
                case 4:
                    arg1 = api.f7.q.m();
                case 5:
                    return arg1;
            }
        }
    }

    /** x([Ljava/lang/Object;)Ljava/lang/Iterable; */
    public static Object x(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = api.f7.q.m();
                    return arg1;
                case 2:
                    o0 = api.f7.Iterables$a.$allocate();
                    ((api.f7.Iterables$a) o0).$init(arg1);
                    return o0;
            }
        }
    }

    /** x0([J)Ljava/util/List; */
    public static Object x0(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i1 = 1;
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    arg1 = api.f7.m.G0(arg1);
                    block = 5; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    l0 = ((long[]) arg1)[i0];
                    arg1 = api.java.lang.Long.valueOf(l0);
                    arg1 = api.f7.q.e(arg1);
                    block = 5; continue;
                case 4:
                    arg1 = api.f7.q.m();
                case 5:
                    return arg1;
            }
        }
    }

    /** y([Ljava/lang/Object;)LM8/h; */
    public static Object y(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = api.M8.k.e();
                    return arg1;
                case 2:
                    o0 = api.f7.Sequences$b.$allocate();
                    ((api.f7.Sequences$b) o0).$init(arg1);
                    return o0;
            }
        }
    }

    /** y0([Ljava/lang/Object;)Ljava/util/List; */
    public static Object y0(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i1 = 1;
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    arg1 = api.f7.i.H0(arg1);
                    block = 5; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    arg1 = ((Object[]) arg1)[i0];
                    arg1 = api.f7.q.e(arg1);
                    block = 5; continue;
                case 4:
                    arg1 = api.f7.q.m();
                case 5:
                    return arg1;
            }
        }
    }

    /** z([BB)Z */
    public static int z(Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    iA0 = api.f7.m.P(arg1, arg2);
                    if (iA0 < 0) { block = 2; continue; }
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

    /** z0([S)Ljava/util/List; */
    public static Object z0(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i1 = 1;
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    arg1 = api.f7.m.I0(arg1);
                    block = 5; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    iA0 = ((short[]) arg1)[i0];
                    arg1 = api.java.lang.Short.valueOf(iA0);
                    arg1 = api.f7.q.e(arg1);
                    block = 5; continue;
                case 4:
                    arg1 = api.f7.q.m();
                case 5:
                    return arg1;
            }
        }
    }
}
