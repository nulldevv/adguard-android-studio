package lowered.androidx.emoji2.text.flatbuffer;

/** androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf */
public final class ArrayReadWriteBuf {
    /** [B */
    public byte[] buffer;
    public int writePos;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        i0 = 10;
        ((api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf) self).$init(i0);
        return;
    }

    /** <init>(I)V */
    public static void initialize$2(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = new byte[arg1];
        ((api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf) self).$init(oA1);
        return;
    }

    /** <init>([B)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.java.lang.Object) self).$init();
        ((api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf) self).buffer = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf) self).writePos = iA1;
        return;
    }

    /** <init>([BI)V */
    public static void initialize$4(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf) self).buffer = arg1;
        ((api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf) self).writePos = arg2;
        return;
    }

    /** data()[B */
    public static Object data(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf) self).buffer;
        return o0;
    }

    /** get(I)B */
    public static int get(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf) self).buffer;
        arg1 = ((byte[]) o0)[arg1];
        return arg1;
    }

    /** getBoolean(I)Z */
    public static int getBoolean(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf) self).buffer;
                    arg1 = ((byte[]) o0)[arg1];
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = 1;
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** getDouble(I)D */
    public static double getDouble(Object self, int arg1) throws Throwable {
        long l0 = 0L;
        l0 = ((api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf) self).getLong(arg1);
        l0 = Double.doubleToRawLongBits(api.java.lang.Double.longBitsToDouble(l0));
        return Double.longBitsToDouble(l0);
    }

    /** getFloat(I)F */
    public static float getFloat(Object self, int arg1) throws Throwable {
        arg1 = ((api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf) self).getInt(arg1);
        arg1 = Float.floatToRawIntBits(api.java.lang.Float.intBitsToFloat(arg1));
        return Float.intBitsToFloat(arg1);
    }

    /** getInt(I)I */
    public static int getInt(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0;
        o0 = ((api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf) self).buffer;
        i1 = arg1 + 3;
        i1 = ((byte[]) o0)[i1];
        i1 = i1 << 24;
        i2 = arg1 + 2;
        i2 = ((byte[]) o0)[i2];
        i2 = i2 & 255;
        i2 = i2 << 16;
        i1 = i1 | i2;
        i2 = arg1 + 1;
        i2 = ((byte[]) o0)[i2];
        i2 = i2 & 255;
        i2 = i2 << 8;
        i1 = i1 | i2;
        arg1 = ((byte[]) o0)[arg1];
        arg1 = arg1 & 255;
        arg1 = arg1 | i1;
        return arg1;
    }

    /** getLong(I)J */
    public static long getLong(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i8 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L, l3 = 0L, l4 = 0L, l6 = 0L, l7 = 0L;
        o0 = ((api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf) self).buffer;
        i1 = arg1 + 1;
        i2 = ((byte[]) o0)[arg1];
        l2 = (long) i2;
        l4 = 255L;
        l2 = l2 & l4;
        i6 = arg1 + 2;
        i1 = ((byte[]) o0)[i1];
        l7 = (long) i1;
        l7 = l7 & l4;
        i1 = 8;
        l7 = l7 << i1;
        l1 = l2 | l7;
        i3 = arg1 + 3;
        i6 = ((byte[]) o0)[i6];
        l6 = (long) i6;
        l6 = l6 & l4;
        i8 = 16;
        l6 = l6 << i8;
        l1 = l1 | l6;
        i6 = arg1 + 4;
        i3 = ((byte[]) o0)[i3];
        l7 = (long) i3;
        l7 = l7 & l4;
        i3 = 24;
        l7 = l7 << i3;
        l1 = l1 | l7;
        i3 = arg1 + 5;
        i6 = ((byte[]) o0)[i6];
        l6 = (long) i6;
        l6 = l6 & l4;
        i8 = 32;
        l6 = l6 << i8;
        l1 = l1 | l6;
        i6 = arg1 + 6;
        i3 = ((byte[]) o0)[i3];
        l7 = (long) i3;
        l7 = l7 & l4;
        i3 = 40;
        l7 = l7 << i3;
        l1 = l1 | l7;
        arg1 = arg1 + 7;
        i3 = ((byte[]) o0)[i6];
        l6 = (long) i3;
        l3 = l6 & l4;
        i5 = 48;
        l3 = l3 << i5;
        l1 = l1 | l3;
        arg1 = ((byte[]) o0)[arg1];
        l3 = (long) arg1;
        arg1 = 56;
        l3 = l3 << arg1;
        l0 = l1 | l3;
        return l0;
    }

    /** getShort(I)S */
    public static int getShort(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf) self).buffer;
        i1 = arg1 + 1;
        i1 = ((byte[]) o0)[i1];
        i1 = i1 << 8;
        arg1 = ((byte[]) o0)[arg1];
        arg1 = arg1 & 255;
        arg1 = arg1 | i1;
        arg1 = (short) arg1;
        return arg1;
    }

    /** getString(II)Ljava/lang/String; */
    public static Object getString(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf) self).buffer;
        oA1 = api.androidx.emoji2.text.flatbuffer.Utf8Safe.decodeUtf8Array(o0, arg1, arg2);
        return oA1;
    }

    /** limit()I */
    public static int limit(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf) self).writePos;
        return i0;
    }

    /** put(B)V */
    public static void put(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf) self).writePos;
        ((api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf) self).set(i0, arg1);
        arg1 = ((api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf) self).writePos;
        arg1 = arg1 + 1;
        ((api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf) self).writePos = arg1;
        return;
    }

    /** put([BII)V */
    public static void put$2(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        int i0 = 0, iA1 = 0;
        i0 = ((api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf) self).writePos;
        ((api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf) self).set(i0, arg1, arg2, arg3);
        iA1 = ((api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf) self).writePos;
        iA1 = iA1 + arg3;
        ((api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf) self).writePos = iA1;
        return;
    }

    /** putBoolean(Z)V */
    public static void putBoolean(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf) self).writePos;
        ((api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf) self).setBoolean(i0, arg1);
        arg1 = ((api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf) self).writePos;
        arg1 = arg1 + 1;
        ((api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf) self).writePos = arg1;
        return;
    }

    /** putDouble(D)V */
    public static void putDouble(Object self, double arg1) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        int i0 = 0, iA1 = 0;
        i0 = ((api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf) self).writePos;
        ((api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf) self).setDouble(i0, Double.longBitsToDouble(bits1));
        iA1 = ((api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf) self).writePos;
        iA1 = iA1 + 8;
        ((api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf) self).writePos = iA1;
        return;
    }

    /** putFloat(F)V */
    public static void putFloat(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int i0 = 0;
        i0 = ((api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf) self).writePos;
        ((api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf) self).setFloat(i0, Float.intBitsToFloat(bits1));
        bits1 = ((api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf) self).writePos;
        bits1 = bits1 + 4;
        ((api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf) self).writePos = bits1;
        return;
    }

    /** putInt(I)V */
    public static void putInt(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf) self).writePos;
        ((api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf) self).setInt(i0, arg1);
        arg1 = ((api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf) self).writePos;
        arg1 = arg1 + 4;
        ((api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf) self).writePos = arg1;
        return;
    }

    /** putLong(J)V */
    public static void putLong(Object self, long arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        i0 = ((api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf) self).writePos;
        ((api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf) self).setLong(i0, arg1);
        iA1 = ((api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf) self).writePos;
        iA1 = iA1 + 8;
        ((api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf) self).writePos = iA1;
        return;
    }

    /** putShort(S)V */
    public static void putShort(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf) self).writePos;
        ((api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf) self).setShort(i0, arg1);
        arg1 = ((api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf) self).writePos;
        arg1 = arg1 + 2;
        ((api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf) self).writePos = arg1;
        return;
    }

    /** requestCapacity(I)Z */
    public static int requestCapacity(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf) self).buffer;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 1;
                    if (i1 <= arg1) { block = 2; continue; }
                case 1:
                    return i2;
                case 2:
                    arg1 = java.lang.reflect.Array.getLength(o0);
                    i1 = arg1 >> 1;
                    arg1 = arg1 + i1;
                    oA1 = api.java.util.Arrays.copyOf$5(o0, arg1);
                    ((api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf) self).buffer = oA1;
                    return i2;
            }
        }
    }

    /** set(IB)V */
    public static void set(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = arg1 + 1;
        ((api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf) self).requestCapacity(i0);
        o0 = ((api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf) self).buffer;
        ((byte[]) o0)[arg1] = (byte) arg2;
        return;
    }

    /** set(I[BII)V */
    public static void set$2(Object self, int arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = arg4 - arg3;
        i0 = i0 + arg1;
        ((api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf) self).requestCapacity(i0);
        o0 = ((api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf) self).buffer;
        api.java.lang.System.arraycopy(arg2, arg3, o0, arg1, arg4);
        return;
    }

    /** setBoolean(IZ)V */
    public static void setBoolean(Object self, int arg1, int arg2) throws Throwable {
        ((api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf) self).set(arg1, arg2);
        return;
    }

    /** setDouble(ID)V */
    public static void setDouble(Object self, int arg1, double arg2) throws Throwable {
        long bits2 = Double.doubleToRawLongBits(arg2);
        Object o1 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, iA2 = 0, iA3 = 0;
        i0 = arg1 + 8;
        ((api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf) self).requestCapacity(i0);
        bits2 = api.java.lang.Double.doubleToRawLongBits(Double.longBitsToDouble(bits2));
        i0 = (int) bits2;
        o1 = ((api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf) self).buffer;
        i2 = arg1 + 1;
        i3 = i0 & 255;
        i3 = (byte) i3;
        ((byte[]) o1)[arg1] = (byte) i3;
        i3 = arg1 + 2;
        i4 = i0 >> 8;
        i4 = i4 & 255;
        i4 = (byte) i4;
        ((byte[]) o1)[i2] = (byte) i4;
        i2 = arg1 + 3;
        i4 = i0 >> 16;
        i4 = i4 & 255;
        i4 = (byte) i4;
        ((byte[]) o1)[i3] = (byte) i4;
        i3 = arg1 + 4;
        i0 = i0 >> 24;
        i0 = i0 & 255;
        i0 = (byte) i0;
        ((byte[]) o1)[i2] = (byte) i0;
        i0 = 32;
        bits2 = bits2 >> i0;
        iA2 = (int) bits2;
        iA3 = arg1 + 5;
        i0 = iA2 & 255;
        i0 = (byte) i0;
        ((byte[]) o1)[i3] = (byte) i0;
        i0 = arg1 + 6;
        i2 = iA2 >> 8;
        i2 = i2 & 255;
        i2 = (byte) i2;
        ((byte[]) o1)[iA3] = (byte) i2;
        arg1 = arg1 + 7;
        iA3 = iA2 >> 16;
        iA3 = iA3 & 255;
        iA3 = (byte) iA3;
        ((byte[]) o1)[i0] = (byte) iA3;
        iA2 = iA2 >> 24;
        iA2 = iA2 & 255;
        iA2 = (byte) iA2;
        ((byte[]) o1)[arg1] = (byte) iA2;
        return;
    }

    /** setFloat(IF)V */
    public static void setFloat(Object self, int arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        i0 = arg1 + 4;
        ((api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf) self).requestCapacity(i0);
        bits2 = api.java.lang.Float.floatToRawIntBits(Float.intBitsToFloat(bits2));
        o0 = ((api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf) self).buffer;
        i1 = arg1 + 1;
        i2 = bits2 & 255;
        i2 = (byte) i2;
        ((byte[]) o0)[arg1] = (byte) i2;
        i2 = arg1 + 2;
        i3 = bits2 >> 8;
        i3 = i3 & 255;
        i3 = (byte) i3;
        ((byte[]) o0)[i1] = (byte) i3;
        arg1 = arg1 + 3;
        i1 = bits2 >> 16;
        i1 = i1 & 255;
        i1 = (byte) i1;
        ((byte[]) o0)[i2] = (byte) i1;
        bits2 = bits2 >> 24;
        bits2 = bits2 & 255;
        bits2 = (byte) bits2;
        ((byte[]) o0)[arg1] = (byte) bits2;
        return;
    }

    /** setInt(II)V */
    public static void setInt(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        i0 = arg1 + 4;
        ((api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf) self).requestCapacity(i0);
        o0 = ((api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf) self).buffer;
        i1 = arg1 + 1;
        i2 = arg2 & 255;
        i2 = (byte) i2;
        ((byte[]) o0)[arg1] = (byte) i2;
        i2 = arg1 + 2;
        i3 = arg2 >> 8;
        i3 = i3 & 255;
        i3 = (byte) i3;
        ((byte[]) o0)[i1] = (byte) i3;
        arg1 = arg1 + 3;
        i1 = arg2 >> 16;
        i1 = i1 & 255;
        i1 = (byte) i1;
        ((byte[]) o0)[i2] = (byte) i1;
        arg2 = arg2 >> 24;
        arg2 = arg2 & 255;
        arg2 = (byte) arg2;
        ((byte[]) o0)[arg1] = (byte) arg2;
        return;
    }

    /** setLong(IJ)V */
    public static void setLong(Object self, int arg1, long arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, iA2 = 0, iA3 = 0;
        i0 = arg1 + 8;
        ((api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf) self).requestCapacity(i0);
        i0 = (int) arg2;
        o1 = ((api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf) self).buffer;
        i2 = arg1 + 1;
        i3 = i0 & 255;
        i3 = (byte) i3;
        ((byte[]) o1)[arg1] = (byte) i3;
        i3 = arg1 + 2;
        i4 = i0 >> 8;
        i4 = i4 & 255;
        i4 = (byte) i4;
        ((byte[]) o1)[i2] = (byte) i4;
        i2 = arg1 + 3;
        i4 = i0 >> 16;
        i4 = i4 & 255;
        i4 = (byte) i4;
        ((byte[]) o1)[i3] = (byte) i4;
        i3 = arg1 + 4;
        i0 = i0 >> 24;
        i0 = i0 & 255;
        i0 = (byte) i0;
        ((byte[]) o1)[i2] = (byte) i0;
        i0 = 32;
        arg2 = arg2 >> i0;
        iA2 = (int) arg2;
        iA3 = arg1 + 5;
        i0 = iA2 & 255;
        i0 = (byte) i0;
        ((byte[]) o1)[i3] = (byte) i0;
        i0 = arg1 + 6;
        i2 = iA2 >> 8;
        i2 = i2 & 255;
        i2 = (byte) i2;
        ((byte[]) o1)[iA3] = (byte) i2;
        arg1 = arg1 + 7;
        iA3 = iA2 >> 16;
        iA3 = iA3 & 255;
        iA3 = (byte) iA3;
        ((byte[]) o1)[i0] = (byte) iA3;
        iA2 = iA2 >> 24;
        iA2 = iA2 & 255;
        iA2 = (byte) iA2;
        ((byte[]) o1)[arg1] = (byte) iA2;
        return;
    }

    /** setShort(IS)V */
    public static void setShort(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        i0 = arg1 + 2;
        ((api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf) self).requestCapacity(i0);
        o0 = ((api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf) self).buffer;
        i1 = arg1 + 1;
        i2 = arg2 & 255;
        i2 = (byte) i2;
        ((byte[]) o0)[arg1] = (byte) i2;
        arg1 = arg2 >> 8;
        arg1 = arg1 & 255;
        arg1 = (byte) arg1;
        ((byte[]) o0)[i1] = (byte) arg1;
        return;
    }

    /** writePosition()I */
    public static int writePosition(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf) self).writePos;
        return i0;
    }
}
