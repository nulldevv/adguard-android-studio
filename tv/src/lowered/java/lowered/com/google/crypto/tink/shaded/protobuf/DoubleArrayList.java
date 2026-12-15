package lowered.com.google.crypto.tink.shaded.protobuf;

/** DoubleArrayList.java (com.google.crypto.tink.shaded.protobuf.m) */
public final class DoubleArrayList {
    /** Lcom/google/crypto/tink/shaded/protobuf/m; */
    public static Object k;
    /** [D */
    public double[] i;
    public int j;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList.$allocate();
        i1 = 0;
        o1 = null;
        o2 = new double[i1];
        ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) o0).$init(o2, i1);
        api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList.k = o0;
        ((api.com.google.crypto.tink.shaded.protobuf.AbstractProtobufList) o0).u();
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        i0 = 10;
        o0 = new double[i0];
        i1 = 0;
        o1 = null;
        ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) self).$init(o0, i1);
        return;
    }

    /** <init>([DI)V */
    public static void initialize$2(Object self, Object arg1, int arg2) throws Throwable {
        ((api.com.google.crypto.tink.shaded.protobuf.AbstractProtobufList) self).$init();
        ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) self).i = arg1;
        ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) self).j = arg2;
        return;
    }

    /** g(I)V */
    public static void g(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) self).j;
                    if (arg1 >= i0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    o0 = api.java.lang.IndexOutOfBoundsException.$allocate();
                    oA1 = ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) self).k(arg1);
                    ((api.java.lang.IndexOutOfBoundsException) o0).$init(oA1);
                    throw (Throwable) o0;
            }
        }
    }

    /** k(I)Ljava/lang/String; */
    public static Object k(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Index:";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(arg1);
        oA1 = ", Size:";
        ((api.java.lang.StringBuilder) o0).append(oA1);
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) self).j;
        ((api.java.lang.StringBuilder) o0).append(arg1);
        oA1 = ((api.java.lang.StringBuilder) o0).$toString();
        return oA1;
    }

    /** B(I)Lcom/google/crypto/tink/shaded/protobuf/A$i; */
    public static Object B(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) self).l(arg1);
        return oA1;
    }

    /** add(ILjava/lang/Object;)V */
    public static void add(Object self, int arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.java.lang.Double.class);
        ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) self).b(arg1, arg2);
        return;
    }

    /** add(Ljava/lang/Object;)Z */
    public static int add$2(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Double.class);
        iA1 = ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) self).c(arg1);
        return iA1;
    }

    /** addAll(Ljava/util/Collection;)Z */
    public static int addAll(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.crypto.tink.shaded.protobuf.AbstractProtobufList) self).a();
                    api.com.google.crypto.tink.shaded.protobuf.Internal.a(arg1);
                    i0 = (arg1 instanceof api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.AbstractProtobufList) self).$parent$addAll(arg1);
                    return iA1;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList.class);
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) arg1).j;
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) self).j;
                    i3 = 0x7fffffff;
                    i3 = i3 - i2;
                    if (i3 < i0) { block = 8; continue; }
                case 5:
                    i2 = i2 + i0;
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) self).i;
                    i3 = java.lang.reflect.Array.getLength(o0);
                    if (i2 <= i3) { block = 7; continue; }
                case 6:
                    o0 = api.java.util.Arrays.copyOf$6(o0, i2);
                    ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) self).i = o0;
                case 7:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) arg1).i;
                    o3 = ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) self).i;
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) self).j;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) arg1).j;
                    api.java.lang.System.arraycopy(o0, i1, o3, i4, iA1);
                    ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) self).j = i2;
                    iA1 = ((api.java.util.AbstractList) self).modCount;
                    i0 = 1;
                    iA1 = iA1 + i0;
                    ((api.java.util.AbstractList) self).modCount = iA1;
                    return i0;
                case 8:
                    arg1 = api.java.lang.OutOfMemoryError.$allocate();
                    ((api.java.lang.OutOfMemoryError) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** b(ILjava/lang/Double;)V */
    public static void b(Object self, int arg1, Object arg2) throws Throwable {
        long l0 = 0L;
        l0 = Double.doubleToRawLongBits(((api.java.lang.Double) arg2).doubleValue());
        ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) self).e(arg1, Double.longBitsToDouble(l0));
        return;
    }

    /** c(Ljava/lang/Double;)Z */
    public static int c(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        long l0 = 0L;
        l0 = Double.doubleToRawLongBits(((api.java.lang.Double) arg1).doubleValue());
        ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) self).d(Double.longBitsToDouble(l0));
        iA1 = 1;
        return iA1;
    }

    /** contains(Ljava/lang/Object;)Z */
    public static int contains(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) self).indexOf(arg1);
                    i0 = -1;
                    if (iA1 == i0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** d(D)V */
    public static void d(Object self, double arg1) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.crypto.tink.shaded.protobuf.AbstractProtobufList) self).a();
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) self).j;
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) self).i;
                    i2 = java.lang.reflect.Array.getLength(o1);
                    if (i0 != i2) { block = 2; continue; }
                case 1:
                    i2 = i0 * 3;
                    i2 = i2 / 2;
                    i2 = i2 + 1;
                    o2 = new double[i2];
                    i3 = 0;
                    o3 = null;
                    api.java.lang.System.arraycopy(o1, i3, o2, i3, i0);
                    ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) self).i = o2;
                case 2:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) self).i;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) self).j;
                    i2 = i1 + 1;
                    ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) self).j = i2;
                    ((double[]) o0)[i1] = Double.longBitsToDouble(bits1);
                    return;
            }
        }
    }

    /** e(ID)V */
    public static void e(Object self, int arg1, double arg2) throws Throwable {
        long bits2 = Double.doubleToRawLongBits(arg2);
        Object o0 = null, o1 = null, o2 = null, oA1 = null, oA2 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.crypto.tink.shaded.protobuf.AbstractProtobufList) self).a();
                    if (arg1 < 0) { block = 6; continue; }
                case 1:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) self).j;
                    if (arg1 > i0) { block = 6; continue; }
                case 2:
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) self).i;
                    i2 = java.lang.reflect.Array.getLength(o1);
                    if (i0 >= i2) { block = 4; continue; }
                case 3:
                    i2 = arg1 + 1;
                    i0 = i0 - arg1;
                    api.java.lang.System.arraycopy(o1, arg1, o1, i2, i0);
                    block = 5; continue;
                case 4:
                    i0 = i0 * 3;
                    i0 = i0 / 2;
                    i0 = i0 + 1;
                    o0 = new double[i0];
                    i2 = 0;
                    o2 = null;
                    api.java.lang.System.arraycopy(o1, i2, o0, i2, arg1);
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) self).i;
                    i2 = arg1 + 1;
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) self).j;
                    i3 = i3 - arg1;
                    api.java.lang.System.arraycopy(o1, arg1, o0, i2, i3);
                    ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) self).i = o0;
                case 5:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) self).i;
                    ((double[]) o0)[arg1] = Double.longBitsToDouble(bits2);
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) self).j;
                    arg1 = arg1 + 1;
                    ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) self).j = arg1;
                    arg1 = ((api.java.util.AbstractList) self).modCount;
                    arg1 = arg1 + 1;
                    ((api.java.util.AbstractList) self).modCount = arg1;
                    return;
                case 6:
                    oA2 = api.java.lang.IndexOutOfBoundsException.$allocate();
                    oA1 = ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) self).k(arg1);
                    ((api.java.lang.IndexOutOfBoundsException) oA2).$init(oA1);
                    throw (Throwable) oA2;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        long l4 = 0L, l6 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (arg1 instanceof api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList ? 1 : 0);
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.AbstractProtobufList) self).$parent$$equals(arg1);
                    return iA1;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList.class);
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) self).j;
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) arg1).j;
                    i3 = 0;
                    o3 = null;
                    if (i1 == i2) { block = 6; continue; }
                case 5:
                    return i3;
                case 6:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) arg1).i;
                    i1 = i3;
                case 7:
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) self).j;
                    if (i1 >= i2) { block = 11; continue; }
                case 8:
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) self).i;
                    l4 = Double.doubleToRawLongBits(((double[]) o2)[i1]);
                    l4 = api.java.lang.Double.doubleToLongBits(Double.longBitsToDouble(l4));
                    l6 = Double.doubleToRawLongBits(((double[]) arg1)[i1]);
                    l6 = api.java.lang.Double.doubleToLongBits(Double.longBitsToDouble(l6));
                    i2 = Long.compare(l4, l6);
                    if (i2 == 0) { block = 10; continue; }
                case 9:
                    return i3;
                case 10:
                    i1 = i1 + 1;
                    block = 7; continue;
                case 11:
                    return i0;
            }
        }
    }

    /** get(I)Ljava/lang/Object; */
    public static Object get(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) self).h(arg1);
        return oA1;
    }

    /** h(I)Ljava/lang/Double; */
    public static Object h(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        long l0 = 0L;
        l0 = Double.doubleToRawLongBits(((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) self).j(arg1));
        oA1 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l0));
        return oA1;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) self).j;
                    if (i1 >= i2) { block = 3; continue; }
                case 2:
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) self).i;
                    l2 = Double.doubleToRawLongBits(((double[]) o2)[i1]);
                    l2 = api.java.lang.Double.doubleToLongBits(Double.longBitsToDouble(l2));
                    i0 = i0 * 31;
                    i2 = api.com.google.crypto.tink.shaded.protobuf.Internal.f(l2);
                    i0 = i0 + i2;
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return i0;
            }
        }
    }

    /** indexOf(Ljava/lang/Object;)I */
    public static int indexOf(Object self, Object arg1) throws Throwable {
        Object o0 = null, o4 = null;
        int i0 = 0, i1 = 0, i4 = 0, iA1 = 0;
        long l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.java.lang.Double ? 1 : 0);
                    i1 = -1;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Double.class);
                    l2 = Double.doubleToRawLongBits(((api.java.lang.Double) arg1).doubleValue());
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) self).size();
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (i0 >= iA1) { block = 7; continue; }
                case 4:
                    o4 = ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) self).i;
                    l4 = Double.doubleToRawLongBits(((double[]) o4)[i0]);
                    i4 = bridge.Runtime.cmpl(Double.longBitsToDouble(l4), Double.longBitsToDouble(l2));
                    if (i4 != 0) { block = 6; continue; }
                case 5:
                    return i0;
                case 6:
                    i0 = i0 + 1;
                    block = 3; continue;
                case 7:
                    return i1;
            }
        }
    }

    /** j(I)D */
    public static double j(Object self, int arg1) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) self).g(arg1);
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) self).i;
        l0 = Double.doubleToRawLongBits(((double[]) o0)[arg1]);
        return Double.longBitsToDouble(l0);
    }

    /** l(I)Lcom/google/crypto/tink/shaded/protobuf/A$b; */
    public static Object l(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) self).j;
                    if (arg1 < i0) { block = 2; continue; }
                case 1:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList.$allocate();
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) self).i;
                    oA1 = api.java.util.Arrays.copyOf$6(o1, arg1);
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) self).j;
                    ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) o0).$init(oA1, i1);
                    return o0;
                case 2:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA1).$init();
                    throw (Throwable) oA1;
            }
        }
    }

    /** n(I)Ljava/lang/Double; */
    public static Object n(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i3 = 0, i4 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.crypto.tink.shaded.protobuf.AbstractProtobufList) self).a();
                    ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) self).g(arg1);
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) self).i;
                    l1 = Double.doubleToRawLongBits(((double[]) o0)[arg1]);
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) self).j;
                    i4 = i3 + -1;
                    if (arg1 >= i4) { block = 2; continue; }
                case 1:
                    i4 = arg1 + 1;
                    i3 = i3 - arg1;
                    i3 = i3 + -1;
                    api.java.lang.System.arraycopy(o0, i4, o0, arg1, i3);
                case 2:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) self).j;
                    arg1 = arg1 + -1;
                    ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) self).j = arg1;
                    arg1 = ((api.java.util.AbstractList) self).modCount;
                    arg1 = arg1 + 1;
                    ((api.java.util.AbstractList) self).modCount = arg1;
                    oA1 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l1));
                    return oA1;
            }
        }
    }

    /** p(ILjava/lang/Double;)Ljava/lang/Double; */
    public static Object p(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        long l0 = 0L, lA1 = 0L;
        l0 = Double.doubleToRawLongBits(((api.java.lang.Double) arg2).doubleValue());
        lA1 = Double.doubleToRawLongBits(((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) self).q(arg1, Double.longBitsToDouble(l0)));
        oA1 = api.java.lang.Double.valueOf(Double.longBitsToDouble(lA1));
        return oA1;
    }

    /** q(ID)D */
    public static double q(Object self, int arg1, double arg2) throws Throwable {
        long bits2 = Double.doubleToRawLongBits(arg2);
        Object o0 = null;
        long l1 = 0L;
        ((api.com.google.crypto.tink.shaded.protobuf.AbstractProtobufList) self).a();
        ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) self).g(arg1);
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) self).i;
        l1 = Double.doubleToRawLongBits(((double[]) o0)[arg1]);
        ((double[]) o0)[arg1] = Double.longBitsToDouble(bits2);
        return Double.longBitsToDouble(l1);
    }

    /** remove(I)Ljava/lang/Object; */
    public static Object remove(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) self).n(arg1);
        return oA1;
    }

    /** removeRange(II)V */
    public static void removeRange(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.crypto.tink.shaded.protobuf.AbstractProtobufList) self).a();
                    if (arg2 < arg1) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) self).i;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) self).j;
                    i1 = i1 - arg2;
                    api.java.lang.System.arraycopy(o0, arg2, o0, arg1, i1);
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) self).j;
                    arg2 = arg2 - arg1;
                    i0 = i0 - arg2;
                    ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) self).j = i0;
                    arg1 = ((api.java.util.AbstractList) self).modCount;
                    arg1 = arg1 + 1;
                    ((api.java.util.AbstractList) self).modCount = arg1;
                    return;
                case 2:
                    oA1 = api.java.lang.IndexOutOfBoundsException.$allocate();
                    oA2 = "toIndex < fromIndex";
                    ((api.java.lang.IndexOutOfBoundsException) oA1).$init(oA2);
                    throw (Throwable) oA1;
            }
        }
    }

    /** set(ILjava/lang/Object;)Ljava/lang/Object; */
    public static Object set(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        arg2 = bridge.Runtime.cast(arg2, api.java.lang.Double.class);
        oA1 = ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) self).p(arg1, arg2);
        return oA1;
    }

    /** size()I */
    public static int size(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.crypto.tink.shaded.protobuf.DoubleArrayList) self).j;
        return i0;
    }
}
