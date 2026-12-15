package lowered.Z8;

/** Buffer.kt (Z8.b) */
public final class Buffer {
    /** LZ8/o; */
    public Object head;
    public long size;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** A0(LZ8/s;)J */
    public static long A0(Object self, Object source) throws Throwable {
        Object o0 = null;
        int i4 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "source";
                    api.kotlin.jvm.internal.Intrinsics.g(source, o0);
                    l0 = 0L;
                case 1:
                    l2 = 8192L;
                    l2 = ((api.Z8.Source) source).t0(self, l2);
                    l4 = -1L;
                    i4 = Long.compare(l2, l4);
                    if (i4 == 0) { block = 3; continue; }
                case 2:
                    l0 = l0 + l2;
                    block = 1; continue;
                case 3:
                    return l0;
            }
        }
    }

    /** C(J)LZ8/c; */
    public static Object C(Object self, long arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.Z8.Buffer) self).g1(arg1);
        return oA1;
    }

    /** D()LZ8/b; */
    public static Object D(Object self) throws Throwable {
        return self;
    }

    /** D0()J */
    public static long D0(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.Z8.Buffer) self).R0();
        l0 = api.Z8.Util.f(l0);
        return l0;
    }

    /** E0(J)[B */
    public static Object E0(Object self, long arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA2 = null;
        int i0 = 0, iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = 0L;
                    i0 = Long.compare(arg1, l0);
                    if (i0 < 0) { block = 5; continue; }
                case 1:
                    l0 = 2147483647L;
                    i0 = Long.compare(arg1, l0);
                    if (i0 > 0) { block = 5; continue; }
                case 2:
                    l0 = ((api.Z8.Buffer) self).getSize();
                    i0 = Long.compare(l0, arg1);
                    if (i0 < 0) { block = 4; continue; }
                case 3:
                    iA1 = (int) arg1;
                    oA1 = new byte[iA1];
                    ((api.Z8.Buffer) self).P0(oA1);
                    return oA1;
                case 4:
                    oA1 = api.java.io.EOFException.$allocate();
                    ((api.java.io.EOFException) oA1).$init();
                    throw (Throwable) oA1;
                case 5:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "byteCount: ";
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

    /** G()LZ8/b; */
    public static Object getBuffer(Object self) throws Throwable {
        return self;
    }

    /** G0(LZ8/e;)J */
    public static long G0(Object self, Object bytes) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = "bytes";
        api.kotlin.jvm.internal.Intrinsics.g(bytes, o0);
        l0 = 0L;
        l0 = ((api.Z8.Buffer) self).R(bytes, l0);
        return l0;
    }

    /** H(I)LZ8/c; */
    public static Object H(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.Z8.Buffer) self).e1(arg1);
        return oA1;
    }

    /** I()Z */
    public static int I(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.Z8.Buffer) self).size;
                    l2 = 0L;
                    i0 = Long.compare(l0, l2);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** I0()LZ8/e; */
    public static Object I0(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        l0 = ((api.Z8.Buffer) self).getSize();
        o0 = ((api.Z8.Buffer) self).u(l0);
        return o0;
    }

    /** J(I)LZ8/c; */
    public static Object J(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.Z8.Buffer) self).c1(arg1);
        return oA1;
    }

    /** K(J)B */
    public static int K(Object self, long pos) throws Throwable {
        Object o0 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L, l3 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.Z8.Buffer) self).getSize();
                    l4 = 1L;
                    l2 = pos;
                    api.Z8.Util.b(l0, l2, l4);
                    o0 = ((api.Z8.Buffer) self).head;
                    if (o0 == null) { block = 11; continue; }
                case 1:
                    l1 = ((api.Z8.Buffer) self).getSize();
                    l1 = l1 - pos;
                    i1 = Long.compare(l1, pos);
                    if (i1 >= 0) { block = 6; continue; }
                case 2:
                    l1 = ((api.Z8.Buffer) self).getSize();
                case 3:
                    i3 = Long.compare(l1, pos);
                    if (i3 <= 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.Z8.Segment) o0).g;
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    i3 = ((api.Z8.Segment) o0).c;
                    i4 = ((api.Z8.Segment) o0).b;
                    i3 = i3 - i4;
                    l3 = (long) i3;
                    l1 = l1 - l3;
                    block = 3; continue;
                case 5:
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    o3 = ((api.Z8.Segment) o0).a;
                    i0 = ((api.Z8.Segment) o0).b;
                    l4 = (long) i0;
                    l4 = l4 + pos;
                    l4 = l4 - l1;
                    iA1 = (int) l4;
                    iA1 = ((byte[]) o3)[iA1];
                    block = 10; continue;
                case 6:
                    l1 = 0L;
                case 7:
                    i3 = ((api.Z8.Segment) o0).c;
                    i4 = ((api.Z8.Segment) o0).b;
                    i3 = i3 - i4;
                    l3 = (long) i3;
                    l3 = l3 + l1;
                    i5 = Long.compare(l3, pos);
                    if (i5 > 0) { block = 9; continue; }
                case 8:
                    o0 = ((api.Z8.Segment) o0).f;
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    l1 = l3;
                    block = 7; continue;
                case 9:
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    o3 = ((api.Z8.Segment) o0).a;
                    i0 = ((api.Z8.Segment) o0).b;
                    l4 = (long) i0;
                    l4 = l4 + pos;
                    l4 = l4 - l1;
                    iA1 = (int) l4;
                    iA1 = ((byte[]) o3)[iA1];
                case 10:
                    return iA1;
                case 11:
                    iA1 = 0;
                    oA1 = null;
                    api.kotlin.jvm.internal.Intrinsics.d(oA1);
                    throw (Throwable) oA1;
            }
        }
    }

    /** K0(LZ8/e;)LZ8/c; */
    public static Object K0(Object self, Object arg1) throws Throwable {
        arg1 = ((api.Z8.Buffer) self).Z0(arg1);
        return arg1;
    }

    /** L0(J)V */
    public static void L0(Object self, long byteCount) throws Throwable {
        Object oA1 = null;
        int iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.Z8.Buffer) self).size;
                    iA1 = Long.compare(l0, byteCount);
                    if (iA1 < 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    oA1 = api.java.io.EOFException.$allocate();
                    ((api.java.io.EOFException) oA1).$init();
                    throw (Throwable) oA1;
            }
        }
    }

    /** P0([B)V */
    public static void P0(Object self, Object sink) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "sink";
                    api.kotlin.jvm.internal.Intrinsics.g(sink, o0);
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = java.lang.reflect.Array.getLength(sink);
                    if (i0 >= i1) { block = 5; continue; }
                case 2:
                    i1 = java.lang.reflect.Array.getLength(sink);
                    i1 = i1 - i0;
                    i1 = ((api.Z8.Buffer) self).read(sink, i0, i1);
                    i2 = -1;
                    if (i1 == i2) { block = 4; continue; }
                case 3:
                    i0 = i0 + i1;
                    block = 1; continue;
                case 4:
                    sink = api.java.io.EOFException.$allocate();
                    ((api.java.io.EOFException) sink).$init();
                    throw (Throwable) sink;
                case 5:
                    return;
            }
        }
    }

    /** Q0()I */
    public static int Q0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o5 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        long l0 = 0L, l2 = 0L, l5 = 0L, l6 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.Z8.Buffer) self).getSize();
                    l2 = 4L;
                    i0 = Long.compare(l0, l2);
                    if (i0 < 0) { block = 8; continue; }
                case 1:
                    o0 = ((api.Z8.Buffer) self).head;
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    i1 = ((api.Z8.Segment) o0).b;
                    i4 = ((api.Z8.Segment) o0).c;
                    i5 = i4 - i1;
                    l5 = (long) i5;
                    i5 = Long.compare(l5, l2);
                    if (i5 >= 0) { block = 3; continue; }
                case 2:
                    i0 = ((api.Z8.Buffer) self).readByte();
                    i0 = i0 & 255;
                    i0 = i0 << 24;
                    i1 = ((api.Z8.Buffer) self).readByte();
                    i1 = i1 & 255;
                    i1 = i1 << 16;
                    i0 = i0 | i1;
                    i1 = ((api.Z8.Buffer) self).readByte();
                    i1 = i1 & 255;
                    i1 = i1 << 8;
                    i0 = i0 | i1;
                    i1 = ((api.Z8.Buffer) self).readByte();
                    i1 = i1 & 255;
                    i0 = i0 | i1;
                    block = 7; continue;
                case 3:
                    o5 = ((api.Z8.Segment) o0).a;
                    i6 = i1 + 1;
                    i7 = ((byte[]) o5)[i1];
                    i7 = i7 & 255;
                    i7 = i7 << 24;
                    i8 = i1 + 2;
                    i6 = ((byte[]) o5)[i6];
                    i6 = i6 & 255;
                    i6 = i6 << 16;
                    i6 = i6 | i7;
                    i7 = i1 + 3;
                    i8 = ((byte[]) o5)[i8];
                    i8 = i8 & 255;
                    i8 = i8 << 8;
                    i6 = i6 | i8;
                    i1 = i1 + 4;
                    i5 = ((byte[]) o5)[i7];
                    i5 = i5 & 255;
                    i5 = i5 | i6;
                    l6 = ((api.Z8.Buffer) self).getSize();
                    l6 = l6 - l2;
                    ((api.Z8.Buffer) self).setSize(l6);
                    if (i1 != i4) { block = 5; continue; }
                case 4:
                    o1 = ((api.Z8.Segment) o0).b();
                    ((api.Z8.Buffer) self).head = o1;
                    api.Z8.SegmentPool.b(o0);
                    block = 6; continue;
                case 5:
                    ((api.Z8.Segment) o0).b = i1;
                case 6:
                    i0 = i5;
                case 7:
                    return i0;
                case 8:
                    o0 = api.java.io.EOFException.$allocate();
                    ((api.java.io.EOFException) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }

    /** R(LZ8/e;J)J */
    public static long R(Object self, Object arg1, long arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, o9 = null, o12 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i14 = 0;
        long l0 = 0L, l4 = 0L, l7 = 0L, l9 = 0L, l10 = 0L, l12 = 0L, l13 = 0L, l14 = 0L, l16 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = arg2;
                    o2 = "bytes";
                    o3 = arg1;
                    api.kotlin.jvm.internal.Intrinsics.g(o3, o2);
                    i2 = ((api.Z8.ByteString) arg1).getSize();
                    if (i2 <= 0) { block = 31; continue; }
                case 1:
                    l4 = 0L;
                    i2 = Long.compare(l0, l4);
                    if (i2 < 0) { block = 30; continue; }
                case 2:
                    o2 = self;
                    o6 = ((api.Z8.Buffer) o2).head;
                    if (o6 != null) { block = 4; continue; }
                case 3:
                    l7 = -1L;
                    block = 29; continue;
                case 4:
                    l9 = ((api.Z8.Buffer) self).getSize();
                    l9 = l9 - l0;
                    i9 = Long.compare(l9, l0);
                    l10 = 1L;
                    i12 = 0;
                    o12 = null;
                    if (i9 >= 0) { block = 17; continue; }
                case 5:
                    l4 = ((api.Z8.Buffer) self).getSize();
                case 6:
                    i9 = Long.compare(l4, l0);
                    if (i9 <= 0) { block = 8; continue; }
                case 7:
                    o6 = ((api.Z8.Segment) o6).g;
                    api.kotlin.jvm.internal.Intrinsics.d(o6);
                    i9 = ((api.Z8.Segment) o6).c;
                    i14 = ((api.Z8.Segment) o6).b;
                    i9 = i9 - i14;
                    l14 = (long) i9;
                    l4 = l4 - l14;
                    block = 6; continue;
                case 8:
                    o9 = ((api.Z8.ByteString) arg1).n();
                    i12 = ((byte[]) o9)[i12];
                    i3 = ((api.Z8.ByteString) arg1).getSize();
                    l14 = ((api.Z8.Buffer) self).getSize();
                    l7 = (long) i3;
                    l14 = l14 - l7;
                    l14 = l14 + l10;
                case 9:
                    i7 = Long.compare(l4, l14);
                    if (i7 >= 0) { block = 3; continue; }
                case 10:
                    o7 = ((api.Z8.Segment) o6).a;
                    i8 = ((api.Z8.Segment) o6).c;
                    i10 = ((api.Z8.Segment) o6).b;
                    l10 = (long) i10;
                    l10 = l10 + l14;
                    l10 = l10 - l4;
                    l16 = l14;
                    l13 = (long) i8;
                    l10 = api.java.lang.Math.min(l13, l10);
                    i8 = (int) l10;
                    i10 = ((api.Z8.Segment) o6).b;
                    l10 = (long) i10;
                    l10 = l10 + l0;
                    l10 = l10 - l4;
                    i0 = (int) l10;
                case 11:
                    if (i0 >= i8) { block = 16; continue; }
                case 12:
                    i1 = ((byte[]) o7)[i0];
                    if (i1 != i12) { block = 15; continue; }
                case 13:
                    i1 = i0 + 1;
                    i10 = 1;
                    i1 = api.a9.Buffer.b(o6, i1, o9, i10, i3);
                    if (i1 == 0) { block = 15; continue; }
                case 14:
                    i1 = ((api.Z8.Segment) o6).b;
                    i0 = i0 - i1;
                    l0 = (long) i0;
                    l7 = l0 + l4;
                    block = 29; continue;
                case 15:
                    i0 = i0 + 1;
                    block = 11; continue;
                case 16:
                    i0 = ((api.Z8.Segment) o6).c;
                    i1 = ((api.Z8.Segment) o6).b;
                    i0 = i0 - i1;
                    l0 = (long) i0;
                    l4 = l4 + l0;
                    o6 = ((api.Z8.Segment) o6).f;
                    api.kotlin.jvm.internal.Intrinsics.d(o6);
                    l0 = l4;
                    l14 = l16;
                    block = 9; continue;
                case 17:
                    i7 = ((api.Z8.Segment) o6).c;
                    i8 = ((api.Z8.Segment) o6).b;
                    i7 = i7 - i8;
                    l7 = (long) i7;
                    l7 = l7 + l4;
                    i9 = Long.compare(l7, l0);
                    if (i9 > 0) { block = 19; continue; }
                case 18:
                    o6 = ((api.Z8.Segment) o6).f;
                    api.kotlin.jvm.internal.Intrinsics.d(o6);
                    l4 = l7;
                    block = 17; continue;
                case 19:
                    o7 = ((api.Z8.ByteString) arg1).n();
                    i8 = ((byte[]) o7)[i12];
                    i3 = ((api.Z8.ByteString) arg1).getSize();
                    l12 = ((api.Z8.Buffer) self).getSize();
                    l14 = (long) i3;
                    l12 = l12 - l14;
                    l12 = l12 + l10;
                case 20:
                    i9 = Long.compare(l4, l12);
                    if (i9 >= 0) { block = 3; continue; }
                case 21:
                    o9 = ((api.Z8.Segment) o6).a;
                    i10 = ((api.Z8.Segment) o6).c;
                    i11 = ((api.Z8.Segment) o6).b;
                    l14 = (long) i11;
                    l14 = l14 + l12;
                    l14 = l14 - l4;
                    l10 = (long) i10;
                    l10 = api.java.lang.Math.min(l10, l14);
                    i10 = (int) l10;
                    i11 = ((api.Z8.Segment) o6).b;
                    l14 = (long) i11;
                    l14 = l14 + l0;
                    l14 = l14 - l4;
                    i0 = (int) l14;
                case 22:
                    if (i0 >= i10) { block = 28; continue; }
                case 23:
                    i1 = ((byte[]) o9)[i0];
                    if (i1 != i8) { block = 26; continue; }
                case 24:
                    i1 = i0 + 1;
                    i11 = 1;
                    i1 = api.a9.Buffer.b(o6, i1, o7, i11, i3);
                    if (i1 == 0) { block = 27; continue; }
                case 25:
                    block = 14; continue;
                case 26:
                    i11 = 1;
                case 27:
                    i0 = i0 + 1;
                    block = 22; continue;
                case 28:
                    i11 = 1;
                    i0 = ((api.Z8.Segment) o6).c;
                    i1 = ((api.Z8.Segment) o6).b;
                    i0 = i0 - i1;
                    l0 = (long) i0;
                    l4 = l4 + l0;
                    o6 = ((api.Z8.Segment) o6).f;
                    api.kotlin.jvm.internal.Intrinsics.d(o6);
                    l0 = l4;
                    block = 20; continue;
                case 29:
                    return l7;
                case 30:
                    o2 = self;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "fromIndex < 0: ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(l0);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                    o1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) o1).$init(o0);
                    throw (Throwable) o1;
                case 31:
                    o2 = self;
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = "bytes is empty";
                    o1 = ((api.java.lang.Object) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** R0()J */
    public static long R0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o5 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i12 = 0, i14 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L, l5 = 0L, l6 = 0L, l7 = 0L, l8 = 0L, l10 = 0L, l12 = 0L, l13 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.Z8.Buffer) self).getSize();
                    l2 = 8L;
                    i0 = Long.compare(l0, l2);
                    if (i0 < 0) { block = 8; continue; }
                case 1:
                    o0 = ((api.Z8.Buffer) self).head;
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    i1 = ((api.Z8.Segment) o0).b;
                    i4 = ((api.Z8.Segment) o0).c;
                    i5 = i4 - i1;
                    l5 = (long) i5;
                    i5 = Long.compare(l5, l2);
                    i6 = 32;
                    if (i5 >= 0) { block = 3; continue; }
                case 2:
                    i0 = ((api.Z8.Buffer) self).Q0();
                    l0 = (long) i0;
                    l2 = 4294967295L;
                    l0 = l0 & l2;
                    l0 = l0 << i6;
                    i4 = ((api.Z8.Buffer) self).Q0();
                    l4 = (long) i4;
                    l2 = l2 & l4;
                    l0 = l0 | l2;
                    block = 7; continue;
                case 3:
                    o5 = ((api.Z8.Segment) o0).a;
                    i7 = i1 + 1;
                    i8 = ((byte[]) o5)[i1];
                    l8 = (long) i8;
                    l10 = 255L;
                    l8 = l8 & l10;
                    i12 = 56;
                    l8 = l8 << i12;
                    i12 = i1 + 2;
                    i7 = ((byte[]) o5)[i7];
                    l13 = (long) i7;
                    l13 = l13 & l10;
                    i7 = 48;
                    l13 = l13 << i7;
                    l7 = l8 | l13;
                    i9 = i1 + 3;
                    i12 = ((byte[]) o5)[i12];
                    l12 = (long) i12;
                    l12 = l12 & l10;
                    i14 = 40;
                    l12 = l12 << i14;
                    l7 = l7 | l12;
                    i12 = i1 + 4;
                    i9 = ((byte[]) o5)[i9];
                    l13 = (long) i9;
                    l13 = l13 & l10;
                    l13 = l13 << i6;
                    l6 = l7 | l13;
                    i8 = i1 + 5;
                    i9 = ((byte[]) o5)[i12];
                    l12 = (long) i9;
                    l12 = l12 & l10;
                    i9 = 24;
                    l12 = l12 << i9;
                    l6 = l6 | l12;
                    i9 = i1 + 6;
                    i8 = ((byte[]) o5)[i8];
                    l12 = (long) i8;
                    l12 = l12 & l10;
                    i8 = 16;
                    l12 = l12 << i8;
                    l6 = l6 | l12;
                    i8 = i1 + 7;
                    i9 = ((byte[]) o5)[i9];
                    l12 = (long) i9;
                    l12 = l12 & l10;
                    i9 = 8;
                    l12 = l12 << i9;
                    l6 = l6 | l12;
                    i1 = i1 + i9;
                    i5 = ((byte[]) o5)[i8];
                    l8 = (long) i5;
                    l8 = l8 & l10;
                    l5 = l6 | l8;
                    l7 = ((api.Z8.Buffer) self).getSize();
                    l7 = l7 - l2;
                    ((api.Z8.Buffer) self).setSize(l7);
                    if (i1 != i4) { block = 5; continue; }
                case 4:
                    o1 = ((api.Z8.Segment) o0).b();
                    ((api.Z8.Buffer) self).head = o1;
                    api.Z8.SegmentPool.b(o0);
                    block = 6; continue;
                case 5:
                    ((api.Z8.Segment) o0).b = i1;
                case 6:
                    l0 = l5;
                case 7:
                    return l0;
                case 8:
                    o0 = api.java.io.EOFException.$allocate();
                    ((api.java.io.EOFException) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }

    /** S0(JLjava/nio/charset/Charset;)Ljava/lang/String; */
    public static Object S0(Object self, long arg1, Object charset) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, iA1 = 0, iA3 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L, l3 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "charset";
                    api.kotlin.jvm.internal.Intrinsics.g(charset, o0);
                    l0 = 0L;
                    i0 = Long.compare(arg1, l0);
                    if (i0 < 0) { block = 11; continue; }
                case 1:
                    l1 = 2147483647L;
                    i1 = Long.compare(arg1, l1);
                    if (i1 > 0) { block = 11; continue; }
                case 2:
                    l1 = ((api.Z8.Buffer) self).size;
                    i1 = Long.compare(l1, arg1);
                    if (i1 < 0) { block = 10; continue; }
                case 3:
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    oA1 = "";
                    return oA1;
                case 5:
                    o0 = ((api.Z8.Buffer) self).head;
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    i1 = ((api.Z8.Segment) o0).b;
                    l2 = (long) i1;
                    l2 = l2 + arg1;
                    i4 = ((api.Z8.Segment) o0).c;
                    l4 = (long) i4;
                    i2 = Long.compare(l2, l4);
                    if (i2 <= 0) { block = 7; continue; }
                case 6:
                    o0 = api.java.lang.String.$allocate();
                    oA1 = ((api.Z8.Buffer) self).E0(arg1);
                    ((api.java.lang.String) o0).$init(oA1, charset);
                    return o0;
                case 7:
                    o2 = api.java.lang.String.$allocate();
                    o3 = ((api.Z8.Segment) o0).a;
                    i4 = (int) arg1;
                    ((api.java.lang.String) o2).$init(o3, i1, i4, charset);
                    iA3 = ((api.Z8.Segment) o0).b;
                    iA3 = iA3 + i4;
                    ((api.Z8.Segment) o0).b = iA3;
                    l3 = ((api.Z8.Buffer) self).size;
                    l3 = l3 - arg1;
                    ((api.Z8.Buffer) self).size = l3;
                    iA1 = ((api.Z8.Segment) o0).c;
                    if (iA3 != iA1) { block = 9; continue; }
                case 8:
                    oA1 = ((api.Z8.Segment) o0).b();
                    ((api.Z8.Buffer) self).head = oA1;
                    api.Z8.SegmentPool.b(o0);
                case 9:
                    return o2;
                case 10:
                    oA1 = api.java.io.EOFException.$allocate();
                    ((api.java.io.EOFException) oA1).$init();
                    throw (Throwable) oA1;
                case 11:
                    charset = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) charset).$init();
                    o0 = "byteCount: ";
                    ((api.java.lang.StringBuilder) charset).append(o0);
                    ((api.java.lang.StringBuilder) charset).append(arg1);
                    oA1 = ((api.java.lang.StringBuilder) charset).$toString();
                    oA2 = api.java.lang.IllegalArgumentException.$allocate();
                    oA1 = ((api.java.lang.Object) oA1).$toString();
                    ((api.java.lang.IllegalArgumentException) oA2).$init(oA1);
                    throw (Throwable) oA2;
            }
        }
    }

    /** T0()Ljava/lang/String; */
    public static Object T0(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        long l0 = 0L;
        l0 = ((api.Z8.Buffer) self).size;
        o2 = api.N8.Charsets.b;
        o0 = ((api.Z8.Buffer) self).S0(l0, o2);
        return o0;
    }

    /** U0(J)V */
    public static void setSize(Object self, long arg1) throws Throwable {
        ((api.Z8.Buffer) self).size = arg1;
        return;
    }

    /** V0()J */
    public static long getSize(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.Z8.Buffer) self).size;
        return l0;
    }

    /** W(LZ8/e;)J */
    public static long W(Object self, Object targetBytes) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = "targetBytes";
        api.kotlin.jvm.internal.Intrinsics.g(targetBytes, o0);
        l0 = 0L;
        l0 = ((api.Z8.Buffer) self).l0(targetBytes, l0);
        return l0;
    }

    /** W0()LZ8/e; */
    public static Object W0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.Z8.Buffer) self).getSize();
                    l2 = 2147483647L;
                    i0 = Long.compare(l0, l2);
                    if (i0 > 0) { block = 2; continue; }
                case 1:
                    l0 = ((api.Z8.Buffer) self).getSize();
                    i0 = (int) l0;
                    o0 = ((api.Z8.Buffer) self).X0(i0);
                    return o0;
                case 2:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "size > Int.MAX_VALUE: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    l1 = ((api.Z8.Buffer) self).getSize();
                    ((api.java.lang.StringBuilder) o0).append(l1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalStateException) o1).$init(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** X0(I)LZ8/e; */
    public static Object X0(Object self, int byteCount) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, oA1 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (byteCount != 0) { block = 2; continue; }
                case 1:
                    oA1 = api.Z8.ByteString.l;
                    block = 11; continue;
                case 2:
                    l0 = ((api.Z8.Buffer) self).getSize();
                    l2 = 0L;
                    l4 = (long) byteCount;
                    api.Z8.Util.b(l0, l2, l4);
                    o0 = ((api.Z8.Buffer) self).head;
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                    i3 = i2;
                case 3:
                    if (i2 >= byteCount) { block = 7; continue; }
                case 4:
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    i4 = ((api.Z8.Segment) o0).c;
                    i5 = ((api.Z8.Segment) o0).b;
                    if (i4 == i5) { block = 6; continue; }
                case 5:
                    i4 = i4 - i5;
                    i2 = i2 + i4;
                    i3 = i3 + 1;
                    o0 = ((api.Z8.Segment) o0).f;
                    block = 3; continue;
                case 6:
                    oA1 = api.java.lang.AssertionError.$allocate();
                    o0 = "s.limit == s.pos";
                    ((api.java.lang.AssertionError) oA1).$init(o0);
                    throw (Throwable) oA1;
                case 7:
                    o0 = new byte[i3][];
                    i2 = i3 * 2;
                    o2 = new int[i2];
                    o4 = ((api.Z8.Buffer) self).head;
                    o5 = o4;
                    i4 = i1;
                case 8:
                    if (i1 >= byteCount) { block = 10; continue; }
                case 9:
                    api.kotlin.jvm.internal.Intrinsics.d(o5);
                    o6 = ((api.Z8.Segment) o5).a;
                    ((Object[]) o0)[i4] = o6;
                    i6 = ((api.Z8.Segment) o5).c;
                    i7 = ((api.Z8.Segment) o5).b;
                    i6 = i6 - i7;
                    i1 = i1 + i6;
                    i6 = api.java.lang.Math.min(i1, byteCount);
                    ((int[]) o2)[i4] = i6;
                    i6 = i4 + i3;
                    i7 = ((api.Z8.Segment) o5).b;
                    ((int[]) o2)[i6] = i7;
                    i6 = 1;
                    ((api.Z8.Segment) o5).d = i6;
                    i4 = i4 + i6;
                    o5 = ((api.Z8.Segment) o5).f;
                    block = 8; continue;
                case 10:
                    oA1 = api.Z8.SegmentedByteString.$allocate();
                    ((api.Z8.SegmentedByteString) oA1).$init(o0, o2);
                case 11:
                    return oA1;
            }
        }
    }

    /** Y0(I)LZ8/o; */
    public static Object Y0(Object self, int minimumCapacity) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (minimumCapacity < i0) { block = 10; continue; }
                case 1:
                    i0 = 8192;
                    if (minimumCapacity > i0) { block = 10; continue; }
                case 2:
                    o1 = ((api.Z8.Buffer) self).head;
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    oA1 = api.Z8.SegmentPool.c();
                    ((api.Z8.Buffer) self).head = oA1;
                    ((api.Z8.Segment) oA1).g = oA1;
                    ((api.Z8.Segment) oA1).f = oA1;
                    block = 9; continue;
                case 4:
                    api.kotlin.jvm.internal.Intrinsics.d(o1);
                    o1 = ((api.Z8.Segment) o1).g;
                    api.kotlin.jvm.internal.Intrinsics.d(o1);
                    i2 = ((api.Z8.Segment) o1).c;
                    i2 = i2 + minimumCapacity;
                    if (i2 > i0) { block = 8; continue; }
                case 5:
                    minimumCapacity = ((api.Z8.Segment) o1).e;
                    if (minimumCapacity != 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    oA1 = o1;
                    block = 9; continue;
                case 8:
                    oA1 = api.Z8.SegmentPool.c();
                    oA1 = ((api.Z8.Segment) o1).c(oA1);
                case 9:
                    return oA1;
                case 10:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "unexpected capacity";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** Z0(LZ8/e;)LZ8/b; */
    public static Object Z0(Object self, Object byteString) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = "byteString";
        api.kotlin.jvm.internal.Intrinsics.g(byteString, o0);
        i0 = ((api.Z8.ByteString) byteString).getSize();
        i1 = 0;
        o1 = null;
        ((api.Z8.ByteString) byteString).x(self, i1, i0);
        return self;
    }

    /** a1([B)LZ8/b; */
    public static Object a1(Object self, Object source) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = "source";
        api.kotlin.jvm.internal.Intrinsics.g(source, o0);
        i0 = java.lang.reflect.Array.getLength(source);
        i1 = 0;
        o1 = null;
        source = ((api.Z8.Buffer) self).b1(source, i1, i0);
        return source;
    }

    /** b0(Ljava/lang/String;)LZ8/c; */
    public static Object b0(Object self, Object arg1) throws Throwable {
        arg1 = ((api.Z8.Buffer) self).h1(arg1);
        return arg1;
    }

    /** b1([BII)LZ8/b; */
    public static Object b1(Object self, Object source, int offset, int byteCount) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        long l1 = 0L, l3 = 0L, l5 = 0L, l7 = 0L, lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "source";
                    api.kotlin.jvm.internal.Intrinsics.g(source, o0);
                    i0 = java.lang.reflect.Array.getLength(source);
                    l1 = (long) i0;
                    l3 = (long) offset;
                    l7 = (long) byteCount;
                    l5 = l7;
                    api.Z8.Util.b(l1, l3, l5);
                    byteCount = byteCount + offset;
                case 1:
                    if (offset >= byteCount) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    o0 = ((api.Z8.Buffer) self).Y0(i0);
                    i1 = byteCount - offset;
                    i2 = ((api.Z8.Segment) o0).c;
                    i2 = 8192 - i2;
                    i1 = api.java.lang.Math.min(i1, i2);
                    o2 = ((api.Z8.Segment) o0).a;
                    i3 = ((api.Z8.Segment) o0).c;
                    i4 = offset + i1;
                    api.f7.i.g(source, o2, i3, offset, i4);
                    offset = ((api.Z8.Segment) o0).c;
                    offset = offset + i1;
                    ((api.Z8.Segment) o0).c = offset;
                    offset = i4;
                    block = 1; continue;
                case 3:
                    lA1 = ((api.Z8.Buffer) self).getSize();
                    lA1 = lA1 + l7;
                    ((api.Z8.Buffer) self).setSize(lA1);
                    return self;
            }
        }
    }

    /** c1(I)LZ8/b; */
    public static Object c1(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        long l0 = 0L, l2 = 0L;
        i0 = 1;
        o0 = ((api.Z8.Buffer) self).Y0(i0);
        o1 = ((api.Z8.Segment) o0).a;
        i2 = ((api.Z8.Segment) o0).c;
        i3 = i2 + 1;
        ((api.Z8.Segment) o0).c = i3;
        arg1 = (byte) arg1;
        ((byte[]) o1)[i2] = (byte) arg1;
        l0 = ((api.Z8.Buffer) self).getSize();
        l2 = 1L;
        l0 = l0 + l2;
        ((api.Z8.Buffer) self).setSize(l0);
        return self;
    }

    /** clone()Ljava/lang/Object; */
    public static Object $clone(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Z8.Buffer) self).i();
        return o0;
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        return;
    }

    /** d1(I)LZ8/b; */
    public static Object d1(Object self, int arg1) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        long l0 = 0L, l2 = 0L;
        i0 = 4;
        o1 = ((api.Z8.Buffer) self).Y0(i0);
        o2 = ((api.Z8.Segment) o1).a;
        i3 = ((api.Z8.Segment) o1).c;
        i4 = i3 + 1;
        i5 = arg1 >>> 24;
        i5 = i5 & 255;
        i5 = (byte) i5;
        ((byte[]) o2)[i3] = (byte) i5;
        i5 = i3 + 2;
        i6 = arg1 >>> 16;
        i6 = i6 & 255;
        i6 = (byte) i6;
        ((byte[]) o2)[i4] = (byte) i6;
        i4 = i3 + 3;
        i6 = arg1 >>> 8;
        i6 = i6 & 255;
        i6 = (byte) i6;
        ((byte[]) o2)[i5] = (byte) i6;
        i3 = i3 + i0;
        arg1 = arg1 & 255;
        arg1 = (byte) arg1;
        ((byte[]) o2)[i4] = (byte) arg1;
        ((api.Z8.Segment) o1).c = i3;
        l0 = ((api.Z8.Buffer) self).getSize();
        l2 = 4L;
        l0 = l0 + l2;
        ((api.Z8.Buffer) self).setSize(l0);
        return self;
    }

    /** e1(I)LZ8/b; */
    public static Object e1(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        arg1 = api.Z8.Util.e(arg1);
        oA1 = ((api.Z8.Buffer) self).d1(arg1);
        return oA1;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o15 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i11 = 0, i12 = 0, i13 = 0, i15 = 0, i16 = 0, i17 = 0;
        long l5 = 0L, l7 = 0L, l9 = 0L, l11 = 0L, l13 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = other;
                    i2 = 1;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    block = 20; continue;
                case 2:
                    i3 = (o1 instanceof api.Z8.Buffer ? 1 : 0);
                    i4 = 0;
                    o4 = null;
                    if (i3 != 0) { block = 4; continue; }
                case 3:
                    i2 = i4;
                    block = 20; continue;
                case 4:
                    l5 = ((api.Z8.Buffer) self).getSize();
                    o1 = bridge.Runtime.cast(o1, api.Z8.Buffer.class);
                    l7 = ((api.Z8.Buffer) o1).getSize();
                    i3 = Long.compare(l5, l7);
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    block = 3; continue;
                case 6:
                    l5 = ((api.Z8.Buffer) self).getSize();
                    l7 = 0L;
                    i3 = Long.compare(l5, l7);
                    if (i3 != 0) { block = 8; continue; }
                case 7:
                    block = 20; continue;
                case 8:
                    o3 = ((api.Z8.Buffer) o0).head;
                    api.kotlin.jvm.internal.Intrinsics.d(o3);
                    o1 = ((api.Z8.Buffer) o1).head;
                    api.kotlin.jvm.internal.Intrinsics.d(o1);
                    i5 = ((api.Z8.Segment) o3).b;
                    i6 = ((api.Z8.Segment) o1).b;
                    l9 = l7;
                case 9:
                    l11 = ((api.Z8.Buffer) self).getSize();
                    i11 = Long.compare(l9, l11);
                    if (i11 >= 0) { block = 20; continue; }
                case 10:
                    i11 = ((api.Z8.Segment) o3).c;
                    i11 = i11 - i5;
                    i12 = ((api.Z8.Segment) o1).c;
                    i12 = i12 - i6;
                    i11 = api.java.lang.Math.min(i11, i12);
                    l11 = (long) i11;
                    l13 = l7;
                case 11:
                    i15 = Long.compare(l13, l11);
                    if (i15 >= 0) { block = 15; continue; }
                case 12:
                    o15 = ((api.Z8.Segment) o3).a;
                    i16 = i5 + 1;
                    i5 = ((byte[]) o15)[i5];
                    o15 = ((api.Z8.Segment) o1).a;
                    i17 = i6 + 1;
                    i6 = ((byte[]) o15)[i6];
                    if (i5 == i6) { block = 14; continue; }
                case 13:
                    block = 3; continue;
                case 14:
                    l5 = 1L;
                    l13 = l13 + l5;
                    i5 = i16;
                    i6 = i17;
                    block = 11; continue;
                case 15:
                    i13 = ((api.Z8.Segment) o3).c;
                    if (i5 != i13) { block = 17; continue; }
                case 16:
                    o3 = ((api.Z8.Segment) o3).f;
                    api.kotlin.jvm.internal.Intrinsics.d(o3);
                    i5 = ((api.Z8.Segment) o3).b;
                case 17:
                    i13 = ((api.Z8.Segment) o1).c;
                    if (i6 != i13) { block = 19; continue; }
                case 18:
                    o1 = ((api.Z8.Segment) o1).f;
                    api.kotlin.jvm.internal.Intrinsics.d(o1);
                    i6 = ((api.Z8.Segment) o1).b;
                case 19:
                    l9 = l9 + l11;
                    block = 9; continue;
                case 20:
                    return i2;
            }
        }
    }

    /** f()V */
    public static void f(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.Z8.Buffer) self).getSize();
        ((api.Z8.Buffer) self).skip(l0);
        return;
    }

    /** f1(J)LZ8/b; */
    public static Object f1(Object self, long arg1) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        long l0 = 0L, l5 = 0L, l7 = 0L, l9 = 0L;
        i0 = 8;
        o1 = ((api.Z8.Buffer) self).Y0(i0);
        o2 = ((api.Z8.Segment) o1).a;
        i3 = ((api.Z8.Segment) o1).c;
        i4 = i3 + 1;
        i5 = 56;
        l5 = arg1 >>> i5;
        l7 = 255L;
        l5 = l5 & l7;
        i5 = (int) l5;
        i5 = (byte) i5;
        ((byte[]) o2)[i3] = (byte) i5;
        i5 = i3 + 2;
        i6 = 48;
        l9 = arg1 >>> i6;
        l9 = l9 & l7;
        i6 = (int) l9;
        i6 = (byte) i6;
        ((byte[]) o2)[i4] = (byte) i6;
        i4 = i3 + 3;
        i6 = 40;
        l9 = arg1 >>> i6;
        l9 = l9 & l7;
        i6 = (int) l9;
        i6 = (byte) i6;
        ((byte[]) o2)[i5] = (byte) i6;
        i5 = i3 + 4;
        i6 = 32;
        l9 = arg1 >>> i6;
        l9 = l9 & l7;
        i6 = (int) l9;
        i6 = (byte) i6;
        ((byte[]) o2)[i4] = (byte) i6;
        i4 = i3 + 5;
        i6 = 24;
        l9 = arg1 >>> i6;
        l9 = l9 & l7;
        i6 = (int) l9;
        i6 = (byte) i6;
        ((byte[]) o2)[i5] = (byte) i6;
        i5 = i3 + 6;
        i6 = 16;
        l9 = arg1 >>> i6;
        l9 = l9 & l7;
        i6 = (int) l9;
        i6 = (byte) i6;
        ((byte[]) o2)[i4] = (byte) i6;
        i4 = i3 + 7;
        l9 = arg1 >>> i0;
        l9 = l9 & l7;
        i6 = (int) l9;
        i6 = (byte) i6;
        ((byte[]) o2)[i5] = (byte) i6;
        i3 = i3 + i0;
        arg1 = arg1 & l7;
        iA1 = (int) arg1;
        iA1 = (byte) iA1;
        ((byte[]) o2)[i4] = (byte) iA1;
        ((api.Z8.Segment) o1).c = i3;
        arg1 = ((api.Z8.Buffer) self).getSize();
        l0 = 8L;
        arg1 = arg1 + l0;
        ((api.Z8.Buffer) self).setSize(arg1);
        return self;
    }

    /** flush()V */
    public static void flush(Object self) throws Throwable {
        return;
    }

    /** g1(J)LZ8/b; */
    public static Object g1(Object self, long arg1) throws Throwable {
        Object oA1 = null;
        arg1 = api.Z8.Util.f(arg1);
        oA1 = ((api.Z8.Buffer) self).f1(arg1);
        return oA1;
    }

    /** h1(Ljava/lang/String;)LZ8/b; */
    public static Object h1(Object self, Object string) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = "string";
        api.kotlin.jvm.internal.Intrinsics.g(string, o0);
        i0 = ((api.java.lang.String) string).length();
        i1 = 0;
        o1 = null;
        string = ((api.Z8.Buffer) self).i1(string, i1, i0);
        return string;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Z8.Buffer) self).head;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 8; continue;
                case 2:
                    i1 = 1;
                case 3:
                    i2 = ((api.Z8.Segment) o0).b;
                    i3 = ((api.Z8.Segment) o0).c;
                case 4:
                    if (i2 >= i3) { block = 6; continue; }
                case 5:
                    i1 = i1 * 31;
                    o4 = ((api.Z8.Segment) o0).a;
                    i4 = ((byte[]) o4)[i2];
                    i1 = i1 + i4;
                    i2 = i2 + 1;
                    block = 4; continue;
                case 6:
                    o0 = ((api.Z8.Segment) o0).f;
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    o2 = ((api.Z8.Buffer) self).head;
                    if (o0 != o2) { block = 3; continue; }
                case 7:
                    i0 = i1;
                case 8:
                    return i0;
            }
        }
    }

    /** i()LZ8/b; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Z8.Buffer) self).p();
        return o0;
    }

    /** i0(Ljava/lang/String;II)LZ8/c; */
    public static Object i0(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        arg1 = ((api.Z8.Buffer) self).i1(arg1, arg2, arg3);
        return arg1;
    }

    /** i1(Ljava/lang/String;II)LZ8/b; */
    public static Object i1(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA2 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA1 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "string";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    if (arg2 < 0) { block = 28; continue; }
                case 1:
                    if (arg3 < arg2) { block = 27; continue; }
                case 2:
                    i0 = ((api.java.lang.String) arg1).length();
                    if (arg3 > i0) { block = 26; continue; }
                case 3:
                    if (arg2 >= arg3) { block = 25; continue; }
                case 4:
                    i0 = ((api.java.lang.String) arg1).charAt(arg2);
                    i1 = 128;
                    if (i0 >= i1) { block = 10; continue; }
                case 5:
                    i2 = 1;
                    o2 = ((api.Z8.Buffer) self).Y0(i2);
                    o3 = ((api.Z8.Segment) o2).a;
                    i4 = ((api.Z8.Segment) o2).c;
                    i4 = i4 - arg2;
                    i5 = 8192 - i4;
                    i5 = api.java.lang.Math.min(arg3, i5);
                    i6 = arg2 + 1;
                    arg2 = arg2 + i4;
                    i0 = (byte) i0;
                    ((byte[]) o3)[arg2] = (byte) i0;
                case 6:
                    arg2 = i6;
                    if (arg2 >= i5) { block = 9; continue; }
                case 7:
                    i0 = ((api.java.lang.String) arg1).charAt(arg2);
                    if (i0 >= i1) { block = 9; continue; }
                case 8:
                    i6 = arg2 + 1;
                    arg2 = arg2 + i4;
                    i0 = (byte) i0;
                    ((byte[]) o3)[arg2] = (byte) i0;
                    block = 6; continue;
                case 9:
                    i4 = i4 + arg2;
                    i0 = ((api.Z8.Segment) o2).c;
                    i4 = i4 - i0;
                    i0 = i0 + i4;
                    ((api.Z8.Segment) o2).c = i0;
                    l0 = ((api.Z8.Buffer) self).getSize();
                    l2 = (long) i4;
                    l0 = l0 + l2;
                    ((api.Z8.Buffer) self).setSize(l0);
                    block = 3; continue;
                case 10:
                    i2 = 2048;
                    if (i0 >= i2) { block = 13; continue; }
                case 11:
                    i2 = 2;
                    o3 = ((api.Z8.Buffer) self).Y0(i2);
                    o4 = ((api.Z8.Segment) o3).a;
                    i5 = ((api.Z8.Segment) o3).c;
                    i6 = i0 >> 6;
                    i6 = i6 | 192;
                    i6 = (byte) i6;
                    ((byte[]) o4)[i5] = (byte) i6;
                    i6 = i5 + 1;
                    i0 = i0 & 63;
                    i0 = i0 | i1;
                    i0 = (byte) i0;
                    ((byte[]) o4)[i6] = (byte) i0;
                    i5 = i5 + i2;
                    ((api.Z8.Segment) o3).c = i5;
                    l0 = ((api.Z8.Buffer) self).getSize();
                    l2 = 2L;
                    l0 = l0 + l2;
                    ((api.Z8.Buffer) self).setSize(l0);
                case 12:
                    arg2 = arg2 + 1;
                    block = 3; continue;
                case 13:
                    i2 = 55296;
                    i3 = 63;
                    if (i0 < i2) { block = 24; continue; }
                case 14:
                    i2 = 57343;
                    if (i0 <= i2) { block = 16; continue; }
                case 15:
                    block = 24; continue;
                case 16:
                    i2 = arg2 + 1;
                    if (i2 >= arg3) { block = 18; continue; }
                case 17:
                    i4 = ((api.java.lang.String) arg1).charAt(i2);
                    block = 19; continue;
                case 18:
                    i4 = 0;
                    o4 = null;
                case 19:
                    i5 = 56319;
                    if (i0 > i5) { block = 23; continue; }
                case 20:
                    i5 = 56320;
                    if (i5 > i4) { block = 23; continue; }
                case 21:
                    i5 = 57344;
                    if (i4 >= i5) { block = 23; continue; }
                case 22:
                    i0 = i0 & 1023;
                    i0 = i0 << 10;
                    i2 = i4 & 1023;
                    i0 = i0 | i2;
                    i2 = 0x10000;
                    i0 = i0 + i2;
                    i2 = 4;
                    o4 = ((api.Z8.Buffer) self).Y0(i2);
                    o5 = ((api.Z8.Segment) o4).a;
                    i6 = ((api.Z8.Segment) o4).c;
                    i7 = i0 >> 18;
                    i7 = i7 | 240;
                    i7 = (byte) i7;
                    ((byte[]) o5)[i6] = (byte) i7;
                    i7 = i6 + 1;
                    i8 = i0 >> 12;
                    i8 = i8 & i3;
                    i8 = i8 | i1;
                    i8 = (byte) i8;
                    ((byte[]) o5)[i7] = (byte) i8;
                    i7 = i6 + 2;
                    i8 = i0 >> 6;
                    i8 = i8 & i3;
                    i8 = i8 | i1;
                    i8 = (byte) i8;
                    ((byte[]) o5)[i7] = (byte) i8;
                    i7 = i6 + 3;
                    i0 = i0 & i3;
                    i0 = i0 | i1;
                    i0 = (byte) i0;
                    ((byte[]) o5)[i7] = (byte) i0;
                    i6 = i6 + i2;
                    ((api.Z8.Segment) o4).c = i6;
                    l0 = ((api.Z8.Buffer) self).getSize();
                    l2 = 4L;
                    l0 = l0 + l2;
                    ((api.Z8.Buffer) self).setSize(l0);
                    arg2 = arg2 + 2;
                    block = 3; continue;
                case 23:
                    ((api.Z8.Buffer) self).c1(i3);
                    arg2 = i2;
                    block = 3; continue;
                case 24:
                    i2 = 3;
                    o4 = ((api.Z8.Buffer) self).Y0(i2);
                    o5 = ((api.Z8.Segment) o4).a;
                    i6 = ((api.Z8.Segment) o4).c;
                    i7 = i0 >> 12;
                    i7 = i7 | 224;
                    i7 = (byte) i7;
                    ((byte[]) o5)[i6] = (byte) i7;
                    i7 = i6 + 1;
                    i8 = i0 >> 6;
                    i3 = i3 & i8;
                    i3 = i3 | i1;
                    i3 = (byte) i3;
                    ((byte[]) o5)[i7] = (byte) i3;
                    i3 = i6 + 2;
                    i0 = i0 & 63;
                    i0 = i0 | i1;
                    i0 = (byte) i0;
                    ((byte[]) o5)[i3] = (byte) i0;
                    i6 = i6 + i2;
                    ((api.Z8.Segment) o4).c = i6;
                    l0 = ((api.Z8.Buffer) self).getSize();
                    l2 = 3L;
                    l0 = l0 + l2;
                    ((api.Z8.Buffer) self).setSize(l0);
                    block = 12; continue;
                case 25:
                    return self;
                case 26:
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    o0 = "endIndex > string.length: ";
                    ((api.java.lang.StringBuilder) oA2).append(o0);
                    ((api.java.lang.StringBuilder) oA2).append(arg3);
                    oA3 = " > ";
                    ((api.java.lang.StringBuilder) oA2).append(oA3);
                    iA1 = ((api.java.lang.String) arg1).length();
                    ((api.java.lang.StringBuilder) oA2).append(iA1);
                    arg1 = ((api.java.lang.StringBuilder) oA2).$toString();
                    oA2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) oA2).$init(arg1);
                    throw (Throwable) oA2;
                case 27:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "endIndex < beginIndex: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append(arg3);
                    oA3 = " < ";
                    ((api.java.lang.StringBuilder) arg1).append(oA3);
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    oA2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) oA2).$init(arg1);
                    throw (Throwable) oA2;
                case 28:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    oA3 = "beginIndex < 0: ";
                    ((api.java.lang.StringBuilder) arg1).append(oA3);
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    oA2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) oA2).$init(arg1);
                    throw (Throwable) oA2;
            }
        }
    }

    /** isOpen()Z */
    public static int isOpen(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** j0(LZ8/b;J)V */
    public static void j0(Object self, Object arg1, long byteCount) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        long l0 = 0L, l1 = 0L, l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "source";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    if (arg1 == self) { block = 20; continue; }
                case 1:
                    l1 = ((api.Z8.Buffer) arg1).getSize();
                    l3 = 0L;
                    l5 = byteCount;
                    api.Z8.Util.b(l1, l3, l5);
                case 2:
                    l0 = 0L;
                    i0 = Long.compare(byteCount, l0);
                    if (i0 <= 0) { block = 19; continue; }
                case 3:
                    o0 = ((api.Z8.Buffer) arg1).head;
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    i0 = ((api.Z8.Segment) o0).c;
                    o1 = ((api.Z8.Buffer) arg1).head;
                    api.kotlin.jvm.internal.Intrinsics.d(o1);
                    i1 = ((api.Z8.Segment) o1).b;
                    i0 = i0 - i1;
                    l0 = (long) i0;
                    i0 = Long.compare(byteCount, l0);
                    if (i0 >= 0) { block = 15; continue; }
                case 4:
                    o0 = ((api.Z8.Buffer) self).head;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    o0 = ((api.Z8.Segment) o0).g;
                    block = 7; continue;
                case 6:
                    i0 = 0;
                    o0 = null;
                case 7:
                    if (o0 == null) { block = 14; continue; }
                case 8:
                    i1 = ((api.Z8.Segment) o0).e;
                    if (i1 == 0) { block = 14; continue; }
                case 9:
                    i1 = ((api.Z8.Segment) o0).c;
                    l1 = (long) i1;
                    l1 = l1 + byteCount;
                    i3 = ((api.Z8.Segment) o0).d;
                    if (i3 == 0) { block = 11; continue; }
                case 10:
                    i3 = 0;
                    o3 = null;
                    block = 12; continue;
                case 11:
                    i3 = ((api.Z8.Segment) o0).b;
                case 12:
                    l3 = (long) i3;
                    l1 = l1 - l3;
                    l3 = 8192L;
                    i1 = Long.compare(l1, l3);
                    if (i1 > 0) { block = 14; continue; }
                case 13:
                    o1 = ((api.Z8.Buffer) arg1).head;
                    api.kotlin.jvm.internal.Intrinsics.d(o1);
                    i2 = (int) byteCount;
                    ((api.Z8.Segment) o1).f(o0, i2);
                    l0 = ((api.Z8.Buffer) arg1).getSize();
                    l0 = l0 - byteCount;
                    ((api.Z8.Buffer) arg1).setSize(l0);
                    l0 = ((api.Z8.Buffer) self).getSize();
                    l0 = l0 + byteCount;
                    ((api.Z8.Buffer) self).setSize(l0);
                    block = 19; continue;
                case 14:
                    o0 = ((api.Z8.Buffer) arg1).head;
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    i1 = (int) byteCount;
                    o0 = ((api.Z8.Segment) o0).e(i1);
                    ((api.Z8.Buffer) arg1).head = o0;
                case 15:
                    o0 = ((api.Z8.Buffer) arg1).head;
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    i1 = ((api.Z8.Segment) o0).c;
                    i2 = ((api.Z8.Segment) o0).b;
                    i1 = i1 - i2;
                    l1 = (long) i1;
                    o3 = ((api.Z8.Segment) o0).b();
                    ((api.Z8.Buffer) arg1).head = o3;
                    o3 = ((api.Z8.Buffer) self).head;
                    if (o3 != null) { block = 17; continue; }
                case 16:
                    ((api.Z8.Buffer) self).head = o0;
                    ((api.Z8.Segment) o0).g = o0;
                    ((api.Z8.Segment) o0).f = o0;
                    block = 18; continue;
                case 17:
                    api.kotlin.jvm.internal.Intrinsics.d(o3);
                    o3 = ((api.Z8.Segment) o3).g;
                    api.kotlin.jvm.internal.Intrinsics.d(o3);
                    o0 = ((api.Z8.Segment) o3).c(o0);
                    ((api.Z8.Segment) o0).a();
                case 18:
                    l3 = ((api.Z8.Buffer) arg1).getSize();
                    l3 = l3 - l1;
                    ((api.Z8.Buffer) arg1).setSize(l3);
                    l3 = ((api.Z8.Buffer) self).getSize();
                    l3 = l3 + l1;
                    ((api.Z8.Buffer) self).setSize(l3);
                    byteCount = byteCount - l1;
                    block = 2; continue;
                case 19:
                    return;
                case 20:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = "source == this";
                    oA2 = ((api.java.lang.Object) oA2).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(oA2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** l(J)Z */
    public static int l(Object self, long byteCount) throws Throwable {
        Object oA1 = null;
        int iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.Z8.Buffer) self).size;
                    iA1 = Long.compare(l0, byteCount);
                    if (iA1 < 0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    oA1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** l0(LZ8/e;J)J */
    public static long l0(Object self, Object targetBytes, long arg2) throws Throwable {
        Object o0 = null, o2 = null, o5 = null, o6 = null, o7 = null, oA2 = null;
        int i2 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, iA1 = 0, iA2 = 0, iA3 = 0;
        long l0 = 0L, l3 = 0L, l5 = 0L, l6 = 0L, l7 = 0L, l8 = 0L, l9 = 0L, lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "targetBytes";
                    api.kotlin.jvm.internal.Intrinsics.g(targetBytes, o0);
                    l0 = 0L;
                    i2 = Long.compare(arg2, l0);
                    if (i2 < 0) { block = 54; continue; }
                case 1:
                    o2 = ((api.Z8.Buffer) self).head;
                    l3 = -1L;
                    if (o2 != null) { block = 3; continue; }
                case 2:
                    block = 53; continue;
                case 3:
                    l5 = ((api.Z8.Buffer) self).getSize();
                    l5 = l5 - arg2;
                    i5 = Long.compare(l5, arg2);
                    i6 = 2;
                    i7 = 0;
                    o7 = null;
                    i8 = 1;
                    if (i5 >= 0) { block = 30; continue; }
                case 4:
                    l0 = ((api.Z8.Buffer) self).getSize();
                case 5:
                    i5 = Long.compare(l0, arg2);
                    if (i5 <= 0) { block = 7; continue; }
                case 6:
                    o2 = ((api.Z8.Segment) o2).g;
                    api.kotlin.jvm.internal.Intrinsics.d(o2);
                    i5 = ((api.Z8.Segment) o2).c;
                    i9 = ((api.Z8.Segment) o2).b;
                    i5 = i5 - i9;
                    l9 = (long) i5;
                    l0 = l0 - l9;
                    block = 5; continue;
                case 7:
                    i5 = ((api.Z8.ByteString) targetBytes).getSize();
                    if (i5 != i6) { block = 19; continue; }
                case 8:
                    i5 = ((api.Z8.ByteString) targetBytes).f(i7);
                    iA1 = ((api.Z8.ByteString) targetBytes).f(i8);
                case 9:
                    l6 = ((api.Z8.Buffer) self).getSize();
                    i6 = Long.compare(l0, l6);
                    if (i6 >= 0) { block = 53; continue; }
                case 10:
                    o6 = ((api.Z8.Segment) o2).a;
                    i7 = ((api.Z8.Segment) o2).b;
                    l7 = (long) i7;
                    l7 = l7 + arg2;
                    l7 = l7 - l0;
                    iA2 = (int) l7;
                    iA3 = ((api.Z8.Segment) o2).c;
                case 11:
                    if (iA2 >= iA3) { block = 18; continue; }
                case 12:
                    i7 = ((byte[]) o6)[iA2];
                    if (i7 == i5) { block = 16; continue; }
                case 13:
                    if (i7 != iA1) { block = 15; continue; }
                case 14:
                    block = 16; continue;
                case 15:
                    iA2 = iA2 + 1;
                    block = 11; continue;
                case 16:
                    iA1 = ((api.Z8.Segment) o2).b;
                case 17:
                    iA2 = iA2 - iA1;
                    lA1 = (long) iA2;
                    l3 = lA1 + l0;
                    block = 53; continue;
                case 18:
                    iA2 = ((api.Z8.Segment) o2).c;
                    iA3 = ((api.Z8.Segment) o2).b;
                    iA2 = iA2 - iA3;
                    arg2 = (long) iA2;
                    l0 = l0 + arg2;
                    o2 = ((api.Z8.Segment) o2).f;
                    api.kotlin.jvm.internal.Intrinsics.d(o2);
                    arg2 = l0;
                    block = 9; continue;
                case 19:
                    targetBytes = ((api.Z8.ByteString) targetBytes).n();
                case 20:
                    l5 = ((api.Z8.Buffer) self).getSize();
                    i5 = Long.compare(l0, l5);
                    if (i5 >= 0) { block = 53; continue; }
                case 21:
                    o5 = ((api.Z8.Segment) o2).a;
                    i6 = ((api.Z8.Segment) o2).b;
                    l8 = (long) i6;
                    l8 = l8 + arg2;
                    l8 = l8 - l0;
                    iA2 = (int) l8;
                    iA3 = ((api.Z8.Segment) o2).c;
                case 22:
                    if (iA2 >= iA3) { block = 29; continue; }
                case 23:
                    i6 = ((byte[]) o5)[iA2];
                    i8 = java.lang.reflect.Array.getLength(targetBytes);
                    i9 = i7;
                case 24:
                    if (i9 >= i8) { block = 28; continue; }
                case 25:
                    i10 = ((byte[]) targetBytes)[i9];
                    if (i6 != i10) { block = 27; continue; }
                case 26:
                    iA1 = ((api.Z8.Segment) o2).b;
                    block = 17; continue;
                case 27:
                    i9 = i9 + 1;
                    block = 24; continue;
                case 28:
                    iA2 = iA2 + 1;
                    block = 22; continue;
                case 29:
                    iA2 = ((api.Z8.Segment) o2).c;
                    iA3 = ((api.Z8.Segment) o2).b;
                    iA2 = iA2 - iA3;
                    arg2 = (long) iA2;
                    l0 = l0 + arg2;
                    o2 = ((api.Z8.Segment) o2).f;
                    api.kotlin.jvm.internal.Intrinsics.d(o2);
                    arg2 = l0;
                    block = 20; continue;
                case 30:
                    i5 = ((api.Z8.Segment) o2).c;
                    i9 = ((api.Z8.Segment) o2).b;
                    i5 = i5 - i9;
                    l9 = (long) i5;
                    l9 = l9 + l0;
                    i5 = Long.compare(l9, arg2);
                    if (i5 > 0) { block = 32; continue; }
                case 31:
                    o2 = ((api.Z8.Segment) o2).f;
                    api.kotlin.jvm.internal.Intrinsics.d(o2);
                    l0 = l9;
                    block = 30; continue;
                case 32:
                    i5 = ((api.Z8.ByteString) targetBytes).getSize();
                    if (i5 != i6) { block = 42; continue; }
                case 33:
                    i5 = ((api.Z8.ByteString) targetBytes).f(i7);
                    iA1 = ((api.Z8.ByteString) targetBytes).f(i8);
                case 34:
                    l6 = ((api.Z8.Buffer) self).getSize();
                    i6 = Long.compare(l0, l6);
                    if (i6 >= 0) { block = 53; continue; }
                case 35:
                    o6 = ((api.Z8.Segment) o2).a;
                    i7 = ((api.Z8.Segment) o2).b;
                    l7 = (long) i7;
                    l7 = l7 + arg2;
                    l7 = l7 - l0;
                    iA2 = (int) l7;
                    iA3 = ((api.Z8.Segment) o2).c;
                case 36:
                    if (iA2 >= iA3) { block = 41; continue; }
                case 37:
                    i7 = ((byte[]) o6)[iA2];
                    if (i7 == i5) { block = 16; continue; }
                case 38:
                    if (i7 != iA1) { block = 40; continue; }
                case 39:
                    block = 16; continue;
                case 40:
                    iA2 = iA2 + 1;
                    block = 36; continue;
                case 41:
                    iA2 = ((api.Z8.Segment) o2).c;
                    iA3 = ((api.Z8.Segment) o2).b;
                    iA2 = iA2 - iA3;
                    arg2 = (long) iA2;
                    l0 = l0 + arg2;
                    o2 = ((api.Z8.Segment) o2).f;
                    api.kotlin.jvm.internal.Intrinsics.d(o2);
                    arg2 = l0;
                    block = 34; continue;
                case 42:
                    targetBytes = ((api.Z8.ByteString) targetBytes).n();
                case 43:
                    l5 = ((api.Z8.Buffer) self).getSize();
                    i5 = Long.compare(l0, l5);
                    if (i5 >= 0) { block = 53; continue; }
                case 44:
                    o5 = ((api.Z8.Segment) o2).a;
                    i6 = ((api.Z8.Segment) o2).b;
                    l8 = (long) i6;
                    l8 = l8 + arg2;
                    l8 = l8 - l0;
                    iA2 = (int) l8;
                    iA3 = ((api.Z8.Segment) o2).c;
                case 45:
                    if (iA2 >= iA3) { block = 52; continue; }
                case 46:
                    i6 = ((byte[]) o5)[iA2];
                    i8 = java.lang.reflect.Array.getLength(targetBytes);
                    i9 = i7;
                case 47:
                    if (i9 >= i8) { block = 51; continue; }
                case 48:
                    i10 = ((byte[]) targetBytes)[i9];
                    if (i6 != i10) { block = 50; continue; }
                case 49:
                    block = 26; continue;
                case 50:
                    i9 = i9 + 1;
                    block = 47; continue;
                case 51:
                    iA2 = iA2 + 1;
                    block = 45; continue;
                case 52:
                    iA2 = ((api.Z8.Segment) o2).c;
                    iA3 = ((api.Z8.Segment) o2).b;
                    iA2 = iA2 - iA3;
                    arg2 = (long) iA2;
                    l0 = l0 + arg2;
                    o2 = ((api.Z8.Segment) o2).f;
                    api.kotlin.jvm.internal.Intrinsics.d(o2);
                    arg2 = l0;
                    block = 43; continue;
                case 53:
                    return l3;
                case 54:
                    targetBytes = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) targetBytes).$init();
                    o0 = "fromIndex < 0: ";
                    ((api.java.lang.StringBuilder) targetBytes).append(o0);
                    ((api.java.lang.StringBuilder) targetBytes).append(arg2);
                    targetBytes = ((api.java.lang.StringBuilder) targetBytes).$toString();
                    oA2 = api.java.lang.IllegalArgumentException.$allocate();
                    targetBytes = ((api.java.lang.Object) targetBytes).$toString();
                    ((api.java.lang.IllegalArgumentException) oA2).$init(targetBytes);
                    throw (Throwable) oA2;
            }
        }
    }

    /** n()J */
    public static long n(Object self) throws Throwable {
        Object o2 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.Z8.Buffer) self).getSize();
                    l2 = 0L;
                    i4 = Long.compare(l0, l2);
                    if (i4 != 0) { block = 2; continue; }
                case 1:
                    block = 6; continue;
                case 2:
                    o2 = ((api.Z8.Buffer) self).head;
                    api.kotlin.jvm.internal.Intrinsics.d(o2);
                    o2 = ((api.Z8.Segment) o2).g;
                    api.kotlin.jvm.internal.Intrinsics.d(o2);
                    i3 = ((api.Z8.Segment) o2).c;
                    i4 = 8192;
                    if (i3 >= i4) { block = 5; continue; }
                case 3:
                    i4 = ((api.Z8.Segment) o2).e;
                    if (i4 == 0) { block = 5; continue; }
                case 4:
                    i2 = ((api.Z8.Segment) o2).b;
                    i3 = i3 - i2;
                    l2 = (long) i3;
                    l0 = l0 - l2;
                case 5:
                    l2 = l0;
                case 6:
                    return l2;
            }
        }
    }

    /** o()Ljava/io/InputStream; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.Z8.Buffer$b.$allocate();
        ((api.Z8.Buffer$b) o0).$init(self);
        return o0;
    }

    /** p()LZ8/b; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        long l1 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.Z8.Buffer.$allocate();
                    ((api.Z8.Buffer) o0).$init();
                    l1 = ((api.Z8.Buffer) self).getSize();
                    l3 = 0L;
                    i1 = Long.compare(l1, l3);
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    block = 6; continue;
                case 2:
                    o1 = ((api.Z8.Buffer) self).head;
                    api.kotlin.jvm.internal.Intrinsics.d(o1);
                    o2 = ((api.Z8.Segment) o1).d();
                    ((api.Z8.Buffer) o0).head = o2;
                    ((api.Z8.Segment) o2).g = o2;
                    ((api.Z8.Segment) o2).f = o2;
                    o3 = ((api.Z8.Segment) o1).f;
                case 3:
                    if (o3 == o1) { block = 5; continue; }
                case 4:
                    o4 = ((api.Z8.Segment) o2).g;
                    api.kotlin.jvm.internal.Intrinsics.d(o4);
                    api.kotlin.jvm.internal.Intrinsics.d(o3);
                    o5 = ((api.Z8.Segment) o3).d();
                    ((api.Z8.Segment) o4).c(o5);
                    o3 = ((api.Z8.Segment) o3).f;
                    block = 3; continue;
                case 5:
                    l1 = ((api.Z8.Buffer) self).getSize();
                    ((api.Z8.Buffer) o0).setSize(l1);
                case 6:
                    return o0;
            }
        }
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
        o0 = api.N8.Charsets.b;
        oA1 = ((api.Z8.Buffer) self).S0(byteCount, o0);
        return oA1;
    }

    /** r0()I */
    public static int r0(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.Z8.Buffer) self).Q0();
        i0 = api.Z8.Util.e(i0);
        return i0;
    }

    /** read(Ljava/nio/ByteBuffer;)I */
    public static int read(Object self, Object sink) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        long l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "sink";
                    api.kotlin.jvm.internal.Intrinsics.g(sink, o0);
                    o0 = ((api.Z8.Buffer) self).head;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    iA1 = -1;
                    return iA1;
                case 2:
                    i1 = ((api.java.nio.Buffer) sink).remaining();
                    i2 = ((api.Z8.Segment) o0).c;
                    i3 = ((api.Z8.Segment) o0).b;
                    i2 = i2 - i3;
                    i1 = api.java.lang.Math.min(i1, i2);
                    o2 = ((api.Z8.Segment) o0).a;
                    i3 = ((api.Z8.Segment) o0).b;
                    ((api.java.nio.ByteBuffer) sink).put(o2, i3, i1);
                    iA1 = ((api.Z8.Segment) o0).b;
                    iA1 = iA1 + i1;
                    ((api.Z8.Segment) o0).b = iA1;
                    l2 = ((api.Z8.Buffer) self).size;
                    l4 = (long) i1;
                    l2 = l2 - l4;
                    ((api.Z8.Buffer) self).size = l2;
                    i2 = ((api.Z8.Segment) o0).c;
                    if (iA1 != i2) { block = 4; continue; }
                case 3:
                    sink = ((api.Z8.Segment) o0).b();
                    ((api.Z8.Buffer) self).head = sink;
                    api.Z8.SegmentPool.b(o0);
                case 4:
                    return i1;
            }
        }
    }

    /** read([BII)I */
    public static int read2(Object self, Object sink, int offset, int byteCount) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        long l1 = 0L, l3 = 0L, l5 = 0L, lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "sink";
                    api.kotlin.jvm.internal.Intrinsics.g(sink, o0);
                    i0 = java.lang.reflect.Array.getLength(sink);
                    l1 = (long) i0;
                    l3 = (long) offset;
                    l5 = (long) byteCount;
                    api.Z8.Util.b(l1, l3, l5);
                    o0 = ((api.Z8.Buffer) self).head;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    iA1 = -1;
                    block = 5; continue;
                case 2:
                    i1 = ((api.Z8.Segment) o0).c;
                    i2 = ((api.Z8.Segment) o0).b;
                    i1 = i1 - i2;
                    byteCount = api.java.lang.Math.min(byteCount, i1);
                    o1 = ((api.Z8.Segment) o0).a;
                    i2 = ((api.Z8.Segment) o0).b;
                    i3 = i2 + byteCount;
                    api.f7.i.g(o1, sink, offset, i2, i3);
                    iA1 = ((api.Z8.Segment) o0).b;
                    iA1 = iA1 + byteCount;
                    ((api.Z8.Segment) o0).b = iA1;
                    lA1 = ((api.Z8.Buffer) self).getSize();
                    l1 = (long) byteCount;
                    lA1 = lA1 - l1;
                    ((api.Z8.Buffer) self).setSize(lA1);
                    iA1 = ((api.Z8.Segment) o0).b;
                    offset = ((api.Z8.Segment) o0).c;
                    if (iA1 != offset) { block = 4; continue; }
                case 3:
                    sink = ((api.Z8.Segment) o0).b();
                    ((api.Z8.Buffer) self).head = sink;
                    api.Z8.SegmentPool.b(o0);
                case 4:
                    iA1 = byteCount;
                case 5:
                    return iA1;
            }
        }
    }

    /** readByte()B */
    public static int readByte(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0;
        long l0 = 0L, l2 = 0L, l5 = 0L, l7 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.Z8.Buffer) self).getSize();
                    l2 = 0L;
                    i0 = Long.compare(l0, l2);
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.Z8.Buffer) self).head;
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    i1 = ((api.Z8.Segment) o0).b;
                    i2 = ((api.Z8.Segment) o0).c;
                    o3 = ((api.Z8.Segment) o0).a;
                    i4 = i1 + 1;
                    i1 = ((byte[]) o3)[i1];
                    l5 = ((api.Z8.Buffer) self).getSize();
                    l7 = 1L;
                    l5 = l5 - l7;
                    ((api.Z8.Buffer) self).setSize(l5);
                    if (i4 != i2) { block = 3; continue; }
                case 2:
                    o2 = ((api.Z8.Segment) o0).b();
                    ((api.Z8.Buffer) self).head = o2;
                    api.Z8.SegmentPool.b(o0);
                    block = 4; continue;
                case 3:
                    ((api.Z8.Segment) o0).b = i4;
                case 4:
                    return i1;
                case 5:
                    o0 = api.java.io.EOFException.$allocate();
                    ((api.java.io.EOFException) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }

    /** s0(LZ8/b$a;)LZ8/b$a; */
    public static Object s0(Object self, Object unsafeCursor) throws Throwable {
        Object o0 = null;
        o0 = "unsafeCursor";
        api.kotlin.jvm.internal.Intrinsics.g(unsafeCursor, o0);
        unsafeCursor = api.a9.Buffer.a(self, unsafeCursor);
        return unsafeCursor;
    }

    /** skip(J)V */
    public static void skip(Object self, long byteCount) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = 0L;
                    i0 = Long.compare(byteCount, l0);
                    if (i0 <= 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.Z8.Buffer) self).head;
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    i1 = ((api.Z8.Segment) o0).c;
                    i2 = ((api.Z8.Segment) o0).b;
                    i1 = i1 - i2;
                    l1 = (long) i1;
                    l1 = api.java.lang.Math.min(byteCount, l1);
                    i1 = (int) l1;
                    l2 = ((api.Z8.Buffer) self).getSize();
                    l4 = (long) i1;
                    l2 = l2 - l4;
                    ((api.Z8.Buffer) self).setSize(l2);
                    byteCount = byteCount - l4;
                    i2 = ((api.Z8.Segment) o0).b;
                    i2 = i2 + i1;
                    ((api.Z8.Segment) o0).b = i2;
                    i1 = ((api.Z8.Segment) o0).c;
                    if (i2 != i1) { block = 0; continue; }
                case 3:
                    o1 = ((api.Z8.Segment) o0).b();
                    ((api.Z8.Buffer) self).head = o1;
                    api.Z8.SegmentPool.b(o0);
                    block = 0; continue;
                case 4:
                    oA1 = api.java.io.EOFException.$allocate();
                    ((api.java.io.EOFException) oA1).$init();
                    throw (Throwable) oA1;
                case 5:
                    return;
            }
        }
    }

    /** t()LZ8/b; */
    public static Object t(Object self) throws Throwable {
        return self;
    }

    /** t0(LZ8/b;J)J */
    public static long t0(Object self, Object sink, long arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0, i2 = 0;
        long l0 = 0L, l2 = 0L, lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "sink";
                    api.kotlin.jvm.internal.Intrinsics.g(sink, o0);
                    l0 = 0L;
                    i2 = Long.compare(arg2, l0);
                    if (i2 < 0) { block = 7; continue; }
                case 1:
                    l2 = ((api.Z8.Buffer) self).getSize();
                    i0 = Long.compare(l2, l0);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    lA1 = -1L;
                    block = 6; continue;
                case 3:
                    l0 = ((api.Z8.Buffer) self).getSize();
                    i0 = Long.compare(arg2, l0);
                    if (i0 <= 0) { block = 5; continue; }
                case 4:
                    arg2 = ((api.Z8.Buffer) self).getSize();
                case 5:
                    ((api.Z8.Buffer) sink).j0(self, arg2);
                    lA1 = arg2;
                case 6:
                    return lA1;
                case 7:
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
        Object o0 = null;
        o0 = ((api.Z8.Buffer) self).W0();
        o0 = ((api.Z8.ByteString) o0).$toString();
        return o0;
    }

    /** u(J)LZ8/e; */
    public static Object u(Object self, long arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA2 = null;
        int i0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = 0L;
                    i0 = Long.compare(arg1, l0);
                    if (i0 < 0) { block = 8; continue; }
                case 1:
                    l0 = 2147483647L;
                    i0 = Long.compare(arg1, l0);
                    if (i0 > 0) { block = 8; continue; }
                case 2:
                    l0 = ((api.Z8.Buffer) self).getSize();
                    i0 = Long.compare(l0, arg1);
                    if (i0 < 0) { block = 7; continue; }
                case 3:
                    l0 = 4096L;
                    i0 = Long.compare(arg1, l0);
                    if (i0 < 0) { block = 5; continue; }
                case 4:
                    i0 = (int) arg1;
                    o0 = ((api.Z8.Buffer) self).X0(i0);
                    ((api.Z8.Buffer) self).skip(arg1);
                    block = 6; continue;
                case 5:
                    o0 = api.Z8.ByteString.$allocate();
                    oA1 = ((api.Z8.Buffer) self).E0(arg1);
                    ((api.Z8.ByteString) o0).$init(oA1);
                case 6:
                    return o0;
                case 7:
                    oA1 = api.java.io.EOFException.$allocate();
                    ((api.java.io.EOFException) oA1).$init();
                    throw (Throwable) oA1;
                case 8:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "byteCount: ";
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

    /** v(LZ8/b;JJ)LZ8/b; */
    public static Object v(Object self, Object out, long offset, long byteCount) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, oA2 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA2 = 0, iA3 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L, l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "out";
                    api.kotlin.jvm.internal.Intrinsics.g(out, o0);
                    l1 = ((api.Z8.Buffer) self).getSize();
                    l3 = offset;
                    l5 = byteCount;
                    api.Z8.Util.b(l1, l3, l5);
                    l0 = 0L;
                    i2 = Long.compare(byteCount, l0);
                    if (i2 != 0) { block = 2; continue; }
                case 1:
                    block = 10; continue;
                case 2:
                    l2 = ((api.Z8.Buffer) out).getSize();
                    l2 = l2 + byteCount;
                    ((api.Z8.Buffer) out).setSize(l2);
                    o2 = ((api.Z8.Buffer) self).head;
                case 3:
                    api.kotlin.jvm.internal.Intrinsics.d(o2);
                    i3 = ((api.Z8.Segment) o2).c;
                    i4 = ((api.Z8.Segment) o2).b;
                    i5 = i3 - i4;
                    l5 = (long) i5;
                    i5 = Long.compare(offset, l5);
                    if (i5 < 0) { block = 5; continue; }
                case 4:
                    i3 = i3 - i4;
                    l3 = (long) i3;
                    offset = offset - l3;
                    o2 = ((api.Z8.Segment) o2).f;
                    block = 3; continue;
                case 5:
                    i3 = Long.compare(byteCount, l0);
                    if (i3 <= 0) { block = 10; continue; }
                case 6:
                    api.kotlin.jvm.internal.Intrinsics.d(o2);
                    o3 = ((api.Z8.Segment) o2).d();
                    i4 = ((api.Z8.Segment) o3).b;
                    iA2 = (int) offset;
                    i4 = i4 + iA2;
                    ((api.Z8.Segment) o3).b = i4;
                    iA2 = (int) byteCount;
                    i4 = i4 + iA2;
                    iA2 = ((api.Z8.Segment) o3).c;
                    iA2 = api.java.lang.Math.min(i4, iA2);
                    ((api.Z8.Segment) o3).c = iA2;
                    oA2 = ((api.Z8.Buffer) out).head;
                    if (oA2 != null) { block = 8; continue; }
                case 7:
                    ((api.Z8.Segment) o3).g = o3;
                    ((api.Z8.Segment) o3).f = o3;
                    ((api.Z8.Buffer) out).head = o3;
                    block = 9; continue;
                case 8:
                    api.kotlin.jvm.internal.Intrinsics.d(oA2);
                    oA2 = ((api.Z8.Segment) oA2).g;
                    api.kotlin.jvm.internal.Intrinsics.d(oA2);
                    ((api.Z8.Segment) oA2).c(o3);
                case 9:
                    iA2 = ((api.Z8.Segment) o3).c;
                    iA3 = ((api.Z8.Segment) o3).b;
                    iA2 = iA2 - iA3;
                    offset = (long) iA2;
                    byteCount = byteCount - offset;
                    o2 = ((api.Z8.Segment) o2).f;
                    offset = l0;
                    block = 5; continue;
                case 10:
                    return self;
            }
        }
    }

    /** w()LZ8/c; */
    public static Object w(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Z8.Buffer) self).D();
        return o0;
    }

    /** write(Ljava/nio/ByteBuffer;)I */
    public static int write(Object self, Object source) throws Throwable {
        Object o0 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        long l1 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "source";
                    api.kotlin.jvm.internal.Intrinsics.g(source, o0);
                    i0 = ((api.java.nio.Buffer) source).remaining();
                    i1 = i0;
                case 1:
                    if (i1 <= 0) { block = 3; continue; }
                case 2:
                    i2 = 1;
                    o2 = ((api.Z8.Buffer) self).Y0(i2);
                    i3 = ((api.Z8.Segment) o2).c;
                    i3 = 8192 - i3;
                    i3 = api.java.lang.Math.min(i1, i3);
                    o4 = ((api.Z8.Segment) o2).a;
                    i5 = ((api.Z8.Segment) o2).c;
                    ((api.java.nio.ByteBuffer) source).get(o4, i5, i3);
                    i1 = i1 - i3;
                    i4 = ((api.Z8.Segment) o2).c;
                    i4 = i4 + i3;
                    ((api.Z8.Segment) o2).c = i4;
                    block = 1; continue;
                case 3:
                    l1 = ((api.Z8.Buffer) self).size;
                    l3 = (long) i0;
                    l1 = l1 + l3;
                    ((api.Z8.Buffer) self).size = l1;
                    return i0;
            }
        }
    }

    /** x0()[B */
    public static Object x0(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        l0 = ((api.Z8.Buffer) self).getSize();
        o0 = ((api.Z8.Buffer) self).E0(l0);
        return o0;
    }

    /** y(LZ8/j;)I */
    public static int y(Object self, Object options) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "options";
                    api.kotlin.jvm.internal.Intrinsics.g(options, o0);
                    i0 = 2;
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    i0 = api.a9.Buffer.d(self, options, i2, i0, o1);
                    i1 = -1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i0 = i1;
                    block = 3; continue;
                case 2:
                    options = ((api.Z8.Options) options).getByteStrings();
                    options = ((Object[]) options)[i0];
                    iA1 = ((api.Z8.ByteString) options).getSize();
                    l1 = (long) iA1;
                    ((api.Z8.Buffer) self).skip(l1);
                case 3:
                    return i0;
            }
        }
    }
}
