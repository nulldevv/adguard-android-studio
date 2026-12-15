package lowered.com.google.crypto.tink.shaded.protobuf;

/** Utf8.java (com.google.crypto.tink.shaded.protobuf.t0) */
public final class Utf8 {
    /** Lcom/google/crypto/tink/shaded/protobuf/t0$b; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.com.google.crypto.tink.shaded.protobuf.Utf8$e.e();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = api.com.google.crypto.tink.shaded.protobuf.Android.c();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.Utf8$e.$allocate();
                    ((api.com.google.crypto.tink.shaded.protobuf.Utf8$e) o0).$init();
                    block = 4; continue;
                case 3:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.Utf8$c.$allocate();
                    ((api.com.google.crypto.tink.shaded.protobuf.Utf8$c) o0).$init();
                case 4:
                    api.com.google.crypto.tink.shaded.protobuf.Utf8.a = o0;
                    return;
            }
        }
    }

    /** a(II)I */
    public static int a(int arg1, int arg2) throws Throwable {
        arg1 = api.com.google.crypto.tink.shaded.protobuf.Utf8.j(arg1, arg2);
        return arg1;
    }

    /** b(III)I */
    public static int b(int arg1, int arg2, int arg3) throws Throwable {
        arg1 = api.com.google.crypto.tink.shaded.protobuf.Utf8.k(arg1, arg2, arg3);
        return arg1;
    }

    /** c([BII)I */
    public static int c(Object arg1, int arg2, int arg3) throws Throwable {
        int iA0 = 0;
        iA0 = api.com.google.crypto.tink.shaded.protobuf.Utf8.l(arg1, arg2, arg3);
        return iA0;
    }

    /** d(I)I */
    public static int d(int arg1) throws Throwable {
        arg1 = api.com.google.crypto.tink.shaded.protobuf.Utf8.i(arg1);
        return arg1;
    }

    /** e([BII)Ljava/lang/String; */
    public static Object e(Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.Utf8.a;
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.Utf8$b) o0).a(arg1, arg2, arg3);
        return arg1;
    }

    /** f(Ljava/lang/CharSequence;[BII)I */
    public static int f(Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = api.com.google.crypto.tink.shaded.protobuf.Utf8.a;
        iA0 = ((api.com.google.crypto.tink.shaded.protobuf.Utf8$b) o0).b(arg1, arg2, arg3, arg4);
        return iA0;
    }

    /** g(Ljava/lang/CharSequence;)I */
    public static int g(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA0 = 0;
        long l1 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 4; continue; }
                case 2:
                    i2 = ((api.java.lang.CharSequence) arg1).charAt(i1);
                    i3 = 128;
                    if (i2 >= i3) { block = 4; continue; }
                case 3:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 4:
                    i2 = i0;
                case 5:
                    if (i1 >= i0) { block = 9; continue; }
                case 6:
                    i3 = ((api.java.lang.CharSequence) arg1).charAt(i1);
                    i4 = 2048;
                    if (i3 >= i4) { block = 8; continue; }
                case 7:
                    i3 = 127 - i3;
                    i3 = i3 >>> 31;
                    i2 = i2 + i3;
                    i1 = i1 + 1;
                    block = 5; continue;
                case 8:
                    iA0 = api.com.google.crypto.tink.shaded.protobuf.Utf8.h(arg1, i1);
                    i2 = i2 + iA0;
                case 9:
                    if (i2 < i0) { block = 11; continue; }
                case 10:
                    return i2;
                case 11:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "UTF-8 length does not fit in int: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    l1 = (long) i2;
                    l3 = 4294967296L;
                    l1 = l1 + l3;
                    ((api.java.lang.StringBuilder) o0).append(l1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** h(Ljava/lang/CharSequence;I)I */
    public static int h(Object arg1, int arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (arg2 >= i0) { block = 10; continue; }
                case 2:
                    i2 = ((api.java.lang.CharSequence) arg1).charAt(arg2);
                    i3 = 2048;
                    if (i2 >= i3) { block = 4; continue; }
                case 3:
                    i2 = 127 - i2;
                    i2 = i2 >>> 31;
                    i1 = i1 + i2;
                    block = 9; continue;
                case 4:
                    i1 = i1 + 2;
                    i3 = 55296;
                    if (i3 > i2) { block = 9; continue; }
                case 5:
                    i3 = 57343;
                    if (i2 > i3) { block = 9; continue; }
                case 6:
                    i2 = api.java.lang.Character.codePointAt(arg1, arg2);
                    i3 = 0x10000;
                    if (i2 < i3) { block = 8; continue; }
                case 7:
                    arg2 = arg2 + 1;
                    block = 9; continue;
                case 8:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.Utf8$d.$allocate();
                    ((api.com.google.crypto.tink.shaded.protobuf.Utf8$d) arg1).$init(arg2, i0);
                    throw (Throwable) arg1;
                case 9:
                    arg2 = arg2 + 1;
                    block = 1; continue;
                case 10:
                    return i1;
            }
        }
    }

    /** i(I)I */
    public static int i(int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -12;
                    if (arg1 <= i0) { block = 2; continue; }
                case 1:
                    arg1 = -1;
                case 2:
                    return arg1;
            }
        }
    }

    /** j(II)I */
    public static int j(int arg1, int arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -12;
                    if (arg1 > i0) { block = 4; continue; }
                case 1:
                    i0 = -65;
                    if (arg2 <= i0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg2 = arg2 << 8;
                    arg1 = arg1 ^ arg2;
                    block = 5; continue;
                case 4:
                    arg1 = -1;
                case 5:
                    return arg1;
            }
        }
    }

    /** k(III)I */
    public static int k(int arg1, int arg2, int arg3) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -12;
                    if (arg1 > i0) { block = 5; continue; }
                case 1:
                    i0 = -65;
                    if (arg2 > i0) { block = 5; continue; }
                case 2:
                    if (arg3 <= i0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    arg2 = arg2 << 8;
                    arg1 = arg1 ^ arg2;
                    arg2 = arg3 << 16;
                    arg1 = arg1 ^ arg2;
                    block = 6; continue;
                case 5:
                    arg1 = -1;
                case 6:
                    return arg1;
            }
        }
    }

    /** l([BII)I */
    public static int l(Object arg1, int arg2, int arg3) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg2 + -1;
                    i0 = ((byte[]) arg1)[i0];
                    arg3 = arg3 - arg2;
                    if (arg3 == 0) { block = 6; continue; }
                case 1:
                    i1 = 1;
                    if (arg3 == i1) { block = 5; continue; }
                case 2:
                    i2 = 2;
                    if (arg3 != i2) { block = 4; continue; }
                case 3:
                    arg3 = ((byte[]) arg1)[arg2];
                    arg2 = arg2 + i1;
                    iA0 = ((byte[]) arg1)[arg2];
                    iA0 = api.com.google.crypto.tink.shaded.protobuf.Utf8.k(i0, arg3, iA0);
                    return iA0;
                case 4:
                    arg1 = api.java.lang.AssertionError.$allocate();
                    ((api.java.lang.AssertionError) arg1).$init();
                    throw (Throwable) arg1;
                case 5:
                    iA0 = ((byte[]) arg1)[arg2];
                    iA0 = api.com.google.crypto.tink.shaded.protobuf.Utf8.j(i0, iA0);
                    return iA0;
                case 6:
                    iA0 = api.com.google.crypto.tink.shaded.protobuf.Utf8.i(i0);
                    return iA0;
            }
        }
    }

    /** m([B)Z */
    public static int m(Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0, iA0 = 0;
        o0 = api.com.google.crypto.tink.shaded.protobuf.Utf8.a;
        i1 = java.lang.reflect.Array.getLength(arg1);
        i2 = 0;
        o2 = null;
        iA0 = ((api.com.google.crypto.tink.shaded.protobuf.Utf8$b) o0).c(arg1, i2, i1);
        return iA0;
    }

    /** n([BII)Z */
    public static int n(Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = api.com.google.crypto.tink.shaded.protobuf.Utf8.a;
        iA0 = ((api.com.google.crypto.tink.shaded.protobuf.Utf8$b) o0).c(arg1, arg2, arg3);
        return iA0;
    }
}
