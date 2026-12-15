package lowered.Z8;

/** Util.kt (Z8.a) */
public final class Util {
    /** LZ8/b$a; */
    public static Object DEFAULT__new_UnsafeCursor;
    public static int DEFAULT__ByteString_size;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = api.Z8.Buffer$a.$allocate();
        ((api.Z8.Buffer$a) o0).$init();
        api.Z8.Util.DEFAULT__new_UnsafeCursor = o0;
        i0 = -1234567890;
        api.Z8.Util.DEFAULT__ByteString_size = i0;
        return;
    }

    /** a([BI[BII)Z */
    public static int a(Object arg1, int aOffset, Object arg3, int bOffset, int byteCount) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "a";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "b";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    if (i1 >= byteCount) { block = 5; continue; }
                case 2:
                    i2 = i1 + aOffset;
                    i2 = ((byte[]) arg1)[i2];
                    i3 = i1 + bOffset;
                    i3 = ((byte[]) arg3)[i3];
                    if (i2 == i3) { block = 4; continue; }
                case 3:
                    return i0;
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    iA0 = 1;
                    return iA0;
            }
        }
    }

    /** b(JJJ)V */
    public static void b(long arg1, long arg2, long arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA0 = null;
        int i0 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = arg2 | arg3;
                    l2 = 0L;
                    i0 = Long.compare(l0, l2);
                    if (i0 < 0) { block = 4; continue; }
                case 1:
                    i0 = Long.compare(arg2, arg1);
                    if (i0 > 0) { block = 4; continue; }
                case 2:
                    l0 = arg1 - arg2;
                    i0 = Long.compare(l0, arg3);
                    if (i0 < 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o0 = api.java.lang.ArrayIndexOutOfBoundsException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "size=";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA0 = " offset=";
                    ((api.java.lang.StringBuilder) o1).append(oA0);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    oA0 = " byteCount=";
                    ((api.java.lang.StringBuilder) o1).append(oA0);
                    ((api.java.lang.StringBuilder) o1).append(arg3);
                    oA0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.ArrayIndexOutOfBoundsException) o0).$init(oA0);
                    throw (Throwable) o0;
            }
        }
    }

    /** c(LZ8/e;I)I */
    public static int c(Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = api.Z8.Util.DEFAULT__ByteString_size;
                    if (arg2 != i0) { block = 2; continue; }
                case 1:
                    iA0 = ((api.Z8.ByteString) arg1).getSize();
                    return iA0;
                case 2:
                    return arg2;
            }
        }
    }

    /** d(LZ8/b$a;)LZ8/b$a; */
    public static Object d(Object unsafeCursor) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "unsafeCursor";
                    api.kotlin.jvm.internal.Intrinsics.g(unsafeCursor, o0);
                    o0 = api.Z8.Util.DEFAULT__new_UnsafeCursor;
                    if (unsafeCursor != o0) { block = 2; continue; }
                case 1:
                    unsafeCursor = api.Z8.Buffer$a.$allocate();
                    ((api.Z8.Buffer$a) unsafeCursor).$init();
                case 2:
                    return unsafeCursor;
            }
        }
    }

    /** e(I)I */
    public static int e(int arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = -16777216;
        i0 = i0 & arg1;
        i0 = i0 >>> 24;
        i1 = 0xff0000;
        i1 = i1 & arg1;
        i1 = i1 >>> 8;
        i0 = i0 | i1;
        i1 = 65280;
        i1 = i1 & arg1;
        i1 = i1 << 8;
        i0 = i0 | i1;
        arg1 = arg1 & 255;
        arg1 = arg1 << 24;
        arg1 = arg1 | i0;
        return arg1;
    }

    /** f(J)J */
    public static long f(long arg1) throws Throwable {
        int i2 = 0, i5 = 0, i6 = 0, i7 = 0;
        long l0 = 0L, l3 = 0L;
        l0 = -72057594037927936L;
        l0 = l0 & arg1;
        i2 = 56;
        l0 = l0 >>> i2;
        l3 = 71776119061217280L;
        l3 = l3 & arg1;
        i5 = 40;
        l3 = l3 >>> i5;
        l0 = l0 | l3;
        l3 = 280375465082880L;
        l3 = l3 & arg1;
        i6 = 24;
        l3 = l3 >>> i6;
        l0 = l0 | l3;
        l3 = 1095216660480L;
        l3 = l3 & arg1;
        i7 = 8;
        l3 = l3 >>> i7;
        l0 = l0 | l3;
        l3 = 4278190080L;
        l3 = l3 & arg1;
        l3 = l3 << i7;
        l0 = l0 | l3;
        l3 = 16711680L;
        l3 = l3 & arg1;
        l3 = l3 << i6;
        l0 = l0 | l3;
        l3 = 65280L;
        l3 = l3 & arg1;
        l3 = l3 << i5;
        l0 = l0 | l3;
        l3 = 255L;
        arg1 = arg1 & l3;
        arg1 = arg1 << i2;
        arg1 = arg1 | l0;
        return arg1;
    }
}
