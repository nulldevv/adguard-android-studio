package lowered.androidx.emoji2.text.flatbuffer;

/** FlexBuffersBuilder.java (androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value) */
public final class FlexBuffersBuilder$Value {
    public static boolean $assertionsDisabled;
    public double dValue;
    public long iValue;
    public int key;
    public int minBitWidth;
    public int type;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>(IIID)V */
    public static void initialize(Object self, int arg1, int arg2, int arg3, double arg4) throws Throwable {
        long bits4 = Double.doubleToRawLongBits(arg4);
        long lA1 = 0L;
        ((api.java.lang.Object) self).$init();
        ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value) self).key = arg1;
        ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value) self).type = arg2;
        ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value) self).minBitWidth = arg3;
        ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value) self).dValue = Double.longBitsToDouble(bits4);
        lA1 = -9223372036854775808L;
        ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value) self).iValue = lA1;
        return;
    }

    /** <init>(IIIJ)V */
    public static void initialize$2(Object self, int arg1, int arg2, int arg3, long arg4) throws Throwable {
        long lA1 = 0L;
        ((api.java.lang.Object) self).$init();
        ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value) self).key = arg1;
        ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value) self).type = arg2;
        ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value) self).minBitWidth = arg3;
        ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value) self).iValue = arg4;
        lA1 = 1L;
        ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value) self).dValue = Double.longBitsToDouble(lA1);
        return;
    }

    /** access$100(II)I */
    public static int access$100(int arg1, int arg2) throws Throwable {
        arg1 = api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value.paddingBytes(arg1, arg2);
        return arg1;
    }

    /** access$200(Landroidx/emoji2/text/flatbuffer/FlexBuffersBuilder$Value;II)I */
    public static int access$200(Object arg1, int arg2, int arg3) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value) arg1).elemWidth(arg2, arg3);
        return iA0;
    }

    /** access$300(Landroidx/emoji2/text/flatbuffer/FlexBuffersBuilder$Value;)B */
    public static int access$300(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value) arg1).storedPackedType();
        return iA0;
    }

    /** access$400(Landroidx/emoji2/text/flatbuffer/FlexBuffersBuilder$Value;I)B */
    public static int access$400(Object arg1, int arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value) arg1).storedPackedType(arg2);
        return iA0;
    }

    /** access$500(IIJII)I */
    public static int access$500(int arg1, int arg2, long arg3, int arg4, int arg5) throws Throwable {
        arg1 = api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value.elemWidth(arg1, arg2, arg3, arg4, arg5);
        return arg1;
    }

    /** blob(IIII)Landroidx/emoji2/text/flatbuffer/FlexBuffersBuilder$Value; */
    public static Object blob(int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        long l4 = 0L;
        o6 = api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value.$allocate();
        l4 = (long) arg2;
        o0 = o6;
        i1 = arg1;
        i2 = arg3;
        i3 = arg4;
        ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value) o0).$init(i1, i2, i3, l4);
        return o6;
    }

    /** bool(IZ)Landroidx/emoji2/text/flatbuffer/FlexBuffersBuilder$Value; */
    public static Object bool(int arg1, int arg2) throws Throwable {
        Object o0 = null, o3 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        long l0 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o6 = api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value.$allocate();
                    if (arg2 == 0) { block = 3; continue; }
                case 1:
                    l0 = 1L;
                case 2:
                    l4 = l0;
                    block = 4; continue;
                case 3:
                    l0 = 0L;
                    block = 2; continue;
                case 4:
                    i2 = 26;
                    i3 = 0;
                    o3 = null;
                    o0 = o6;
                    i1 = arg1;
                    ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value) o0).$init(i1, i2, i3, l4);
                    return o6;
            }
        }
    }

    /** elemWidth(II)I */
    public static int elemWidth(Object self, int arg1, int arg2) throws Throwable {
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0;
        long l2 = 0L;
        i0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value) self).type;
        i1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value) self).minBitWidth;
        l2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value) self).iValue;
        i4 = arg1;
        i5 = arg2;
        arg1 = api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value.elemWidth(i0, i1, l2, i4, i5);
        return arg1;
    }

    /** elemWidth(IIJII)I */
    public static int elemWidth$2(int arg1, int arg2, long arg3, int arg4, int arg5) throws Throwable {
        int i0 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.androidx.emoji2.text.flatbuffer.FlexBuffers.isTypeInline(arg1);
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    return arg2;
                case 2:
                    arg1 = 1;
                case 3:
                    arg2 = 32;
                    if (arg1 > arg2) { block = 7; continue; }
                case 4:
                    arg2 = api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value.paddingBytes(arg4, arg1);
                    arg2 = arg2 + arg4;
                    i0 = arg5 * arg1;
                    arg2 = arg2 + i0;
                    l0 = (long) arg2;
                    l0 = l0 - arg3;
                    arg2 = (int) l0;
                    l0 = (long) arg2;
                    arg2 = api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder.widthUInBits(l0);
                    l0 = 1L;
                    l0 = l0 << arg2;
                    l2 = (long) arg1;
                    i0 = Long.compare(l0, l2);
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    return arg2;
                case 6:
                    arg1 = arg1 * 2;
                    block = 3; continue;
                case 7:
                    arg1 = 3;
                    return arg1;
            }
        }
    }

    /** float32(IF)Landroidx/emoji2/text/flatbuffer/FlexBuffersBuilder$Value; */
    public static Object float32(int arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        long l4 = 0L;
        o6 = api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value.$allocate();
        i3 = 2;
        l4 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(bits1));
        i2 = 3;
        o0 = o6;
        i1 = arg1;
        ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value) o0).$init(i1, i2, i3, Double.longBitsToDouble(l4));
        return o6;
    }

    /** float64(ID)Landroidx/emoji2/text/flatbuffer/FlexBuffersBuilder$Value; */
    public static Object float64(int arg1, double arg2) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg2);
        Object o0 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        long l4 = 0L;
        o6 = api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value.$allocate();
        i2 = 3;
        i3 = 3;
        o0 = o6;
        i1 = arg1;
        l4 = bits1;
        ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value) o0).$init(i1, i2, i3, Double.longBitsToDouble(l4));
        return o6;
    }

    /** int16(II)Landroidx/emoji2/text/flatbuffer/FlexBuffersBuilder$Value; */
    public static Object int16(int arg1, int arg2) throws Throwable {
        Object o0 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        long l4 = 0L;
        o6 = api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value.$allocate();
        i3 = 1;
        l4 = (long) arg2;
        i2 = 1;
        o0 = o6;
        i1 = arg1;
        ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value) o0).$init(i1, i2, i3, l4);
        return o6;
    }

    /** int32(II)Landroidx/emoji2/text/flatbuffer/FlexBuffersBuilder$Value; */
    public static Object int32(int arg1, int arg2) throws Throwable {
        Object o0 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        long l4 = 0L;
        o6 = api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value.$allocate();
        i3 = 2;
        l4 = (long) arg2;
        i2 = 1;
        o0 = o6;
        i1 = arg1;
        ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value) o0).$init(i1, i2, i3, l4);
        return o6;
    }

    /** int64(IJ)Landroidx/emoji2/text/flatbuffer/FlexBuffersBuilder$Value; */
    public static Object int64(int arg1, long arg2) throws Throwable {
        Object o0 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        long l4 = 0L;
        o6 = api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value.$allocate();
        i2 = 1;
        i3 = 3;
        o0 = o6;
        i1 = arg1;
        l4 = arg2;
        ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value) o0).$init(i1, i2, i3, l4);
        return o6;
    }

    /** int8(II)Landroidx/emoji2/text/flatbuffer/FlexBuffersBuilder$Value; */
    public static Object int8(int arg1, int arg2) throws Throwable {
        Object o0 = null, o3 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        long l4 = 0L;
        o6 = api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value.$allocate();
        i3 = 0;
        o3 = null;
        l4 = (long) arg2;
        i2 = 1;
        o0 = o6;
        i1 = arg1;
        ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value) o0).$init(i1, i2, i3, l4);
        return o6;
    }

    /** packedType(II)B */
    public static int packedType(int arg1, int arg2) throws Throwable {
        arg2 = arg2 << 2;
        arg1 = arg1 | arg2;
        arg1 = (byte) arg1;
        return arg1;
    }

    /** paddingBytes(II)I */
    public static int paddingBytes(int arg1, int arg2) throws Throwable {
        arg1 = ~arg1;
        arg1 = arg1 + 1;
        arg2 = arg2 + -1;
        arg1 = arg1 & arg2;
        return arg1;
    }

    /** storedPackedType()B */
    public static int storedPackedType(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        i0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value) self).storedPackedType(i0);
        return i0;
    }

    /** storedPackedType(I)B */
    public static int storedPackedType$2(Object self, int arg1) throws Throwable {
        int i0 = 0;
        arg1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value) self).storedWidth(arg1);
        i0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value) self).type;
        arg1 = api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value.packedType(arg1, i0);
        return arg1;
    }

    /** storedWidth(I)I */
    public static int storedWidth(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value) self).type;
                    i0 = api.androidx.emoji2.text.flatbuffer.FlexBuffers.isTypeInline(i0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value) self).minBitWidth;
                    arg1 = api.java.lang.Math.max(i0, arg1);
                    return arg1;
                case 2:
                    arg1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value) self).minBitWidth;
                    return arg1;
            }
        }
    }

    /** uInt16(II)Landroidx/emoji2/text/flatbuffer/FlexBuffersBuilder$Value; */
    public static Object uInt16(int arg1, int arg2) throws Throwable {
        Object o0 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        long l4 = 0L;
        o6 = api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value.$allocate();
        i3 = 1;
        l4 = (long) arg2;
        i2 = 2;
        o0 = o6;
        i1 = arg1;
        ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value) o0).$init(i1, i2, i3, l4);
        return o6;
    }

    /** uInt32(II)Landroidx/emoji2/text/flatbuffer/FlexBuffersBuilder$Value; */
    public static Object uInt32(int arg1, int arg2) throws Throwable {
        Object o0 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        long l4 = 0L;
        o6 = api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value.$allocate();
        i3 = 2;
        l4 = (long) arg2;
        i2 = 2;
        o0 = o6;
        i1 = arg1;
        ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value) o0).$init(i1, i2, i3, l4);
        return o6;
    }

    /** uInt64(IJ)Landroidx/emoji2/text/flatbuffer/FlexBuffersBuilder$Value; */
    public static Object uInt64(int arg1, long arg2) throws Throwable {
        Object o0 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        long l4 = 0L;
        o6 = api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value.$allocate();
        i2 = 2;
        i3 = 3;
        o0 = o6;
        i1 = arg1;
        l4 = arg2;
        ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value) o0).$init(i1, i2, i3, l4);
        return o6;
    }

    /** uInt8(II)Landroidx/emoji2/text/flatbuffer/FlexBuffersBuilder$Value; */
    public static Object uInt8(int arg1, int arg2) throws Throwable {
        Object o0 = null, o3 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        long l4 = 0L;
        o6 = api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value.$allocate();
        i3 = 0;
        o3 = null;
        l4 = (long) arg2;
        i2 = 2;
        o0 = o6;
        i1 = arg1;
        ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value) o0).$init(i1, i2, i3, l4);
        return o6;
    }
}
