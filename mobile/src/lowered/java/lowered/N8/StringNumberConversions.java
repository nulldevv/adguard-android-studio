package lowered.N8;

/** StringNumberConversions.kt (N8.w) */
public final class StringNumberConversions {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.N8.StringNumberConversionsJVM$v) self).$init();
        return;
    }

    /** l(Ljava/lang/String;)Ljava/lang/Void; */
    public static Object l(Object input) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA0 = 0;
        o0 = "input";
        api.kotlin.jvm.internal.Intrinsics.g(input, o0);
        o0 = api.java.lang.NumberFormatException.$allocate();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "Invalid number format: \'";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(input);
        iA0 = 39;
        ((api.java.lang.StringBuilder) o1).append$3(iA0);
        input = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.java.lang.NumberFormatException) o0).$init(input);
        throw (Throwable) o0;
    }

    /** m(Ljava/lang/String;)Ljava/lang/Integer; */
    public static Object m(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        i0 = 10;
        arg1 = api.N8.StringNumberConversions.n(arg1, i0);
        return arg1;
    }

    /** n(Ljava/lang/String;I)Ljava/lang/Integer; */
    public static Object n(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA0 = 0;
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
                    i5 = -2147483647;
                    if (i4 >= 0) { block = 10; continue; }
                case 3:
                    i4 = 1;
                    if (i0 != i4) { block = 5; continue; }
                case 4:
                    return o1;
                case 5:
                    i6 = 45;
                    if (i3 != i6) { block = 7; continue; }
                case 6:
                    i5 = -2147483648;
                    i3 = i4;
                    block = 11; continue;
                case 7:
                    i6 = 43;
                    if (i3 != i6) { block = 9; continue; }
                case 8:
                    i3 = i2;
                    block = 11; continue;
                case 9:
                    return o1;
                case 10:
                    i3 = i2;
                    i4 = i3;
                case 11:
                    i6 = -59652323;
                    i7 = i6;
                case 12:
                    if (i4 >= i0) { block = 22; continue; }
                case 13:
                    i8 = ((api.java.lang.String) arg1).charAt(i4);
                    i8 = api.N8.CharJVM.b(i8, arg2);
                    if (i8 >= 0) { block = 15; continue; }
                case 14:
                    return o1;
                case 15:
                    if (i2 >= i7) { block = 19; continue; }
                case 16:
                    if (i7 != i6) { block = 18; continue; }
                case 17:
                    i7 = i5 / arg2;
                    if (i2 >= i7) { block = 19; continue; }
                case 18:
                    return o1;
                case 19:
                    i2 = i2 * arg2;
                    i9 = i5 + i8;
                    if (i2 >= i9) { block = 21; continue; }
                case 20:
                    return o1;
                case 21:
                    i2 = i2 - i8;
                    i4 = i4 + 1;
                    block = 12; continue;
                case 22:
                    if (i3 == 0) { block = 24; continue; }
                case 23:
                    arg1 = api.java.lang.Integer.valueOf(i2);
                    block = 25; continue;
                case 24:
                    iA0 = -i2;
                    arg1 = api.java.lang.Integer.valueOf(iA0);
                case 25:
                    return arg1;
            }
        }
    }

    /** o(Ljava/lang/String;)Ljava/lang/Long; */
    public static Object o(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        i0 = 10;
        arg1 = api.N8.StringNumberConversions.p(arg1, i0);
        return arg1;
    }

    /** p(Ljava/lang/String;I)Ljava/lang/Long; */
    public static Object p(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i9 = 0, i13 = 0, i15 = 0, i18 = 0;
        long l0 = 0L, l7 = 0L, l9 = 0L, l11 = 0L, l13 = 0L, l16 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    i1 = arg2;
                    o2 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(o0, o2);
                    api.N8.a.a(arg2);
                    i2 = ((api.java.lang.String) arg1).length();
                    i3 = 0;
                    o3 = null;
                    if (i2 != 0) { block = 2; continue; }
                case 1:
                    return o3;
                case 2:
                    i4 = 0;
                    o4 = null;
                    i5 = ((api.java.lang.String) o0).charAt(i4);
                    i6 = 48;
                    i6 = api.kotlin.jvm.internal.Intrinsics.i(i5, i6);
                    l7 = -9223372036854775807L;
                    if (i6 >= 0) { block = 10; continue; }
                case 3:
                    i6 = 1;
                    if (i2 != i6) { block = 5; continue; }
                case 4:
                    return o3;
                case 5:
                    i9 = 45;
                    if (i5 != i9) { block = 7; continue; }
                case 6:
                    l7 = -9223372036854775808L;
                    i4 = i6;
                    block = 11; continue;
                case 7:
                    i9 = 43;
                    if (i5 != i9) { block = 9; continue; }
                case 8:
                    i18 = i6;
                    i6 = i4;
                    i4 = i18;
                    block = 11; continue;
                case 9:
                    return o3;
                case 10:
                    i6 = i4;
                case 11:
                    l9 = -256204778801521550L;
                    l11 = 0L;
                    l13 = l9;
                case 12:
                    if (i4 >= i2) { block = 22; continue; }
                case 13:
                    i5 = ((api.java.lang.String) o0).charAt(i4);
                    i5 = api.N8.CharJVM.b(i5, i1);
                    if (i5 >= 0) { block = 15; continue; }
                case 14:
                    return o3;
                case 15:
                    i15 = Long.compare(l11, l13);
                    if (i15 >= 0) { block = 19; continue; }
                case 16:
                    i13 = Long.compare(l13, l9);
                    if (i13 != 0) { block = 18; continue; }
                case 17:
                    l13 = (long) i1;
                    l13 = l7 / l13;
                    i15 = Long.compare(l11, l13);
                    if (i15 >= 0) { block = 19; continue; }
                case 18:
                    return o3;
                case 19:
                    l9 = (long) i1;
                    l11 = l11 * l9;
                    l9 = (long) i5;
                    l16 = l7 + l9;
                    i5 = Long.compare(l11, l16);
                    if (i5 >= 0) { block = 21; continue; }
                case 20:
                    return o3;
                case 21:
                    l11 = l11 - l9;
                    i4 = i4 + 1;
                    l9 = -256204778801521550L;
                    block = 12; continue;
                case 22:
                    if (i6 == 0) { block = 24; continue; }
                case 23:
                    o0 = api.java.lang.Long.valueOf(l11);
                    block = 25; continue;
                case 24:
                    l0 = -l11;
                    o0 = api.java.lang.Long.valueOf(l0);
                case 25:
                    return o0;
            }
        }
    }
}
