package lowered.C2;

/** ProxyInputStream.kt (C2.d) */
public abstract class ProxyInputStream {

    /** f(I)V */
    public abstract void f(int arg1);

    /** <init>(Ljava/io/InputStream;)V */
    public static void initialize(Object self, Object ins) throws Throwable {
        Object o0 = null;
        o0 = "ins";
        api.kotlin.jvm.internal.Intrinsics.f(ins, o0);
        ((api.java.io.FilterInputStream) self).$init(ins);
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
                    try {
                        i0 = ((api.java.io.FilterInputStream) self).$parent$available();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return i0;
                case 2:
                    o0 = caughtError;
                    ((api.C2.ProxyInputStream) self).m(o0);
                    i0 = 0;
                    o0 = null;
                    return i0;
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
                    try {
                        o0 = ((api.java.io.FilterInputStream) self).in;
                        ((api.java.io.InputStream) o0).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = caughtError;
                    ((api.C2.ProxyInputStream) self).m(o0);
                case 3:
                    return;
            }
        }
    }

    /** i(I)V */
    public static void i(Object self, int arg1) throws Throwable {
        return;
    }

    /** m(Ljava/io/IOException;)V */
    public static void m(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "e";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        throw (Throwable) arg1;
    }

    /** mark(I)V */
    public static void mark(Object self, int readlimit) throws Throwable {
        Object o0 = null, oA1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.java.io.FilterInputStream) self).in;
                        ((api.java.io.InputStream) o0).mark(readlimit);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return;
                case 3:
                    oA1 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) oA1;
            }
        }
    }

    /** markSupported()Z */
    public static int markSupported(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.java.io.FilterInputStream) self).in;
        i0 = ((api.java.io.InputStream) o0).markSupported();
        return i0;
    }

    /** read()I */
    public static int read(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    i1 = -1;
                case 1:
                    try {
                        ((api.C2.ProxyInputStream) self).i(i0);
                        o2 = ((api.java.io.FilterInputStream) self).in;
                        i2 = ((api.java.io.InputStream) o2).read();
                        if (i2 == i1) { block = 3; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        block = 4; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        i0 = i1;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        ((api.C2.ProxyInputStream) self).f(i0);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    return i2;
                case 6:
                    o0 = caughtError;
                    ((api.C2.ProxyInputStream) self).m(o0);
                    return i1;
            }
        }
    }

    /** read([B)I */
    public static int read2(Object self, Object bts) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (bts == null) { block = 3; continue; }
                case 1:
                    try {
                        i0 = java.lang.reflect.Array.getLength(bts);
                        block = 4; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        bts = caughtError;
                        block = 6; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    try {
                        i0 = 0;
                        o0 = null;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 4:
                    try {
                        ((api.C2.ProxyInputStream) self).i(i0);
                        o0 = ((api.java.io.FilterInputStream) self).in;
                        iA1 = ((api.java.io.InputStream) o0).read(bts);
                        ((api.C2.ProxyInputStream) self).f(iA1);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 5:
                    return iA1;
                case 6:
                    ((api.C2.ProxyInputStream) self).m(bts);
                    iA1 = -1;
                    return iA1;
            }
        }
    }

    /** read([BII)I */
    public static int read3(Object self, Object bts, int off, int len) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        ((api.C2.ProxyInputStream) self).i(len);
                        o0 = ((api.java.io.FilterInputStream) self).in;
                        iA1 = ((api.java.io.InputStream) o0).read(bts, off, len);
                        ((api.C2.ProxyInputStream) self).f(iA1);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return iA1;
                case 2:
                    bts = caughtError;
                    ((api.C2.ProxyInputStream) self).m(bts);
                    iA1 = -1;
                    return iA1;
            }
        }
    }

    /** reset()V */
    public static void reset(Object self) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.java.io.FilterInputStream) self).in;
                        ((api.java.io.InputStream) o0).reset();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 6; continue;
                case 3:
                    o0 = caughtError;
                    block = 7; continue;
                case 4:
                    o0 = caughtError;
                case 5:
                    try {
                        ((api.C2.ProxyInputStream) self).m(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    bridge.Runtime.unlock(self);
                    return;
                case 7:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** skip(J)J */
    public static long skip(Object self, long ln) throws Throwable {
        Object o0 = null, oA1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.java.io.FilterInputStream) self).in;
                        ln = ((api.java.io.InputStream) o0).skip(ln);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return ln;
                case 2:
                    oA1 = caughtError;
                    ((api.C2.ProxyInputStream) self).m(oA1);
                    ln = 0L;
                    return ln;
            }
        }
    }
}
