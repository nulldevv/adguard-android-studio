package lowered.com.fasterxml.jackson.databind.util;

/** PrimitiveArrayBuilder.java (com.fasterxml.jackson.databind.util.PrimitiveArrayBuilder) */
public abstract class PrimitiveArrayBuilder {
    public static final int INITIAL_CHUNK_SIZE = 12;
    public static final int MAX_CHUNK_SIZE = 262144;
    public static final int SMALL_CHUNK_SIZE = 16384;
    /** Lcom/fasterxml/jackson/databind/util/PrimitiveArrayBuilder$Node; */
    public Object _bufferHead;
    /** Lcom/fasterxml/jackson/databind/util/PrimitiveArrayBuilder$Node; */
    public Object _bufferTail;
    public int _bufferedEntryCount;
    /** Ljava/lang/Object; */
    public Object _freeBuffer;

    /** _constructArray(I)Ljava/lang/Object; */
    public abstract Object _constructArray(int arg1);

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** _reset()V */
    public static void _reset(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.util.PrimitiveArrayBuilder) self)._bufferTail;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.util.PrimitiveArrayBuilder$Node) o0).getData();
                    ((api.com.fasterxml.jackson.databind.util.PrimitiveArrayBuilder) self)._freeBuffer = o0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.databind.util.PrimitiveArrayBuilder) self)._bufferTail = o0;
                    ((api.com.fasterxml.jackson.databind.util.PrimitiveArrayBuilder) self)._bufferHead = o0;
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.databind.util.PrimitiveArrayBuilder) self)._bufferedEntryCount = i0;
                    return;
            }
        }
    }

    /** appendCompletedChunk(Ljava/lang/Object;I)Ljava/lang/Object; */
    public static Object appendCompletedChunk(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.util.PrimitiveArrayBuilder$Node.$allocate();
                    ((api.com.fasterxml.jackson.databind.util.PrimitiveArrayBuilder$Node) o0).$init(arg1, arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.util.PrimitiveArrayBuilder) self)._bufferHead;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.util.PrimitiveArrayBuilder) self)._bufferTail = o0;
                    ((api.com.fasterxml.jackson.databind.util.PrimitiveArrayBuilder) self)._bufferHead = o0;
                    block = 3; continue;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.util.PrimitiveArrayBuilder) self)._bufferTail;
                    ((api.com.fasterxml.jackson.databind.util.PrimitiveArrayBuilder$Node) arg1).linkNext(o0);
                    ((api.com.fasterxml.jackson.databind.util.PrimitiveArrayBuilder) self)._bufferTail = o0;
                case 3:
                    iA1 = ((api.com.fasterxml.jackson.databind.util.PrimitiveArrayBuilder) self)._bufferedEntryCount;
                    iA1 = iA1 + arg2;
                    ((api.com.fasterxml.jackson.databind.util.PrimitiveArrayBuilder) self)._bufferedEntryCount = iA1;
                    iA1 = 16384;
                    if (arg2 >= iA1) { block = 5; continue; }
                case 4:
                    arg2 = arg2 + arg2;
                    block = 6; continue;
                case 5:
                    iA1 = arg2 >> 2;
                    arg2 = arg2 + iA1;
                case 6:
                    arg1 = ((api.com.fasterxml.jackson.databind.util.PrimitiveArrayBuilder) self)._constructArray(arg2);
                    return arg1;
            }
        }
    }

    /** bufferedSize()I */
    public static int bufferedSize(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.databind.util.PrimitiveArrayBuilder) self)._bufferedEntryCount;
        return i0;
    }

    /** completeAndClearBuffer(Ljava/lang/Object;I)Ljava/lang/Object; */
    public static Object completeAndClearBuffer(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA2 = null;
        int i0 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.util.PrimitiveArrayBuilder) self)._bufferedEntryCount;
                    i0 = i0 + arg2;
                    o1 = ((api.com.fasterxml.jackson.databind.util.PrimitiveArrayBuilder) self)._constructArray(i0);
                    o2 = ((api.com.fasterxml.jackson.databind.util.PrimitiveArrayBuilder) self)._bufferHead;
                    i3 = 0;
                    o3 = null;
                    i4 = i3;
                case 1:
                    if (o2 == null) { block = 3; continue; }
                case 2:
                    i4 = ((api.com.fasterxml.jackson.databind.util.PrimitiveArrayBuilder$Node) o2).copyData(o1, i4);
                    o2 = ((api.com.fasterxml.jackson.databind.util.PrimitiveArrayBuilder$Node) o2).next();
                    block = 1; continue;
                case 3:
                    api.java.lang.System.arraycopy(arg1, i3, o1, i4, arg2);
                    i4 = i4 + arg2;
                    if (i4 != i0) { block = 5; continue; }
                case 4:
                    return o1;
                case 5:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    o1 = "Should have gotten ";
                    ((api.java.lang.StringBuilder) oA2).append(o1);
                    ((api.java.lang.StringBuilder) oA2).append(i0);
                    o0 = " entries, got ";
                    ((api.java.lang.StringBuilder) oA2).append(o0);
                    ((api.java.lang.StringBuilder) oA2).append(i4);
                    oA2 = ((api.java.lang.StringBuilder) oA2).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(oA2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** resetAndStart()Ljava/lang/Object; */
    public static Object resetAndStart(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.databind.util.PrimitiveArrayBuilder) self)._reset();
                    o0 = ((api.com.fasterxml.jackson.databind.util.PrimitiveArrayBuilder) self)._freeBuffer;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 12;
                    o0 = ((api.com.fasterxml.jackson.databind.util.PrimitiveArrayBuilder) self)._constructArray(i0);
                case 2:
                    return o0;
            }
        }
    }
}
