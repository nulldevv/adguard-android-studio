package lowered.t8;

/** MessageFormatter.java (t8.e) */
public final class MessageFormatter {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/lang/String;[Ljava/lang/Object;)Lt8/c; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.t8.MessageFormatter.i(arg2);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg2 = api.t8.MessageFormatter.q(arg2);
                case 2:
                    arg1 = api.t8.MessageFormatter.b(arg1, arg2, o0);
                    return arg1;
            }
        }
    }

    /** b(Ljava/lang/String;[Ljava/lang/Object;Ljava/lang/Throwable;)Lt8/c; */
    public static Object b(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.t8.FormattingTuple.$allocate();
                    i0 = 0;
                    o0 = null;
                    ((api.t8.FormattingTuple) arg1).$init(o0, arg2, arg3);
                    return arg1;
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    arg2 = api.t8.FormattingTuple.$allocate();
                    ((api.t8.FormattingTuple) arg2).$init(arg1);
                    return arg2;
                case 4:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    i1 = ((api.java.lang.String) arg1).length();
                    i1 = i1 + 50;
                    ((api.java.lang.StringBuilder) o0).$init(i1);
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 5:
                    i3 = java.lang.reflect.Array.getLength(arg2);
                    if (i1 >= i3) { block = 18; continue; }
                case 6:
                    o3 = "{}";
                    i3 = ((api.java.lang.String) arg1).indexOf(o3, i2);
                    i4 = -1;
                    if (i3 != i4) { block = 10; continue; }
                case 7:
                    if (i2 != 0) { block = 9; continue; }
                case 8:
                    o0 = api.t8.FormattingTuple.$allocate();
                    ((api.t8.FormattingTuple) o0).$init(arg1, arg2, arg3);
                    return o0;
                case 9:
                    i1 = ((api.java.lang.String) arg1).length();
                    ((api.java.lang.StringBuilder) o0).append$2(arg1, i2, i1);
                    arg1 = api.t8.FormattingTuple.$allocate();
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.t8.FormattingTuple) arg1).$init(o0, arg2, arg3);
                    return arg1;
                case 10:
                    i4 = api.t8.MessageFormatter.l(arg1, i3);
                    if (i4 == 0) { block = 16; continue; }
                case 11:
                    i4 = api.t8.MessageFormatter.k(arg1, i3);
                    if (i4 != 0) { block = 14; continue; }
                case 12:
                    i1 = i1 + -1;
                    i4 = i3 + -1;
                    ((api.java.lang.StringBuilder) o0).append$2(arg1, i2, i4);
                    i2 = 123;
                    ((api.java.lang.StringBuilder) o0).append$2(i2);
                    i3 = i3 + 1;
                case 13:
                    i2 = i3;
                    block = 17; continue;
                case 14:
                    i4 = i3 + -1;
                    ((api.java.lang.StringBuilder) o0).append$2(arg1, i2, i4);
                    o2 = ((Object[]) arg2)[i1];
                    o4 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o4).$init();
                    api.t8.MessageFormatter.f(o0, o2, o4);
                case 15:
                    i3 = i3 + 2;
                    block = 13; continue;
                case 16:
                    ((api.java.lang.StringBuilder) o0).append$2(arg1, i2, i3);
                    o2 = ((Object[]) arg2)[i1];
                    o4 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o4).$init();
                    api.t8.MessageFormatter.f(o0, o2, o4);
                    block = 15; continue;
                case 17:
                    i1 = i1 + 1;
                    block = 5; continue;
                case 18:
                    i1 = ((api.java.lang.String) arg1).length();
                    ((api.java.lang.StringBuilder) o0).append$2(arg1, i2, i1);
                    arg1 = api.t8.FormattingTuple.$allocate();
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.t8.FormattingTuple) arg1).$init(o0, arg2, arg3);
                    return arg1;
            }
        }
    }

    /** c(Ljava/lang/StringBuilder;[Z)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 91;
                    ((api.java.lang.StringBuilder) arg1).append$2(i0);
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 5; continue; }
                case 2:
                    i2 = ((byte[]) arg2)[i1];
                    ((api.java.lang.StringBuilder) arg1).append$3(i2);
                    i2 = i0 + -1;
                    if (i1 == i2) { block = 4; continue; }
                case 3:
                    o2 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(o2);
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    iA1 = 93;
                    ((api.java.lang.StringBuilder) arg1).append$2(iA1);
                    return;
            }
        }
    }

    /** d(Ljava/lang/StringBuilder;[B)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 91;
                    ((api.java.lang.StringBuilder) arg1).append$2(i0);
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 5; continue; }
                case 2:
                    i2 = ((byte[]) arg2)[i1];
                    ((api.java.lang.StringBuilder) arg1).append(i2);
                    i2 = i0 + -1;
                    if (i1 == i2) { block = 4; continue; }
                case 3:
                    o2 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(o2);
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    iA1 = 93;
                    ((api.java.lang.StringBuilder) arg1).append$2(iA1);
                    return;
            }
        }
    }

    /** e(Ljava/lang/StringBuilder;[C)V */
    public static void e(Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 91;
                    ((api.java.lang.StringBuilder) arg1).append$2(i0);
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 5; continue; }
                case 2:
                    i2 = ((char[]) arg2)[i1];
                    ((api.java.lang.StringBuilder) arg1).append$2(i2);
                    i2 = i0 + -1;
                    if (i1 == i2) { block = 4; continue; }
                case 3:
                    o2 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(o2);
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    iA1 = 93;
                    ((api.java.lang.StringBuilder) arg1).append$2(iA1);
                    return;
            }
        }
    }

    /** f(Ljava/lang/StringBuilder;Ljava/lang/Object;Ljava/util/Map;)V */
    public static void f(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg2 = "null";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    return;
                case 2:
                    o0 = ((api.java.lang.Object) arg2).$getClass();
                    i0 = ((api.java.lang.Class) o0).isArray();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    api.t8.MessageFormatter.o(arg1, arg2);
                    block = 21; continue;
                case 4:
                    i0 = (arg2 instanceof boolean[] ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    arg2 = bridge.Runtime.cast(arg2, boolean[].class);
                    api.t8.MessageFormatter.c(arg1, arg2);
                    block = 21; continue;
                case 6:
                    i0 = (arg2 instanceof byte[] ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    arg2 = bridge.Runtime.cast(arg2, byte[].class);
                    api.t8.MessageFormatter.d(arg1, arg2);
                    block = 21; continue;
                case 8:
                    i0 = (arg2 instanceof char[] ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    arg2 = bridge.Runtime.cast(arg2, char[].class);
                    api.t8.MessageFormatter.e(arg1, arg2);
                    block = 21; continue;
                case 10:
                    i0 = (arg2 instanceof short[] ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    arg2 = bridge.Runtime.cast(arg2, short[].class);
                    api.t8.MessageFormatter.p(arg1, arg2);
                    block = 21; continue;
                case 12:
                    i0 = (arg2 instanceof int[] ? 1 : 0);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    arg2 = bridge.Runtime.cast(arg2, int[].class);
                    api.t8.MessageFormatter.j(arg1, arg2);
                    block = 21; continue;
                case 14:
                    i0 = (arg2 instanceof long[] ? 1 : 0);
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    arg2 = bridge.Runtime.cast(arg2, long[].class);
                    api.t8.MessageFormatter.m(arg1, arg2);
                    block = 21; continue;
                case 16:
                    i0 = (arg2 instanceof float[] ? 1 : 0);
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    arg2 = bridge.Runtime.cast(arg2, float[].class);
                    api.t8.MessageFormatter.h(arg1, arg2);
                    block = 21; continue;
                case 18:
                    i0 = (arg2 instanceof double[] ? 1 : 0);
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    arg2 = bridge.Runtime.cast(arg2, double[].class);
                    api.t8.MessageFormatter.g(arg1, arg2);
                    block = 21; continue;
                case 20:
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Object[].class);
                    api.t8.MessageFormatter.n(arg1, arg2, arg3);
                case 21:
                    return;
            }
        }
    }

    /** g(Ljava/lang/StringBuilder;[D)V */
    public static void g(Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 91;
                    ((api.java.lang.StringBuilder) arg1).append$2(i0);
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 5; continue; }
                case 2:
                    l2 = Double.doubleToRawLongBits(((double[]) arg2)[i1]);
                    ((api.java.lang.StringBuilder) arg1).append(Double.longBitsToDouble(l2));
                    i2 = i0 + -1;
                    if (i1 == i2) { block = 4; continue; }
                case 3:
                    o2 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(o2);
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    iA1 = 93;
                    ((api.java.lang.StringBuilder) arg1).append$2(iA1);
                    return;
            }
        }
    }

    /** h(Ljava/lang/StringBuilder;[F)V */
    public static void h(Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 91;
                    ((api.java.lang.StringBuilder) arg1).append$2(i0);
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 5; continue; }
                case 2:
                    i2 = Float.floatToRawIntBits(((float[]) arg2)[i1]);
                    ((api.java.lang.StringBuilder) arg1).append(Float.intBitsToFloat(i2));
                    i2 = i0 + -1;
                    if (i1 == i2) { block = 4; continue; }
                case 3:
                    o2 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(o2);
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    iA1 = 93;
                    ((api.java.lang.StringBuilder) arg1).append$2(iA1);
                    return;
            }
        }
    }

    /** i([Ljava/lang/Object;)Ljava/lang/Throwable; */
    public static Object i(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 5; continue; }
                case 1:
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i1 = i1 + -1;
                    arg1 = ((Object[]) arg1)[i1];
                    i1 = (arg1 instanceof api.java.lang.Throwable ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Throwable.class);
                    return arg1;
                case 5:
                    return o0;
            }
        }
    }

    /** j(Ljava/lang/StringBuilder;[I)V */
    public static void j(Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 91;
                    ((api.java.lang.StringBuilder) arg1).append$2(i0);
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 5; continue; }
                case 2:
                    i2 = ((int[]) arg2)[i1];
                    ((api.java.lang.StringBuilder) arg1).append(i2);
                    i2 = i0 + -1;
                    if (i1 == i2) { block = 4; continue; }
                case 3:
                    o2 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(o2);
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    iA1 = 93;
                    ((api.java.lang.StringBuilder) arg1).append$2(iA1);
                    return;
            }
        }
    }

    /** k(Ljava/lang/String;I)Z */
    public static int k(Object arg1, int arg2) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    if (arg2 < i0) { block = 3; continue; }
                case 1:
                    arg2 = arg2 - i0;
                    iA0 = ((api.java.lang.String) arg1).charAt(arg2);
                    arg2 = 92;
                    if (iA0 != arg2) { block = 3; continue; }
                case 2:
                    iA0 = 1;
                    return iA0;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }

    /** l(Ljava/lang/String;I)Z */
    public static int l(Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg2 != 0) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = 1;
                    arg2 = arg2 - i1;
                    iA0 = ((api.java.lang.String) arg1).charAt(arg2);
                    arg2 = 92;
                    if (iA0 != arg2) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    return i0;
            }
        }
    }

    /** m(Ljava/lang/StringBuilder;[J)V */
    public static void m(Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 91;
                    ((api.java.lang.StringBuilder) arg1).append$2(i0);
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 5; continue; }
                case 2:
                    l2 = ((long[]) arg2)[i1];
                    ((api.java.lang.StringBuilder) arg1).append(l2);
                    i2 = i0 + -1;
                    if (i1 == i2) { block = 4; continue; }
                case 3:
                    o2 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(o2);
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    iA1 = 93;
                    ((api.java.lang.StringBuilder) arg1).append$2(iA1);
                    return;
            }
        }
    }

    /** n(Ljava/lang/StringBuilder;[Ljava/lang/Object;Ljava/util/Map;)V */
    public static void n(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 91;
                    ((api.java.lang.StringBuilder) arg1).append$2(i0);
                    i0 = ((api.java.util.Map) arg3).containsKey(arg2);
                    if (i0 != 0) { block = 7; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    ((api.java.util.Map) arg3).put(arg2, o0);
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    i1 = 0;
                    o1 = null;
                case 2:
                    if (i1 >= i0) { block = 6; continue; }
                case 3:
                    o2 = ((Object[]) arg2)[i1];
                    api.t8.MessageFormatter.f(arg1, o2, arg3);
                    i2 = i0 + -1;
                    if (i1 == i2) { block = 5; continue; }
                case 4:
                    o2 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(o2);
                case 5:
                    i1 = i1 + 1;
                    block = 2; continue;
                case 6:
                    ((api.java.util.Map) arg3).remove(arg2);
                    block = 8; continue;
                case 7:
                    arg2 = "...";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                case 8:
                    iA1 = 93;
                    ((api.java.lang.StringBuilder) arg1).append$2(iA1);
                    return;
            }
        }
    }

    /** o(Ljava/lang/StringBuilder;Ljava/lang/Object;)V */
    public static void o(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.java.lang.Object) arg2).$toString();
                        ((api.java.lang.StringBuilder) arg1).append(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = caughtError;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "SLF4J: Failed toString() invocation on an object of type [";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = ((api.java.lang.Class) arg2).getName();
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    arg2 = "]";
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o1).$toString();
                    api.t8.Util.d(arg2, o0);
                    arg2 = "[FAILED toString()]";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                case 3:
                    return;
            }
        }
    }

    /** p(Ljava/lang/StringBuilder;[S)V */
    public static void p(Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 91;
                    ((api.java.lang.StringBuilder) arg1).append$2(i0);
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 5; continue; }
                case 2:
                    i2 = ((short[]) arg2)[i1];
                    ((api.java.lang.StringBuilder) arg1).append(i2);
                    i2 = i0 + -1;
                    if (i1 == i2) { block = 4; continue; }
                case 3:
                    o2 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(o2);
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    iA1 = 93;
                    ((api.java.lang.StringBuilder) arg1).append$2(iA1);
                    return;
            }
        }
    }

    /** q([Ljava/lang/Object;)[Ljava/lang/Object; */
    public static Object q(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 5; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i0 = i0 + -1;
                    o1 = new api.java.lang.Object[i0];
                    if (i0 <= 0) { block = 4; continue; }
                case 3:
                    i2 = 0;
                    o2 = null;
                    api.java.lang.System.arraycopy(arg1, i2, o1, i2, i0);
                case 4:
                    return o1;
                case 5:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "non-sensical empty or null argument array";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }
}
