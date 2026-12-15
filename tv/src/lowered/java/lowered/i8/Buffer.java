package lowered.i8;

/** Buffer.kt (i8.a) */
public final class Buffer {
    /** [B */
    public static byte[] HEX_DIGIT_BYTES;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = "0123456789abcdef";
        o0 = api.h8.v.a(o0);
        api.i8.Buffer.HEX_DIGIT_BYTES = o0;
        return;
    }

    /** a(Lh8/b;Lh8/b$a;)Lh8/b$a; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "unsafeCursor";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    arg2 = api.h8.Util.d(arg2);
                    o0 = ((api.h8.Buffer$a) arg2).e;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    ((api.h8.Buffer$a) arg2).e = arg1;
                    iA0 = 1;
                    ((api.h8.Buffer$a) arg2).i = iA0;
                    return arg2;
                case 2:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "already attached to a buffer";
                    arg2 = ((api.java.lang.Object) arg2).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** b(Lh8/o;I[BII)Z */
    public static int b(Object segment, int segmentPos, Object bytes, int bytesOffset, int bytesLimit) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "segment";
                    api.kotlin.jvm.internal.Intrinsics.f(segment, o0);
                    o0 = "bytes";
                    api.kotlin.jvm.internal.Intrinsics.f(bytes, o0);
                    i0 = ((api.h8.Segment) segment).c;
                    o1 = ((api.h8.Segment) segment).a;
                case 1:
                    if (bytesOffset >= bytesLimit) { block = 7; continue; }
                case 2:
                    if (segmentPos != i0) { block = 4; continue; }
                case 3:
                    segment = ((api.h8.Segment) segment).f;
                    api.kotlin.jvm.internal.Intrinsics.c(segment);
                    oA1 = ((api.h8.Segment) segment).a;
                    i0 = ((api.h8.Segment) segment).b;
                    i1 = ((api.h8.Segment) segment).c;
                    i4 = i1;
                    o1 = oA1;
                    segmentPos = i0;
                    i0 = i4;
                case 4:
                    i2 = ((byte[]) o1)[segmentPos];
                    i3 = ((byte[]) bytes)[bytesOffset];
                    if (i2 == i3) { block = 6; continue; }
                case 5:
                    iA0 = 0;
                    segment = null;
                    return iA0;
                case 6:
                    segmentPos = segmentPos + 1;
                    bytesOffset = bytesOffset + 1;
                    block = 1; continue;
                case 7:
                    iA0 = 1;
                    return iA0;
            }
        }
    }

    /** c(Lh8/b;Lh8/j;Z)I */
    public static int c(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null, o16 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    o1 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o1 = "options";
                    o2 = arg2;
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o1);
                    o0 = ((api.h8.Buffer) o0).head;
                    i1 = -2;
                    i3 = -1;
                    if (o0 != null) { block = 5; continue; }
                case 1:
                    if (arg3 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i1 = i3;
                case 4:
                    return i1;
                case 5:
                    o4 = ((api.h8.Segment) o0).a;
                    i5 = ((api.h8.Segment) o0).b;
                    i6 = ((api.h8.Segment) o0).c;
                    o2 = ((api.h8.Options) arg2).getTrie();
                    i7 = 0;
                    o7 = null;
                    o9 = o0;
                    i10 = i3;
                    i8 = i7;
                case 6:
                    i11 = i8 + 1;
                    i12 = ((int[]) o2)[i8];
                    i8 = i8 + 2;
                    i11 = ((int[]) o2)[i11];
                    if (i11 == i3) { block = 8; continue; }
                case 7:
                    i10 = i11;
                case 8:
                    if (o9 != null) { block = 10; continue; }
                case 9:
                    block = 21; continue;
                case 10:
                    i11 = 0;
                    o11 = null;
                    if (i12 >= 0) { block = 29; continue; }
                case 11:
                    i12 = i12 * -1;
                    i13 = i8 + i12;
                case 12:
                    i12 = i5 + 1;
                    i5 = ((byte[]) o4)[i5];
                    i5 = i5 & 255;
                    i14 = i8 + 1;
                    i8 = ((int[]) o2)[i8];
                    if (i5 == i8) { block = 14; continue; }
                case 13:
                    return i10;
                case 14:
                    if (i14 != i13) { block = 16; continue; }
                case 15:
                    i5 = 1;
                    block = 17; continue;
                case 16:
                    i5 = i7;
                case 17:
                    if (i12 != i6) { block = 25; continue; }
                case 18:
                    api.kotlin.jvm.internal.Intrinsics.c(o9);
                    o4 = ((api.h8.Segment) o9).f;
                    api.kotlin.jvm.internal.Intrinsics.c(o4);
                    i6 = ((api.h8.Segment) o4).b;
                    o8 = ((api.h8.Segment) o4).a;
                    i9 = ((api.h8.Segment) o4).c;
                    if (o4 != o0) { block = 24; continue; }
                case 19:
                    if (i5 == 0) { block = 21; continue; }
                case 20:
                    o4 = o8;
                    o8 = o11;
                    block = 26; continue;
                case 21:
                    if (arg3 == 0) { block = 23; continue; }
                case 22:
                    return i1;
                case 23:
                    return i10;
                case 24:
                    o16 = o8;
                    o8 = o4;
                    o4 = o16;
                    block = 26; continue;
                case 25:
                    o8 = o9;
                    i9 = i6;
                    i6 = i12;
                case 26:
                    if (i5 == 0) { block = 28; continue; }
                case 27:
                    i5 = ((int[]) o2)[i14];
                    i13 = i6;
                    i6 = i9;
                    o9 = o8;
                    block = 36; continue;
                case 28:
                    i5 = i6;
                    i6 = i9;
                    o9 = o8;
                    i8 = i14;
                    block = 12; continue;
                case 29:
                    i13 = i5 + 1;
                    i5 = ((byte[]) o4)[i5];
                    i5 = i5 & 255;
                    i14 = i8 + i12;
                case 30:
                    if (i8 != i14) { block = 32; continue; }
                case 31:
                    return i10;
                case 32:
                    i15 = ((int[]) o2)[i8];
                    if (i5 != i15) { block = 39; continue; }
                case 33:
                    i8 = i8 + i12;
                    i5 = ((int[]) o2)[i8];
                    if (i13 != i6) { block = 36; continue; }
                case 34:
                    o9 = ((api.h8.Segment) o9).f;
                    api.kotlin.jvm.internal.Intrinsics.c(o9);
                    i4 = ((api.h8.Segment) o9).b;
                    o6 = ((api.h8.Segment) o9).a;
                    i8 = ((api.h8.Segment) o9).c;
                    i13 = i4;
                    o4 = o6;
                    i6 = i8;
                    if (o9 != o0) { block = 36; continue; }
                case 35:
                    o9 = o11;
                case 36:
                    if (i5 < 0) { block = 38; continue; }
                case 37:
                    return i5;
                case 38:
                    i8 = -i5;
                    i5 = i13;
                    block = 6; continue;
                case 39:
                    i8 = i8 + 1;
                    block = 30; continue;
            }
        }
    }

    /** d(Lh8/b;Lh8/j;ZILjava/lang/Object;)I */
    public static int d(Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object oA2 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = 0;
                    oA2 = null;
                case 2:
                    iA0 = api.i8.Buffer.c(arg1, arg2, arg3);
                    return iA0;
            }
        }
    }
}
