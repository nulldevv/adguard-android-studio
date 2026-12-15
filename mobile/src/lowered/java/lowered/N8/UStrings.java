package lowered.N8;

/** UStrings.kt (N8.B) */
public final class UStrings {

    /** a(II)Ljava/lang/String; */
    public static Object a(int arg1, int arg2) throws Throwable {
        Object oA0 = null, oA1 = null;
        long l0 = 0L, l2 = 0L;
        l0 = (long) arg1;
        l2 = 4294967295L;
        l0 = l0 & l2;
        arg1 = api.N8.a.a(arg2);
        oA0 = api.java.lang.Long.$toString(l0, arg1);
        oA1 = "toString(...)";
        api.kotlin.jvm.internal.Intrinsics.f(oA0, oA1);
        return oA0;
    }

    /** b(Ljava/lang/String;I)I */
    public static int b(Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    oA1 = api.N8.UStrings.d(arg1, arg2);
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    iA0 = ((api.e7.UInt) oA1).j();
                    return iA0;
                case 2:
                    api.N8.StringNumberConversions.l(arg1);
                    arg1 = api.e7.ExceptionsH.$allocate();
                    ((api.e7.ExceptionsH) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** c(Ljava/lang/String;)Le7/w; */
    public static Object c(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        i0 = 10;
        arg1 = api.N8.UStrings.d(arg1, i0);
        return arg1;
    }

    /** d(Ljava/lang/String;I)Le7/w; */
    public static Object d(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    api.N8.a.a(arg2);
                    i0 = ((api.java.lang.String) arg1).length();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    i2 = 0;
                    o2 = null;
                    i3 = ((api.java.lang.String) arg1).charAt(i2);
                    i4 = 48;
                    i4 = api.kotlin.jvm.internal.Intrinsics.i(i3, i4);
                    if (i4 >= 0) { block = 6; continue; }
                case 3:
                    i4 = 1;
                    if (i0 == i4) { block = 5; continue; }
                case 4:
                    i5 = 43;
                    if (i3 == i5) { block = 7; continue; }
                case 5:
                    return o1;
                case 6:
                    i4 = i2;
                case 7:
                    i3 = api.e7.UInt.d(arg2);
                    i5 = 0x71c71c7;
                    i6 = i5;
                case 8:
                    if (i4 >= i0) { block = 18; continue; }
                case 9:
                    i7 = ((api.java.lang.String) arg1).charAt(i4);
                    i7 = api.N8.CharJVM.b(i7, arg2);
                    if (i7 >= 0) { block = 11; continue; }
                case 10:
                    return o1;
                case 11:
                    i8 = api.java.lang.Integer.compareUnsigned(i2, i6);
                    if (i8 <= 0) { block = 15; continue; }
                case 12:
                    if (i6 != i5) { block = 14; continue; }
                case 13:
                    i6 = -1;
                    i6 = api.java.lang.Integer.divideUnsigned(i6, i3);
                    i8 = api.java.lang.Integer.compareUnsigned(i2, i6);
                    if (i8 <= 0) { block = 15; continue; }
                case 14:
                    return o1;
                case 15:
                    i2 = i2 * i3;
                    i2 = api.e7.UInt.d(i2);
                    i7 = api.e7.UInt.d(i7);
                    i7 = i7 + i2;
                    i7 = api.e7.UInt.d(i7);
                    i2 = api.java.lang.Integer.compareUnsigned(i7, i2);
                    if (i2 >= 0) { block = 17; continue; }
                case 16:
                    return o1;
                case 17:
                    i4 = i4 + 1;
                    i2 = i7;
                    block = 8; continue;
                case 18:
                    arg1 = api.e7.UInt.c(i2);
                    return arg1;
            }
        }
    }

    /** e(Ljava/lang/String;I)S */
    public static int e(Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    oA1 = api.N8.UStrings.g(arg1, arg2);
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    iA0 = ((api.e7.UShort) oA1).j();
                    return iA0;
                case 2:
                    api.N8.StringNumberConversions.l(arg1);
                    arg1 = api.e7.ExceptionsH.$allocate();
                    ((api.e7.ExceptionsH) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** f(Ljava/lang/String;)Le7/B; */
    public static Object f(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        i0 = 10;
        arg1 = api.N8.UStrings.g(arg1, i0);
        return arg1;
    }

    /** g(Ljava/lang/String;I)Le7/B; */
    public static Object g(Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = api.N8.UStrings.d(arg1, arg2);
                    arg2 = 0;
                    oA1 = null;
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    iA0 = ((api.e7.UInt) arg1).j();
                    i0 = 65535;
                    i0 = api.e7.UInt.d(i0);
                    i0 = api.java.lang.Integer.compareUnsigned(iA0, i0);
                    if (i0 <= 0) { block = 3; continue; }
                case 2:
                    return oA1;
                case 3:
                    iA0 = (short) iA0;
                    iA0 = api.e7.UShort.d(iA0);
                    arg1 = api.e7.UShort.c(iA0);
                    return arg1;
                case 4:
                    return oA1;
            }
        }
    }
}
