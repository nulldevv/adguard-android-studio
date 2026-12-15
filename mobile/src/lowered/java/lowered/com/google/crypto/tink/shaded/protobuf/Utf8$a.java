package lowered.com.google.crypto.tink.shaded.protobuf;

/** Utf8.java (com.google.crypto.tink.shaded.protobuf.t0$a) */
public final class Utf8$a {

    /** a(BBBB[CI)V */
    public static void a(int arg1, int arg2, int arg3, int arg4, Object arg5, int arg6) throws Throwable {
        api.com.google.crypto.tink.shaded.protobuf.Utf8$a.h(arg1, arg2, arg3, arg4, arg5, arg6);
        return;
    }

    /** b(B)Z */
    public static int b(int arg1) throws Throwable {
        arg1 = api.com.google.crypto.tink.shaded.protobuf.Utf8$a.n(arg1);
        return arg1;
    }

    /** c(B[CI)V */
    public static void c(int arg1, Object arg2, int arg3) throws Throwable {
        api.com.google.crypto.tink.shaded.protobuf.Utf8$a.i(arg1, arg2, arg3);
        return;
    }

    /** d(B)Z */
    public static int d(int arg1) throws Throwable {
        arg1 = api.com.google.crypto.tink.shaded.protobuf.Utf8$a.p(arg1);
        return arg1;
    }

    /** e(BB[CI)V */
    public static void e(int arg1, int arg2, Object arg3, int arg4) throws Throwable {
        api.com.google.crypto.tink.shaded.protobuf.Utf8$a.k(arg1, arg2, arg3, arg4);
        return;
    }

    /** f(B)Z */
    public static int f(int arg1) throws Throwable {
        arg1 = api.com.google.crypto.tink.shaded.protobuf.Utf8$a.o(arg1);
        return arg1;
    }

    /** g(BBB[CI)V */
    public static void g(int arg1, int arg2, int arg3, Object arg4, int arg5) throws Throwable {
        api.com.google.crypto.tink.shaded.protobuf.Utf8$a.j(arg1, arg2, arg3, arg4, arg5);
        return;
    }

    /** h(BBBB[CI)V */
    public static void h(int arg1, int arg2, int arg3, int arg4, Object arg5, int arg6) throws Throwable {
        Object oA0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.com.google.crypto.tink.shaded.protobuf.Utf8$a.m(arg2);
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    i0 = arg1 << 28;
                    i1 = arg2 + 112;
                    i0 = i0 + i1;
                    i0 = i0 >> 30;
                    if (i0 != 0) { block = 5; continue; }
                case 2:
                    i0 = api.com.google.crypto.tink.shaded.protobuf.Utf8$a.m(arg3);
                    if (i0 != 0) { block = 5; continue; }
                case 3:
                    i0 = api.com.google.crypto.tink.shaded.protobuf.Utf8$a.m(arg4);
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    arg1 = arg1 & 7;
                    arg1 = arg1 << 18;
                    arg2 = api.com.google.crypto.tink.shaded.protobuf.Utf8$a.r(arg2);
                    arg2 = arg2 << 12;
                    arg1 = arg1 | arg2;
                    arg2 = api.com.google.crypto.tink.shaded.protobuf.Utf8$a.r(arg3);
                    arg2 = arg2 << 6;
                    arg1 = arg1 | arg2;
                    arg2 = api.com.google.crypto.tink.shaded.protobuf.Utf8$a.r(arg4);
                    arg1 = arg1 | arg2;
                    arg2 = api.com.google.crypto.tink.shaded.protobuf.Utf8$a.l(arg1);
                    ((char[]) arg5)[arg6] = (char) arg2;
                    arg6 = arg6 + 1;
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.Utf8$a.q(arg1);
                    ((char[]) arg5)[arg6] = (char) arg1;
                    return;
                case 5:
                    oA0 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.d();
                    throw (Throwable) oA0;
            }
        }
    }

    /** i(B[CI)V */
    public static void i(int arg1, Object arg2, int arg3) throws Throwable {
        arg1 = (char) arg1;
        ((char[]) arg2)[arg3] = (char) arg1;
        return;
    }

    /** j(BBB[CI)V */
    public static void j(int arg1, int arg2, int arg3, Object arg4, int arg5) throws Throwable {
        Object oA0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.com.google.crypto.tink.shaded.protobuf.Utf8$a.m(arg2);
                    if (i0 != 0) { block = 7; continue; }
                case 1:
                    i0 = -32;
                    i1 = -96;
                    if (arg1 != i0) { block = 3; continue; }
                case 2:
                    if (arg2 < i1) { block = 7; continue; }
                case 3:
                    i0 = -19;
                    if (arg1 != i0) { block = 5; continue; }
                case 4:
                    if (arg2 >= i1) { block = 7; continue; }
                case 5:
                    i0 = api.com.google.crypto.tink.shaded.protobuf.Utf8$a.m(arg3);
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    arg1 = arg1 & 15;
                    arg1 = arg1 << 12;
                    arg2 = api.com.google.crypto.tink.shaded.protobuf.Utf8$a.r(arg2);
                    arg2 = arg2 << 6;
                    arg1 = arg1 | arg2;
                    arg2 = api.com.google.crypto.tink.shaded.protobuf.Utf8$a.r(arg3);
                    arg1 = arg1 | arg2;
                    arg1 = (char) arg1;
                    ((char[]) arg4)[arg5] = (char) arg1;
                    return;
                case 7:
                    oA0 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.d();
                    throw (Throwable) oA0;
            }
        }
    }

    /** k(BB[CI)V */
    public static void k(int arg1, int arg2, Object arg3, int arg4) throws Throwable {
        Object oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -62;
                    if (arg1 < i0) { block = 3; continue; }
                case 1:
                    i0 = api.com.google.crypto.tink.shaded.protobuf.Utf8$a.m(arg2);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    arg1 = arg1 & 31;
                    arg1 = arg1 << 6;
                    arg2 = api.com.google.crypto.tink.shaded.protobuf.Utf8$a.r(arg2);
                    arg1 = arg1 | arg2;
                    arg1 = (char) arg1;
                    ((char[]) arg3)[arg4] = (char) arg1;
                    return;
                case 3:
                    oA0 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.d();
                    throw (Throwable) oA0;
            }
        }
    }

    /** l(I)C */
    public static int l(int arg1) throws Throwable {
        int i0 = 0;
        arg1 = arg1 >>> 10;
        i0 = 55232;
        arg1 = arg1 + i0;
        arg1 = (char) arg1;
        return arg1;
    }

    /** m(B)Z */
    public static int m(int arg1) throws Throwable {
        Object oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -65;
                    if (arg1 <= i0) { block = 2; continue; }
                case 1:
                    arg1 = 1;
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA0 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** n(B)Z */
    public static int n(int arg1) throws Throwable {
        Object oA0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 2; continue; }
                case 1:
                    arg1 = 1;
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA0 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** o(B)Z */
    public static int o(int arg1) throws Throwable {
        Object oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -16;
                    if (arg1 >= i0) { block = 2; continue; }
                case 1:
                    arg1 = 1;
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA0 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** p(B)Z */
    public static int p(int arg1) throws Throwable {
        Object oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -32;
                    if (arg1 >= i0) { block = 2; continue; }
                case 1:
                    arg1 = 1;
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA0 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** q(I)C */
    public static int q(int arg1) throws Throwable {
        int i0 = 0;
        arg1 = arg1 & 1023;
        i0 = 56320;
        arg1 = arg1 + i0;
        arg1 = (char) arg1;
        return arg1;
    }

    /** r(B)I */
    public static int r(int arg1) throws Throwable {
        arg1 = arg1 & 63;
        return arg1;
    }
}
