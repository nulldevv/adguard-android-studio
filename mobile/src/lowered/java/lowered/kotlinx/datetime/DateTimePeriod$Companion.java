package lowered.kotlinx.datetime;

/** DateTimePeriod.kt (kotlinx.datetime.DateTimePeriod$Companion) */
public final class DateTimePeriod$Companion {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.kotlinx.datetime.DateTimePeriod$Companion) self).$init();
        return;
    }

    /** parse$parseException(Ljava/lang/String;I)Ljava/lang/Void; */
    public static Object parse$parseException(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        o0 = api.kotlinx.datetime.DateTimeFormatException.$allocate();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "Parse error at char ";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(arg2);
        oA1 = ": ";
        ((api.java.lang.StringBuilder) o1).append(oA1);
        ((api.java.lang.StringBuilder) o1).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.kotlinx.datetime.DateTimeFormatException) o0).$init(arg1);
        throw (Throwable) o0;
    }

    /** parse$toIntThrowing(JIC)I */
    public static int parse$toIntThrowing(long arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA0 = null;
        int i0 = 0, iA0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = -2147483648L;
                    i0 = Long.compare(arg1, l0);
                    if (i0 < 0) { block = 3; continue; }
                case 1:
                    l0 = 2147483647L;
                    i0 = Long.compare(arg1, l0);
                    if (i0 > 0) { block = 3; continue; }
                case 2:
                    iA0 = (int) arg1;
                    return iA0;
                case 3:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Value ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    oA0 = " does not fit into an Int, which is required for component \'";
                    ((api.java.lang.StringBuilder) o0).append(oA0);
                    ((api.java.lang.StringBuilder) o0).append$3(arg3);
                    iA0 = 39;
                    ((api.java.lang.StringBuilder) o0).append$3(iA0);
                    oA0 = ((api.java.lang.StringBuilder) o0).$toString();
                    api.kotlinx.datetime.DateTimePeriod$Companion.parse$parseException(oA0, arg2);
                    oA0 = api.e7.ExceptionsH.$allocate();
                    ((api.e7.ExceptionsH) oA0).$init();
                    throw (Throwable) oA0;
            }
        }
    }

    /** parse(Ljava/lang/String;)Lkotlinx/datetime/DateTimePeriod; */
    public static Object parse(Object self, Object text) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L, l5 = 0L, l7 = 0L, l15 = 0L, l18 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = text;
                    o1 = "text";
                    api.kotlin.jvm.internal.Intrinsics.g(o0, o1);
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 1;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    i12 = 0;
                    o12 = null;
                    i13 = 0;
                    o13 = null;
                    i14 = 0;
                    o14 = null;
                case 1:
                    i15 = ((api.java.lang.String) text).length();
                    i2 = 6;
                    i1 = 7;
                    if (i3 < i15) { block = 12; continue; }
                case 2:
                    if (i4 == 0) { block = 11; continue; }
                case 3:
                    if (i4 == i2) { block = 10; continue; }
                case 4:
                    l2 = (long) i6;
                    i7 = i7 * i1;
                    l0 = (long) i7;
                    l2 = l2 + l0;
                    l0 = -2147483648L;
                    i0 = Long.compare(l0, l2);
                    if (i0 > 0) { block = 9; continue; }
                case 5:
                    l0 = 2147483647L;
                    i0 = Long.compare(l2, l0);
                    if (i0 > 0) { block = 9; continue; }
                case 6:
                    i0 = (int) l2;
                    if (i8 == 0) { block = 8; continue; }
                case 7:
                    l1 = (long) i11;
                    i11 = i0;
                    l15 = l1;
                    o0 = api.kotlinx.datetime.DateTimePeriodKt.DateTimePeriod(i9, i10, i11, i12, i13, i14, l15);
                    return o0;
                case 8:
                    o0 = "At least one component is required, but none were found";
                    i15 = 0;
                    o15 = null;
                    api.kotlinx.datetime.DateTimePeriod$Companion.parse$parseException(o0, i15);
                    o0 = api.e7.ExceptionsH.$allocate();
                    ((api.e7.ExceptionsH) o0).$init();
                    throw (Throwable) o0;
                case 9:
                    i15 = 0;
                    o15 = null;
                    o0 = "The total number of days under \'D\' and \'W\' designators should fit into an Int";
                    api.kotlinx.datetime.DateTimePeriod$Companion.parse$parseException(o0, i15);
                    o0 = api.e7.ExceptionsH.$allocate();
                    ((api.e7.ExceptionsH) o0).$init();
                    throw (Throwable) o0;
                case 10:
                    o0 = "Unexpected end of input; at least one time component is required after \'T\'";
                    api.kotlinx.datetime.DateTimePeriod$Companion.parse$parseException(o0, i3);
                    o0 = api.e7.ExceptionsH.$allocate();
                    ((api.e7.ExceptionsH) o0).$init();
                    throw (Throwable) o0;
                case 11:
                    o0 = "Unexpected end of input; \'P\' designator is required";
                    api.kotlinx.datetime.DateTimePeriod$Companion.parse$parseException(o0, i3);
                    o0 = api.e7.ExceptionsH.$allocate();
                    ((api.e7.ExceptionsH) o0).$init();
                    throw (Throwable) o0;
                case 12:
                    i1 = 43;
                    i2 = 45;
                    if (i4 != 0) { block = 30; continue; }
                case 13:
                    i4 = i3 + 1;
                    i15 = ((api.java.lang.String) text).length();
                    if (i4 < i15) { block = 18; continue; }
                case 14:
                    i15 = ((api.java.lang.String) o0).charAt(i3);
                    if (i15 == i1) { block = 17; continue; }
                case 15:
                    i15 = ((api.java.lang.String) o0).charAt(i3);
                    if (i15 == i2) { block = 17; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    o0 = "Unexpected end of string; \'P\' designator is required";
                    api.kotlinx.datetime.DateTimePeriod$Companion.parse$parseException(o0, i3);
                    o0 = api.e7.ExceptionsH.$allocate();
                    ((api.e7.ExceptionsH) o0).$init();
                    throw (Throwable) o0;
                case 18:
                    i15 = ((api.java.lang.String) o0).charAt(i3);
                    i2 = 80;
                    if (i15 != i1) { block = 20; continue; }
                case 19:
                    i1 = 45;
                    block = 21; continue;
                case 20:
                    i1 = 45;
                    if (i15 != i1) { block = 26; continue; }
                case 21:
                    i15 = ((api.java.lang.String) o0).charAt(i3);
                    if (i15 != i1) { block = 23; continue; }
                case 22:
                    i5 = -1;
                case 23:
                    i1 = ((api.java.lang.String) o0).charAt(i4);
                    if (i1 != i2) { block = 25; continue; }
                case 24:
                    i3 = i3 + 2;
                    block = 28; continue;
                case 25:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Expected \'P\', got \'";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i0 = ((api.java.lang.String) o0).charAt(i4);
                    ((api.java.lang.StringBuilder) o1).append$3(i0);
                    i0 = 39;
                    ((api.java.lang.StringBuilder) o1).append$3(i0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    api.kotlinx.datetime.DateTimePeriod$Companion.parse$parseException(o0, i4);
                    o0 = api.e7.ExceptionsH.$allocate();
                    ((api.e7.ExceptionsH) o0).$init();
                    throw (Throwable) o0;
                case 26:
                    if (i15 != i2) { block = 29; continue; }
                case 27:
                    i3 = i4;
                case 28:
                    i4 = 1;
                    block = 1; continue;
                case 29:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Expected \'+\', \'-\', \'P\', got \'";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i0 = ((api.java.lang.String) o0).charAt(i3);
                    ((api.java.lang.StringBuilder) o1).append$3(i0);
                    i0 = 39;
                    ((api.java.lang.StringBuilder) o1).append$3(i0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    api.kotlinx.datetime.DateTimePeriod$Companion.parse$parseException(o0, i3);
                    o0 = api.e7.ExceptionsH.$allocate();
                    ((api.e7.ExceptionsH) o0).$init();
                    throw (Throwable) o0;
                case 30:
                    i2 = ((api.java.lang.String) o0).charAt(i3);
                    i15 = 48;
                    if (i2 != i1) { block = 32; continue; }
                case 31:
                    i1 = 45;
                    block = 33; continue;
                case 32:
                    i1 = 45;
                    if (i2 != i1) { block = 41; continue; }
                case 33:
                    i2 = ((api.java.lang.String) o0).charAt(i3);
                    if (i2 != i1) { block = 35; continue; }
                case 34:
                    i1 = i5 * -1;
                    block = 36; continue;
                case 35:
                    i1 = i5;
                case 36:
                    i2 = i3 + 1;
                    i8 = ((api.java.lang.String) text).length();
                    if (i2 >= i8) { block = 40; continue; }
                case 37:
                    i8 = ((api.java.lang.String) o0).charAt(i2);
                    if (i15 > i8) { block = 40; continue; }
                case 38:
                    i15 = 58;
                    if (i8 >= i15) { block = 40; continue; }
                case 39:
                    block = 49; continue;
                case 40:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o3 = "A number expected after \'";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    i0 = ((api.java.lang.String) o0).charAt(i2);
                    ((api.java.lang.StringBuilder) o1).append$3(i0);
                    i0 = 39;
                    ((api.java.lang.StringBuilder) o1).append$3(i0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    api.kotlinx.datetime.DateTimePeriod$Companion.parse$parseException(o0, i2);
                    o0 = api.e7.ExceptionsH.$allocate();
                    ((api.e7.ExceptionsH) o0).$init();
                    throw (Throwable) o0;
                case 41:
                    i1 = i15;
                    if (i1 > i2) { block = 44; continue; }
                case 42:
                    i1 = 58;
                    if (i2 >= i1) { block = 44; continue; }
                case 43:
                    block = 48; continue;
                case 44:
                    i1 = 84;
                    if (i2 != i1) { block = 48; continue; }
                case 45:
                    i1 = 6;
                    if (i4 >= i1) { block = 47; continue; }
                case 46:
                    i3 = i3 + 1;
                    i4 = 6;
                    block = 1; continue;
                case 47:
                    o0 = "Only one \'T\' designator is allowed";
                    api.kotlinx.datetime.DateTimePeriod$Companion.parse$parseException(o0, i3);
                    o0 = api.e7.ExceptionsH.$allocate();
                    ((api.e7.ExceptionsH) o0).$init();
                    throw (Throwable) o0;
                case 48:
                    i2 = i3;
                    i1 = i5;
                case 49:
                    l18 = 0L;
                    i8 = i5;
                    i15 = i6;
                    i17 = i7;
                    l5 = l18;
                case 50:
                    i7 = ((api.java.lang.String) text).length();
                    if (i2 >= i7) { block = 57; continue; }
                case 51:
                    i7 = ((api.java.lang.String) o0).charAt(i2);
                    i18 = i8;
                    i8 = 48;
                    if (i8 > i7) { block = 58; continue; }
                case 52:
                    i8 = 58;
                    if (i7 >= i8) { block = 58; continue; }
                case 53:
                    l7 = 10L;
                case 54:
                    try {
                        l5 = api.kotlinx.datetime.internal.MathJvmKt.safeMultiply(l5, l7);
                        i7 = ((api.java.lang.String) o0).charAt(i2);
                        i8 = 48;
                        i7 = i7 - i8;
                        l7 = (long) i7;
                        l5 = api.kotlinx.datetime.internal.MathJvmKt.safeAdd(l5, l7);
                    } catch (caught.api.java.lang.ArithmeticException error) {
                        caughtError = error;
                        block = 56; continue;
                    }
                case 55:
                    i2 = i2 + 1;
                    i8 = i18;
                    block = 50; continue;
                case 56:
                    o0 = "The number is too large";
                    api.kotlinx.datetime.DateTimePeriod$Companion.parse$parseException(o0, i3);
                    o0 = api.e7.ExceptionsH.$allocate();
                    ((api.e7.ExceptionsH) o0).$init();
                    throw (Throwable) o0;
                case 57:
                    i18 = i8;
                case 58:
                    l7 = (long) i1;
                    l5 = l5 * l7;
                    i7 = ((api.java.lang.String) text).length();
                    o8 = "Expected a designator after the numerical value";
                    if (i2 == i7) { block = 114; continue; }
                case 59:
                    i7 = ((api.java.lang.String) o0).charAt(i2);
                    i7 = api.java.lang.Character.toUpperCase(i7);
                    i19 = i9;
                    i9 = 89;
                    i20 = i10;
                    o10 = "Wrong component order: should be \'Y\', \'M\', \'W\', \'D\', then designator \'T\', then \'H\', \'M\', \'S\'";
                    if (i7 != i9) { block = 65; continue; }
                case 60:
                    i1 = 2;
                    if (i4 >= i1) { block = 64; continue; }
                case 61:
                    i9 = api.kotlinx.datetime.DateTimePeriod$Companion.parse$toIntThrowing(l5, i3, i9);
                    i4 = i1;
                    i6 = i15;
                    i7 = i17;
                case 62:
                    i10 = i20;
                case 63:
                    i1 = 1;
                    block = 108; continue;
                case 64:
                    api.kotlinx.datetime.DateTimePeriod$Companion.parse$parseException(o10, i2);
                    o0 = api.e7.ExceptionsH.$allocate();
                    ((api.e7.ExceptionsH) o0).$init();
                    throw (Throwable) o0;
                case 65:
                    i9 = 77;
                    if (i7 != i9) { block = 76; continue; }
                case 66:
                    i9 = 6;
                    if (i4 < i9) { block = 73; continue; }
                case 67:
                    i1 = 8;
                    if (i4 >= i1) { block = 72; continue; }
                case 68:
                    i7 = 77;
                    i13 = api.kotlinx.datetime.DateTimePeriod$Companion.parse$toIntThrowing(l5, i3, i7);
                    i4 = i1;
                case 69:
                    i6 = i15;
                case 70:
                    i7 = i17;
                case 71:
                    i9 = i19;
                    block = 62; continue;
                case 72:
                    api.kotlinx.datetime.DateTimePeriod$Companion.parse$parseException(o10, i2);
                    o0 = api.e7.ExceptionsH.$allocate();
                    ((api.e7.ExceptionsH) o0).$init();
                    throw (Throwable) o0;
                case 73:
                    i7 = 77;
                    i1 = 3;
                    if (i4 >= i1) { block = 75; continue; }
                case 74:
                    i10 = api.kotlinx.datetime.DateTimePeriod$Companion.parse$toIntThrowing(l5, i3, i7);
                    i4 = i1;
                    i6 = i15;
                    i7 = i17;
                    i9 = i19;
                    block = 63; continue;
                case 75:
                    api.kotlinx.datetime.DateTimePeriod$Companion.parse$parseException(o10, i2);
                    o0 = api.e7.ExceptionsH.$allocate();
                    ((api.e7.ExceptionsH) o0).$init();
                    throw (Throwable) o0;
                case 76:
                    i9 = 87;
                    if (i7 != i9) { block = 80; continue; }
                case 77:
                    i1 = 4;
                    if (i4 >= i1) { block = 79; continue; }
                case 78:
                    i3 = api.kotlinx.datetime.DateTimePeriod$Companion.parse$toIntThrowing(l5, i3, i9);
                    i4 = i1;
                    i7 = i3;
                    i6 = i15;
                    block = 71; continue;
                case 79:
                    api.kotlinx.datetime.DateTimePeriod$Companion.parse$parseException(o10, i2);
                    o0 = api.e7.ExceptionsH.$allocate();
                    ((api.e7.ExceptionsH) o0).$init();
                    throw (Throwable) o0;
                case 80:
                    i9 = 68;
                    if (i7 != i9) { block = 84; continue; }
                case 81:
                    i1 = 5;
                    if (i4 >= i1) { block = 83; continue; }
                case 82:
                    i3 = api.kotlinx.datetime.DateTimePeriod$Companion.parse$toIntThrowing(l5, i3, i9);
                    i4 = i1;
                    i6 = i3;
                    block = 70; continue;
                case 83:
                    api.kotlinx.datetime.DateTimePeriod$Companion.parse$parseException(o10, i2);
                    o0 = api.e7.ExceptionsH.$allocate();
                    ((api.e7.ExceptionsH) o0).$init();
                    throw (Throwable) o0;
                case 84:
                    i9 = 72;
                    if (i7 != i9) { block = 89; continue; }
                case 85:
                    i9 = 7;
                    if (i4 >= i9) { block = 88; continue; }
                case 86:
                    i1 = 6;
                    if (i4 < i1) { block = 88; continue; }
                case 87:
                    i1 = 72;
                    i12 = api.kotlinx.datetime.DateTimePeriod$Companion.parse$toIntThrowing(l5, i3, i1);
                    i4 = i9;
                    block = 69; continue;
                case 88:
                    api.kotlinx.datetime.DateTimePeriod$Companion.parse$parseException(o10, i2);
                    o0 = api.e7.ExceptionsH.$allocate();
                    ((api.e7.ExceptionsH) o0).$init();
                    throw (Throwable) o0;
                case 89:
                    i9 = 83;
                    i14 = 9;
                    if (i7 != i9) { block = 94; continue; }
                case 90:
                    if (i4 >= i14) { block = 93; continue; }
                case 91:
                    i1 = 6;
                    if (i4 < i1) { block = 93; continue; }
                case 92:
                    i1 = api.kotlinx.datetime.DateTimePeriod$Companion.parse$toIntThrowing(l5, i3, i9);
                    i4 = i14;
                    i6 = i15;
                    i7 = i17;
                    i9 = i19;
                    i10 = i20;
                    i14 = i1;
                    block = 63; continue;
                case 93:
                    api.kotlinx.datetime.DateTimePeriod$Companion.parse$parseException(o10, i2);
                    o0 = api.e7.ExceptionsH.$allocate();
                    ((api.e7.ExceptionsH) o0).$init();
                    throw (Throwable) o0;
                case 94:
                    i11 = 46;
                    if (i7 != i11) { block = 96; continue; }
                case 95:
                    block = 97; continue;
                case 96:
                    i11 = 44;
                    if (i7 != i11) { block = 113; continue; }
                case 97:
                    i7 = i2 + 1;
                    i8 = ((api.java.lang.String) text).length();
                    if (i7 >= i8) { block = 112; continue; }
                case 98:
                    i2 = i7;
                case 99:
                    i8 = ((api.java.lang.String) text).length();
                    if (i2 >= i8) { block = 103; continue; }
                case 100:
                    i8 = ((api.java.lang.String) o0).charAt(i2);
                    i11 = 48;
                    if (i11 > i8) { block = 103; continue; }
                case 101:
                    i11 = 58;
                    if (i8 >= i11) { block = 103; continue; }
                case 102:
                    i2 = i2 + 1;
                    block = 99; continue;
                case 103:
                    i8 = i2 - i7;
                    if (i8 > i14) { block = 111; continue; }
                case 104:
                    o11 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o11).$init();
                    o7 = ((api.java.lang.String) o0).substring(i7, i2);
                    o14 = "substring(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o7, o14);
                    ((api.java.lang.StringBuilder) o11).append(o7);
                    i7 = 9 - i8;
                    o8 = "0";
                    o7 = api.N8.o.A(o8, i7);
                    ((api.java.lang.StringBuilder) o11).append(o7);
                    o7 = ((api.java.lang.StringBuilder) o11).$toString();
                    i8 = 10;
                    i8 = api.N8.a.a(i8);
                    i7 = api.java.lang.Integer.parseInt(o7, i8);
                    i7 = i7 * i1;
                    i1 = ((api.java.lang.String) o0).charAt(i2);
                    if (i1 != i9) { block = 110; continue; }
                case 105:
                    i1 = 9;
                    if (i4 >= i1) { block = 109; continue; }
                case 106:
                    i8 = 6;
                    if (i4 < i8) { block = 109; continue; }
                case 107:
                    i14 = api.kotlinx.datetime.DateTimePeriod$Companion.parse$toIntThrowing(l5, i3, i9);
                    i4 = i1;
                    i11 = i7;
                    block = 69; continue;
                case 108:
                    i3 = i2 + 1;
                    i8 = i1;
                    i5 = i18;
                    block = 1; continue;
                case 109:
                    api.kotlinx.datetime.DateTimePeriod$Companion.parse$parseException(o10, i2);
                    o0 = api.e7.ExceptionsH.$allocate();
                    ((api.e7.ExceptionsH) o0).$init();
                    throw (Throwable) o0;
                case 110:
                    o0 = "Expected the \'S\' designator after a fraction";
                    api.kotlinx.datetime.DateTimePeriod$Companion.parse$parseException(o0, i2);
                    o0 = api.e7.ExceptionsH.$allocate();
                    ((api.e7.ExceptionsH) o0).$init();
                    throw (Throwable) o0;
                case 111:
                    o0 = "Only the nanosecond fractions of a second are supported";
                    api.kotlinx.datetime.DateTimePeriod$Companion.parse$parseException(o0, i7);
                    o0 = api.e7.ExceptionsH.$allocate();
                    ((api.e7.ExceptionsH) o0).$init();
                    throw (Throwable) o0;
                case 112:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o3 = "Expected designator \'S\' after ";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    i0 = ((api.java.lang.String) o0).charAt(i2);
                    ((api.java.lang.StringBuilder) o1).append$3(i0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    api.kotlinx.datetime.DateTimePeriod$Companion.parse$parseException(o0, i7);
                    o0 = api.e7.ExceptionsH.$allocate();
                    ((api.e7.ExceptionsH) o0).$init();
                    throw (Throwable) o0;
                case 113:
                    api.kotlinx.datetime.DateTimePeriod$Companion.parse$parseException(o8, i2);
                    o0 = api.e7.ExceptionsH.$allocate();
                    ((api.e7.ExceptionsH) o0).$init();
                    throw (Throwable) o0;
                case 114:
                    api.kotlinx.datetime.DateTimePeriod$Companion.parse$parseException(o8, i2);
                    o0 = api.e7.ExceptionsH.$allocate();
                    ((api.e7.ExceptionsH) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }

    /** serializer()Lkotlinx/serialization/KSerializer; */
    public static Object serializer(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.serializers.DateTimePeriodIso8601Serializer.INSTANCE;
        o0 = bridge.Runtime.cast(o0, api.kotlinx.serialization.KSerializer.class);
        return o0;
    }
}
