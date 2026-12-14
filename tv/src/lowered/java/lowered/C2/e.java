package lowered.C2;

/** C2.e */
public final class e {

    /** <init>(Ljava/io/OutputStream;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "os";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.java.io.FilterOutputStream) self).$init(arg1);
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
                    ((api.C2.e) self).m(o0);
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
                    ((api.C2.e) self).m(o0);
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

    /** m(Ljava/io/IOException;)V */
    public static void m(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "e";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        throw (Throwable) arg1;
    }

    /** write(I)V */
    public static void write(Object self, int arg1) throws Throwable {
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
                        ((api.C2.e) self).i(i0);
                        o1 = ((api.java.io.FilterOutputStream) self).out;
                        ((api.java.io.OutputStream) o1).write(arg1);
                        ((api.C2.e) self).f(i0);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    oA1 = caughtError;
                    ((api.C2.e) self).m(oA1);
                case 4:
                    return;
            }
        }
    }

    /** write([B)V */
    public static void write$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    try {
                        i0 = java.lang.reflect.Array.getLength(arg1);
                        block = 4; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        arg1 = caughtError;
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
                        ((api.C2.e) self).i(i0);
                        o1 = ((api.java.io.FilterOutputStream) self).out;
                        ((api.java.io.OutputStream) o1).write(arg1);
                        ((api.C2.e) self).f(i0);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    ((api.C2.e) self).m(arg1);
                case 7:
                    return;
            }
        }
    }

    /** write([BII)V */
    public static void write$3(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        ((api.C2.e) self).i(arg3);
                        o0 = ((api.java.io.FilterOutputStream) self).out;
                        ((api.java.io.OutputStream) o0).write(arg1, arg2, arg3);
                        ((api.C2.e) self).f(arg3);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    arg1 = caughtError;
                    ((api.C2.e) self).m(arg1);
                case 3:
                    return;
            }
        }
    }
}
