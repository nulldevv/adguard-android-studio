package lowered.com.google.crypto.tink.shaded.protobuf;

/** Utf8.java (com.google.crypto.tink.shaded.protobuf.t0$c) */
public final class Utf8$c {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.com.google.crypto.tink.shaded.protobuf.Utf8$b) self).$init();
        return;
    }

    /** e([BII)I */
    public static int e(Object arg1, int arg2, int arg3) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 >= arg3) { block = 3; continue; }
                case 1:
                    i0 = ((byte[]) arg1)[arg2];
                    if (i0 < 0) { block = 3; continue; }
                case 2:
                    arg2 = arg2 + 1;
                    block = 0; continue;
                case 3:
                    if (arg2 < arg3) { block = 5; continue; }
                case 4:
                    iA0 = 0;
                    arg1 = null;
                    block = 6; continue;
                case 5:
                    iA0 = api.com.google.crypto.tink.shaded.protobuf.Utf8$c.f(arg1, arg2, arg3);
                case 6:
                    return iA0;
            }
        }
    }

    /** f([BII)I */
    public static int f(Object arg1, int arg2, int arg3) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 < arg3) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
                case 2:
                    i0 = arg2 + 1;
                    i1 = ((byte[]) arg1)[arg2];
                    if (i1 >= 0) { block = 26; continue; }
                case 3:
                    i2 = -32;
                    i3 = -1;
                    i4 = -65;
                    if (i1 >= i2) { block = 9; continue; }
                case 4:
                    if (i0 < arg3) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    i2 = -62;
                    if (i1 < i2) { block = 8; continue; }
                case 7:
                    arg2 = arg2 + 2;
                    i0 = ((byte[]) arg1)[i0];
                    if (i0 <= i4) { block = 0; continue; }
                case 8:
                    return i3;
                case 9:
                    i5 = -16;
                    if (i1 >= i5) { block = 19; continue; }
                case 10:
                    i5 = arg3 + -1;
                    if (i0 < i5) { block = 12; continue; }
                case 11:
                    iA0 = api.com.google.crypto.tink.shaded.protobuf.Utf8.c(arg1, i0, arg3);
                    return iA0;
                case 12:
                    i5 = arg2 + 2;
                    i0 = ((byte[]) arg1)[i0];
                    if (i0 > i4) { block = 18; continue; }
                case 13:
                    i6 = -96;
                    if (i1 != i2) { block = 15; continue; }
                case 14:
                    if (i0 < i6) { block = 18; continue; }
                case 15:
                    i2 = -19;
                    if (i1 != i2) { block = 17; continue; }
                case 16:
                    if (i0 >= i6) { block = 18; continue; }
                case 17:
                    arg2 = arg2 + 3;
                    i0 = ((byte[]) arg1)[i5];
                    if (i0 <= i4) { block = 0; continue; }
                case 18:
                    return i3;
                case 19:
                    i2 = arg3 + -2;
                    if (i0 < i2) { block = 21; continue; }
                case 20:
                    iA0 = api.com.google.crypto.tink.shaded.protobuf.Utf8.c(arg1, i0, arg3);
                    return iA0;
                case 21:
                    i2 = arg2 + 2;
                    i0 = ((byte[]) arg1)[i0];
                    if (i0 > i4) { block = 25; continue; }
                case 22:
                    i1 = i1 << 28;
                    i0 = i0 + 112;
                    i1 = i1 + i0;
                    i0 = i1 >> 30;
                    if (i0 != 0) { block = 25; continue; }
                case 23:
                    i0 = arg2 + 3;
                    i1 = ((byte[]) arg1)[i2];
                    if (i1 > i4) { block = 25; continue; }
                case 24:
                    arg2 = arg2 + 4;
                    i0 = ((byte[]) arg1)[i0];
                    if (i0 <= i4) { block = 0; continue; }
                case 25:
                    return i3;
                case 26:
                    arg2 = i0;
                    block = 0; continue;
            }
        }
    }

    /** a([BII)Ljava/lang/String; */
    public static Object a(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o5 = null, o7 = null, oA2 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg2 | arg3;
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i1 = i1 - arg2;
                    i1 = i1 - arg3;
                    i0 = i0 | i1;
                    if (i0 < 0) { block = 27; continue; }
                case 1:
                    i0 = arg2 + arg3;
                    oA3 = new char[arg3];
                    i7 = 0;
                    o7 = null;
                    i1 = i7;
                case 2:
                    if (arg2 >= i0) { block = 6; continue; }
                case 3:
                    i2 = ((byte[]) arg1)[arg2];
                    i3 = api.com.google.crypto.tink.shaded.protobuf.Utf8$a.b(i2);
                    if (i3 != 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    arg2 = arg2 + 1;
                    i3 = i1 + 1;
                    api.com.google.crypto.tink.shaded.protobuf.Utf8$a.c(i2, oA3, i1);
                    i1 = i3;
                    block = 2; continue;
                case 6:
                    i8 = i1;
                case 7:
                    if (arg2 >= i0) { block = 26; continue; }
                case 8:
                    i1 = arg2 + 1;
                    i2 = ((byte[]) arg1)[arg2];
                    i3 = api.com.google.crypto.tink.shaded.protobuf.Utf8$a.b(i2);
                    if (i3 == 0) { block = 15; continue; }
                case 9:
                    arg2 = i8 + 1;
                    api.com.google.crypto.tink.shaded.protobuf.Utf8$a.c(i2, oA3, i8);
                case 10:
                    if (i1 >= i0) { block = 14; continue; }
                case 11:
                    i2 = ((byte[]) arg1)[i1];
                    i3 = api.com.google.crypto.tink.shaded.protobuf.Utf8$a.b(i2);
                    if (i3 != 0) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    i1 = i1 + 1;
                    i3 = arg2 + 1;
                    api.com.google.crypto.tink.shaded.protobuf.Utf8$a.c(i2, oA3, arg2);
                    arg2 = i3;
                    block = 10; continue;
                case 14:
                    i8 = arg2;
                    arg2 = i1;
                    block = 7; continue;
                case 15:
                    i3 = api.com.google.crypto.tink.shaded.protobuf.Utf8$a.d(i2);
                    if (i3 == 0) { block = 19; continue; }
                case 16:
                    if (i1 >= i0) { block = 18; continue; }
                case 17:
                    arg2 = arg2 + 2;
                    i1 = ((byte[]) arg1)[i1];
                    i3 = i8 + 1;
                    api.com.google.crypto.tink.shaded.protobuf.Utf8$a.e(i2, i1, oA3, i8);
                    i8 = i3;
                    block = 7; continue;
                case 18:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.d();
                    throw (Throwable) arg1;
                case 19:
                    i3 = api.com.google.crypto.tink.shaded.protobuf.Utf8$a.f(i2);
                    if (i3 == 0) { block = 23; continue; }
                case 20:
                    i3 = i0 + -1;
                    if (i1 >= i3) { block = 22; continue; }
                case 21:
                    i3 = arg2 + 2;
                    i1 = ((byte[]) arg1)[i1];
                    arg2 = arg2 + 3;
                    i3 = ((byte[]) arg1)[i3];
                    i4 = i8 + 1;
                    api.com.google.crypto.tink.shaded.protobuf.Utf8$a.g(i2, i1, i3, oA3, i8);
                    i8 = i4;
                    block = 7; continue;
                case 22:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.d();
                    throw (Throwable) arg1;
                case 23:
                    i3 = i0 + -2;
                    if (i1 >= i3) { block = 25; continue; }
                case 24:
                    i3 = arg2 + 2;
                    i4 = ((byte[]) arg1)[i1];
                    i1 = arg2 + 3;
                    i3 = ((byte[]) arg1)[i3];
                    arg2 = arg2 + 4;
                    i5 = ((byte[]) arg1)[i1];
                    i1 = i2;
                    i2 = i4;
                    i4 = i5;
                    o5 = oA3;
                    i6 = i8;
                    api.com.google.crypto.tink.shaded.protobuf.Utf8$a.a(i1, i2, i3, i4, o5, i6);
                    i8 = i8 + 2;
                    block = 7; continue;
                case 25:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.d();
                    throw (Throwable) arg1;
                case 26:
                    arg1 = api.java.lang.String.$allocate();
                    ((api.java.lang.String) arg1).$init(oA3, i7, i8);
                    return arg1;
                case 27:
                    o0 = api.java.lang.ArrayIndexOutOfBoundsException.$allocate();
                    iA1 = java.lang.reflect.Array.getLength(arg1);
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    oA2 = api.java.lang.Integer.valueOf(arg2);
                    oA3 = api.java.lang.Integer.valueOf(arg3);
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1, (api.java.lang.Object) oA2, (api.java.lang.Object) oA3};
                    oA2 = "buffer length=%d, index=%d, size=%d";
                    arg1 = api.java.lang.String.format(oA2, arg1);
                    ((api.java.lang.ArrayIndexOutOfBoundsException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** b(Ljava/lang/CharSequence;[BII)I */
    public static int b(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o1 = null, oA4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    arg4 = arg4 + arg3;
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = 128;
                    if (i1 >= i0) { block = 5; continue; }
                case 2:
                    i3 = i1 + arg3;
                    if (i3 >= arg4) { block = 5; continue; }
                case 3:
                    i4 = ((api.java.lang.CharSequence) arg1).charAt(i1);
                    if (i4 >= i2) { block = 5; continue; }
                case 4:
                    i2 = (byte) i4;
                    ((byte[]) arg2)[i3] = (byte) i2;
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    if (i1 != i0) { block = 7; continue; }
                case 6:
                    arg3 = arg3 + i0;
                    return arg3;
                case 7:
                    arg3 = arg3 + i1;
                case 8:
                    if (i1 >= i0) { block = 32; continue; }
                case 9:
                    i3 = ((api.java.lang.CharSequence) arg1).charAt(i1);
                    if (i3 >= i2) { block = 12; continue; }
                case 10:
                    if (arg3 >= arg4) { block = 12; continue; }
                case 11:
                    i4 = arg3 + 1;
                    i3 = (byte) i3;
                    ((byte[]) arg2)[arg3] = (byte) i3;
                    arg3 = i4;
                    block = 23; continue;
                case 12:
                    i4 = 2048;
                    if (i3 >= i4) { block = 15; continue; }
                case 13:
                    i4 = arg4 + -2;
                    if (arg3 > i4) { block = 15; continue; }
                case 14:
                    i4 = arg3 + 1;
                    i5 = i3 >>> 6;
                    i5 = i5 | 960;
                    i5 = (byte) i5;
                    ((byte[]) arg2)[arg3] = (byte) i5;
                    arg3 = arg3 + 2;
                    i3 = i3 & 63;
                    i3 = i3 | i2;
                    i3 = (byte) i3;
                    ((byte[]) arg2)[i4] = (byte) i3;
                    block = 23; continue;
                case 15:
                    i4 = 57343;
                    i5 = 55296;
                    if (i3 < i5) { block = 17; continue; }
                case 16:
                    if (i4 >= i3) { block = 19; continue; }
                case 17:
                    i6 = arg4 + -3;
                    if (arg3 > i6) { block = 19; continue; }
                case 18:
                    i4 = arg3 + 1;
                    i5 = i3 >>> 12;
                    i5 = i5 | 480;
                    i5 = (byte) i5;
                    ((byte[]) arg2)[arg3] = (byte) i5;
                    i5 = arg3 + 2;
                    i6 = i3 >>> 6;
                    i6 = i6 & 63;
                    i6 = i6 | i2;
                    i6 = (byte) i6;
                    ((byte[]) arg2)[i4] = (byte) i6;
                    arg3 = arg3 + 3;
                    i3 = i3 & 63;
                    i3 = i3 | i2;
                    i3 = (byte) i3;
                    ((byte[]) arg2)[i5] = (byte) i3;
                    block = 23; continue;
                case 19:
                    i6 = arg4 + -4;
                    if (arg3 > i6) { block = 26; continue; }
                case 20:
                    i4 = i1 + 1;
                    i5 = ((api.java.lang.CharSequence) arg1).length();
                    if (i4 == i5) { block = 25; continue; }
                case 21:
                    i1 = ((api.java.lang.CharSequence) arg1).charAt(i4);
                    i5 = api.java.lang.Character.isSurrogatePair(i3, i1);
                    if (i5 == 0) { block = 24; continue; }
                case 22:
                    i1 = api.java.lang.Character.toCodePoint(i3, i1);
                    i3 = arg3 + 1;
                    i5 = i1 >>> 18;
                    i5 = i5 | 240;
                    i5 = (byte) i5;
                    ((byte[]) arg2)[arg3] = (byte) i5;
                    i5 = arg3 + 2;
                    i6 = i1 >>> 12;
                    i6 = i6 & 63;
                    i6 = i6 | i2;
                    i6 = (byte) i6;
                    ((byte[]) arg2)[i3] = (byte) i6;
                    i3 = arg3 + 3;
                    i6 = i1 >>> 6;
                    i6 = i6 & 63;
                    i6 = i6 | i2;
                    i6 = (byte) i6;
                    ((byte[]) arg2)[i5] = (byte) i6;
                    arg3 = arg3 + 4;
                    i1 = i1 & 63;
                    i1 = i1 | i2;
                    i1 = (byte) i1;
                    ((byte[]) arg2)[i3] = (byte) i1;
                    i1 = i4;
                case 23:
                    i1 = i1 + 1;
                    block = 8; continue;
                case 24:
                    i1 = i4;
                case 25:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.Utf8$d.$allocate();
                    i1 = i1 + -1;
                    ((api.com.google.crypto.tink.shaded.protobuf.Utf8$d) arg1).$init(i1, i0);
                    throw (Throwable) arg1;
                case 26:
                    if (i5 > i3) { block = 31; continue; }
                case 27:
                    if (i3 > i4) { block = 31; continue; }
                case 28:
                    iA2 = i1 + 1;
                    arg4 = ((api.java.lang.CharSequence) arg1).length();
                    if (iA2 == arg4) { block = 30; continue; }
                case 29:
                    iA1 = ((api.java.lang.CharSequence) arg1).charAt(iA2);
                    iA1 = api.java.lang.Character.isSurrogatePair(i3, iA1);
                    if (iA1 != 0) { block = 31; continue; }
                case 30:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.Utf8$d.$allocate();
                    ((api.com.google.crypto.tink.shaded.protobuf.Utf8$d) arg1).$init(i1, i0);
                    throw (Throwable) arg1;
                case 31:
                    arg1 = api.java.lang.ArrayIndexOutOfBoundsException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    oA4 = "Failed writing ";
                    ((api.java.lang.StringBuilder) arg2).append(oA4);
                    ((api.java.lang.StringBuilder) arg2).append$3(i3);
                    oA4 = " at index ";
                    ((api.java.lang.StringBuilder) arg2).append(oA4);
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.java.lang.ArrayIndexOutOfBoundsException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 32:
                    return arg3;
            }
        }
    }

    /** d(I[BII)I */
    public static int d(Object self, int arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 35; continue; }
                case 1:
                    if (arg3 < arg4) { block = 3; continue; }
                case 2:
                    return arg1;
                case 3:
                    i0 = (byte) arg1;
                    i1 = -32;
                    i2 = -1;
                    i3 = -65;
                    if (i0 >= i1) { block = 9; continue; }
                case 4:
                    arg1 = -62;
                    if (i0 < arg1) { block = 8; continue; }
                case 5:
                    arg1 = arg3 + 1;
                    arg3 = ((byte[]) arg2)[arg3];
                    if (arg3 <= i3) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    arg3 = arg1;
                    block = 35; continue;
                case 8:
                    return i2;
                case 9:
                    i4 = -16;
                    if (i0 >= i4) { block = 21; continue; }
                case 10:
                    arg1 = arg1 >> 8;
                    arg1 = ~arg1;
                    arg1 = (byte) arg1;
                    if (arg1 != 0) { block = 14; continue; }
                case 11:
                    arg1 = arg3 + 1;
                    arg3 = ((byte[]) arg2)[arg3];
                    if (arg1 < arg4) { block = 13; continue; }
                case 12:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.Utf8.a(i0, arg3);
                    return arg1;
                case 13:
                    i5 = arg3;
                    arg3 = arg1;
                    arg1 = i5;
                case 14:
                    if (arg1 > i3) { block = 20; continue; }
                case 15:
                    i4 = -96;
                    if (i0 != i1) { block = 17; continue; }
                case 16:
                    if (arg1 < i4) { block = 20; continue; }
                case 17:
                    i1 = -19;
                    if (i0 != i1) { block = 19; continue; }
                case 18:
                    if (arg1 >= i4) { block = 20; continue; }
                case 19:
                    arg1 = arg3 + 1;
                    arg3 = ((byte[]) arg2)[arg3];
                    if (arg3 <= i3) { block = 7; continue; }
                case 20:
                    return i2;
                case 21:
                    i1 = arg1 >> 8;
                    i1 = ~i1;
                    i1 = (byte) i1;
                    if (i1 != 0) { block = 25; continue; }
                case 22:
                    arg1 = arg3 + 1;
                    i1 = ((byte[]) arg2)[arg3];
                    if (arg1 < arg4) { block = 24; continue; }
                case 23:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.Utf8.a(i0, i1);
                    return arg1;
                case 24:
                    arg3 = 0;
                    oA3 = null;
                    block = 26; continue;
                case 25:
                    arg1 = arg1 >> 16;
                    arg1 = (byte) arg1;
                    i5 = arg3;
                    arg3 = arg1;
                    arg1 = i5;
                case 26:
                    if (arg3 != 0) { block = 30; continue; }
                case 27:
                    arg3 = arg1 + 1;
                    arg1 = ((byte[]) arg2)[arg1];
                    if (arg3 < arg4) { block = 29; continue; }
                case 28:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.Utf8.b(i0, i1, arg1);
                    return arg1;
                case 29:
                    i5 = arg3;
                    arg3 = arg1;
                    arg1 = i5;
                case 30:
                    if (i1 > i3) { block = 34; continue; }
                case 31:
                    i0 = i0 << 28;
                    i1 = i1 + 112;
                    i0 = i0 + i1;
                    i0 = i0 >> 30;
                    if (i0 != 0) { block = 34; continue; }
                case 32:
                    if (arg3 > i3) { block = 34; continue; }
                case 33:
                    arg3 = arg1 + 1;
                    arg1 = ((byte[]) arg2)[arg1];
                    if (arg1 <= i3) { block = 35; continue; }
                case 34:
                    return i2;
                case 35:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.Utf8$c.e(arg2, arg3, arg4);
                    return arg1;
            }
        }
    }
}
