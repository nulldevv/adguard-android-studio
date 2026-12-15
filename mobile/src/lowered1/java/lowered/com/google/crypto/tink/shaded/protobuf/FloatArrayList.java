package lowered.com.google.crypto.tink.shaded.protobuf;

/** FloatArrayList.java (com.google.crypto.tink.shaded.protobuf.w) */
public final class FloatArrayList {
    /** Lcom/google/crypto/tink/shaded/protobuf/w; */
    public static Object k;
    /** [F */
    public float[] i;
    public int j;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.com.google.crypto.tink.shaded.protobuf.FloatArrayList.$allocate();
        i1 = 0;
        o1 = null;
        o2 = new float[i1];
        ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) o0).$init(o2, i1);
        api.com.google.crypto.tink.shaded.protobuf.FloatArrayList.k = o0;
        ((api.com.google.crypto.tink.shaded.protobuf.AbstractProtobufList) o0).v();
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        i0 = 10;
        o0 = new float[i0];
        i1 = 0;
        o1 = null;
        ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) self).$init(o0, i1);
        return;
    }

    /** <init>([FI)V */
    public static void initialize$2(Object self, Object arg1, int arg2) throws Throwable {
        ((api.com.google.crypto.tink.shaded.protobuf.AbstractProtobufList) self).$init();
        ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) self).i = arg1;
        ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) self).j = arg2;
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
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) self).j;
                    if (arg1 >= i0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    o0 = api.java.lang.IndexOutOfBoundsException.$allocate();
                    oA1 = ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) self).k(arg1);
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
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) self).j;
        ((api.java.lang.StringBuilder) o0).append(arg1);
        oA1 = ((api.java.lang.StringBuilder) o0).$toString();
        return oA1;
    }

    /** D(I)Lcom/google/crypto/tink/shaded/protobuf/A$i; */
    public static Object D(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) self).l(arg1);
        return oA1;
    }

    /** add(ILjava/lang/Object;)V */
    public static void add(Object self, int arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.java.lang.Float.class);
        ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) self).b(arg1, arg2);
        return;
    }

    /** add(Ljava/lang/Object;)Z */
    public static int add$2(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Float.class);
        iA1 = ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) self).c(arg1);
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
                    i0 = (arg1 instanceof api.com.google.crypto.tink.shaded.protobuf.FloatArrayList ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.AbstractProtobufList) self).$parent$addAll(arg1);
                    return iA1;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.crypto.tink.shaded.protobuf.FloatArrayList.class);
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) arg1).j;
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) self).j;
                    i3 = 0x7fffffff;
                    i3 = i3 - i2;
                    if (i3 < i0) { block = 8; continue; }
                case 5:
                    i2 = i2 + i0;
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) self).i;
                    i3 = java.lang.reflect.Array.getLength(o0);
                    if (i2 <= i3) { block = 7; continue; }
                case 6:
                    o0 = api.java.util.Arrays.copyOf$2(o0, i2);
                    ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) self).i = o0;
                case 7:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) arg1).i;
                    o3 = ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) self).i;
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) self).j;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) arg1).j;
                    api.java.lang.System.arraycopy(o0, i1, o3, i4, iA1);
                    ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) self).j = i2;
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

    /** b(ILjava/lang/Float;)V */
    public static void b(Object self, int arg1, Object arg2) throws Throwable {
        int iA2 = 0;
        iA2 = Float.floatToRawIntBits(((api.java.lang.Float) arg2).floatValue());
        ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) self).e(arg1, Float.intBitsToFloat(iA2));
        return;
    }

    /** c(Ljava/lang/Float;)Z */
    public static int c(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = Float.floatToRawIntBits(((api.java.lang.Float) arg1).floatValue());
        ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) self).d(Float.intBitsToFloat(iA1));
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
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) self).indexOf(arg1);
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

    /** d(F)V */
    public static void d(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.crypto.tink.shaded.protobuf.AbstractProtobufList) self).a();
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) self).j;
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) self).i;
                    i2 = java.lang.reflect.Array.getLength(o1);
                    if (i0 != i2) { block = 2; continue; }
                case 1:
                    i2 = i0 * 3;
                    i2 = i2 / 2;
                    i2 = i2 + 1;
                    o2 = new float[i2];
                    i3 = 0;
                    o3 = null;
                    api.java.lang.System.arraycopy(o1, i3, o2, i3, i0);
                    ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) self).i = o2;
                case 2:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) self).i;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) self).j;
                    i2 = i1 + 1;
                    ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) self).j = i2;
                    ((float[]) o0)[i1] = Float.intBitsToFloat(bits1);
                    return;
            }
        }
    }

    /** e(IF)V */
    public static void e(Object self, int arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null, o2 = null, oA1 = null, oA2 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.crypto.tink.shaded.protobuf.AbstractProtobufList) self).a();
                    if (arg1 < 0) { block = 6; continue; }
                case 1:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) self).j;
                    if (arg1 > i0) { block = 6; continue; }
                case 2:
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) self).i;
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
                    o0 = new float[i0];
                    i2 = 0;
                    o2 = null;
                    api.java.lang.System.arraycopy(o1, i2, o0, i2, arg1);
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) self).i;
                    i2 = arg1 + 1;
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) self).j;
                    i3 = i3 - arg1;
                    api.java.lang.System.arraycopy(o1, arg1, o0, i2, i3);
                    ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) self).i = o0;
                case 5:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) self).i;
                    ((float[]) o0)[arg1] = Float.intBitsToFloat(bits2);
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) self).j;
                    arg1 = arg1 + 1;
                    ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) self).j = arg1;
                    arg1 = ((api.java.util.AbstractList) self).modCount;
                    arg1 = arg1 + 1;
                    ((api.java.util.AbstractList) self).modCount = arg1;
                    return;
                case 6:
                    oA2 = api.java.lang.IndexOutOfBoundsException.$allocate();
                    oA1 = ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) self).k(arg1);
                    ((api.java.lang.IndexOutOfBoundsException) oA2).$init(oA1);
                    throw (Throwable) oA2;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (arg1 instanceof api.com.google.crypto.tink.shaded.protobuf.FloatArrayList ? 1 : 0);
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.AbstractProtobufList) self).$parent$$equals(arg1);
                    return iA1;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.crypto.tink.shaded.protobuf.FloatArrayList.class);
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) self).j;
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) arg1).j;
                    i3 = 0;
                    o3 = null;
                    if (i1 == i2) { block = 6; continue; }
                case 5:
                    return i3;
                case 6:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) arg1).i;
                    i1 = i3;
                case 7:
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) self).j;
                    if (i1 >= i2) { block = 11; continue; }
                case 8:
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) self).i;
                    i2 = Float.floatToRawIntBits(((float[]) o2)[i1]);
                    i2 = api.java.lang.Float.floatToIntBits(Float.intBitsToFloat(i2));
                    i4 = Float.floatToRawIntBits(((float[]) arg1)[i1]);
                    i4 = api.java.lang.Float.floatToIntBits(Float.intBitsToFloat(i4));
                    if (i2 == i4) { block = 10; continue; }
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
        oA1 = ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) self).h(arg1);
        return oA1;
    }

    /** h(I)Ljava/lang/Float; */
    public static Object h(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        arg1 = Float.floatToRawIntBits(((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) self).j(arg1));
        oA1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(arg1));
        return oA1;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) self).j;
                    if (i1 >= i2) { block = 3; continue; }
                case 2:
                    i0 = i0 * 31;
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) self).i;
                    i2 = Float.floatToRawIntBits(((float[]) o2)[i1]);
                    i2 = api.java.lang.Float.floatToIntBits(Float.intBitsToFloat(i2));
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
        Object o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.java.lang.Float ? 1 : 0);
                    i1 = -1;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Float.class);
                    iA1 = Float.floatToRawIntBits(((api.java.lang.Float) arg1).floatValue());
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) self).size();
                    i2 = 0;
                    o2 = null;
                case 3:
                    if (i2 >= i0) { block = 7; continue; }
                case 4:
                    o3 = ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) self).i;
                    i3 = Float.floatToRawIntBits(((float[]) o3)[i2]);
                    i3 = bridge.Runtime.cmpl(Float.intBitsToFloat(i3), Float.intBitsToFloat(iA1));
                    if (i3 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    i2 = i2 + 1;
                    block = 3; continue;
                case 7:
                    return i1;
            }
        }
    }

    /** j(I)F */
    public static float j(Object self, int arg1) throws Throwable {
        Object o0 = null;
        ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) self).g(arg1);
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) self).i;
        arg1 = Float.floatToRawIntBits(((float[]) o0)[arg1]);
        return Float.intBitsToFloat(arg1);
    }

    /** l(I)Lcom/google/crypto/tink/shaded/protobuf/A$f; */
    public static Object l(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) self).j;
                    if (arg1 < i0) { block = 2; continue; }
                case 1:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.FloatArrayList.$allocate();
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) self).i;
                    oA1 = api.java.util.Arrays.copyOf$2(o1, arg1);
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) self).j;
                    ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) o0).$init(oA1, i1);
                    return o0;
                case 2:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA1).$init();
                    throw (Throwable) oA1;
            }
        }
    }

    /** m(I)Ljava/lang/Float; */
    public static Object m(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.crypto.tink.shaded.protobuf.AbstractProtobufList) self).a();
                    ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) self).g(arg1);
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) self).i;
                    i1 = Float.floatToRawIntBits(((float[]) o0)[arg1]);
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) self).j;
                    i3 = i2 + -1;
                    if (arg1 >= i3) { block = 2; continue; }
                case 1:
                    i3 = arg1 + 1;
                    i2 = i2 - arg1;
                    i2 = i2 + -1;
                    api.java.lang.System.arraycopy(o0, i3, o0, arg1, i2);
                case 2:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) self).j;
                    arg1 = arg1 + -1;
                    ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) self).j = arg1;
                    arg1 = ((api.java.util.AbstractList) self).modCount;
                    arg1 = arg1 + 1;
                    ((api.java.util.AbstractList) self).modCount = arg1;
                    oA1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i1));
                    return oA1;
            }
        }
    }

    /** o(ILjava/lang/Float;)Ljava/lang/Float; */
    public static Object o(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        int iA2 = 0;
        iA2 = Float.floatToRawIntBits(((api.java.lang.Float) arg2).floatValue());
        arg1 = Float.floatToRawIntBits(((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) self).q(arg1, Float.intBitsToFloat(iA2)));
        oA1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(arg1));
        return oA1;
    }

    /** q(IF)F */
    public static float q(Object self, int arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null;
        int i1 = 0;
        ((api.com.google.crypto.tink.shaded.protobuf.AbstractProtobufList) self).a();
        ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) self).g(arg1);
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) self).i;
        i1 = Float.floatToRawIntBits(((float[]) o0)[arg1]);
        ((float[]) o0)[arg1] = Float.intBitsToFloat(bits2);
        return Float.intBitsToFloat(i1);
    }

    /** remove(I)Ljava/lang/Object; */
    public static Object remove(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) self).m(arg1);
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
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) self).i;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) self).j;
                    i1 = i1 - arg2;
                    api.java.lang.System.arraycopy(o0, arg2, o0, arg1, i1);
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) self).j;
                    arg2 = arg2 - arg1;
                    i0 = i0 - arg2;
                    ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) self).j = i0;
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
        arg2 = bridge.Runtime.cast(arg2, api.java.lang.Float.class);
        oA1 = ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) self).o(arg1, arg2);
        return oA1;
    }

    /** size()I */
    public static int size(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.crypto.tink.shaded.protobuf.FloatArrayList) self).j;
        return i0;
    }
}
