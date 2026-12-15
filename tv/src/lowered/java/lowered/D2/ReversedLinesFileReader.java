package lowered.D2;

/** ReversedLinesFileReader.kt (D2.c) */
public final class ReversedLinesFileReader {
    public long bufferSize;
    /** Ljava/util/List; */
    public Object controlCharacters;
    public int byteDecrement;
    /** [B */
    public byte[] leftOver;
    public int avoidControlCharactersSplitBufferSize;
    public int currentLastBytePosition;
    /** [B */
    public byte[] currentData;

    /** <init>(LC2/c;JJJ)V */
    public static void initialize(Object self, Object file, long upperBound, long lowerBound, long bufferSize) throws Throwable {
        Object o0 = null, o5 = null, oA2 = null, oA3 = null;
        int iA1 = 0, iA2 = 0;
        long l1 = 0L, l3 = 0L;
        o0 = "file";
        api.kotlin.jvm.internal.Intrinsics.f(file, o0);
        o0 = self;
        l1 = upperBound;
        l3 = lowerBound;
        o5 = file;
        ((api.D2.FileChunkReaderWithBounds) o0).$init(l1, l3, o5);
        ((api.D2.ReversedLinesFileReader) self).bufferSize = bufferSize;
        file = "\r\n";
        file = api.V7.o.u(file);
        oA2 = "\n";
        oA2 = api.V7.o.u(oA2);
        oA3 = "\r";
        oA3 = api.V7.o.u(oA3);
        file = new byte[][] {(byte[]) file, (byte[]) oA2, (byte[]) oA3};
        file = api.n6.q.p(file);
        ((api.D2.ReversedLinesFileReader) self).controlCharacters = file;
        iA2 = 1;
        ((api.D2.ReversedLinesFileReader) self).byteDecrement = iA2;
        file = api.n6.q.m0(file);
        file = bridge.Runtime.cast(file, byte[].class);
        iA1 = java.lang.reflect.Array.getLength(file);
        ((api.D2.ReversedLinesFileReader) self).avoidControlCharactersSplitBufferSize = iA1;
        iA1 = -1;
        ((api.D2.ReversedLinesFileReader) self).currentLastBytePosition = iA1;
        file = ((api.D2.ReversedLinesFileReader) self).o();
        ((api.D2.ReversedLinesFileReader) self).currentData = file;
        return;
    }

    /** <init>(LC2/c;JJJILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, long arg2, long arg3, long arg4, int arg5, Object arg6) throws Throwable {
        Object o2 = null, o3 = null;
        int i0 = 0;
        long l0 = 0L, l4 = 0L, l6 = 0L, l8 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg5 & 2;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    l0 = 0L;
                    l4 = l0;
                    block = 3; continue;
                case 2:
                    l4 = arg2;
                case 3:
                    i0 = arg5 & 4;
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    l0 = ((api.C2.File) arg1).getFileSize();
                    l6 = l0;
                    block = 6; continue;
                case 5:
                    l6 = arg3;
                case 6:
                    o2 = self;
                    o3 = arg1;
                    l8 = arg4;
                    ((api.D2.ReversedLinesFileReader) o2).$init(o3, l4, l6, l8);
                    return;
            }
        }
    }

    /** k()V */
    public static void k(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.D2.ReversedLinesFileReader) self).currentLastBytePosition;
                    i0 = i0 + 1;
                    if (i0 <= 0) { block = 5; continue; }
                case 1:
                    o1 = ((api.D2.ReversedLinesFileReader) self).currentData;
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    i2 = 0;
                    o2 = null;
                    o0 = api.n6.i.k(o1, i2, i0);
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    ((api.D2.ReversedLinesFileReader) self).leftOver = o0;
                case 5:
                    i0 = -1;
                    ((api.D2.ReversedLinesFileReader) self).currentLastBytePosition = i0;
                    return;
            }
        }
    }

    /** l([BI)I */
    public static int l(Object self, Object bytes, int cursor) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.D2.ReversedLinesFileReader) self).controlCharacters;
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 12; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, byte[].class);
                    i3 = java.lang.reflect.Array.getLength(o1);
                    i4 = 1;
                    i5 = i2;
                    i6 = i4;
                case 3:
                    if (i5 >= i3) { block = 10; continue; }
                case 4:
                    i7 = ((byte[]) o1)[i5];
                    i8 = cursor + i5;
                    i9 = java.lang.reflect.Array.getLength(o1);
                    i9 = i9 - i4;
                    i8 = i8 - i9;
                    if (i8 < 0) { block = 8; continue; }
                case 5:
                    i8 = ((byte[]) bytes)[i8];
                    if (i8 != i7) { block = 8; continue; }
                case 6:
                    if (i6 == 0) { block = 8; continue; }
                case 7:
                    i6 = i4;
                    block = 9; continue;
                case 8:
                    i6 = i2;
                case 9:
                    i5 = i5 + 1;
                    block = 3; continue;
                case 10:
                    if (i6 == 0) { block = 1; continue; }
                case 11:
                    iA1 = java.lang.reflect.Array.getLength(o1);
                    return iA1;
                case 12:
                    return i2;
            }
        }
    }

    /** m()Ljava/lang/String; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.D2.ReversedLinesFileReader) self).currentData;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o0 = ((api.D2.ReversedLinesFileReader) self).n(o0);
                case 3:
                    if (o0 != null) { block = 8; continue; }
                case 4:
                    i1 = ((api.D2.FileChunkReaderWithBounds) self).f();
                    if (i1 != 0) { block = 8; continue; }
                case 5:
                    o1 = ((api.D2.ReversedLinesFileReader) self).o();
                    ((api.D2.ReversedLinesFileReader) self).currentData = o1;
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    o0 = ((api.D2.ReversedLinesFileReader) self).n(o1);
                    block = 3; continue;
                case 8:
                    return o0;
            }
        }
    }

    /** n([B)Ljava/lang/String; */
    public static Object n(Object self, Object currentData) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.D2.ReversedLinesFileReader) self).currentLastBytePosition;
                case 1:
                    i1 = -1;
                    i2 = 0;
                    o2 = null;
                    if (i0 <= i1) { block = 9; continue; }
                case 2:
                    i1 = ((api.D2.FileChunkReaderWithBounds) self).f();
                    if (i1 != 0) { block = 5; continue; }
                case 3:
                    i1 = ((api.D2.ReversedLinesFileReader) self).avoidControlCharactersSplitBufferSize;
                    if (i0 >= i1) { block = 5; continue; }
                case 4:
                    ((api.D2.ReversedLinesFileReader) self).k();
                    block = 9; continue;
                case 5:
                    i1 = ((api.D2.ReversedLinesFileReader) self).l(currentData, i0);
                    if (i1 <= 0) { block = 7; continue; }
                case 6:
                    i3 = i0 + 1;
                    i4 = ((api.D2.ReversedLinesFileReader) self).currentLastBytePosition;
                    i4 = i4 - i3;
                    i4 = i4 + 1;
                    i4 = i4 + i3;
                    currentData = api.n6.i.k(currentData, i3, i4);
                    i0 = i0 - i1;
                    ((api.D2.ReversedLinesFileReader) self).currentLastBytePosition = i0;
                    currentData = api.V7.o.r(currentData);
                    block = 10; continue;
                case 7:
                    i1 = ((api.D2.ReversedLinesFileReader) self).byteDecrement;
                    i0 = i0 - i1;
                    if (i0 >= 0) { block = 1; continue; }
                case 8:
                    ((api.D2.ReversedLinesFileReader) self).k();
                case 9:
                    currentData = o2;
                case 10:
                    i0 = ((api.D2.FileChunkReaderWithBounds) self).f();
                    if (i0 == 0) { block = 16; continue; }
                case 11:
                    o0 = ((api.D2.ReversedLinesFileReader) self).leftOver;
                    if (o0 == null) { block = 16; continue; }
                case 12:
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    currentData = api.V7.o.r(o0);
                    block = 15; continue;
                case 14:
                    currentData = o2;
                case 15:
                    ((api.D2.ReversedLinesFileReader) self).leftOver = o2;
                case 16:
                    return currentData;
            }
        }
    }

    /** o()[B */
    public static Object o(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.D2.ReversedLinesFileReader) self).bufferSize;
                    o0 = ((api.D2.FileChunkReaderWithBounds) self).g(l0);
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = -1;
                    ((api.D2.ReversedLinesFileReader) self).currentLastBytePosition = i0;
                    return o1;
                case 2:
                    o2 = ((api.D2.ReversedLinesFileReader) self).leftOver;
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i1 = i1 + -1;
                    ((api.D2.ReversedLinesFileReader) self).currentLastBytePosition = i1;
                    return o0;
                case 4:
                    o0 = api.n6.i.p(o0, o2);
                    i2 = java.lang.reflect.Array.getLength(o0);
                    i2 = i2 + -1;
                    ((api.D2.ReversedLinesFileReader) self).currentLastBytePosition = i2;
                    ((api.D2.ReversedLinesFileReader) self).leftOver = o1;
                    return o0;
            }
        }
    }
}
