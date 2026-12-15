package lowered.Z8;

/** SegmentedByteString.kt (Z8.q) */
public final class SegmentedByteString {
    /** [[B */
    public transient byte[][] m;
    /** [I */
    public transient int[] n;

    /** <init>([[B[I)V */
    public static void initialize(Object self, Object segments, Object directory) throws Throwable {
        Object o0 = null;
        o0 = "segments";
        api.kotlin.jvm.internal.Intrinsics.g(segments, o0);
        o0 = "directory";
        api.kotlin.jvm.internal.Intrinsics.g(directory, o0);
        o0 = api.Z8.ByteString.l;
        o0 = ((api.Z8.ByteString) o0).getData();
        ((api.Z8.ByteString) self).$init(o0);
        ((api.Z8.SegmentedByteString) self).segments = segments;
        ((api.Z8.SegmentedByteString) self).directory = directory;
        return;
    }

    /** A()[B */
    public static Object A(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.Z8.ByteString) self).getSize();
                    o0 = new byte[i0];
                    o1 = ((api.Z8.SegmentedByteString) self).getSegments();
                    i1 = java.lang.reflect.Array.getLength(o1);
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                    i4 = i3;
                case 1:
                    if (i2 >= i1) { block = 3; continue; }
                case 2:
                    o5 = ((api.Z8.SegmentedByteString) self).getDirectory();
                    i6 = i1 + i2;
                    i5 = ((int[]) o5)[i6];
                    o6 = ((api.Z8.SegmentedByteString) self).getDirectory();
                    i6 = ((int[]) o6)[i2];
                    o7 = ((api.Z8.SegmentedByteString) self).getSegments();
                    o7 = ((Object[]) o7)[i2];
                    i3 = i6 - i3;
                    i8 = i5 + i3;
                    api.f7.i.g(o7, o0, i4, i5, i8);
                    i4 = i4 + i3;
                    i2 = i2 + 1;
                    i3 = i6;
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** B()LZ8/e; */
    public static Object B(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.Z8.ByteString.$allocate();
        o1 = ((api.Z8.SegmentedByteString) self).A();
        ((api.Z8.ByteString) o0).$init(o1);
        return o0;
    }

    /** d(I[BII)V */
    public static void d(Object self, int offset, Object target, int targetOffset, int byteCount) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        long l1 = 0L, l3 = 0L, l5 = 0L, l7 = 0L, l9 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "target";
                    api.kotlin.jvm.internal.Intrinsics.g(target, o0);
                    i0 = ((api.Z8.ByteString) self).getSize();
                    l1 = (long) i0;
                    l3 = (long) offset;
                    l9 = (long) byteCount;
                    l5 = l9;
                    api.Z8.Util.b(l1, l3, l5);
                    i0 = java.lang.reflect.Array.getLength(target);
                    l5 = (long) i0;
                    l7 = (long) targetOffset;
                    api.Z8.Util.b(l5, l7, l9);
                    byteCount = byteCount + offset;
                    i0 = api.a9.SegmentedByteString.b(self, offset);
                case 1:
                    if (offset >= byteCount) { block = 6; continue; }
                case 2:
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    i1 = 0;
                    o1 = null;
                    block = 5; continue;
                case 4:
                    o1 = ((api.Z8.SegmentedByteString) self).getDirectory();
                    i2 = i0 + -1;
                    i1 = ((int[]) o1)[i2];
                case 5:
                    o2 = ((api.Z8.SegmentedByteString) self).getDirectory();
                    i2 = ((int[]) o2)[i0];
                    i2 = i2 - i1;
                    o3 = ((api.Z8.SegmentedByteString) self).getDirectory();
                    o4 = ((api.Z8.SegmentedByteString) self).getSegments();
                    i4 = java.lang.reflect.Array.getLength(o4);
                    i4 = i4 + i0;
                    i3 = ((int[]) o3)[i4];
                    i2 = i2 + i1;
                    i2 = api.java.lang.Math.min(byteCount, i2);
                    i2 = i2 - offset;
                    i1 = offset - i1;
                    i3 = i3 + i1;
                    o1 = ((api.Z8.SegmentedByteString) self).getSegments();
                    o1 = ((Object[]) o1)[i0];
                    i4 = i3 + i2;
                    api.f7.i.g(o1, target, targetOffset, i3, i4);
                    targetOffset = targetOffset + i2;
                    offset = offset + i2;
                    i0 = i0 + 1;
                    block = 1; continue;
                case 6:
                    return;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (other != self) { block = 2; continue; }
                case 1:
                    block = 7; continue;
                case 2:
                    i1 = (other instanceof api.Z8.ByteString ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 6; continue; }
                case 3:
                    other = bridge.Runtime.cast(other, api.Z8.ByteString.class);
                    i1 = ((api.Z8.ByteString) other).getSize();
                    i3 = ((api.Z8.ByteString) self).getSize();
                    if (i1 != i3) { block = 6; continue; }
                case 4:
                    i1 = ((api.Z8.ByteString) self).getSize();
                    iA1 = ((api.Z8.SegmentedByteString) self).p(i2, other, i2, i1);
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i0 = i2;
                case 7:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.Z8.ByteString) self).getHashCode();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 9; continue;
                case 2:
                    o0 = ((api.Z8.SegmentedByteString) self).getSegments();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    i3 = i1;
                case 3:
                    if (i1 >= i0) { block = 8; continue; }
                case 4:
                    o4 = ((api.Z8.SegmentedByteString) self).getDirectory();
                    i5 = i0 + i1;
                    i4 = ((int[]) o4)[i5];
                    o5 = ((api.Z8.SegmentedByteString) self).getDirectory();
                    i5 = ((int[]) o5)[i1];
                    o6 = ((api.Z8.SegmentedByteString) self).getSegments();
                    o6 = ((Object[]) o6)[i1];
                    i3 = i5 - i3;
                    i3 = i3 + i4;
                case 5:
                    if (i4 >= i3) { block = 7; continue; }
                case 6:
                    i2 = i2 * 31;
                    i7 = ((byte[]) o6)[i4];
                    i2 = i2 + i7;
                    i4 = i4 + 1;
                    block = 5; continue;
                case 7:
                    i1 = i1 + 1;
                    i3 = i5;
                    block = 3; continue;
                case 8:
                    ((api.Z8.ByteString) self).setHashCode(i2);
                    i0 = i2;
                case 9:
                    return i0;
            }
        }
    }

    /** k()I */
    public static int k(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.Z8.SegmentedByteString) self).getDirectory();
        o1 = ((api.Z8.SegmentedByteString) self).getSegments();
        i1 = java.lang.reflect.Array.getLength(o1);
        i1 = i1 + -1;
        i0 = ((int[]) o0)[i1];
        return i0;
    }

    /** m()Ljava/lang/String; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Z8.SegmentedByteString) self).B();
        o0 = ((api.Z8.ByteString) o0).m();
        return o0;
    }

    /** n()[B */
    public static Object n(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Z8.SegmentedByteString) self).A();
        return o0;
    }

    /** o(I)B */
    public static int o(Object self, int pos) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        long l1 = 0L, l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Z8.SegmentedByteString) self).getDirectory();
                    o1 = ((api.Z8.SegmentedByteString) self).getSegments();
                    i1 = java.lang.reflect.Array.getLength(o1);
                    i1 = i1 + -1;
                    i0 = ((int[]) o0)[i1];
                    l1 = (long) i0;
                    l3 = (long) pos;
                    l5 = 1L;
                    api.Z8.Util.b(l1, l3, l5);
                    i0 = api.a9.SegmentedByteString.b(self, pos);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    block = 3; continue;
                case 2:
                    o1 = ((api.Z8.SegmentedByteString) self).getDirectory();
                    i2 = i0 + -1;
                    i1 = ((int[]) o1)[i2];
                case 3:
                    o2 = ((api.Z8.SegmentedByteString) self).getDirectory();
                    o3 = ((api.Z8.SegmentedByteString) self).getSegments();
                    i3 = java.lang.reflect.Array.getLength(o3);
                    i3 = i3 + i0;
                    i2 = ((int[]) o2)[i3];
                    o3 = ((api.Z8.SegmentedByteString) self).getSegments();
                    o0 = ((Object[]) o3)[i0];
                    pos = pos - i1;
                    pos = pos + i2;
                    pos = ((byte[]) o0)[pos];
                    return pos;
            }
        }
    }

    /** p(ILZ8/e;II)Z */
    public static int p(Object self, int offset, Object other, int otherOffset, int byteCount) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "other";
                    api.kotlin.jvm.internal.Intrinsics.g(other, o0);
                    i0 = 0;
                    o0 = null;
                    if (offset < 0) { block = 12; continue; }
                case 1:
                    i1 = ((api.Z8.ByteString) self).getSize();
                    i1 = i1 - byteCount;
                    if (offset <= i1) { block = 3; continue; }
                case 2:
                    block = 12; continue;
                case 3:
                    byteCount = byteCount + offset;
                    i1 = api.a9.SegmentedByteString.b(self, offset);
                case 4:
                    if (offset >= byteCount) { block = 11; continue; }
                case 5:
                    if (i1 != 0) { block = 7; continue; }
                case 6:
                    i2 = i0;
                    block = 8; continue;
                case 7:
                    o2 = ((api.Z8.SegmentedByteString) self).getDirectory();
                    i3 = i1 + -1;
                    i2 = ((int[]) o2)[i3];
                case 8:
                    o3 = ((api.Z8.SegmentedByteString) self).getDirectory();
                    i3 = ((int[]) o3)[i1];
                    i3 = i3 - i2;
                    o4 = ((api.Z8.SegmentedByteString) self).getDirectory();
                    o5 = ((api.Z8.SegmentedByteString) self).getSegments();
                    i5 = java.lang.reflect.Array.getLength(o5);
                    i5 = i5 + i1;
                    i4 = ((int[]) o4)[i5];
                    i3 = i3 + i2;
                    i3 = api.java.lang.Math.min(byteCount, i3);
                    i3 = i3 - offset;
                    i2 = offset - i2;
                    i4 = i4 + i2;
                    o2 = ((api.Z8.SegmentedByteString) self).getSegments();
                    o2 = ((Object[]) o2)[i1];
                    i2 = ((api.Z8.ByteString) other).q(otherOffset, o2, i4, i3);
                    if (i2 != 0) { block = 10; continue; }
                case 9:
                    block = 12; continue;
                case 10:
                    otherOffset = otherOffset + i3;
                    offset = offset + i3;
                    i1 = i1 + 1;
                    block = 4; continue;
                case 11:
                    i0 = 1;
                case 12:
                    return i0;
            }
        }
    }

    /** q(I[BII)Z */
    public static int q(Object self, int offset, Object other, int otherOffset, int byteCount) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "other";
                    api.kotlin.jvm.internal.Intrinsics.g(other, o0);
                    i0 = 0;
                    o0 = null;
                    if (offset < 0) { block = 14; continue; }
                case 1:
                    i1 = ((api.Z8.ByteString) self).getSize();
                    i1 = i1 - byteCount;
                    if (offset > i1) { block = 14; continue; }
                case 2:
                    if (otherOffset < 0) { block = 14; continue; }
                case 3:
                    i1 = java.lang.reflect.Array.getLength(other);
                    i1 = i1 - byteCount;
                    if (otherOffset <= i1) { block = 5; continue; }
                case 4:
                    block = 14; continue;
                case 5:
                    byteCount = byteCount + offset;
                    i1 = api.a9.SegmentedByteString.b(self, offset);
                case 6:
                    if (offset >= byteCount) { block = 13; continue; }
                case 7:
                    if (i1 != 0) { block = 9; continue; }
                case 8:
                    i2 = i0;
                    block = 10; continue;
                case 9:
                    o2 = ((api.Z8.SegmentedByteString) self).getDirectory();
                    i3 = i1 + -1;
                    i2 = ((int[]) o2)[i3];
                case 10:
                    o3 = ((api.Z8.SegmentedByteString) self).getDirectory();
                    i3 = ((int[]) o3)[i1];
                    i3 = i3 - i2;
                    o4 = ((api.Z8.SegmentedByteString) self).getDirectory();
                    o5 = ((api.Z8.SegmentedByteString) self).getSegments();
                    i5 = java.lang.reflect.Array.getLength(o5);
                    i5 = i5 + i1;
                    i4 = ((int[]) o4)[i5];
                    i3 = i3 + i2;
                    i3 = api.java.lang.Math.min(byteCount, i3);
                    i3 = i3 - offset;
                    i2 = offset - i2;
                    i4 = i4 + i2;
                    o2 = ((api.Z8.SegmentedByteString) self).getSegments();
                    o2 = ((Object[]) o2)[i1];
                    i2 = api.Z8.Util.a(o2, i4, other, otherOffset, i3);
                    if (i2 != 0) { block = 12; continue; }
                case 11:
                    block = 14; continue;
                case 12:
                    otherOffset = otherOffset + i3;
                    offset = offset + i3;
                    i1 = i1 + 1;
                    block = 6; continue;
                case 13:
                    i0 = 1;
                case 14:
                    return i0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Z8.SegmentedByteString) self).B();
        o0 = ((api.Z8.ByteString) o0).$toString();
        return o0;
    }

    /** x(LZ8/b;II)V */
    public static void x(Object self, Object buffer, int offset, int byteCount) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        long l0 = 0L, lA2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "buffer";
                    api.kotlin.jvm.internal.Intrinsics.g(buffer, o0);
                    i0 = offset + byteCount;
                    i1 = api.a9.SegmentedByteString.b(self, offset);
                case 1:
                    if (offset >= i0) { block = 9; continue; }
                case 2:
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    i2 = 0;
                    o2 = null;
                    block = 5; continue;
                case 4:
                    o2 = ((api.Z8.SegmentedByteString) self).getDirectory();
                    i3 = i1 + -1;
                    i2 = ((int[]) o2)[i3];
                case 5:
                    o3 = ((api.Z8.SegmentedByteString) self).getDirectory();
                    i3 = ((int[]) o3)[i1];
                    i3 = i3 - i2;
                    o4 = ((api.Z8.SegmentedByteString) self).getDirectory();
                    o5 = ((api.Z8.SegmentedByteString) self).getSegments();
                    i5 = java.lang.reflect.Array.getLength(o5);
                    i5 = i5 + i1;
                    i4 = ((int[]) o4)[i5];
                    i3 = i3 + i2;
                    i3 = api.java.lang.Math.min(i0, i3);
                    i3 = i3 - offset;
                    i2 = offset - i2;
                    i7 = i4 + i2;
                    o2 = ((api.Z8.SegmentedByteString) self).getSegments();
                    o6 = ((Object[]) o2)[i1];
                    o2 = api.Z8.Segment.$allocate();
                    i8 = i7 + i3;
                    i9 = 1;
                    i10 = 0;
                    o10 = null;
                    o5 = o2;
                    ((api.Z8.Segment) o5).$init(o6, i7, i8, i9, i10);
                    o4 = ((api.Z8.Buffer) buffer).head;
                    if (o4 != null) { block = 7; continue; }
                case 6:
                    ((api.Z8.Segment) o2).g = o2;
                    ((api.Z8.Segment) o2).f = o2;
                    ((api.Z8.Buffer) buffer).head = o2;
                    block = 8; continue;
                case 7:
                    api.kotlin.jvm.internal.Intrinsics.d(o4);
                    o4 = ((api.Z8.Segment) o4).g;
                    api.kotlin.jvm.internal.Intrinsics.d(o4);
                    ((api.Z8.Segment) o4).c(o2);
                case 8:
                    offset = offset + i3;
                    i1 = i1 + 1;
                    block = 1; continue;
                case 9:
                    l0 = ((api.Z8.Buffer) buffer).getSize();
                    lA2 = (long) byteCount;
                    l0 = l0 + lA2;
                    ((api.Z8.Buffer) buffer).setSize(l0);
                    return;
            }
        }
    }

    /** y()[I */
    public static Object getDirectory(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Z8.SegmentedByteString) self).directory;
        return o0;
    }

    /** z()[[B */
    public static Object getSegments(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Z8.SegmentedByteString) self).segments;
        return o0;
    }
}
