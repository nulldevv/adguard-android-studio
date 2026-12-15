package lowered.com.fasterxml.jackson.core.io;

/** MergedStream.java (com.fasterxml.jackson.core.io.MergedStream) */
public final class MergedStream {
    /** [B */
    public byte[] _b;
    /** Lcom/fasterxml/jackson/core/io/IOContext; */
    public Object _ctxt;
    public int _end;
    /** Ljava/io/InputStream; */
    public Object _in;
    public int _ptr;

    /** <init>(Lcom/fasterxml/jackson/core/io/IOContext;Ljava/io/InputStream;[BII)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, int arg4, int arg5) throws Throwable {
        ((api.java.io.InputStream) self).$init();
        ((api.com.fasterxml.jackson.core.io.MergedStream) self)._ctxt = arg1;
        ((api.com.fasterxml.jackson.core.io.MergedStream) self)._in = arg2;
        ((api.com.fasterxml.jackson.core.io.MergedStream) self)._b = arg3;
        ((api.com.fasterxml.jackson.core.io.MergedStream) self)._ptr = arg4;
        ((api.com.fasterxml.jackson.core.io.MergedStream) self)._end = arg5;
        return;
    }

    /** _free()V */
    public static void _free(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.io.MergedStream) self)._b;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    ((api.com.fasterxml.jackson.core.io.MergedStream) self)._b = o1;
                    o1 = ((api.com.fasterxml.jackson.core.io.MergedStream) self)._ctxt;
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    ((api.com.fasterxml.jackson.core.io.IOContext) o1).releaseReadIOBuffer(o0);
                case 3:
                    return;
            }
        }
    }

    /** available()I */
    public static int available(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.io.MergedStream) self)._b;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.core.io.MergedStream) self)._end;
                    i1 = ((api.com.fasterxml.jackson.core.io.MergedStream) self)._ptr;
                    i0 = i0 - i1;
                    return i0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.io.MergedStream) self)._in;
                    i0 = ((api.java.io.InputStream) o0).available();
                    return i0;
            }
        }
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.fasterxml.jackson.core.io.MergedStream) self)._free();
        o0 = ((api.com.fasterxml.jackson.core.io.MergedStream) self)._in;
        ((api.java.io.InputStream) o0).close();
        return;
    }

    /** mark(I)V */
    public static void mark(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.io.MergedStream) self)._b;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.io.MergedStream) self)._in;
                    ((api.java.io.InputStream) o0).mark(arg1);
                case 2:
                    return;
            }
        }
    }

    /** markSupported()Z */
    public static int markSupported(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.io.MergedStream) self)._b;
                    if (o0 != null) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.io.MergedStream) self)._in;
                    i0 = ((api.java.io.InputStream) o0).markSupported();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** read()I */
    public static int read(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.io.MergedStream) self)._b;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i1 = ((api.com.fasterxml.jackson.core.io.MergedStream) self)._ptr;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.io.MergedStream) self)._ptr = i2;
                    i0 = ((byte[]) o0)[i1];
                    i0 = i0 & 255;
                    i1 = ((api.com.fasterxml.jackson.core.io.MergedStream) self)._end;
                    if (i2 < i1) { block = 3; continue; }
                case 2:
                    ((api.com.fasterxml.jackson.core.io.MergedStream) self)._free();
                case 3:
                    return i0;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.core.io.MergedStream) self)._in;
                    i0 = ((api.java.io.InputStream) o0).read();
                    return i0;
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
        iA1 = ((api.com.fasterxml.jackson.core.io.MergedStream) self).read(arg1, i1, i0);
        return iA1;
    }

    /** read([BII)I */
    public static int read$3(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.io.MergedStream) self)._b;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    i1 = ((api.com.fasterxml.jackson.core.io.MergedStream) self)._end;
                    i2 = ((api.com.fasterxml.jackson.core.io.MergedStream) self)._ptr;
                    i1 = i1 - i2;
                    if (arg3 <= i1) { block = 3; continue; }
                case 2:
                    arg3 = i1;
                case 3:
                    api.java.lang.System.arraycopy(o0, i2, arg1, arg2, arg3);
                    iA1 = ((api.com.fasterxml.jackson.core.io.MergedStream) self)._ptr;
                    iA1 = iA1 + arg3;
                    ((api.com.fasterxml.jackson.core.io.MergedStream) self)._ptr = iA1;
                    arg2 = ((api.com.fasterxml.jackson.core.io.MergedStream) self)._end;
                    if (iA1 < arg2) { block = 5; continue; }
                case 4:
                    ((api.com.fasterxml.jackson.core.io.MergedStream) self)._free();
                case 5:
                    return arg3;
                case 6:
                    o0 = ((api.com.fasterxml.jackson.core.io.MergedStream) self)._in;
                    iA1 = ((api.java.io.InputStream) o0).read(arg1, arg2, arg3);
                    return iA1;
            }
        }
    }

    /** reset()V */
    public static void reset(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.io.MergedStream) self)._b;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.io.MergedStream) self)._in;
                    ((api.java.io.InputStream) o0).reset();
                case 2:
                    return;
            }
        }
    }

    /** skip(J)J */
    public static long skip(Object self, long arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i3 = 0;
        long l1 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.io.MergedStream) self)._b;
                    l1 = 0L;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.core.io.MergedStream) self)._end;
                    i3 = ((api.com.fasterxml.jackson.core.io.MergedStream) self)._ptr;
                    i0 = i0 - i3;
                    l4 = (long) i0;
                    i0 = Long.compare(l4, arg1);
                    if (i0 <= 0) { block = 3; continue; }
                case 2:
                    i0 = (int) arg1;
                    i3 = i3 + i0;
                    ((api.com.fasterxml.jackson.core.io.MergedStream) self)._ptr = i3;
                    return arg1;
                case 3:
                    ((api.com.fasterxml.jackson.core.io.MergedStream) self)._free();
                    arg1 = arg1 - l4;
                    block = 5; continue;
                case 4:
                    l4 = l1;
                case 5:
                    i0 = Long.compare(arg1, l1);
                    if (i0 <= 0) { block = 7; continue; }
                case 6:
                    o0 = ((api.com.fasterxml.jackson.core.io.MergedStream) self)._in;
                    arg1 = ((api.java.io.InputStream) o0).skip(arg1);
                    l4 = l4 + arg1;
                case 7:
                    return l4;
            }
        }
    }
}
