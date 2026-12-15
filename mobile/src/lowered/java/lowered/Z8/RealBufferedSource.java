package lowered.Z8;

/** RealBufferedSource.kt (Z8.n) */
public final class RealBufferedSource {
    /** LZ8/s; */
    public Object source;
    /** LZ8/b; */
    public Object bufferField;
    public boolean closed;

    /** <init>(LZ8/s;)V */
    public static void initialize(Object self, Object source) throws Throwable {
        Object o0 = null;
        o0 = "source";
        api.kotlin.jvm.internal.Intrinsics.g(source, o0);
        ((api.java.lang.Object) self).$init();
        ((api.Z8.RealBufferedSource) self).source = source;
        source = api.Z8.Buffer.$allocate();
        ((api.Z8.Buffer) source).$init();
        ((api.Z8.RealBufferedSource) self).bufferField = source;
        return;
    }

    /** D0()J */
    public static long D0(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        l0 = 8L;
        ((api.Z8.RealBufferedSource) self).L0(l0);
        o0 = ((api.Z8.RealBufferedSource) self).bufferField;
        l0 = ((api.Z8.Buffer) o0).D0();
        return l0;
    }

    /** G()LZ8/b; */
    public static Object getBuffer(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Z8.RealBufferedSource) self).bufferField;
        return o0;
    }

    /** G0(LZ8/e;)J */
    public static long G0(Object self, Object bytes) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = "bytes";
        api.kotlin.jvm.internal.Intrinsics.g(bytes, o0);
        l0 = 0L;
        l0 = ((api.Z8.RealBufferedSource) self).f(bytes, l0);
        return l0;
    }

    /** I()Z */
    public static int I(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        long l2 = 0L, l3 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.Z8.RealBufferedSource) self).closed;
                    i1 = 1;
                    i0 = i0 ^ i1;
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    o0 = ((api.Z8.RealBufferedSource) self).bufferField;
                    i0 = ((api.Z8.Buffer) o0).I();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.Z8.RealBufferedSource) self).source;
                    o2 = ((api.Z8.RealBufferedSource) self).bufferField;
                    l3 = 8192L;
                    l2 = ((api.Z8.Source) o0).t0(o2, l3);
                    l4 = -1L;
                    i0 = Long.compare(l2, l4);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    return i1;
                case 6:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "closed";
                    o1 = ((api.java.lang.Object) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** L0(J)V */
    public static void L0(Object self, long byteCount) throws Throwable {
        Object oA1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.Z8.RealBufferedSource) self).l(byteCount);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    oA1 = api.java.io.EOFException.$allocate();
                    ((api.java.io.EOFException) oA1).$init();
                    throw (Throwable) oA1;
            }
        }
    }

    /** W(LZ8/e;)J */
    public static long W(Object self, Object targetBytes) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = "targetBytes";
        api.kotlin.jvm.internal.Intrinsics.g(targetBytes, o0);
        l0 = 0L;
        l0 = ((api.Z8.RealBufferedSource) self).i(targetBytes, l0);
        return l0;
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.Z8.RealBufferedSource) self).closed;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    ((api.Z8.RealBufferedSource) self).closed = i0;
                    o0 = ((api.Z8.RealBufferedSource) self).source;
                    ((api.Z8.Source) o0).close();
                    o0 = ((api.Z8.RealBufferedSource) self).bufferField;
                    ((api.Z8.Buffer) o0).f();
                case 2:
                    return;
            }
        }
    }

    /** f(LZ8/e;J)J */
    public static long f(Object self, Object bytes, long fromIndex) throws Throwable {
        Object o0 = null, o4 = null, o5 = null, oA2 = null;
        int i0 = 0, i2 = 0, i4 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L, l6 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "bytes";
                    api.kotlin.jvm.internal.Intrinsics.g(bytes, o0);
                    i0 = ((api.Z8.RealBufferedSource) self).closed;
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 7; continue; }
                case 1:
                    o0 = ((api.Z8.RealBufferedSource) self).bufferField;
                    l0 = ((api.Z8.Buffer) o0).R(bytes, fromIndex);
                    l2 = -1L;
                    i4 = Long.compare(l0, l2);
                    if (i4 == 0) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    o0 = ((api.Z8.RealBufferedSource) self).bufferField;
                    l0 = ((api.Z8.Buffer) o0).getSize();
                    o4 = ((api.Z8.RealBufferedSource) self).source;
                    o5 = ((api.Z8.RealBufferedSource) self).bufferField;
                    l6 = 8192L;
                    l4 = ((api.Z8.Source) o4).t0(o5, l6);
                    i4 = Long.compare(l4, l2);
                    if (i4 != 0) { block = 6; continue; }
                case 4:
                    l0 = l2;
                case 5:
                    return l0;
                case 6:
                    i2 = ((api.Z8.ByteString) bytes).getSize();
                    l2 = (long) i2;
                    l0 = l0 - l2;
                    l2 = 1L;
                    l0 = l0 + l2;
                    fromIndex = api.java.lang.Math.max(fromIndex, l0);
                    block = 1; continue;
                case 7:
                    bytes = api.java.lang.IllegalStateException.$allocate();
                    oA2 = "closed";
                    oA2 = ((api.java.lang.Object) oA2).$toString();
                    ((api.java.lang.IllegalStateException) bytes).$init(oA2);
                    throw (Throwable) bytes;
            }
        }
    }

    /** i(LZ8/e;J)J */
    public static long i(Object self, Object targetBytes, long fromIndex) throws Throwable {
        Object o0 = null, o4 = null, o5 = null, oA2 = null;
        int i0 = 0, i4 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L, l6 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "targetBytes";
                    api.kotlin.jvm.internal.Intrinsics.g(targetBytes, o0);
                    i0 = ((api.Z8.RealBufferedSource) self).closed;
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 7; continue; }
                case 1:
                    o0 = ((api.Z8.RealBufferedSource) self).bufferField;
                    l0 = ((api.Z8.Buffer) o0).l0(targetBytes, fromIndex);
                    l2 = -1L;
                    i4 = Long.compare(l0, l2);
                    if (i4 == 0) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    o0 = ((api.Z8.RealBufferedSource) self).bufferField;
                    l0 = ((api.Z8.Buffer) o0).getSize();
                    o4 = ((api.Z8.RealBufferedSource) self).source;
                    o5 = ((api.Z8.RealBufferedSource) self).bufferField;
                    l6 = 8192L;
                    l4 = ((api.Z8.Source) o4).t0(o5, l6);
                    i4 = Long.compare(l4, l2);
                    if (i4 != 0) { block = 6; continue; }
                case 4:
                    l0 = l2;
                case 5:
                    return l0;
                case 6:
                    fromIndex = api.java.lang.Math.max(fromIndex, l0);
                    block = 1; continue;
                case 7:
                    targetBytes = api.java.lang.IllegalStateException.$allocate();
                    oA2 = "closed";
                    oA2 = ((api.java.lang.Object) oA2).$toString();
                    ((api.java.lang.IllegalStateException) targetBytes).$init(oA2);
                    throw (Throwable) targetBytes;
            }
        }
    }

    /** isOpen()Z */
    public static int isOpen(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.Z8.RealBufferedSource) self).closed;
        i0 = i0 ^ 1;
        return i0;
    }

    /** l(J)Z */
    public static int l(Object self, long arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L, l2 = 0L, l3 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = 0L;
                    i0 = Long.compare(arg1, l0);
                    if (i0 < 0) { block = 7; continue; }
                case 1:
                    i0 = ((api.Z8.RealBufferedSource) self).closed;
                    i1 = 1;
                    i0 = i0 ^ i1;
                    if (i0 == 0) { block = 6; continue; }
                case 2:
                    o0 = ((api.Z8.RealBufferedSource) self).bufferField;
                    l2 = ((api.Z8.Buffer) o0).getSize();
                    i0 = Long.compare(l2, arg1);
                    if (i0 >= 0) { block = 5; continue; }
                case 3:
                    o0 = ((api.Z8.RealBufferedSource) self).source;
                    o2 = ((api.Z8.RealBufferedSource) self).bufferField;
                    l3 = 8192L;
                    l2 = ((api.Z8.Source) o0).t0(o2, l3);
                    l4 = -1L;
                    i0 = Long.compare(l2, l4);
                    if (i0 != 0) { block = 2; continue; }
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    return i1;
                case 6:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    oA2 = "closed";
                    oA2 = ((api.java.lang.Object) oA2).$toString();
                    ((api.java.lang.IllegalStateException) oA1).$init(oA2);
                    throw (Throwable) oA1;
                case 7:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "byteCount < 0: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    oA1 = ((api.java.lang.StringBuilder) o0).$toString();
                    oA2 = api.java.lang.IllegalArgumentException.$allocate();
                    oA1 = ((api.java.lang.Object) oA1).$toString();
                    ((api.java.lang.IllegalArgumentException) oA2).$init(oA1);
                    throw (Throwable) oA2;
            }
        }
    }

    /** o()Ljava/io/InputStream; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.Z8.RealBufferedSource$a.$allocate();
        ((api.Z8.RealBufferedSource$a) o0).$init(self);
        return o0;
    }

    /** peek()LZ8/d; */
    public static Object peek(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.Z8.PeekSource.$allocate();
        ((api.Z8.PeekSource) o0).$init(self);
        o0 = api.Z8.g.b(o0);
        return o0;
    }

    /** r(J)Ljava/lang/String; */
    public static Object r(Object self, long byteCount) throws Throwable {
        Object o0 = null, oA1 = null;
        ((api.Z8.RealBufferedSource) self).L0(byteCount);
        o0 = ((api.Z8.RealBufferedSource) self).bufferField;
        oA1 = ((api.Z8.Buffer) o0).r(byteCount);
        return oA1;
    }

    /** r0()I */
    public static int r0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L;
        l0 = 4L;
        ((api.Z8.RealBufferedSource) self).L0(l0);
        o0 = ((api.Z8.RealBufferedSource) self).bufferField;
        i0 = ((api.Z8.Buffer) o0).r0();
        return i0;
    }

    /** read(Ljava/nio/ByteBuffer;)I */
    public static int read(Object self, Object sink) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "sink";
                    api.kotlin.jvm.internal.Intrinsics.g(sink, o0);
                    o0 = ((api.Z8.RealBufferedSource) self).bufferField;
                    l0 = ((api.Z8.Buffer) o0).getSize();
                    l2 = 0L;
                    i0 = Long.compare(l0, l2);
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.Z8.RealBufferedSource) self).source;
                    o1 = ((api.Z8.RealBufferedSource) self).bufferField;
                    l2 = 8192L;
                    l0 = ((api.Z8.Source) o0).t0(o1, l2);
                    l2 = -1L;
                    i0 = Long.compare(l0, l2);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    iA1 = -1;
                    return iA1;
                case 3:
                    o0 = ((api.Z8.RealBufferedSource) self).bufferField;
                    iA1 = ((api.Z8.Buffer) o0).read(sink);
                    return iA1;
            }
        }
    }

    /** readByte()B */
    public static int readByte(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L;
        l0 = 1L;
        ((api.Z8.RealBufferedSource) self).L0(l0);
        o0 = ((api.Z8.RealBufferedSource) self).bufferField;
        i0 = ((api.Z8.Buffer) o0).readByte();
        return i0;
    }

    /** skip(J)V */
    public static void skip(Object self, long byteCount) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null, oA2 = null;
        int i0 = 0, i2 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.Z8.RealBufferedSource) self).closed;
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 8; continue; }
                case 1:
                    l0 = 0L;
                    i2 = Long.compare(byteCount, l0);
                    if (i2 <= 0) { block = 7; continue; }
                case 2:
                    o2 = ((api.Z8.RealBufferedSource) self).bufferField;
                    l2 = ((api.Z8.Buffer) o2).getSize();
                    i0 = Long.compare(l2, l0);
                    if (i0 != 0) { block = 6; continue; }
                case 3:
                    o0 = ((api.Z8.RealBufferedSource) self).source;
                    o1 = ((api.Z8.RealBufferedSource) self).bufferField;
                    l2 = 8192L;
                    l0 = ((api.Z8.Source) o0).t0(o1, l2);
                    l2 = -1L;
                    i0 = Long.compare(l0, l2);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    oA1 = api.java.io.EOFException.$allocate();
                    ((api.java.io.EOFException) oA1).$init();
                    throw (Throwable) oA1;
                case 6:
                    o0 = ((api.Z8.RealBufferedSource) self).bufferField;
                    l0 = ((api.Z8.Buffer) o0).getSize();
                    l0 = api.java.lang.Math.min(byteCount, l0);
                    o2 = ((api.Z8.RealBufferedSource) self).bufferField;
                    ((api.Z8.Buffer) o2).skip(l0);
                    byteCount = byteCount - l0;
                    block = 1; continue;
                case 7:
                    return;
                case 8:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    oA2 = "closed";
                    oA2 = ((api.java.lang.Object) oA2).$toString();
                    ((api.java.lang.IllegalStateException) oA1).$init(oA2);
                    throw (Throwable) oA1;
            }
        }
    }

    /** t()LZ8/b; */
    public static Object t(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Z8.RealBufferedSource) self).bufferField;
        return o0;
    }

    /** t0(LZ8/b;J)J */
    public static long t0(Object self, Object sink, long arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i0 = 0, i2 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "sink";
                    api.kotlin.jvm.internal.Intrinsics.g(sink, o0);
                    l0 = 0L;
                    i2 = Long.compare(arg2, l0);
                    if (i2 < 0) { block = 8; continue; }
                case 1:
                    i2 = ((api.Z8.RealBufferedSource) self).closed;
                    i2 = i2 ^ 1;
                    if (i2 == 0) { block = 7; continue; }
                case 2:
                    o2 = ((api.Z8.RealBufferedSource) self).bufferField;
                    l2 = ((api.Z8.Buffer) o2).getSize();
                    i0 = Long.compare(l2, l0);
                    if (i0 != 0) { block = 5; continue; }
                case 3:
                    o0 = ((api.Z8.RealBufferedSource) self).source;
                    o1 = ((api.Z8.RealBufferedSource) self).bufferField;
                    l2 = 8192L;
                    l0 = ((api.Z8.Source) o0).t0(o1, l2);
                    l2 = -1L;
                    i0 = Long.compare(l0, l2);
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o0 = ((api.Z8.RealBufferedSource) self).bufferField;
                    l0 = ((api.Z8.Buffer) o0).getSize();
                    arg2 = api.java.lang.Math.min(arg2, l0);
                    o0 = ((api.Z8.RealBufferedSource) self).bufferField;
                    l2 = ((api.Z8.Buffer) o0).t0(sink, arg2);
                case 6:
                    return l2;
                case 7:
                    sink = api.java.lang.IllegalStateException.$allocate();
                    oA2 = "closed";
                    oA2 = ((api.java.lang.Object) oA2).$toString();
                    ((api.java.lang.IllegalStateException) sink).$init(oA2);
                    throw (Throwable) sink;
                case 8:
                    sink = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) sink).$init();
                    o0 = "byteCount < 0: ";
                    ((api.java.lang.StringBuilder) sink).append(o0);
                    ((api.java.lang.StringBuilder) sink).append(arg2);
                    sink = ((api.java.lang.StringBuilder) sink).$toString();
                    oA2 = api.java.lang.IllegalArgumentException.$allocate();
                    sink = ((api.java.lang.Object) sink).$toString();
                    ((api.java.lang.IllegalArgumentException) oA2).$init(sink);
                    throw (Throwable) oA2;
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
        o1 = ((api.Z8.RealBufferedSource) self).source;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        i1 = 41;
        ((api.java.lang.StringBuilder) o0).append$3(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** u(J)LZ8/e; */
    public static Object u(Object self, long byteCount) throws Throwable {
        Object o0 = null, oA1 = null;
        ((api.Z8.RealBufferedSource) self).L0(byteCount);
        o0 = ((api.Z8.RealBufferedSource) self).bufferField;
        oA1 = ((api.Z8.Buffer) o0).u(byteCount);
        return oA1;
    }

    /** y(LZ8/j;)I */
    public static int y(Object self, Object options) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        long l2 = 0L, l4 = 0L, l6 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "options";
                    api.kotlin.jvm.internal.Intrinsics.g(options, o0);
                    i0 = ((api.Z8.RealBufferedSource) self).closed;
                    i1 = 1;
                    i0 = i0 ^ i1;
                    if (i0 == 0) { block = 8; continue; }
                case 1:
                    o0 = ((api.Z8.RealBufferedSource) self).bufferField;
                    i0 = api.a9.Buffer.c(o0, options, i1);
                    i2 = -2;
                    i3 = -1;
                    if (i0 == i2) { block = 5; continue; }
                case 2:
                    if (i0 == i3) { block = 4; continue; }
                case 3:
                    options = ((api.Z8.Options) options).getByteStrings();
                    options = ((Object[]) options)[i0];
                    iA1 = ((api.Z8.ByteString) options).getSize();
                    o1 = ((api.Z8.RealBufferedSource) self).bufferField;
                    l2 = (long) iA1;
                    ((api.Z8.Buffer) o1).skip(l2);
                    block = 7; continue;
                case 4:
                    i0 = i3;
                    block = 7; continue;
                case 5:
                    o0 = ((api.Z8.RealBufferedSource) self).source;
                    o2 = ((api.Z8.RealBufferedSource) self).bufferField;
                    l4 = 8192L;
                    l4 = ((api.Z8.Source) o0).t0(o2, l4);
                    l6 = -1L;
                    i0 = Long.compare(l4, l6);
                    if (i0 != 0) { block = 1; continue; }
                case 6:
                    block = 4; continue;
                case 7:
                    return i0;
                case 8:
                    options = api.java.lang.IllegalStateException.$allocate();
                    o0 = "closed";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalStateException) options).$init(o0);
                    throw (Throwable) options;
            }
        }
    }
}
