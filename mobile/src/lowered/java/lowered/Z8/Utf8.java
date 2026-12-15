package lowered.Z8;

/** Utf8.kt (Z8.u) */
public final class Utf8 {

    /** a(Ljava/lang/String;II)J */
    public static long a(Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o7 = null, oA1 = null, oA2 = null;
        int i0 = 0, i2 = 0, i3 = 0, i6 = 0, i7 = 0, i8 = 0, iA0 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    if (arg2 < 0) { block = 27; continue; }
                case 1:
                    if (arg3 < arg2) { block = 26; continue; }
                case 2:
                    i0 = ((api.java.lang.String) arg1).length();
                    if (arg3 > i0) { block = 25; continue; }
                case 3:
                    l0 = 0L;
                case 4:
                    if (arg2 >= arg3) { block = 24; continue; }
                case 5:
                    i2 = ((api.java.lang.String) arg1).charAt(arg2);
                    i3 = 128;
                    l4 = 1L;
                    if (i2 >= i3) { block = 8; continue; }
                case 6:
                    l0 = l0 + l4;
                case 7:
                    arg2 = arg2 + 1;
                    block = 4; continue;
                case 8:
                    i3 = 2048;
                    if (i2 >= i3) { block = 11; continue; }
                case 9:
                    i2 = 2;
                case 10:
                    l2 = (long) i2;
                    l0 = l0 + l2;
                    block = 7; continue;
                case 11:
                    i3 = 55296;
                    if (i2 < i3) { block = 23; continue; }
                case 12:
                    i3 = 57343;
                    if (i2 <= i3) { block = 14; continue; }
                case 13:
                    block = 23; continue;
                case 14:
                    i6 = arg2 + 1;
                    if (i6 >= arg3) { block = 16; continue; }
                case 15:
                    i7 = ((api.java.lang.String) arg1).charAt(i6);
                    block = 17; continue;
                case 16:
                    i7 = 0;
                    o7 = null;
                case 17:
                    i8 = 56319;
                    if (i2 > i8) { block = 22; continue; }
                case 18:
                    i2 = 56320;
                    if (i7 < i2) { block = 22; continue; }
                case 19:
                    if (i7 <= i3) { block = 21; continue; }
                case 20:
                    block = 22; continue;
                case 21:
                    i2 = 4;
                    l2 = (long) i2;
                    l0 = l0 + l2;
                    arg2 = arg2 + 2;
                    block = 4; continue;
                case 22:
                    l0 = l0 + l4;
                    arg2 = i6;
                    block = 4; continue;
                case 23:
                    i2 = 3;
                    block = 10; continue;
                case 24:
                    return l0;
                case 25:
                    oA1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA1).$init();
                    o0 = "endIndex > string.length: ";
                    ((api.java.lang.StringBuilder) oA1).append(o0);
                    ((api.java.lang.StringBuilder) oA1).append(arg3);
                    oA2 = " > ";
                    ((api.java.lang.StringBuilder) oA1).append(oA2);
                    iA0 = ((api.java.lang.String) arg1).length();
                    ((api.java.lang.StringBuilder) oA1).append(iA0);
                    arg1 = ((api.java.lang.StringBuilder) oA1).$toString();
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) oA1).$init(arg1);
                    throw (Throwable) oA1;
                case 26:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "endIndex < beginIndex: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append(arg3);
                    oA2 = " < ";
                    ((api.java.lang.StringBuilder) arg1).append(oA2);
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) oA1).$init(arg1);
                    throw (Throwable) oA1;
                case 27:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    oA2 = "beginIndex < 0: ";
                    ((api.java.lang.StringBuilder) arg1).append(oA2);
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) oA1).$init(arg1);
                    throw (Throwable) oA1;
            }
        }
    }

    /** b(Ljava/lang/String;IIILjava/lang/Object;)J */
    public static long b(Object arg1, int arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object oA1 = null;
        int iA4 = 0;
        long lA0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA4 = arg4 & 1;
                    if (iA4 == 0) { block = 2; continue; }
                case 1:
                    arg2 = 0;
                    oA1 = null;
                case 2:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 4; continue; }
                case 3:
                    arg3 = ((api.java.lang.String) arg1).length();
                case 4:
                    lA0 = api.Z8.Utf8.a(arg1, arg2, arg3);
                    return lA0;
            }
        }
    }
}
