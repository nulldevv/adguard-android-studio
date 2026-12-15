package lowered.com.google.crypto.tink.shaded.protobuf;

/** Utf8.java (com.google.crypto.tink.shaded.protobuf.t0$e) */
public final class Utf8$e {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.com.google.crypto.tink.shaded.protobuf.Utf8$b) self).$init();
        return;
    }

    /** e()Z */
    public static int e() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.E();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.F();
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

    /** f([BJI)I */
    public static int f(Object arg1, long arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA0 = 0, iA1 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L, l8 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.com.google.crypto.tink.shaded.protobuf.Utf8$e.g(arg1, arg2, arg3);
                    arg3 = arg3 - i0;
                    l0 = (long) i0;
                    arg2 = arg2 + l0;
                case 1:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 2:
                    l2 = 1L;
                    if (arg3 <= 0) { block = 6; continue; }
                case 3:
                    l4 = arg2 + l2;
                    i1 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.u(arg1, arg2);
                    if (i1 < 0) { block = 5; continue; }
                case 4:
                    arg3 = arg3 + -1;
                    arg2 = l4;
                    block = 2; continue;
                case 5:
                    arg2 = l4;
                case 6:
                    if (arg3 != 0) { block = 8; continue; }
                case 7:
                    return i0;
                case 8:
                    i0 = arg3 + -1;
                    i4 = -32;
                    i5 = -1;
                    i6 = -65;
                    if (i1 >= i4) { block = 16; continue; }
                case 9:
                    if (i0 != 0) { block = 11; continue; }
                case 10:
                    return i1;
                case 11:
                    arg3 = arg3 + -2;
                    i0 = -62;
                    if (i1 < i0) { block = 15; continue; }
                case 12:
                    l2 = l2 + arg2;
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.u(arg1, arg2);
                    if (iA1 <= i6) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    arg2 = l2;
                    block = 1; continue;
                case 15:
                    return i5;
                case 16:
                    i7 = -16;
                    l8 = 2L;
                    if (i1 >= i7) { block = 26; continue; }
                case 17:
                    i7 = 2;
                    if (i0 >= i7) { block = 19; continue; }
                case 18:
                    iA0 = api.com.google.crypto.tink.shaded.protobuf.Utf8$e.h(arg1, i1, arg2, i0);
                    return iA0;
                case 19:
                    arg3 = arg3 + -3;
                    l2 = l2 + arg2;
                    i0 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.u(arg1, arg2);
                    if (i0 > i6) { block = 25; continue; }
                case 20:
                    i7 = -96;
                    if (i1 != i4) { block = 22; continue; }
                case 21:
                    if (i0 < i7) { block = 25; continue; }
                case 22:
                    i4 = -19;
                    if (i1 != i4) { block = 24; continue; }
                case 23:
                    if (i0 >= i7) { block = 25; continue; }
                case 24:
                    arg2 = arg2 + l8;
                    i0 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.u(arg1, l2);
                    if (i0 <= i6) { block = 1; continue; }
                case 25:
                    return i5;
                case 26:
                    i4 = 3;
                    if (i0 >= i4) { block = 28; continue; }
                case 27:
                    iA0 = api.com.google.crypto.tink.shaded.protobuf.Utf8$e.h(arg1, i1, arg2, i0);
                    return iA0;
                case 28:
                    arg3 = arg3 + -4;
                    l2 = l2 + arg2;
                    i0 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.u(arg1, arg2);
                    if (i0 > i6) { block = 32; continue; }
                case 29:
                    i1 = i1 << 28;
                    i0 = i0 + 112;
                    i1 = i1 + i0;
                    i0 = i1 >> 30;
                    if (i0 != 0) { block = 32; continue; }
                case 30:
                    l8 = l8 + arg2;
                    i0 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.u(arg1, l2);
                    if (i0 > i6) { block = 32; continue; }
                case 31:
                    l0 = 3L;
                    arg2 = arg2 + l0;
                    i0 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.u(arg1, l8);
                    if (i0 <= i6) { block = 1; continue; }
                case 32:
                    return i5;
            }
        }
    }

    /** g([BJI)I */
    public static int g(Object arg1, long arg2, int arg3) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i4 = 0, iA1 = 0;
        long l2 = 0L, l4 = 0L, l6 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 16;
                    i1 = 0;
                    o1 = null;
                    if (arg3 >= i0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = (int) arg2;
                    i0 = i0 & 7;
                    i0 = 8 - i0;
                case 3:
                    l2 = 1L;
                    if (i1 >= i0) { block = 7; continue; }
                case 4:
                    l2 = l2 + arg2;
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.u(arg1, arg2);
                    if (iA1 >= 0) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    i1 = i1 + 1;
                    arg2 = l2;
                    block = 3; continue;
                case 7:
                    i0 = i1 + 8;
                    if (i0 > arg3) { block = 11; continue; }
                case 8:
                    l4 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.h;
                    l4 = l4 + arg2;
                    l4 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.A(arg1, l4);
                    l6 = -9187201950435737472L;
                    l4 = l4 & l6;
                    l6 = 0L;
                    i4 = Long.compare(l4, l6);
                    if (i4 == 0) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    l4 = 8L;
                    arg2 = arg2 + l4;
                    i1 = i0;
                    block = 7; continue;
                case 11:
                    if (i1 >= arg3) { block = 15; continue; }
                case 12:
                    l4 = arg2 + l2;
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.u(arg1, arg2);
                    if (iA1 >= 0) { block = 14; continue; }
                case 13:
                    return i1;
                case 14:
                    i1 = i1 + 1;
                    arg2 = l4;
                    block = 11; continue;
                case 15:
                    return arg3;
            }
        }
    }

    /** h([BIJI)I */
    public static int h(Object arg1, int arg2, long arg3, int arg4) throws Throwable {
        int i0 = 0, iA0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg4 == 0) { block = 6; continue; }
                case 1:
                    i0 = 1;
                    if (arg4 == i0) { block = 5; continue; }
                case 2:
                    i0 = 2;
                    if (arg4 != i0) { block = 4; continue; }
                case 3:
                    arg4 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.u(arg1, arg3);
                    l0 = 1L;
                    arg3 = arg3 + l0;
                    iA0 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.u(arg1, arg3);
                    iA0 = api.com.google.crypto.tink.shaded.protobuf.Utf8.b(arg2, arg4, iA0);
                    return iA0;
                case 4:
                    arg1 = api.java.lang.AssertionError.$allocate();
                    ((api.java.lang.AssertionError) arg1).$init();
                    throw (Throwable) arg1;
                case 5:
                    iA0 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.u(arg1, arg3);
                    iA0 = api.com.google.crypto.tink.shaded.protobuf.Utf8.a(arg2, iA0);
                    return iA0;
                case 6:
                    iA0 = api.com.google.crypto.tink.shaded.protobuf.Utf8.d(arg2);
                    return iA0;
            }
        }
    }

    /** a([BII)Ljava/lang/String; */
    public static Object a(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.String.$allocate();
                    o1 = api.com.google.crypto.tink.shaded.protobuf.Internal.b;
                    ((api.java.lang.String) o0).$init(arg1, arg2, arg3, o1);
                    o2 = "\ufffd";
                    i2 = ((api.java.lang.String) o0).contains(o2);
                    if (i2 != 0) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o1 = ((api.java.lang.String) o0).getBytes(o1);
                    arg3 = arg3 + arg2;
                    arg1 = api.java.util.Arrays.copyOfRange(arg1, arg2, arg3);
                    iA1 = api.java.util.Arrays.$equals$4(o1, arg1);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    return o0;
                case 4:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.d();
                    throw (Throwable) arg1;
            }
        }
    }

    /** b(Ljava/lang/CharSequence;[BII)I */
    public static int b(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null, o7 = null, o9 = null, o10 = null, o14 = null, o17 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i13 = 0, i14 = 0, i15 = 0, i18 = 0, i20 = 0;
        long l4 = 0L, l6 = 0L, l9 = 0L, l10 = 0L, l11 = 0L, l14 = 0L, l15 = 0L, l17 = 0L, l18 = 0L, l20 = 0L, l22 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    o1 = arg2;
                    i2 = arg3;
                    i3 = arg4;
                    l4 = (long) i2;
                    l6 = (long) i3;
                    l6 = l6 + l4;
                    i8 = ((api.java.lang.CharSequence) arg1).length();
                    o9 = " at index ";
                    o10 = "Failed writing ";
                    if (i8 > i3) { block = 34; continue; }
                case 1:
                    i11 = java.lang.reflect.Array.getLength(o1);
                    i11 = i11 - i3;
                    if (i11 < i2) { block = 34; continue; }
                case 2:
                    i2 = 0;
                    o2 = null;
                case 3:
                    l11 = 1L;
                    i3 = 128;
                    if (i2 >= i8) { block = 6; continue; }
                case 4:
                    i13 = ((api.java.lang.CharSequence) o0).charAt(i2);
                    if (i13 >= i3) { block = 6; continue; }
                case 5:
                    l11 = l11 + l4;
                    i3 = (byte) i13;
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.K(o1, l4, i3);
                    i2 = i2 + 1;
                    l4 = l11;
                    block = 3; continue;
                case 6:
                    if (i2 != i8) { block = 8; continue; }
                case 7:
                    i0 = (int) l4;
                    return i0;
                case 8:
                    if (i2 >= i8) { block = 33; continue; }
                case 9:
                    i13 = ((api.java.lang.CharSequence) o0).charAt(i2);
                    if (i13 >= i3) { block = 12; continue; }
                case 10:
                    i14 = Long.compare(l4, l6);
                    if (i14 >= 0) { block = 12; continue; }
                case 11:
                    l14 = l4 + l11;
                    i13 = (byte) i13;
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.K(o1, l4, i13);
                    l22 = l6;
                    o17 = o10;
                    l20 = l11;
                    l4 = l14;
                    o14 = o9;
                    block = 24; continue;
                case 12:
                    i14 = 2048;
                    l15 = 2L;
                    if (i13 >= i14) { block = 16; continue; }
                case 13:
                    l17 = l6 - l15;
                    i14 = Long.compare(l4, l17);
                    if (i14 > 0) { block = 16; continue; }
                case 14:
                    o14 = o9;
                    o17 = o10;
                    l9 = l4 + l11;
                    i11 = i13 >>> 6;
                    i11 = i11 | 960;
                    i11 = (byte) i11;
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.K(o1, l4, i11);
                    l4 = l4 + l15;
                    i11 = i13 & 63;
                    i11 = i11 | i3;
                    i11 = (byte) i11;
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.K(o1, l9, i11);
                case 15:
                    l22 = l6;
                    l20 = 1L;
                    block = 24; continue;
                case 16:
                    o14 = o9;
                    o17 = o10;
                    i9 = 57343;
                    i10 = 55296;
                    l11 = 3L;
                    if (i13 < i10) { block = 18; continue; }
                case 17:
                    if (i9 >= i13) { block = 20; continue; }
                case 18:
                    l18 = l6 - l11;
                    i18 = Long.compare(l4, l18);
                    if (i18 > 0) { block = 20; continue; }
                case 19:
                    l18 = 1L;
                    l9 = l4 + l18;
                    i11 = i13 >>> 12;
                    i11 = i11 | 480;
                    i11 = (byte) i11;
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.K(o1, l4, i11);
                    l11 = l4 + l15;
                    i15 = i13 >>> 6;
                    i15 = i15 & 63;
                    i15 = i15 | i3;
                    i15 = (byte) i15;
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.K(o1, l9, i15);
                    l9 = 3L;
                    l4 = l4 + l9;
                    i9 = i13 & 63;
                    i9 = i9 | i3;
                    i9 = (byte) i9;
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.K(o1, l11, i9);
                    block = 15; continue;
                case 20:
                    l11 = 4L;
                    l20 = l6 - l11;
                    i20 = Long.compare(l4, l20);
                    if (i20 > 0) { block = 27; continue; }
                case 21:
                    i9 = i2 + 1;
                    if (i9 == i8) { block = 26; continue; }
                case 22:
                    i2 = ((api.java.lang.CharSequence) o0).charAt(i9);
                    i10 = api.java.lang.Character.isSurrogatePair(i13, i2);
                    if (i10 == 0) { block = 25; continue; }
                case 23:
                    i2 = api.java.lang.Character.toCodePoint(i13, i2);
                    l20 = 1L;
                    l11 = l4 + l20;
                    i10 = i2 >>> 18;
                    i10 = i10 | 240;
                    i10 = (byte) i10;
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.K(o1, l4, i10);
                    l22 = l6;
                    l6 = l4 + l15;
                    i10 = i2 >>> 12;
                    i10 = i10 & 63;
                    i10 = i10 | i3;
                    i10 = (byte) i10;
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.K(o1, l11, i10);
                    l10 = 3L;
                    l11 = l4 + l10;
                    i10 = i2 >>> 6;
                    i10 = i10 & 63;
                    i10 = i10 | i3;
                    i10 = (byte) i10;
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.K(o1, l6, i10);
                    l6 = 4L;
                    l4 = l4 + l6;
                    i2 = i2 & 63;
                    i2 = i2 | i3;
                    i2 = (byte) i2;
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.K(o1, l11, i2);
                    i2 = i9;
                case 24:
                    i2 = i2 + 1;
                    o9 = o14;
                    o10 = o17;
                    l11 = l20;
                    l6 = l22;
                    block = 8; continue;
                case 25:
                    i2 = i9;
                case 26:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.Utf8$d.$allocate();
                    i2 = i2 + -1;
                    ((api.com.google.crypto.tink.shaded.protobuf.Utf8$d) o0).$init(i2, i8);
                    throw (Throwable) o0;
                case 27:
                    if (i10 > i13) { block = 32; continue; }
                case 28:
                    if (i13 > i9) { block = 32; continue; }
                case 29:
                    i1 = i2 + 1;
                    if (i1 == i8) { block = 31; continue; }
                case 30:
                    i0 = ((api.java.lang.CharSequence) o0).charAt(i1);
                    i0 = api.java.lang.Character.isSurrogatePair(i13, i0);
                    if (i0 != 0) { block = 32; continue; }
                case 31:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.Utf8$d.$allocate();
                    ((api.com.google.crypto.tink.shaded.protobuf.Utf8$d) o0).$init(i2, i8);
                    throw (Throwable) o0;
                case 32:
                    o0 = api.java.lang.ArrayIndexOutOfBoundsException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o6 = o17;
                    ((api.java.lang.StringBuilder) o1).append(o6);
                    ((api.java.lang.StringBuilder) o1).append$3(i13);
                    o7 = o14;
                    ((api.java.lang.StringBuilder) o1).append(o7);
                    ((api.java.lang.StringBuilder) o1).append(l4);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.ArrayIndexOutOfBoundsException) o0).$init(o1);
                    throw (Throwable) o0;
                case 33:
                    i0 = (int) l4;
                    return i0;
                case 34:
                    o7 = o9;
                    o6 = o10;
                    o1 = api.java.lang.ArrayIndexOutOfBoundsException.$allocate();
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(o6);
                    i8 = i8 + -1;
                    i0 = ((api.java.lang.CharSequence) o0).charAt(i8);
                    ((api.java.lang.StringBuilder) o4).append$3(i0);
                    ((api.java.lang.StringBuilder) o4).append(o7);
                    i0 = i2 + i3;
                    ((api.java.lang.StringBuilder) o4).append(i0);
                    o0 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.java.lang.ArrayIndexOutOfBoundsException) o1).$init(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** d(I[BII)I */
    public static int d(Object self, int arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object oA1 = null, oA3 = null, oA4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i8 = 0, iA2 = 0;
        long l0 = 0L, l2 = 0L, l6 = 0L, l8 = 0L, lA3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg3 | arg4;
                    i1 = java.lang.reflect.Array.getLength(arg2);
                    i1 = i1 - arg4;
                    i0 = i0 | i1;
                    if (i0 < 0) { block = 39; continue; }
                case 1:
                    l0 = (long) arg3;
                    lA3 = (long) arg4;
                    if (arg1 == 0) { block = 38; continue; }
                case 2:
                    i2 = Long.compare(l0, lA3);
                    if (i2 < 0) { block = 4; continue; }
                case 3:
                    return arg1;
                case 4:
                    i2 = (byte) arg1;
                    i3 = -32;
                    i4 = -1;
                    i5 = -65;
                    l6 = 1L;
                    if (i2 >= i3) { block = 10; continue; }
                case 5:
                    arg1 = -62;
                    if (i2 < arg1) { block = 9; continue; }
                case 6:
                    l6 = l6 + l0;
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.u(arg2, l0);
                    if (arg1 <= i5) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    l0 = l6;
                    block = 38; continue;
                case 9:
                    return i4;
                case 10:
                    i8 = -16;
                    if (i2 >= i8) { block = 24; continue; }
                case 11:
                    arg1 = arg1 >> 8;
                    arg1 = ~arg1;
                    arg1 = (byte) arg1;
                    if (arg1 != 0) { block = 15; continue; }
                case 12:
                    l8 = l0 + l6;
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.u(arg2, l0);
                    i0 = Long.compare(l8, lA3);
                    if (i0 < 0) { block = 14; continue; }
                case 13:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.Utf8.a(i2, arg1);
                    return arg1;
                case 14:
                    l0 = l8;
                case 15:
                    if (arg1 > i5) { block = 23; continue; }
                case 16:
                    i8 = -96;
                    if (i2 != i3) { block = 18; continue; }
                case 17:
                    if (arg1 < i8) { block = 23; continue; }
                case 18:
                    i3 = -19;
                    if (i2 != i3) { block = 20; continue; }
                case 19:
                    if (arg1 >= i8) { block = 23; continue; }
                case 20:
                    l2 = l0 + l6;
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.u(arg2, l0);
                    if (arg1 <= i5) { block = 22; continue; }
                case 21:
                    block = 23; continue;
                case 22:
                    l0 = l2;
                    block = 38; continue;
                case 23:
                    return i4;
                case 24:
                    i3 = arg1 >> 8;
                    i3 = ~i3;
                    i3 = (byte) i3;
                    if (i3 != 0) { block = 28; continue; }
                case 25:
                    l8 = l0 + l6;
                    i3 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.u(arg2, l0);
                    arg1 = Long.compare(l8, lA3);
                    if (arg1 < 0) { block = 27; continue; }
                case 26:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.Utf8.a(i2, i3);
                    return arg1;
                case 27:
                    arg1 = 0;
                    oA1 = null;
                    l0 = l8;
                    block = 29; continue;
                case 28:
                    arg1 = arg1 >> 16;
                    arg1 = (byte) arg1;
                case 29:
                    if (arg1 != 0) { block = 33; continue; }
                case 30:
                    l8 = l0 + l6;
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.u(arg2, l0);
                    i0 = Long.compare(l8, lA3);
                    if (i0 < 0) { block = 32; continue; }
                case 31:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.Utf8.b(i2, i3, arg1);
                    return arg1;
                case 32:
                    l0 = l8;
                case 33:
                    if (i3 > i5) { block = 37; continue; }
                case 34:
                    i2 = i2 << 28;
                    i3 = i3 + 112;
                    i2 = i2 + i3;
                    i2 = i2 >> 30;
                    if (i2 != 0) { block = 37; continue; }
                case 35:
                    if (arg1 > i5) { block = 37; continue; }
                case 36:
                    l2 = l0 + l6;
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.u(arg2, l0);
                    if (arg1 <= i5) { block = 22; continue; }
                case 37:
                    return i4;
                case 38:
                    lA3 = lA3 - l0;
                    arg1 = (int) lA3;
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.Utf8$e.f(arg2, l0, arg1);
                    return arg1;
                case 39:
                    oA1 = api.java.lang.ArrayIndexOutOfBoundsException.$allocate();
                    iA2 = java.lang.reflect.Array.getLength(arg2);
                    arg2 = api.java.lang.Integer.valueOf(iA2);
                    oA3 = api.java.lang.Integer.valueOf(arg3);
                    oA4 = api.java.lang.Integer.valueOf(arg4);
                    arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2, (api.java.lang.Object) oA3, (api.java.lang.Object) oA4};
                    oA3 = "Array length=%d, index=%d, limit=%d";
                    arg2 = api.java.lang.String.format(oA3, arg2);
                    ((api.java.lang.ArrayIndexOutOfBoundsException) oA1).$init(arg2);
                    throw (Throwable) oA1;
            }
        }
    }
}
