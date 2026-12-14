package lowered.androidx.emoji2.text.flatbuffer;

/** androidx.emoji2.text.flatbuffer.FlexBuffers */
public final class FlexBuffers {
    public static final boolean $assertionsDisabled = false;
    /** Landroidx/emoji2/text/flatbuffer/ReadBuf; */
    public static Object EMPTY_BB;
    public static final int FBT_BLOB = 25;
    public static final int FBT_BOOL = 26;
    public static final int FBT_FLOAT = 3;
    public static final int FBT_INDIRECT_FLOAT = 8;
    public static final int FBT_INDIRECT_INT = 6;
    public static final int FBT_INDIRECT_UINT = 7;
    public static final int FBT_INT = 1;
    public static final int FBT_KEY = 4;
    public static final int FBT_MAP = 9;
    public static final int FBT_NULL = 0;
    public static final int FBT_STRING = 5;
    public static final int FBT_UINT = 2;
    public static final int FBT_VECTOR = 10;
    public static final int FBT_VECTOR_BOOL = 36;
    public static final int FBT_VECTOR_FLOAT = 13;
    public static final int FBT_VECTOR_FLOAT2 = 18;
    public static final int FBT_VECTOR_FLOAT3 = 21;
    public static final int FBT_VECTOR_FLOAT4 = 24;
    public static final int FBT_VECTOR_INT = 11;
    public static final int FBT_VECTOR_INT2 = 16;
    public static final int FBT_VECTOR_INT3 = 19;
    public static final int FBT_VECTOR_INT4 = 22;
    public static final int FBT_VECTOR_KEY = 14;
    public static final int FBT_VECTOR_STRING_DEPRECATED = 15;
    public static final int FBT_VECTOR_UINT = 12;
    public static final int FBT_VECTOR_UINT2 = 17;
    public static final int FBT_VECTOR_UINT3 = 20;
    public static final int FBT_VECTOR_UINT4 = 23;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        i1 = 1;
        o2 = api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf.$allocate();
        o3 = new byte[i1];
        ((byte[]) o3)[i0] = (byte) i0;
        ((api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf) o2).$init(o3, i1);
        api.androidx.emoji2.text.flatbuffer.FlexBuffers.EMPTY_BB = o2;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** access$000()Landroidx/emoji2/text/flatbuffer/ReadBuf; */
    public static Object access$000() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.emoji2.text.flatbuffer.FlexBuffers.EMPTY_BB;
        return o0;
    }

    /** access$100(Landroidx/emoji2/text/flatbuffer/ReadBuf;II)I */
    public static int access$100(Object arg1, int arg2, int arg3) throws Throwable {
        int iA0 = 0;
        iA0 = api.androidx.emoji2.text.flatbuffer.FlexBuffers.readInt(arg1, arg2, arg3);
        return iA0;
    }

    /** access$200(Landroidx/emoji2/text/flatbuffer/ReadBuf;II)I */
    public static int access$200(Object arg1, int arg2, int arg3) throws Throwable {
        int iA0 = 0;
        iA0 = api.androidx.emoji2.text.flatbuffer.FlexBuffers.indirect(arg1, arg2, arg3);
        return iA0;
    }

    /** access$300(Landroidx/emoji2/text/flatbuffer/ReadBuf;II)J */
    public static long access$300(Object arg1, int arg2, int arg3) throws Throwable {
        long lA0 = 0L;
        lA0 = api.androidx.emoji2.text.flatbuffer.FlexBuffers.readUInt(arg1, arg2, arg3);
        return lA0;
    }

    /** access$400(Landroidx/emoji2/text/flatbuffer/ReadBuf;II)D */
    public static double access$400(Object arg1, int arg2, int arg3) throws Throwable {
        long lA0 = 0L;
        lA0 = Double.doubleToRawLongBits(api.androidx.emoji2.text.flatbuffer.FlexBuffers.readDouble(arg1, arg2, arg3));
        return Double.longBitsToDouble(lA0);
    }

    /** access$500(Landroidx/emoji2/text/flatbuffer/ReadBuf;II)J */
    public static long access$500(Object arg1, int arg2, int arg3) throws Throwable {
        long lA0 = 0L;
        lA0 = api.androidx.emoji2.text.flatbuffer.FlexBuffers.readLong(arg1, arg2, arg3);
        return lA0;
    }

    /** getRoot(Landroidx/emoji2/text/flatbuffer/ReadBuf;)Landroidx/emoji2/text/flatbuffer/FlexBuffers$Reference; */
    public static Object getRoot(Object arg1) throws Throwable {
        Object o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        i0 = ((api.androidx.emoji2.text.flatbuffer.ReadBuf) arg1).limit();
        i1 = i0 + -1;
        i1 = ((api.androidx.emoji2.text.flatbuffer.ReadBuf) arg1).get(i1);
        i0 = i0 + -2;
        i2 = ((api.androidx.emoji2.text.flatbuffer.ReadBuf) arg1).get(i0);
        i2 = api.androidx.emoji2.text.flatbuffer.FlexBuffers$Unsigned.byteToUnsignedInt(i2);
        i0 = i0 - i1;
        o3 = api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference.$allocate();
        ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) o3).$init(arg1, i0, i1, i2);
        return o3;
    }

    /** getRoot(Ljava/nio/ByteBuffer;)Landroidx/emoji2/text/flatbuffer/FlexBuffers$Reference; */
    public static Object getRoot$2(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.nio.ByteBuffer) arg1).hasArray();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf.$allocate();
                    o1 = ((api.java.nio.ByteBuffer) arg1).array();
                    iA0 = ((api.java.nio.Buffer) arg1).limit();
                    ((api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf) o0).$init(o1, iA0);
                    block = 3; continue;
                case 2:
                    o0 = api.androidx.emoji2.text.flatbuffer.ByteBufferReadWriteBuf.$allocate();
                    ((api.androidx.emoji2.text.flatbuffer.ByteBufferReadWriteBuf) o0).$init(arg1);
                case 3:
                    arg1 = api.androidx.emoji2.text.flatbuffer.FlexBuffers.getRoot(o0);
                    return arg1;
            }
        }
    }

    /** indirect(Landroidx/emoji2/text/flatbuffer/ReadBuf;II)I */
    public static int indirect(Object arg1, int arg2, int arg3) throws Throwable {
        int iA0 = 0;
        long l0 = 0L, lA0 = 0L;
        l0 = (long) arg2;
        lA0 = api.androidx.emoji2.text.flatbuffer.FlexBuffers.readUInt(arg1, arg2, arg3);
        l0 = l0 - lA0;
        iA0 = (int) l0;
        return iA0;
    }

    /** isTypeInline(I)Z */
    public static int isTypeInline(int arg1) throws Throwable {
        Object oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 3;
                    if (arg1 <= i0) { block = 4; continue; }
                case 1:
                    i0 = 26;
                    if (arg1 != i0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = 0;
                    oA0 = null;
                    block = 5; continue;
                case 4:
                    arg1 = 1;
                case 5:
                    return arg1;
            }
        }
    }

    /** isTypedVector(I)Z */
    public static int isTypedVector(int arg1) throws Throwable {
        Object oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 11;
                    if (arg1 < i0) { block = 2; continue; }
                case 1:
                    i0 = 15;
                    if (arg1 <= i0) { block = 3; continue; }
                case 2:
                    i0 = 36;
                    if (arg1 != i0) { block = 4; continue; }
                case 3:
                    arg1 = 1;
                    block = 5; continue;
                case 4:
                    arg1 = 0;
                    oA0 = null;
                case 5:
                    return arg1;
            }
        }
    }

    /** isTypedVectorElementType(I)Z */
    public static int isTypedVectorElementType(int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 < i0) { block = 2; continue; }
                case 1:
                    i1 = 4;
                    if (arg1 <= i1) { block = 5; continue; }
                case 2:
                    i1 = 26;
                    if (arg1 != i1) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    return i0;
            }
        }
    }

    /** readDouble(Landroidx/emoji2/text/flatbuffer/ReadBuf;II)D */
    public static double readDouble(Object arg1, int arg2, int arg3) throws Throwable {
        int i0 = 0, iA0 = 0;
        long lA0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 4;
                    if (arg3 == i0) { block = 4; continue; }
                case 1:
                    i0 = 8;
                    if (arg3 == i0) { block = 3; continue; }
                case 2:
                    lA0 = -4616189618054758400L;
                    return Double.longBitsToDouble(lA0);
                case 3:
                    lA0 = Double.doubleToRawLongBits(((api.androidx.emoji2.text.flatbuffer.ReadBuf) arg1).getDouble(arg2));
                    return Double.longBitsToDouble(lA0);
                case 4:
                    iA0 = Float.floatToRawIntBits(((api.androidx.emoji2.text.flatbuffer.ReadBuf) arg1).getFloat(arg2));
                    lA0 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(iA0));
                    return Double.longBitsToDouble(lA0);
            }
        }
    }

    /** readInt(Landroidx/emoji2/text/flatbuffer/ReadBuf;II)I */
    public static int readInt(Object arg1, int arg2, int arg3) throws Throwable {
        int iA0 = 0;
        long lA0 = 0L;
        lA0 = api.androidx.emoji2.text.flatbuffer.FlexBuffers.readLong(arg1, arg2, arg3);
        iA0 = (int) lA0;
        return iA0;
    }

    /** readLong(Landroidx/emoji2/text/flatbuffer/ReadBuf;II)J */
    public static long readLong(Object arg1, int arg2, int arg3) throws Throwable {
        int i0 = 0, iA0 = 0;
        long lA0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg3 == i0) { block = 9; continue; }
                case 1:
                    i0 = 2;
                    if (arg3 == i0) { block = 8; continue; }
                case 2:
                    i0 = 4;
                    if (arg3 == i0) { block = 6; continue; }
                case 3:
                    i0 = 8;
                    if (arg3 == i0) { block = 5; continue; }
                case 4:
                    lA0 = -1L;
                    return lA0;
                case 5:
                    lA0 = ((api.androidx.emoji2.text.flatbuffer.ReadBuf) arg1).getLong(arg2);
                    return lA0;
                case 6:
                    iA0 = ((api.androidx.emoji2.text.flatbuffer.ReadBuf) arg1).getInt(arg2);
                case 7:
                    lA0 = (long) iA0;
                    return lA0;
                case 8:
                    iA0 = ((api.androidx.emoji2.text.flatbuffer.ReadBuf) arg1).getShort(arg2);
                    block = 7; continue;
                case 9:
                    iA0 = ((api.androidx.emoji2.text.flatbuffer.ReadBuf) arg1).get(arg2);
                    block = 7; continue;
            }
        }
    }

    /** readUInt(Landroidx/emoji2/text/flatbuffer/ReadBuf;II)J */
    public static long readUInt(Object arg1, int arg2, int arg3) throws Throwable {
        int i0 = 0, iA0 = 0;
        long lA0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg3 == i0) { block = 8; continue; }
                case 1:
                    i0 = 2;
                    if (arg3 == i0) { block = 7; continue; }
                case 2:
                    i0 = 4;
                    if (arg3 == i0) { block = 6; continue; }
                case 3:
                    i0 = 8;
                    if (arg3 == i0) { block = 5; continue; }
                case 4:
                    lA0 = -1L;
                    return lA0;
                case 5:
                    lA0 = ((api.androidx.emoji2.text.flatbuffer.ReadBuf) arg1).getLong(arg2);
                    return lA0;
                case 6:
                    iA0 = ((api.androidx.emoji2.text.flatbuffer.ReadBuf) arg1).getInt(arg2);
                    lA0 = api.androidx.emoji2.text.flatbuffer.FlexBuffers$Unsigned.intToUnsignedLong(iA0);
                    return lA0;
                case 7:
                    iA0 = ((api.androidx.emoji2.text.flatbuffer.ReadBuf) arg1).getShort(arg2);
                    iA0 = api.androidx.emoji2.text.flatbuffer.FlexBuffers$Unsigned.shortToUnsignedInt(iA0);
                    lA0 = (long) iA0;
                    return lA0;
                case 8:
                    iA0 = ((api.androidx.emoji2.text.flatbuffer.ReadBuf) arg1).get(arg2);
                    iA0 = api.androidx.emoji2.text.flatbuffer.FlexBuffers$Unsigned.byteToUnsignedInt(iA0);
                    lA0 = (long) iA0;
                    return lA0;
            }
        }
    }

    /** toTypedVector(II)I */
    public static int toTypedVector(int arg1, int arg2) throws Throwable {
        Object oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 8; continue; }
                case 1:
                    i0 = 2;
                    if (arg2 == i0) { block = 7; continue; }
                case 2:
                    i0 = 3;
                    if (arg2 == i0) { block = 6; continue; }
                case 3:
                    i0 = 4;
                    if (arg2 == i0) { block = 5; continue; }
                case 4:
                    arg1 = 0;
                    oA0 = null;
                    return arg1;
                case 5:
                    arg1 = arg1 + 21;
                    return arg1;
                case 6:
                    arg1 = arg1 + 18;
                    return arg1;
                case 7:
                    arg1 = arg1 + 15;
                    return arg1;
                case 8:
                    arg1 = arg1 + 10;
                    return arg1;
            }
        }
    }

    /** toTypedVectorElementType(I)I */
    public static int toTypedVectorElementType(int arg1) throws Throwable {
        arg1 = arg1 + -10;
        return arg1;
    }
}
