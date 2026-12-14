package lowered.com.squareup.wire;

/** com.squareup.wire.u$a */
public final class u$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.com.squareup.wire.u$a) self).$init();
        return;
    }

    /** a(I)I */
    public static int a(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = arg1 >>> 1;
        arg1 = arg1 & 1;
        arg1 = -arg1;
        arg1 = arg1 ^ i0;
        return arg1;
    }

    /** b(J)J */
    public static long b(Object self, long arg1) throws Throwable {
        int i0 = 0;
        long l0 = 0L, l2 = 0L;
        i0 = 1;
        l0 = arg1 >>> i0;
        l2 = 1L;
        arg1 = arg1 & l2;
        arg1 = -arg1;
        arg1 = arg1 ^ l0;
        return arg1;
    }

    /** c(I)I */
    public static int c(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = arg1 << 1;
        arg1 = arg1 >> 31;
        arg1 = arg1 ^ i0;
        return arg1;
    }

    /** d(J)J */
    public static long d(Object self, long arg1) throws Throwable {
        int i0 = 0, i2 = 0;
        long l0 = 0L;
        i0 = 1;
        l0 = arg1 << i0;
        i2 = 63;
        arg1 = arg1 >> i2;
        arg1 = arg1 ^ l0;
        return arg1;
    }

    /** e(I)I */
    public static int e(Object self, int arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.squareup.wire.u$a) self).h(arg1);
                    block = 3; continue;
                case 2:
                    arg1 = 10;
                case 3:
                    return arg1;
            }
        }
    }

    /** f(ILcom/squareup/wire/d;)I */
    public static int f(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        o0 = "fieldEncoding";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        arg1 = arg1 << 3;
        iA2 = ((api.com.squareup.wire.d) arg2).getValue$wire_runtime();
        arg1 = arg1 | iA2;
        return arg1;
    }

    /** g(I)I */
    public static int g(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.squareup.wire.d.VARINT;
        arg1 = ((api.com.squareup.wire.u$a) self).f(arg1, o0);
        arg1 = ((api.com.squareup.wire.u$a) self).h(arg1);
        return arg1;
    }

    /** h(I)I */
    public static int h(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg1 & -128;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = 1;
                    return arg1;
                case 2:
                    i0 = arg1 & -16384;
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    arg1 = 2;
                    return arg1;
                case 4:
                    i0 = -2097152;
                    i0 = i0 & arg1;
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    arg1 = 3;
                    return arg1;
                case 6:
                    i0 = -268435456;
                    arg1 = arg1 & i0;
                    if (arg1 != 0) { block = 8; continue; }
                case 7:
                    arg1 = 4;
                    block = 9; continue;
                case 8:
                    arg1 = 5;
                case 9:
                    return arg1;
            }
        }
    }

    /** i(J)I */
    public static int i(Object self, long arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = -128L;
                    l0 = l0 & arg1;
                    l2 = 0L;
                    i0 = Long.compare(l0, l2);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    return iA1;
                case 2:
                    l0 = -16384L;
                    l0 = l0 & arg1;
                    i0 = Long.compare(l0, l2);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    iA1 = 2;
                    return iA1;
                case 4:
                    l0 = -2097152L;
                    l0 = l0 & arg1;
                    i0 = Long.compare(l0, l2);
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    iA1 = 3;
                    return iA1;
                case 6:
                    l0 = -268435456L;
                    l0 = l0 & arg1;
                    i0 = Long.compare(l0, l2);
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    iA1 = 4;
                    return iA1;
                case 8:
                    l0 = -34359738368L;
                    l0 = l0 & arg1;
                    i0 = Long.compare(l0, l2);
                    if (i0 != 0) { block = 10; continue; }
                case 9:
                    iA1 = 5;
                    return iA1;
                case 10:
                    l0 = -4398046511104L;
                    l0 = l0 & arg1;
                    i0 = Long.compare(l0, l2);
                    if (i0 != 0) { block = 12; continue; }
                case 11:
                    iA1 = 6;
                    return iA1;
                case 12:
                    l0 = -562949953421312L;
                    l0 = l0 & arg1;
                    i0 = Long.compare(l0, l2);
                    if (i0 != 0) { block = 14; continue; }
                case 13:
                    iA1 = 7;
                    return iA1;
                case 14:
                    l0 = -72057594037927936L;
                    l0 = l0 & arg1;
                    i0 = Long.compare(l0, l2);
                    if (i0 != 0) { block = 16; continue; }
                case 15:
                    iA1 = 8;
                    return iA1;
                case 16:
                    l0 = -9223372036854775808L;
                    arg1 = arg1 & l0;
                    iA1 = Long.compare(arg1, l2);
                    if (iA1 != 0) { block = 18; continue; }
                case 17:
                    iA1 = 9;
                    block = 19; continue;
                case 18:
                    iA1 = 10;
                case 19:
                    return iA1;
            }
        }
    }
}
