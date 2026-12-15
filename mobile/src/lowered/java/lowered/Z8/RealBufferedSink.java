package lowered.Z8;

/** RealBufferedSink.kt (Z8.m) */
public final class RealBufferedSink {
    /** LZ8/r; */
    public Object sink;
    /** LZ8/b; */
    public Object bufferField;
    public boolean closed;

    /** <init>(LZ8/r;)V */
    public static void initialize(Object self, Object sink) throws Throwable {
        Object o0 = null;
        o0 = "sink";
        api.kotlin.jvm.internal.Intrinsics.g(sink, o0);
        ((api.java.lang.Object) self).$init();
        ((api.Z8.RealBufferedSink) self).sink = sink;
        sink = api.Z8.Buffer.$allocate();
        ((api.Z8.Buffer) sink).$init();
        ((api.Z8.RealBufferedSink) self).bufferField = sink;
        return;
    }

    /** A0(LZ8/s;)J */
    public static long A0(Object self, Object source) throws Throwable {
        Object o0 = null, o2 = null;
        int i4 = 0;
        long l0 = 0L, l2 = 0L, l3 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "source";
                    api.kotlin.jvm.internal.Intrinsics.g(source, o0);
                    l0 = 0L;
                case 1:
                    o2 = ((api.Z8.RealBufferedSink) self).bufferField;
                    l3 = 8192L;
                    l2 = ((api.Z8.Source) source).t0(o2, l3);
                    l4 = -1L;
                    i4 = Long.compare(l2, l4);
                    if (i4 == 0) { block = 3; continue; }
                case 2:
                    l0 = l0 + l2;
                    ((api.Z8.RealBufferedSink) self).f();
                    block = 1; continue;
                case 3:
                    return l0;
            }
        }
    }

    /** C(J)LZ8/c; */
    public static Object C(Object self, long arg1) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.Z8.RealBufferedSink) self).closed;
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.Z8.RealBufferedSink) self).bufferField;
                    ((api.Z8.Buffer) o0).g1(arg1);
                    oA1 = ((api.Z8.RealBufferedSink) self).f();
                    return oA1;
                case 2:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    oA2 = "closed";
                    oA2 = ((api.java.lang.Object) oA2).$toString();
                    ((api.java.lang.IllegalStateException) oA1).$init(oA2);
                    throw (Throwable) oA1;
            }
        }
    }

    /** H(I)LZ8/c; */
    public static Object H(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.Z8.RealBufferedSink) self).closed;
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.Z8.RealBufferedSink) self).bufferField;
                    ((api.Z8.Buffer) o0).e1(arg1);
                    oA1 = ((api.Z8.RealBufferedSink) self).f();
                    return oA1;
                case 2:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "closed";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalStateException) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** J(I)LZ8/c; */
    public static Object J(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.Z8.RealBufferedSink) self).closed;
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.Z8.RealBufferedSink) self).bufferField;
                    ((api.Z8.Buffer) o0).c1(arg1);
                    oA1 = ((api.Z8.RealBufferedSink) self).f();
                    return oA1;
                case 2:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "closed";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalStateException) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** K0(LZ8/e;)LZ8/c; */
    public static Object K0(Object self, Object byteString) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "byteString";
                    api.kotlin.jvm.internal.Intrinsics.g(byteString, o0);
                    i0 = ((api.Z8.RealBufferedSink) self).closed;
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.Z8.RealBufferedSink) self).bufferField;
                    ((api.Z8.Buffer) o0).Z0(byteString);
                    byteString = ((api.Z8.RealBufferedSink) self).f();
                    return byteString;
                case 2:
                    byteString = api.java.lang.IllegalStateException.$allocate();
                    o0 = "closed";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalStateException) byteString).$init(o0);
                    throw (Throwable) byteString;
            }
        }
    }

    /** b0(Ljava/lang/String;)LZ8/c; */
    public static Object b0(Object self, Object string) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "string";
                    api.kotlin.jvm.internal.Intrinsics.g(string, o0);
                    i0 = ((api.Z8.RealBufferedSink) self).closed;
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.Z8.RealBufferedSink) self).bufferField;
                    ((api.Z8.Buffer) o0).h1(string);
                    string = ((api.Z8.RealBufferedSink) self).f();
                    return string;
                case 2:
                    string = api.java.lang.IllegalStateException.$allocate();
                    o0 = "closed";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalStateException) string).$init(o0);
                    throw (Throwable) string;
            }
        }
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L, l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.Z8.RealBufferedSink) self).closed;
                    if (i0 != 0) { block = 13; continue; }
                case 1:
                    try {
                        o0 = ((api.Z8.RealBufferedSink) self).bufferField;
                        l0 = ((api.Z8.Buffer) o0).getSize();
                        l2 = 0L;
                        i0 = Long.compare(l0, l2);
                        if (i0 <= 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o0 = ((api.Z8.RealBufferedSink) self).sink;
                        o1 = ((api.Z8.RealBufferedSink) self).bufferField;
                        l2 = ((api.Z8.Buffer) o1).getSize();
                        ((api.Z8.Sink) o0).j0(o1, l2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = caughtError;
                    block = 6; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                case 6:
                    try {
                        o1 = ((api.Z8.RealBufferedSink) self).sink;
                        ((api.Z8.Sink) o1).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    block = 10; continue;
                case 8:
                    o1 = caughtError;
                    if (o0 != null) { block = 10; continue; }
                case 9:
                    o0 = o1;
                case 10:
                    i1 = 1;
                    ((api.Z8.RealBufferedSink) self).closed = i1;
                    if (o0 != null) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    throw (Throwable) o0;
                case 13:
                    return;
            }
        }
    }

    /** f()LZ8/c; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.Z8.RealBufferedSink) self).closed;
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.Z8.RealBufferedSink) self).bufferField;
                    l0 = ((api.Z8.Buffer) o0).n();
                    l2 = 0L;
                    i2 = Long.compare(l0, l2);
                    if (i2 <= 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.Z8.RealBufferedSink) self).sink;
                    o3 = ((api.Z8.RealBufferedSink) self).bufferField;
                    ((api.Z8.Sink) o2).j0(o3, l0);
                case 3:
                    return self;
                case 4:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "closed";
                    o1 = ((api.java.lang.Object) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** flush()V */
    public static void flush(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.Z8.RealBufferedSink) self).closed;
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.Z8.RealBufferedSink) self).bufferField;
                    l0 = ((api.Z8.Buffer) o0).getSize();
                    l2 = 0L;
                    i0 = Long.compare(l0, l2);
                    if (i0 <= 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.Z8.RealBufferedSink) self).sink;
                    o1 = ((api.Z8.RealBufferedSink) self).bufferField;
                    l2 = ((api.Z8.Buffer) o1).getSize();
                    ((api.Z8.Sink) o0).j0(o1, l2);
                case 3:
                    o0 = ((api.Z8.RealBufferedSink) self).sink;
                    ((api.Z8.Sink) o0).flush();
                    return;
                case 4:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "closed";
                    o1 = ((api.java.lang.Object) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** i0(Ljava/lang/String;II)LZ8/c; */
    public static Object i0(Object self, Object string, int beginIndex, int endIndex) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "string";
                    api.kotlin.jvm.internal.Intrinsics.g(string, o0);
                    i0 = ((api.Z8.RealBufferedSink) self).closed;
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.Z8.RealBufferedSink) self).bufferField;
                    ((api.Z8.Buffer) o0).i1(string, beginIndex, endIndex);
                    string = ((api.Z8.RealBufferedSink) self).f();
                    return string;
                case 2:
                    string = api.java.lang.IllegalStateException.$allocate();
                    oA2 = "closed";
                    oA2 = ((api.java.lang.Object) oA2).$toString();
                    ((api.java.lang.IllegalStateException) string).$init(oA2);
                    throw (Throwable) string;
            }
        }
    }

    /** isOpen()Z */
    public static int isOpen(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.Z8.RealBufferedSink) self).closed;
        i0 = i0 ^ 1;
        return i0;
    }

    /** j0(LZ8/b;J)V */
    public static void j0(Object self, Object source, long byteCount) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "source";
                    api.kotlin.jvm.internal.Intrinsics.g(source, o0);
                    i0 = ((api.Z8.RealBufferedSink) self).closed;
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.Z8.RealBufferedSink) self).bufferField;
                    ((api.Z8.Buffer) o0).j0(source, byteCount);
                    ((api.Z8.RealBufferedSink) self).f();
                    return;
                case 2:
                    source = api.java.lang.IllegalStateException.$allocate();
                    oA2 = "closed";
                    oA2 = ((api.java.lang.Object) oA2).$toString();
                    ((api.java.lang.IllegalStateException) source).$init(oA2);
                    throw (Throwable) source;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "buffer(";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.Z8.RealBufferedSink) self).sink;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        i1 = 41;
        ((api.java.lang.StringBuilder) o0).append$3(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** w()LZ8/c; */
    public static Object w(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.Z8.RealBufferedSink) self).closed;
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.Z8.RealBufferedSink) self).bufferField;
                    l0 = ((api.Z8.Buffer) o0).getSize();
                    l2 = 0L;
                    i2 = Long.compare(l0, l2);
                    if (i2 <= 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.Z8.RealBufferedSink) self).sink;
                    o3 = ((api.Z8.RealBufferedSink) self).bufferField;
                    ((api.Z8.Sink) o2).j0(o3, l0);
                case 3:
                    return self;
                case 4:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "closed";
                    o1 = ((api.java.lang.Object) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** write(Ljava/nio/ByteBuffer;)I */
    public static int write(Object self, Object source) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "source";
                    api.kotlin.jvm.internal.Intrinsics.g(source, o0);
                    i0 = ((api.Z8.RealBufferedSink) self).closed;
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.Z8.RealBufferedSink) self).bufferField;
                    iA1 = ((api.Z8.Buffer) o0).write(source);
                    ((api.Z8.RealBufferedSink) self).f();
                    return iA1;
                case 2:
                    source = api.java.lang.IllegalStateException.$allocate();
                    o0 = "closed";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalStateException) source).$init(o0);
                    throw (Throwable) source;
            }
        }
    }
}
