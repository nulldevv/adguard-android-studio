package lowered.androidx.emoji2.text.flatbuffer;

/** ByteBufferReadWriteBuf.java (androidx.emoji2.text.flatbuffer.ByteBufferReadWriteBuf) */
public final class ByteBufferReadWriteBuf {
    /** Ljava/nio/ByteBuffer; */
    public Object buffer;

    /** <init>(Ljava/nio/ByteBuffer;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        ((api.androidx.emoji2.text.flatbuffer.ByteBufferReadWriteBuf) self).buffer = arg1;
        o0 = api.java.nio.ByteOrder.LITTLE_ENDIAN;
        ((api.java.nio.ByteBuffer) arg1).order(o0);
        return;
    }

    /** data()[B */
    public static Object data(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.emoji2.text.flatbuffer.ByteBufferReadWriteBuf) self).buffer;
        o0 = ((api.java.nio.ByteBuffer) o0).array();
        return o0;
    }

    /** get(I)B */
    public static int get(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.emoji2.text.flatbuffer.ByteBufferReadWriteBuf) self).buffer;
        arg1 = ((api.java.nio.ByteBuffer) o0).get(arg1);
        return arg1;
    }

    /** getBoolean(I)Z */
    public static int getBoolean(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.emoji2.text.flatbuffer.ByteBufferReadWriteBuf) self).get(arg1);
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
        Object o0 = null;
        long l0 = 0L;
        o0 = ((api.androidx.emoji2.text.flatbuffer.ByteBufferReadWriteBuf) self).buffer;
        l0 = Double.doubleToRawLongBits(((api.java.nio.ByteBuffer) o0).getDouble(arg1));
        return Double.longBitsToDouble(l0);
    }

    /** getFloat(I)F */
    public static float getFloat(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.emoji2.text.flatbuffer.ByteBufferReadWriteBuf) self).buffer;
        arg1 = Float.floatToRawIntBits(((api.java.nio.ByteBuffer) o0).getFloat(arg1));
        return Float.intBitsToFloat(arg1);
    }

    /** getInt(I)I */
    public static int getInt(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.emoji2.text.flatbuffer.ByteBufferReadWriteBuf) self).buffer;
        arg1 = ((api.java.nio.ByteBuffer) o0).getInt(arg1);
        return arg1;
    }

    /** getLong(I)J */
    public static long getLong(Object self, int arg1) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = ((api.androidx.emoji2.text.flatbuffer.ByteBufferReadWriteBuf) self).buffer;
        l0 = ((api.java.nio.ByteBuffer) o0).getLong(arg1);
        return l0;
    }

    /** getShort(I)S */
    public static int getShort(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.emoji2.text.flatbuffer.ByteBufferReadWriteBuf) self).buffer;
        arg1 = ((api.java.nio.ByteBuffer) o0).getShort(arg1);
        return arg1;
    }

    /** getString(II)Ljava/lang/String; */
    public static Object getString(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.emoji2.text.flatbuffer.ByteBufferReadWriteBuf) self).buffer;
        oA1 = api.androidx.emoji2.text.flatbuffer.Utf8Safe.decodeUtf8Buffer(o0, arg1, arg2);
        return oA1;
    }

    /** limit()I */
    public static int limit(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.emoji2.text.flatbuffer.ByteBufferReadWriteBuf) self).buffer;
        i0 = ((api.java.nio.Buffer) o0).limit();
        return i0;
    }

    /** put(B)V */
    public static void put(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.emoji2.text.flatbuffer.ByteBufferReadWriteBuf) self).buffer;
        ((api.java.nio.ByteBuffer) o0).put(arg1);
        return;
    }

    /** put([BII)V */
    public static void put$2(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.emoji2.text.flatbuffer.ByteBufferReadWriteBuf) self).buffer;
        ((api.java.nio.ByteBuffer) o0).put(arg1, arg2, arg3);
        return;
    }

    /** putBoolean(Z)V */
    public static void putBoolean(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.emoji2.text.flatbuffer.ByteBufferReadWriteBuf) self).buffer;
        ((api.java.nio.ByteBuffer) o0).put(arg1);
        return;
    }

    /** putDouble(D)V */
    public static void putDouble(Object self, double arg1) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        Object o0 = null;
        o0 = ((api.androidx.emoji2.text.flatbuffer.ByteBufferReadWriteBuf) self).buffer;
        ((api.java.nio.ByteBuffer) o0).putDouble(Double.longBitsToDouble(bits1));
        return;
    }

    /** putFloat(F)V */
    public static void putFloat(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        o0 = ((api.androidx.emoji2.text.flatbuffer.ByteBufferReadWriteBuf) self).buffer;
        ((api.java.nio.ByteBuffer) o0).putFloat(Float.intBitsToFloat(bits1));
        return;
    }

    /** putInt(I)V */
    public static void putInt(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.emoji2.text.flatbuffer.ByteBufferReadWriteBuf) self).buffer;
        ((api.java.nio.ByteBuffer) o0).putInt(arg1);
        return;
    }

    /** putLong(J)V */
    public static void putLong(Object self, long arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.emoji2.text.flatbuffer.ByteBufferReadWriteBuf) self).buffer;
        ((api.java.nio.ByteBuffer) o0).putLong(arg1);
        return;
    }

    /** putShort(S)V */
    public static void putShort(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.emoji2.text.flatbuffer.ByteBufferReadWriteBuf) self).buffer;
        ((api.java.nio.ByteBuffer) o0).putShort(arg1);
        return;
    }

    /** requestCapacity(I)Z */
    public static int requestCapacity(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.emoji2.text.flatbuffer.ByteBufferReadWriteBuf) self).buffer;
                    i0 = ((api.java.nio.Buffer) o0).limit();
                    if (arg1 > i0) { block = 2; continue; }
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

    /** set(IB)V */
    public static void set(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = arg1 + 1;
        ((api.androidx.emoji2.text.flatbuffer.ByteBufferReadWriteBuf) self).requestCapacity(i0);
        o0 = ((api.androidx.emoji2.text.flatbuffer.ByteBufferReadWriteBuf) self).buffer;
        ((api.java.nio.ByteBuffer) o0).put(arg1, arg2);
        return;
    }

    /** set(I[BII)V */
    public static void set$2(Object self, int arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0;
        i0 = arg4 - arg3;
        i0 = i0 + arg1;
        ((api.androidx.emoji2.text.flatbuffer.ByteBufferReadWriteBuf) self).requestCapacity(i0);
        o0 = ((api.androidx.emoji2.text.flatbuffer.ByteBufferReadWriteBuf) self).buffer;
        i0 = ((api.java.nio.Buffer) o0).position();
        o1 = ((api.androidx.emoji2.text.flatbuffer.ByteBufferReadWriteBuf) self).buffer;
        ((api.java.nio.ByteBuffer) o1).position(arg1);
        oA1 = ((api.androidx.emoji2.text.flatbuffer.ByteBufferReadWriteBuf) self).buffer;
        ((api.java.nio.ByteBuffer) oA1).put(arg2, arg3, arg4);
        oA1 = ((api.androidx.emoji2.text.flatbuffer.ByteBufferReadWriteBuf) self).buffer;
        ((api.java.nio.ByteBuffer) oA1).position(i0);
        return;
    }

    /** setBoolean(IZ)V */
    public static void setBoolean(Object self, int arg1, int arg2) throws Throwable {
        ((api.androidx.emoji2.text.flatbuffer.ByteBufferReadWriteBuf) self).set(arg1, arg2);
        return;
    }

    /** setDouble(ID)V */
    public static void setDouble(Object self, int arg1, double arg2) throws Throwable {
        long bits2 = Double.doubleToRawLongBits(arg2);
        Object o0 = null;
        int i0 = 0;
        i0 = arg1 + 8;
        ((api.androidx.emoji2.text.flatbuffer.ByteBufferReadWriteBuf) self).requestCapacity(i0);
        o0 = ((api.androidx.emoji2.text.flatbuffer.ByteBufferReadWriteBuf) self).buffer;
        ((api.java.nio.ByteBuffer) o0).putDouble(arg1, Double.longBitsToDouble(bits2));
        return;
    }

    /** setFloat(IF)V */
    public static void setFloat(Object self, int arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null;
        int i0 = 0;
        i0 = arg1 + 4;
        ((api.androidx.emoji2.text.flatbuffer.ByteBufferReadWriteBuf) self).requestCapacity(i0);
        o0 = ((api.androidx.emoji2.text.flatbuffer.ByteBufferReadWriteBuf) self).buffer;
        ((api.java.nio.ByteBuffer) o0).putFloat(arg1, Float.intBitsToFloat(bits2));
        return;
    }

    /** setInt(II)V */
    public static void setInt(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = arg1 + 4;
        ((api.androidx.emoji2.text.flatbuffer.ByteBufferReadWriteBuf) self).requestCapacity(i0);
        o0 = ((api.androidx.emoji2.text.flatbuffer.ByteBufferReadWriteBuf) self).buffer;
        ((api.java.nio.ByteBuffer) o0).putInt(arg1, arg2);
        return;
    }

    /** setLong(IJ)V */
    public static void setLong(Object self, int arg1, long arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = arg1 + 8;
        ((api.androidx.emoji2.text.flatbuffer.ByteBufferReadWriteBuf) self).requestCapacity(i0);
        o0 = ((api.androidx.emoji2.text.flatbuffer.ByteBufferReadWriteBuf) self).buffer;
        ((api.java.nio.ByteBuffer) o0).putLong(arg1, arg2);
        return;
    }

    /** setShort(IS)V */
    public static void setShort(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = arg1 + 2;
        ((api.androidx.emoji2.text.flatbuffer.ByteBufferReadWriteBuf) self).requestCapacity(i0);
        o0 = ((api.androidx.emoji2.text.flatbuffer.ByteBufferReadWriteBuf) self).buffer;
        ((api.java.nio.ByteBuffer) o0).putShort(arg1, arg2);
        return;
    }

    /** writePosition()I */
    public static int writePosition(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.emoji2.text.flatbuffer.ByteBufferReadWriteBuf) self).buffer;
        i0 = ((api.java.nio.Buffer) o0).position();
        return i0;
    }
}
