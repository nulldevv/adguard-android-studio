package lowered.com.fasterxml.jackson.core.util;

/** ByteArrayBuilder.java (com.fasterxml.jackson.core.util.ByteArrayBuilder) */
public final class ByteArrayBuilder {
    public static final int DEFAULT_BLOCK_ARRAY_SIZE = 40;
    public static final int INITIAL_BLOCK_SIZE = 500;
    public static final int MAX_BLOCK_SIZE = 131072;
    /** [B */
    public static byte[] NO_BYTES;
    /** Lcom/fasterxml/jackson/core/util/BufferRecycler; */
    public Object _bufferRecycler;
    /** [B */
    public byte[] _currBlock;
    public int _currBlockPtr;
    /** Ljava/util/LinkedList; */
    public Object _pastBlocks;
    public int _pastLen;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o0 = new byte[i0];
        api.com.fasterxml.jackson.core.util.ByteArrayBuilder.NO_BYTES = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self).$init(o0);
        return;
    }

    /** <init>(I)V */
    public static void initialize$2(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self).$init(o0, arg1);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/core/util/BufferRecycler;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        i0 = 500;
        ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self).$init(arg1, i0);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/core/util/BufferRecycler;I)V */
    public static void initialize$4(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.io.OutputStream) self).$init();
                    o0 = api.java.util.LinkedList.$allocate();
                    ((api.java.util.LinkedList) o0).$init();
                    ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self)._pastBlocks = o0;
                    ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self)._bufferRecycler = arg1;
                    i0 = 0x20000;
                    if (arg2 <= i0) { block = 2; continue; }
                case 1:
                    arg2 = i0;
                case 2:
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    arg1 = new byte[arg2];
                    block = 5; continue;
                case 4:
                    arg2 = 2;
                    arg1 = ((api.com.fasterxml.jackson.core.util.BufferRecycler) arg1).allocByteBuffer(arg2);
                case 5:
                    ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self)._currBlock = arg1;
                    return;
            }
        }
    }

    /** <init>(Lcom/fasterxml/jackson/core/util/BufferRecycler;[BI)V */
    public static void initialize$5(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int iA1 = 0;
        ((api.java.io.OutputStream) self).$init();
        arg1 = api.java.util.LinkedList.$allocate();
        ((api.java.util.LinkedList) arg1).$init();
        ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self)._pastBlocks = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self)._bufferRecycler = arg1;
        ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self)._currBlock = arg2;
        ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self)._currBlockPtr = arg3;
        return;
    }

    /** _allocMore()V */
    public static void _allocMore(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self)._pastLen;
                    o1 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self)._currBlock;
                    i1 = java.lang.reflect.Array.getLength(o1);
                    i0 = i0 + i1;
                    if (i0 < 0) { block = 4; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self)._pastLen = i0;
                    i0 = i0 >> 1;
                    i1 = 1000;
                    i0 = api.java.lang.Math.max(i0, i1);
                    i1 = 0x20000;
                    if (i0 <= i1) { block = 3; continue; }
                case 2:
                    i0 = i1;
                case 3:
                    o1 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self)._pastBlocks;
                    o2 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self)._currBlock;
                    ((api.java.util.LinkedList) o1).add(o2);
                    o0 = new byte[i0];
                    ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self)._currBlock = o0;
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self)._currBlockPtr = i0;
                    return;
                case 4:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "Maximum Java array size (2GB) exceeded by `ByteArrayBuilder`";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** fromInitial([BI)Lcom/fasterxml/jackson/core/util/ByteArrayBuilder; */
    public static Object fromInitial(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.fasterxml.jackson.core.util.ByteArrayBuilder.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) o0).$init(o1, arg1, arg2);
        return o0;
    }

    /** append(I)V */
    public static void append(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self)._currBlockPtr;
                    o1 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self)._currBlock;
                    i1 = java.lang.reflect.Array.getLength(o1);
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self)._allocMore();
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self)._currBlock;
                    i1 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self)._currBlockPtr;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self)._currBlockPtr = i2;
                    arg1 = (byte) arg1;
                    ((byte[]) o0)[i1] = (byte) arg1;
                    return;
            }
        }
    }

    /** appendFourBytes(I)V */
    public static void appendFourBytes(Object self, int arg1) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self)._currBlockPtr;
                    i1 = i0 + 3;
                    o2 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self)._currBlock;
                    i3 = java.lang.reflect.Array.getLength(o2);
                    if (i1 >= i3) { block = 2; continue; }
                case 1:
                    i1 = i0 + 1;
                    i3 = arg1 >> 24;
                    i3 = (byte) i3;
                    ((byte[]) o2)[i0] = (byte) i3;
                    i3 = i0 + 2;
                    i4 = arg1 >> 16;
                    i4 = (byte) i4;
                    ((byte[]) o2)[i1] = (byte) i4;
                    i1 = i0 + 3;
                    i4 = arg1 >> 8;
                    i4 = (byte) i4;
                    ((byte[]) o2)[i3] = (byte) i4;
                    i0 = i0 + 4;
                    ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self)._currBlockPtr = i0;
                    arg1 = (byte) arg1;
                    ((byte[]) o2)[i1] = (byte) arg1;
                    block = 3; continue;
                case 2:
                    i0 = arg1 >> 24;
                    ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self).append(i0);
                    i0 = arg1 >> 16;
                    ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self).append(i0);
                    i0 = arg1 >> 8;
                    ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self).append(i0);
                    ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self).append(arg1);
                case 3:
                    return;
            }
        }
    }

    /** appendThreeBytes(I)V */
    public static void appendThreeBytes(Object self, int arg1) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self)._currBlockPtr;
                    i1 = i0 + 2;
                    o2 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self)._currBlock;
                    i3 = java.lang.reflect.Array.getLength(o2);
                    if (i1 >= i3) { block = 2; continue; }
                case 1:
                    i1 = i0 + 1;
                    i3 = arg1 >> 16;
                    i3 = (byte) i3;
                    ((byte[]) o2)[i0] = (byte) i3;
                    i3 = i0 + 2;
                    i4 = arg1 >> 8;
                    i4 = (byte) i4;
                    ((byte[]) o2)[i1] = (byte) i4;
                    i0 = i0 + 3;
                    ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self)._currBlockPtr = i0;
                    arg1 = (byte) arg1;
                    ((byte[]) o2)[i3] = (byte) arg1;
                    block = 3; continue;
                case 2:
                    i0 = arg1 >> 16;
                    ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self).append(i0);
                    i0 = arg1 >> 8;
                    ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self).append(i0);
                    ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self).append(arg1);
                case 3:
                    return;
            }
        }
    }

    /** appendTwoBytes(I)V */
    public static void appendTwoBytes(Object self, int arg1) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self)._currBlockPtr;
                    i1 = i0 + 1;
                    o2 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self)._currBlock;
                    i3 = java.lang.reflect.Array.getLength(o2);
                    if (i1 >= i3) { block = 2; continue; }
                case 1:
                    i1 = i0 + 1;
                    i3 = arg1 >> 8;
                    i3 = (byte) i3;
                    ((byte[]) o2)[i0] = (byte) i3;
                    i0 = i0 + 2;
                    ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self)._currBlockPtr = i0;
                    arg1 = (byte) arg1;
                    ((byte[]) o2)[i1] = (byte) arg1;
                    block = 3; continue;
                case 2:
                    i0 = arg1 >> 8;
                    ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self).append(i0);
                    ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self).append(arg1);
                case 3:
                    return;
            }
        }
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        return;
    }

    /** completeAndCoalesce(I)[B */
    public static Object completeAndCoalesce(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self)._currBlockPtr = arg1;
        oA1 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self).toByteArray();
        return oA1;
    }

    /** finishCurrentSegment()[B */
    public static Object finishCurrentSegment(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self)._allocMore();
        o0 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self)._currBlock;
        return o0;
    }

    /** flush()V */
    public static void flush(Object self) throws Throwable {
        return;
    }

    /** getCurrentSegment()[B */
    public static Object getCurrentSegment(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self)._currBlock;
        return o0;
    }

    /** getCurrentSegmentLength()I */
    public static int getCurrentSegmentLength(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self)._currBlockPtr;
        return i0;
    }

    /** release()V */
    public static void release(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self).reset();
                    o0 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self)._bufferRecycler;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self)._currBlock;
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    i2 = 2;
                    ((api.com.fasterxml.jackson.core.util.BufferRecycler) o0).releaseByteBuffer(i2, o1);
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self)._currBlock = o0;
                case 3:
                    return;
            }
        }
    }

    /** reset()V */
    public static void reset(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self)._pastLen = i0;
                    ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self)._currBlockPtr = i0;
                    o0 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self)._pastBlocks;
                    i0 = ((api.java.util.AbstractCollection) o0).isEmpty();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self)._pastBlocks;
                    ((api.java.util.LinkedList) o0).clear();
                case 2:
                    return;
            }
        }
    }

    /** resetAndGetFirstSegment()[B */
    public static Object resetAndGetFirstSegment(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self).reset();
        o0 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self)._currBlock;
        return o0;
    }

    /** setCurrentSegmentLength(I)V */
    public static void setCurrentSegmentLength(Object self, int arg1) throws Throwable {
        ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self)._currBlockPtr = arg1;
        return;
    }

    /** size()I */
    public static int size(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self)._pastLen;
        i1 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self)._currBlockPtr;
        i0 = i0 + i1;
        return i0;
    }

    /** toByteArray()[B */
    public static Object toByteArray(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self)._pastLen;
                    i1 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self)._currBlockPtr;
                    i0 = i0 + i1;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.core.util.ByteArrayBuilder.NO_BYTES;
                    return o0;
                case 2:
                    o1 = new byte[i0];
                    o2 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self)._pastBlocks;
                    o2 = ((api.java.util.AbstractCollection) o2).iterator();
                    i3 = 0;
                    o3 = null;
                    i4 = i3;
                case 3:
                    i5 = ((api.java.util.Iterator) o2).hasNext();
                    if (i5 == 0) { block = 5; continue; }
                case 4:
                    o5 = ((api.java.util.Iterator) o2).next();
                    o5 = bridge.Runtime.cast(o5, byte[].class);
                    i6 = java.lang.reflect.Array.getLength(o5);
                    api.java.lang.System.arraycopy(o5, i3, o1, i4, i6);
                    i4 = i4 + i6;
                    block = 3; continue;
                case 5:
                    o2 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self)._currBlock;
                    i5 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self)._currBlockPtr;
                    api.java.lang.System.arraycopy(o2, i3, o1, i4, i5);
                    i2 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self)._currBlockPtr;
                    i4 = i4 + i2;
                    if (i4 != i0) { block = 9; continue; }
                case 6:
                    o0 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self)._pastBlocks;
                    i0 = ((api.java.util.AbstractCollection) o0).isEmpty();
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self).reset();
                case 8:
                    return o1;
                case 9:
                    o1 = api.java.lang.RuntimeException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Internal error: total len assumed to be ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(i0);
                    o0 = ", copied ";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    ((api.java.lang.StringBuilder) o2).append(i4);
                    o0 = " bytes";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.RuntimeException) o1).$init(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** write(I)V */
    public static void write(Object self, int arg1) throws Throwable {
        ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self).append(arg1);
        return;
    }

    /** write([B)V */
    public static void write$2(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = java.lang.reflect.Array.getLength(arg1);
        i1 = 0;
        o1 = null;
        ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self).write(arg1, i1, i0);
        return;
    }

    /** write([BII)V */
    public static void write$3(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self)._currBlock;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    i1 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self)._currBlockPtr;
                    i0 = i0 - i1;
                    i0 = api.java.lang.Math.min(i0, arg3);
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self)._currBlock;
                    i2 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self)._currBlockPtr;
                    api.java.lang.System.arraycopy(arg1, arg2, o1, i2, i0);
                    arg2 = arg2 + i0;
                    i1 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self)._currBlockPtr;
                    i1 = i1 + i0;
                    ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self)._currBlockPtr = i1;
                    arg3 = arg3 - i0;
                case 2:
                    if (arg3 > 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) self)._allocMore();
                    block = 0; continue;
            }
        }
    }
}
