package lowered.q6;

/** StreamingAeadEncryptingStream.java (q6.x) */
public final class StreamingAeadEncryptingStream {
    /** Lq6/v; */
    public Object e;
    public int i;
    /** Ljava/nio/ByteBuffer; */
    public Object j;
    /** Ljava/nio/ByteBuffer; */
    public Object k;
    public boolean l;

    /** <init>(Lq6/p;Ljava/io/OutputStream;[B)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0, iA2 = 0, iA3 = 0;
        ((api.java.io.FilterOutputStream) self).$init(arg2);
        arg2 = ((api.q6.NonceBasedStreamingAead) arg1).h(arg3);
        ((api.q6.StreamingAeadEncryptingStream) self).e = arg2;
        iA2 = ((api.q6.NonceBasedStreamingAead) arg1).f();
        ((api.q6.StreamingAeadEncryptingStream) self).i = iA2;
        arg2 = api.java.nio.ByteBuffer.allocate(iA2);
        ((api.q6.StreamingAeadEncryptingStream) self).j = arg2;
        iA2 = ((api.q6.NonceBasedStreamingAead) arg1).d();
        arg2 = api.java.nio.ByteBuffer.allocate(iA2);
        ((api.q6.StreamingAeadEncryptingStream) self).k = arg2;
        arg2 = ((api.q6.StreamingAeadEncryptingStream) self).j;
        iA3 = ((api.q6.StreamingAeadEncryptingStream) self).i;
        iA1 = ((api.q6.NonceBasedStreamingAead) arg1).c();
        iA3 = iA3 - iA1;
        ((api.java.nio.ByteBuffer) arg2).limit(iA3);
        arg1 = ((api.q6.StreamingAeadEncryptingStream) self).e;
        arg1 = ((api.q6.StreamSegmentEncrypter) arg1).c();
        iA2 = ((api.java.nio.Buffer) arg1).remaining();
        arg2 = new byte[iA2];
        ((api.java.nio.ByteBuffer) arg1).get(arg2);
        arg1 = ((api.java.io.FilterOutputStream) self).out;
        ((api.java.io.OutputStream) arg1).write(arg2);
        iA1 = 1;
        ((api.q6.StreamingAeadEncryptingStream) self).l = iA1;
        return;
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        i0 = ((api.q6.StreamingAeadEncryptingStream) self).l;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(self);
                    return;
                case 4:
                    try {
                        o0 = ((api.q6.StreamingAeadEncryptingStream) self).j;
                        ((api.java.nio.ByteBuffer) o0).flip();
                        o0 = ((api.q6.StreamingAeadEncryptingStream) self).k;
                        ((api.java.nio.ByteBuffer) o0).clear();
                        o0 = ((api.q6.StreamingAeadEncryptingStream) self).e;
                        o1 = ((api.q6.StreamingAeadEncryptingStream) self).j;
                        o2 = ((api.q6.StreamingAeadEncryptingStream) self).k;
                        i3 = 1;
                        ((api.q6.StreamSegmentEncrypter) o0).a(o1, i3, o2);
                    } catch (caught.api.java.security.GeneralSecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        o0 = ((api.q6.StreamingAeadEncryptingStream) self).k;
                        ((api.java.nio.ByteBuffer) o0).flip();
                        o0 = ((api.java.io.FilterOutputStream) self).out;
                        o1 = ((api.q6.StreamingAeadEncryptingStream) self).k;
                        o1 = ((api.java.nio.ByteBuffer) o1).array();
                        o2 = ((api.q6.StreamingAeadEncryptingStream) self).k;
                        i2 = ((api.java.nio.Buffer) o2).position();
                        o3 = ((api.q6.StreamingAeadEncryptingStream) self).k;
                        i3 = ((api.java.nio.Buffer) o3).remaining();
                        ((api.java.io.OutputStream) o0).write(o1, i2, i3);
                        i0 = 0;
                        o0 = null;
                        ((api.q6.StreamingAeadEncryptingStream) self).l = i0;
                        ((api.java.io.FilterOutputStream) self).$parent$close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    bridge.Runtime.unlock(self);
                    return;
                case 7:
                    o0 = caughtError;
                    block = 10; continue;
                case 8:
                    o0 = caughtError;
                case 9:
                    try {
                        o1 = api.java.io.IOException.$allocate();
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o3 = "ptBuffer.remaining():";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        o3 = ((api.q6.StreamingAeadEncryptingStream) self).j;
                        i3 = ((api.java.nio.Buffer) o3).remaining();
                        ((api.java.lang.StringBuilder) o2).append(i3);
                        o3 = " ctBuffer.remaining():";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        o3 = ((api.q6.StreamingAeadEncryptingStream) self).k;
                        i3 = ((api.java.nio.Buffer) o3).remaining();
                        ((api.java.lang.StringBuilder) o2).append(i3);
                        o2 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.java.io.IOException) o1).$init(o2, o0);
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 10:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** write(I)V */
    public static void write(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        arg1 = (byte) arg1;
        i0 = 1;
        o0 = new byte[i0];
        i1 = 0;
        o1 = null;
        ((byte[]) o0)[i1] = (byte) arg1;
        ((api.q6.StreamingAeadEncryptingStream) self).write(o0);
        return;
    }

    /** write([B)V */
    public static void write$2(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = java.lang.reflect.Array.getLength(arg1);
        i1 = 0;
        o1 = null;
        ((api.q6.StreamingAeadEncryptingStream) self).write(arg1, i1, i0);
        return;
    }

    /** write([BII)V */
    public static void write$3(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        i0 = ((api.q6.StreamingAeadEncryptingStream) self).l;
                        if (i0 == 0) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    try {
                        o0 = ((api.q6.StreamingAeadEncryptingStream) self).j;
                        i0 = ((api.java.nio.Buffer) o0).remaining();
                        if (arg3 <= i0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 3:
                    try {
                        o0 = ((api.q6.StreamingAeadEncryptingStream) self).j;
                        i0 = ((api.java.nio.Buffer) o0).remaining();
                        o1 = api.java.nio.ByteBuffer.wrap(arg1, arg2, i0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    arg2 = arg2 + i0;
                    arg3 = arg3 - i0;
                case 5:
                    try {
                        o0 = ((api.q6.StreamingAeadEncryptingStream) self).j;
                        ((api.java.nio.ByteBuffer) o0).flip();
                        o0 = ((api.q6.StreamingAeadEncryptingStream) self).k;
                        ((api.java.nio.ByteBuffer) o0).clear();
                        o0 = ((api.q6.StreamingAeadEncryptingStream) self).e;
                        o2 = ((api.q6.StreamingAeadEncryptingStream) self).j;
                        o3 = ((api.q6.StreamingAeadEncryptingStream) self).k;
                        i4 = 0;
                        o4 = null;
                        ((api.q6.StreamSegmentEncrypter) o0).b(o2, o1, i4, o3);
                    } catch (caught.api.java.security.GeneralSecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        o0 = ((api.q6.StreamingAeadEncryptingStream) self).k;
                        ((api.java.nio.ByteBuffer) o0).flip();
                        o0 = ((api.java.io.FilterOutputStream) self).out;
                        o1 = ((api.q6.StreamingAeadEncryptingStream) self).k;
                        o1 = ((api.java.nio.ByteBuffer) o1).array();
                        o2 = ((api.q6.StreamingAeadEncryptingStream) self).k;
                        i2 = ((api.java.nio.Buffer) o2).position();
                        o3 = ((api.q6.StreamingAeadEncryptingStream) self).k;
                        i3 = ((api.java.nio.Buffer) o3).remaining();
                        ((api.java.io.OutputStream) o0).write(o1, i2, i3);
                        o0 = ((api.q6.StreamingAeadEncryptingStream) self).j;
                        ((api.java.nio.ByteBuffer) o0).clear();
                        o0 = ((api.q6.StreamingAeadEncryptingStream) self).j;
                        i1 = ((api.q6.StreamingAeadEncryptingStream) self).i;
                        ((api.java.nio.ByteBuffer) o0).limit(i1);
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        arg1 = caughtError;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 8:
                    try {
                        arg1 = caughtError;
                        oA2 = api.java.io.IOException.$allocate();
                        ((api.java.io.IOException) oA2).$init$2(arg1);
                        throw (Throwable) oA2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    try {
                        o0 = ((api.q6.StreamingAeadEncryptingStream) self).j;
                        ((api.java.nio.ByteBuffer) o0).put(arg1, arg2, arg3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 10:
                    bridge.Runtime.unlock(self);
                    return;
                case 11:
                    try {
                        arg1 = api.java.io.IOException.$allocate();
                        oA2 = "Trying to write to closed stream";
                        ((api.java.io.IOException) arg1).$init(oA2);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 12:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }
}
