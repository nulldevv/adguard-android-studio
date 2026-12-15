package lowered.m5;

/** StreamingAeadDecryptingStream.java (m5.w) */
public final class StreamingAeadDecryptingStream {
    /** Ljava/nio/ByteBuffer; */
    public Object e;
    /** Ljava/nio/ByteBuffer; */
    public Object i;
    public int j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    /** [B */
    public byte[] o;
    public int p;
    /** Lm5/u; */
    public Object q;
    public int r;
    public int s;

    /** <init>(Lm5/p;Ljava/io/InputStream;[B)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0, iA2 = 0, iA3 = 0;
        ((api.java.io.FilterInputStream) self).$init(arg2);
        arg2 = ((api.m5.NonceBasedStreamingAead) arg1).g();
        ((api.m5.StreamingAeadDecryptingStream) self).q = arg2;
        iA2 = ((api.m5.NonceBasedStreamingAead) arg1).e();
        ((api.m5.StreamingAeadDecryptingStream) self).j = iA2;
        iA2 = java.lang.reflect.Array.getLength(arg3);
        arg2 = api.java.util.Arrays.copyOf$5(arg3, iA2);
        ((api.m5.StreamingAeadDecryptingStream) self).o = arg2;
        iA2 = ((api.m5.NonceBasedStreamingAead) arg1).d();
        ((api.m5.StreamingAeadDecryptingStream) self).r = iA2;
        iA3 = iA2 + 1;
        arg3 = api.java.nio.ByteBuffer.allocate(iA3);
        ((api.m5.StreamingAeadDecryptingStream) self).e = arg3;
        i0 = 0;
        o0 = null;
        ((api.java.nio.ByteBuffer) arg3).limit(i0);
        iA3 = ((api.m5.NonceBasedStreamingAead) arg1).c();
        iA2 = iA2 - iA3;
        ((api.m5.StreamingAeadDecryptingStream) self).s = iA2;
        iA1 = ((api.m5.NonceBasedStreamingAead) arg1).f();
        iA1 = iA1 + 16;
        arg1 = api.java.nio.ByteBuffer.allocate(iA1);
        ((api.m5.StreamingAeadDecryptingStream) self).i = arg1;
        ((api.java.nio.ByteBuffer) arg1).limit(i0);
        ((api.m5.StreamingAeadDecryptingStream) self).k = i0;
        ((api.m5.StreamingAeadDecryptingStream) self).l = i0;
        ((api.m5.StreamingAeadDecryptingStream) self).m = i0;
        ((api.m5.StreamingAeadDecryptingStream) self).p = i0;
        ((api.m5.StreamingAeadDecryptingStream) self).n = i0;
        return;
    }

    /** available()I */
    public static int available(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.m5.StreamingAeadDecryptingStream) self).i;
                        i0 = ((api.java.nio.Buffer) o0).remaining();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return i0;
                case 3:
                    o0 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        ((api.java.io.FilterInputStream) self).$parent$close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return;
                case 3:
                    o0 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** f()V */
    public static void f(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.m5.StreamingAeadDecryptingStream) self).l;
                    i1 = 1;
                    if (i0 != 0) { block = 9; continue; }
                case 1:
                    o0 = ((api.m5.StreamingAeadDecryptingStream) self).e;
                    i0 = ((api.java.nio.Buffer) o0).remaining();
                    if (i0 <= 0) { block = 9; continue; }
                case 2:
                    o0 = ((api.java.io.FilterInputStream) self).in;
                    o2 = ((api.m5.StreamingAeadDecryptingStream) self).e;
                    o2 = ((api.java.nio.ByteBuffer) o2).array();
                    o3 = ((api.m5.StreamingAeadDecryptingStream) self).e;
                    i3 = ((api.java.nio.Buffer) o3).position();
                    o4 = ((api.m5.StreamingAeadDecryptingStream) self).e;
                    i4 = ((api.java.nio.Buffer) o4).remaining();
                    i0 = ((api.java.io.InputStream) o0).read(o2, i3, i4);
                    if (i0 <= 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.m5.StreamingAeadDecryptingStream) self).e;
                    i2 = ((api.java.nio.Buffer) o1).position();
                    i2 = i2 + i0;
                    ((api.java.nio.ByteBuffer) o1).position(i2);
                    block = 0; continue;
                case 4:
                    i2 = -1;
                    if (i0 != i2) { block = 6; continue; }
                case 5:
                    ((api.m5.StreamingAeadDecryptingStream) self).l = i1;
                    block = 0; continue;
                case 6:
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    block = 0; continue;
                case 8:
                    o0 = api.java.io.IOException.$allocate();
                    o1 = "Could not read bytes from the ciphertext stream";
                    ((api.java.io.IOException) o0).$init(o1);
                    throw (Throwable) o0;
                case 9:
                    i0 = ((api.m5.StreamingAeadDecryptingStream) self).l;
                    if (i0 != 0) { block = 11; continue; }
                case 10:
                    o0 = ((api.m5.StreamingAeadDecryptingStream) self).e;
                    i2 = ((api.java.nio.Buffer) o0).position();
                    i2 = i2 - i1;
                    i0 = ((api.java.nio.ByteBuffer) o0).get(i2);
                    o2 = ((api.m5.StreamingAeadDecryptingStream) self).e;
                    i3 = ((api.java.nio.Buffer) o2).position();
                    i3 = i3 - i1;
                    ((api.java.nio.ByteBuffer) o2).position(i3);
                    block = 12; continue;
                case 11:
                    i0 = 0;
                    o0 = null;
                case 12:
                    o2 = ((api.m5.StreamingAeadDecryptingStream) self).e;
                    ((api.java.nio.ByteBuffer) o2).flip();
                    o2 = ((api.m5.StreamingAeadDecryptingStream) self).i;
                    ((api.java.nio.ByteBuffer) o2).clear();
                case 13:
                    try {
                        o2 = ((api.m5.StreamingAeadDecryptingStream) self).q;
                        o3 = ((api.m5.StreamingAeadDecryptingStream) self).e;
                        i4 = ((api.m5.StreamingAeadDecryptingStream) self).p;
                        i5 = ((api.m5.StreamingAeadDecryptingStream) self).l;
                        o6 = ((api.m5.StreamingAeadDecryptingStream) self).i;
                        ((api.m5.StreamSegmentDecrypter) o2).b(o3, i4, i5, o6);
                    } catch (caught.api.java.security.GeneralSecurityException error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 14:
                    i2 = ((api.m5.StreamingAeadDecryptingStream) self).p;
                    i2 = i2 + i1;
                    ((api.m5.StreamingAeadDecryptingStream) self).p = i2;
                    o2 = ((api.m5.StreamingAeadDecryptingStream) self).i;
                    ((api.java.nio.ByteBuffer) o2).flip();
                    o2 = ((api.m5.StreamingAeadDecryptingStream) self).e;
                    ((api.java.nio.ByteBuffer) o2).clear();
                    i2 = ((api.m5.StreamingAeadDecryptingStream) self).l;
                    if (i2 != 0) { block = 16; continue; }
                case 15:
                    o2 = ((api.m5.StreamingAeadDecryptingStream) self).e;
                    ((api.java.nio.ByteBuffer) o2).clear();
                    o2 = ((api.m5.StreamingAeadDecryptingStream) self).e;
                    i3 = ((api.m5.StreamingAeadDecryptingStream) self).r;
                    i3 = i3 + i1;
                    ((api.java.nio.ByteBuffer) o2).limit(i3);
                    o1 = ((api.m5.StreamingAeadDecryptingStream) self).e;
                    ((api.java.nio.ByteBuffer) o1).put(i0);
                case 16:
                    return;
                case 17:
                    o0 = caughtError;
                    ((api.m5.StreamingAeadDecryptingStream) self).m();
                    o1 = api.java.io.IOException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = ((api.java.lang.Throwable) o0).getMessage();
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o3 = "\n";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o3 = ((api.m5.StreamingAeadDecryptingStream) self).$toString();
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o3 = "\nsegmentNr:";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    i3 = ((api.m5.StreamingAeadDecryptingStream) self).p;
                    ((api.java.lang.StringBuilder) o2).append(i3);
                    o3 = " endOfCiphertext:";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    i3 = ((api.m5.StreamingAeadDecryptingStream) self).l;
                    ((api.java.lang.StringBuilder) o2).append$3(i3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.io.IOException) o1).$init(o2, o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** i()V */
    public static void i(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.m5.StreamingAeadDecryptingStream) self).k;
                    if (i0 != 0) { block = 12; continue; }
                case 1:
                    i0 = ((api.m5.StreamingAeadDecryptingStream) self).j;
                    o0 = api.java.nio.ByteBuffer.allocate(i0);
                case 2:
                    i1 = ((api.java.nio.Buffer) o0).remaining();
                    if (i1 <= 0) { block = 8; continue; }
                case 3:
                    o1 = ((api.java.io.FilterInputStream) self).in;
                    o2 = ((api.java.nio.ByteBuffer) o0).array();
                    i3 = ((api.java.nio.Buffer) o0).position();
                    i4 = ((api.java.nio.Buffer) o0).remaining();
                    i1 = ((api.java.io.InputStream) o1).read(o2, i3, i4);
                    i2 = -1;
                    if (i1 == i2) { block = 7; continue; }
                case 4:
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    i2 = ((api.java.nio.Buffer) o0).position();
                    i2 = i2 + i1;
                    ((api.java.nio.ByteBuffer) o0).position(i2);
                    block = 2; continue;
                case 6:
                    o0 = api.java.io.IOException.$allocate();
                    o1 = "Could not read bytes from the ciphertext stream";
                    ((api.java.io.IOException) o0).$init(o1);
                    throw (Throwable) o0;
                case 7:
                    ((api.m5.StreamingAeadDecryptingStream) self).m();
                    o0 = api.java.io.IOException.$allocate();
                    o1 = "Ciphertext is too short";
                    ((api.java.io.IOException) o0).$init(o1);
                    throw (Throwable) o0;
                case 8:
                    ((api.java.nio.ByteBuffer) o0).flip();
                case 9:
                    try {
                        o1 = ((api.m5.StreamingAeadDecryptingStream) self).q;
                        o2 = ((api.m5.StreamingAeadDecryptingStream) self).o;
                        ((api.m5.StreamSegmentDecrypter) o1).a(o0, o2);
                    } catch (caught.api.java.security.GeneralSecurityException error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 10:
                    i0 = 1;
                    ((api.m5.StreamingAeadDecryptingStream) self).k = i0;
                    return;
                case 11:
                    o0 = caughtError;
                    o1 = api.java.io.IOException.$allocate();
                    ((api.java.io.IOException) o1).$init$2(o0);
                    throw (Throwable) o1;
                case 12:
                    ((api.m5.StreamingAeadDecryptingStream) self).m();
                    o0 = api.java.io.IOException.$allocate();
                    o1 = "Decryption failed.";
                    ((api.java.io.IOException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** m()V */
    public static void m(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        i0 = 1;
        ((api.m5.StreamingAeadDecryptingStream) self).n = i0;
        o0 = ((api.m5.StreamingAeadDecryptingStream) self).i;
        i1 = 0;
        o1 = null;
        ((api.java.nio.ByteBuffer) o0).limit(i1);
        return;
    }

    /** mark(I)V */
    public static void mark(Object self, int arg1) throws Throwable {
        bridge.Runtime.lock(self);
        bridge.Runtime.unlock(self);
        return;
    }

    /** markSupported()Z */
    public static int markSupported(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** read()I */
    public static int read(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    o1 = new byte[i0];
                    i2 = 0;
                    o2 = null;
                    i3 = ((api.m5.StreamingAeadDecryptingStream) self).read(o1, i2, i0);
                    if (i3 != i0) { block = 2; continue; }
                case 1:
                    i0 = ((byte[]) o1)[i2];
                    i0 = i0 & 255;
                    return i0;
                case 2:
                    i0 = -1;
                    if (i3 != i0) { block = 4; continue; }
                case 3:
                    return i3;
                case 4:
                    o0 = api.java.io.IOException.$allocate();
                    o1 = "Reading failed";
                    ((api.java.io.IOException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** read([B)I */
    public static int read$2(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        i0 = java.lang.reflect.Array.getLength(arg1);
        i1 = 0;
        o1 = null;
        iA1 = ((api.m5.StreamingAeadDecryptingStream) self).read(arg1, i1, i0);
        return iA1;
    }

    /** read([BII)I */
    public static int read$3(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o3 = null, o4 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        i0 = ((api.m5.StreamingAeadDecryptingStream) self).n;
                        if (i0 != 0) { block = 20; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        i0 = ((api.m5.StreamingAeadDecryptingStream) self).k;
                        i1 = 1;
                        if (i0 != 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        ((api.m5.StreamingAeadDecryptingStream) self).i();
                        o0 = ((api.m5.StreamingAeadDecryptingStream) self).e;
                        ((api.java.nio.ByteBuffer) o0).clear();
                        o0 = ((api.m5.StreamingAeadDecryptingStream) self).e;
                        i2 = ((api.m5.StreamingAeadDecryptingStream) self).s;
                        i2 = i2 + i1;
                        ((api.java.nio.ByteBuffer) o0).limit(i2);
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        arg1 = caughtError;
                        block = 21; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        i0 = ((api.m5.StreamingAeadDecryptingStream) self).m;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    i2 = -1;
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    bridge.Runtime.unlock(self);
                    return i2;
                case 8:
                    i0 = 0;
                    o0 = null;
                case 9:
                    if (i0 >= arg3) { block = 15; continue; }
                case 10:
                    try {
                        o3 = ((api.m5.StreamingAeadDecryptingStream) self).i;
                        i3 = ((api.java.nio.Buffer) o3).remaining();
                        if (i3 != 0) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 11:
                    try {
                        i3 = ((api.m5.StreamingAeadDecryptingStream) self).l;
                        if (i3 == 0) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 12:
                    try {
                        ((api.m5.StreamingAeadDecryptingStream) self).m = i1;
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 13:
                    try {
                        ((api.m5.StreamingAeadDecryptingStream) self).f();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 14:
                    try {
                        o3 = ((api.m5.StreamingAeadDecryptingStream) self).i;
                        i3 = ((api.java.nio.Buffer) o3).remaining();
                        i4 = arg3 - i0;
                        i3 = api.java.lang.Math.min(i3, i4);
                        o4 = ((api.m5.StreamingAeadDecryptingStream) self).i;
                        i5 = i0 + arg2;
                        ((api.java.nio.ByteBuffer) o4).get(arg1, i5, i3);
                        i0 = i0 + i3;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 15:
                    try {
                        if (i0 != 0) { block = 19; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 16:
                    try {
                        iA1 = ((api.m5.StreamingAeadDecryptingStream) self).m;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 17:
                    if (iA1 == 0) { block = 19; continue; }
                case 18:
                    bridge.Runtime.unlock(self);
                    return i2;
                case 19:
                    bridge.Runtime.unlock(self);
                    return i0;
                case 20:
                    try {
                        arg1 = api.java.io.IOException.$allocate();
                        oA2 = "Decryption failed.";
                        ((api.java.io.IOException) arg1).$init(oA2);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 21:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** skip(J)J */
    public static long skip(Object self, long arg1) throws Throwable {
        Object o1 = null, o7 = null;
        int i0 = 0, i4 = 0, i6 = 0, i7 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L, l6 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.m5.StreamingAeadDecryptingStream) self).r;
                    l0 = (long) i0;
                    l2 = 0L;
                    i4 = Long.compare(arg1, l2);
                    if (i4 > 0) { block = 2; continue; }
                case 1:
                    return l2;
                case 2:
                    l0 = api.java.lang.Math.min(l0, arg1);
                    i0 = (int) l0;
                    o1 = new byte[i0];
                    l4 = arg1;
                case 3:
                    i6 = Long.compare(l4, l2);
                    if (i6 <= 0) { block = 7; continue; }
                case 4:
                    l6 = (long) i0;
                    l6 = api.java.lang.Math.min(l6, l4);
                    i6 = (int) l6;
                    i7 = 0;
                    o7 = null;
                    i6 = ((api.m5.StreamingAeadDecryptingStream) self).read(o1, i7, i6);
                    if (i6 > 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    l6 = (long) i6;
                    l4 = l4 - l6;
                    block = 3; continue;
                case 7:
                    arg1 = arg1 - l4;
                    return arg1;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o0).$init();
                        o1 = "StreamingAeadDecryptingStream";
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        o1 = "\nsegmentNr:";
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        i1 = ((api.m5.StreamingAeadDecryptingStream) self).p;
                        ((api.java.lang.StringBuilder) o0).append(i1);
                        o1 = "\nciphertextSegmentSize:";
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        i1 = ((api.m5.StreamingAeadDecryptingStream) self).r;
                        ((api.java.lang.StringBuilder) o0).append(i1);
                        o1 = "\nheaderRead:";
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        i1 = ((api.m5.StreamingAeadDecryptingStream) self).k;
                        ((api.java.lang.StringBuilder) o0).append$3(i1);
                        o1 = "\nendOfCiphertext:";
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        i1 = ((api.m5.StreamingAeadDecryptingStream) self).l;
                        ((api.java.lang.StringBuilder) o0).append$3(i1);
                        o1 = "\nendOfPlaintext:";
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        i1 = ((api.m5.StreamingAeadDecryptingStream) self).m;
                        ((api.java.lang.StringBuilder) o0).append$3(i1);
                        o1 = "\ndecryptionErrorOccured:";
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        i1 = ((api.m5.StreamingAeadDecryptingStream) self).n;
                        ((api.java.lang.StringBuilder) o0).append$3(i1);
                        o1 = "\nciphertextSgement";
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        o1 = " position:";
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        o1 = ((api.m5.StreamingAeadDecryptingStream) self).e;
                        i1 = ((api.java.nio.Buffer) o1).position();
                        ((api.java.lang.StringBuilder) o0).append(i1);
                        o1 = " limit:";
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        o1 = ((api.m5.StreamingAeadDecryptingStream) self).e;
                        i1 = ((api.java.nio.Buffer) o1).limit();
                        ((api.java.lang.StringBuilder) o0).append(i1);
                        o1 = "\nplaintextSegment";
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        o1 = " position:";
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        o1 = ((api.m5.StreamingAeadDecryptingStream) self).i;
                        i1 = ((api.java.nio.Buffer) o1).position();
                        ((api.java.lang.StringBuilder) o0).append(i1);
                        o1 = " limit:";
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        o1 = ((api.m5.StreamingAeadDecryptingStream) self).i;
                        i1 = ((api.java.nio.Buffer) o1).limit();
                        ((api.java.lang.StringBuilder) o0).append(i1);
                        o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return o0;
                case 3:
                    o0 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }
}
