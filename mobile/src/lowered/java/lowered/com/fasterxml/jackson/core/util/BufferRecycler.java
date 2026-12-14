package lowered.com.fasterxml.jackson.core.util;

/** com.fasterxml.jackson.core.util.BufferRecycler */
public final class BufferRecycler {
    public static final int BYTE_BASE64_CODEC_BUFFER = 3;
    /** [I */
    public static int[] BYTE_BUFFER_LENGTHS;
    public static final int BYTE_READ_IO_BUFFER = 0;
    public static final int BYTE_WRITE_CONCAT_BUFFER = 2;
    public static final int BYTE_WRITE_ENCODING_BUFFER = 1;
    /** [I */
    public static int[] CHAR_BUFFER_LENGTHS;
    public static final int CHAR_CONCAT_BUFFER = 1;
    public static final int CHAR_NAME_COPY_BUFFER = 3;
    public static final int CHAR_TEXT_BUFFER = 2;
    public static int CHAR_TOKEN_BUFFER;
    /** Ljava/util/concurrent/atomic/AtomicReferenceArray; */
    public Object _byteBuffers;
    /** Ljava/util/concurrent/atomic/AtomicReferenceArray; */
    public Object _charBuffers;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        i0 = 8000;
        i1 = 2000;
        o0 = new int[] {i0, i0, i1, i1};
        api.com.fasterxml.jackson.core.util.BufferRecycler.BYTE_BUFFER_LENGTHS = o0;
        i0 = 4000;
        i1 = 200;
        o0 = new int[] {i0, i0, i1, i1};
        api.com.fasterxml.jackson.core.util.BufferRecycler.CHAR_BUFFER_LENGTHS = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        i0 = 4;
        ((api.com.fasterxml.jackson.core.util.BufferRecycler) self).$init(i0, i0);
        return;
    }

    /** <init>(II)V */
    public static void initialize$2(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.concurrent.atomic.AtomicReferenceArray.$allocate();
        ((api.java.util.concurrent.atomic.AtomicReferenceArray) o0).$init(arg1);
        ((api.com.fasterxml.jackson.core.util.BufferRecycler) self)._byteBuffers = o0;
        oA1 = api.java.util.concurrent.atomic.AtomicReferenceArray.$allocate();
        ((api.java.util.concurrent.atomic.AtomicReferenceArray) oA1).$init(arg2);
        ((api.com.fasterxml.jackson.core.util.BufferRecycler) self)._charBuffers = oA1;
        return;
    }

    /** allocByteBuffer(I)[B */
    public static Object allocByteBuffer(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        oA1 = ((api.com.fasterxml.jackson.core.util.BufferRecycler) self).allocByteBuffer(arg1, i0);
        return oA1;
    }

    /** allocByteBuffer(II)[B */
    public static Object allocByteBuffer$2(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.util.BufferRecycler) self).byteBufferLength(arg1);
                    if (arg2 >= i0) { block = 2; continue; }
                case 1:
                    arg2 = i0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.util.BufferRecycler) self)._byteBuffers;
                    i1 = 0;
                    o1 = null;
                    oA1 = ((api.java.util.concurrent.atomic.AtomicReferenceArray) o0).getAndSet(arg1, o1);
                    oA1 = bridge.Runtime.cast(oA1, byte[].class);
                    if (oA1 == null) { block = 4; continue; }
                case 3:
                    i0 = java.lang.reflect.Array.getLength(oA1);
                    if (i0 >= arg2) { block = 5; continue; }
                case 4:
                    oA1 = ((api.com.fasterxml.jackson.core.util.BufferRecycler) self).balloc(arg2);
                case 5:
                    return oA1;
            }
        }
    }

    /** allocCharBuffer(I)[C */
    public static Object allocCharBuffer(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        oA1 = ((api.com.fasterxml.jackson.core.util.BufferRecycler) self).allocCharBuffer(arg1, i0);
        return oA1;
    }

    /** allocCharBuffer(II)[C */
    public static Object allocCharBuffer$2(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.util.BufferRecycler) self).charBufferLength(arg1);
                    if (arg2 >= i0) { block = 2; continue; }
                case 1:
                    arg2 = i0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.util.BufferRecycler) self)._charBuffers;
                    i1 = 0;
                    o1 = null;
                    oA1 = ((api.java.util.concurrent.atomic.AtomicReferenceArray) o0).getAndSet(arg1, o1);
                    oA1 = bridge.Runtime.cast(oA1, char[].class);
                    if (oA1 == null) { block = 4; continue; }
                case 3:
                    i0 = java.lang.reflect.Array.getLength(oA1);
                    if (i0 >= arg2) { block = 5; continue; }
                case 4:
                    oA1 = ((api.com.fasterxml.jackson.core.util.BufferRecycler) self).calloc(arg2);
                case 5:
                    return oA1;
            }
        }
    }

    /** balloc(I)[B */
    public static Object balloc(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = new byte[arg1];
        return oA1;
    }

    /** byteBufferLength(I)I */
    public static int byteBufferLength(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.util.BufferRecycler.BYTE_BUFFER_LENGTHS;
        arg1 = ((int[]) o0)[arg1];
        return arg1;
    }

    /** calloc(I)[C */
    public static Object calloc(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = new char[arg1];
        return oA1;
    }

    /** charBufferLength(I)I */
    public static int charBufferLength(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.util.BufferRecycler.CHAR_BUFFER_LENGTHS;
        arg1 = ((int[]) o0)[arg1];
        return arg1;
    }

    /** releaseByteBuffer(I[B)V */
    public static void releaseByteBuffer(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.util.BufferRecycler) self)._byteBuffers;
        ((api.java.util.concurrent.atomic.AtomicReferenceArray) o0).set(arg1, arg2);
        return;
    }

    /** releaseCharBuffer(I[C)V */
    public static void releaseCharBuffer(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.util.BufferRecycler) self)._charBuffers;
        ((api.java.util.concurrent.atomic.AtomicReferenceArray) o0).set(arg1, arg2);
        return;
    }
}
