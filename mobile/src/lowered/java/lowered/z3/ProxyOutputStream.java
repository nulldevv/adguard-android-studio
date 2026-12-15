package lowered.z3;

/** ProxyOutputStream.kt (z3.e) */
public final class ProxyOutputStream {

    /** <init>(Ljava/io/OutputStream;)V */
    public static void initialize(Object self, Object os) throws Throwable {
        Object o0 = null;
        o0 = "os";
        api.kotlin.jvm.internal.Intrinsics.g(os, o0);
        ((api.java.io.FilterOutputStream) self).$init(os);
        return;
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
                        o0 = ((api.java.io.FilterOutputStream) self).out;
                        ((api.java.io.OutputStream) o0).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = caughtError;
                    ((api.z3.ProxyOutputStream) self).n(o0);
                case 3:
                    return;
            }
        }
    }

    /** f(I)V */
    public static void f(Object self, int arg1) throws Throwable {
        return;
    }

    /** flush()V */
    public static void flush(Object self) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.java.io.FilterOutputStream) self).out;
                        ((api.java.io.OutputStream) o0).flush();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = caughtError;
                    ((api.z3.ProxyOutputStream) self).n(o0);
                case 3:
                    return;
            }
        }
    }

    /** i(I)V */
    public static void i(Object self, int arg1) throws Throwable {
        int iA0 = 0;
        iA0 = 0;
        self = null;
        throw (Throwable) self;
    }

    /** n(Ljava/io/IOException;)V */
    public static void n(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "e";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        throw (Throwable) arg1;
    }

    /** write(I)V */
    public static void write(Object self, int idx) throws Throwable {
        Object o1 = null, oA1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                case 1:
                    try {
                        ((api.z3.ProxyOutputStream) self).i(i0);
                        o1 = ((api.java.io.FilterOutputStream) self).out;
                        ((api.java.io.OutputStream) o1).write(idx);
                        ((api.z3.ProxyOutputStream) self).f(i0);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    oA1 = caughtError;
                    ((api.z3.ProxyOutputStream) self).n(oA1);
                case 4:
                    return;
            }
        }
    }

    /** write([B)V */
    public static void write2(Object self, Object bts) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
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
                        ((api.z3.ProxyOutputStream) self).i(i0);
                        o1 = ((api.java.io.FilterOutputStream) self).out;
                        ((api.java.io.OutputStream) o1).write(bts);
                        ((api.z3.ProxyOutputStream) self).f(i0);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    ((api.z3.ProxyOutputStream) self).n(bts);
                case 7:
                    return;
            }
        }
    }

    /** write([BII)V */
    public static void write3(Object self, Object bts, int st, int end) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        ((api.z3.ProxyOutputStream) self).i(end);
                        o0 = ((api.java.io.FilterOutputStream) self).out;
                        ((api.java.io.OutputStream) o0).write(bts, st, end);
                        ((api.z3.ProxyOutputStream) self).f(end);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    bts = caughtError;
                    ((api.z3.ProxyOutputStream) self).n(bts);
                case 3:
                    return;
            }
        }
    }
}
