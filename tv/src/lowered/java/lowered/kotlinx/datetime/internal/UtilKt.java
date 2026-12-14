package lowered.kotlinx.datetime.internal;

/** kotlinx.datetime.internal.UtilKt */
public final class UtilKt {

    /** asciiDigitToInt(C)I */
    public static int asciiDigitToInt(int arg1) throws Throwable {
        arg1 = arg1 + -48;
        return arg1;
    }

    /** isAsciiDigit(C)Z */
    public static int isAsciiDigit(int arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 48;
                    i1 = 0;
                    o1 = null;
                    if (i0 > arg1) { block = 3; continue; }
                case 1:
                    i0 = 58;
                    if (arg1 >= i0) { block = 3; continue; }
                case 2:
                    i1 = 1;
                case 3:
                    return i1;
            }
        }
    }

    /** removeLeadingZerosFromLongYearForm(Ljava/lang/String;I)Ljava/lang/String; */
    public static Object removeLeadingZerosFromLongYearForm(Object arg1, int arg2) throws Throwable {
        Object o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).length();
                    i1 = 12;
                    arg2 = arg2 + i1;
                    if (i0 < arg2) { block = 10; continue; }
                case 1:
                    arg2 = 0;
                    oA1 = null;
                    i0 = ((api.java.lang.String) arg1).charAt(arg2);
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    o4 = "+-";
                    i0 = api.V7.o.O(o4, i0, arg2, i2, o3);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 10; continue;
                case 3:
                    i6 = 4;
                    i7 = 0;
                    o7 = null;
                    i3 = 45;
                    i4 = 1;
                    i5 = 0;
                    o5 = null;
                    o2 = arg1;
                    i0 = api.V7.o.b0(o2, i3, i4, i5, i6, o7);
                    if (i0 >= i1) { block = 5; continue; }
                case 4:
                    return arg1;
                case 5:
                    i2 = arg2 + 1;
                    i3 = ((api.java.lang.String) arg1).charAt(i2);
                    i4 = 48;
                    if (i3 != i4) { block = 7; continue; }
                case 6:
                    arg2 = i2;
                    block = 5; continue;
                case 7:
                    arg2 = i0 - arg2;
                    if (arg2 < i1) { block = 9; continue; }
                case 8:
                    return arg1;
                case 9:
                    i0 = i0 + -10;
                    arg2 = 1;
                    arg1 = api.V7.o.t0(arg1, arg2, i0);
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                case 10:
                    return arg1;
            }
        }
    }

    /** removeLeadingZerosFromLongYearFormLocalDate(Ljava/lang/String;)Ljava/lang/String; */
    public static Object removeLeadingZerosFromLongYearFormLocalDate(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "input";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        arg1 = ((api.java.lang.String) arg1).$toString();
        i0 = 6;
        arg1 = api.kotlinx.datetime.internal.UtilKt.removeLeadingZerosFromLongYearForm(arg1, i0);
        return arg1;
    }

    /** removeLeadingZerosFromLongYearFormLocalDateTime(Ljava/lang/String;)Ljava/lang/String; */
    public static Object removeLeadingZerosFromLongYearFormLocalDateTime(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "input";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        arg1 = ((api.java.lang.String) arg1).$toString();
        i0 = 12;
        arg1 = api.kotlinx.datetime.internal.UtilKt.removeLeadingZerosFromLongYearForm(arg1, i0);
        return arg1;
    }
}
