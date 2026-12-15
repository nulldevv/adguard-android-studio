package lowered.com.fasterxml.jackson.databind.util;

/** ISO8601Utils.java (com.fasterxml.jackson.databind.util.ISO8601Utils) */
public final class ISO8601Utils {
    public static final int DEF_8601_LEN = 29;
    /** Ljava/util/TimeZone; */
    public static Object TIMEZONE_Z;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = "UTC";
        o0 = api.java.util.TimeZone.getTimeZone(o0);
        api.com.fasterxml.jackson.databind.util.ISO8601Utils.TIMEZONE_Z = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** checkOffset(Ljava/lang/String;IC)Z */
    public static int checkOffset(Object arg1, int arg2, int arg3) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).length();
                    if (arg2 >= i0) { block = 3; continue; }
                case 1:
                    iA0 = ((api.java.lang.String) arg1).charAt(arg2);
                    if (iA0 != arg3) { block = 3; continue; }
                case 2:
                    iA0 = 1;
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                case 4:
                    return iA0;
            }
        }
    }

    /** format(Ljava/util/Date;)Ljava/lang/String; */
    public static Object format(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o1 = api.com.fasterxml.jackson.databind.util.ISO8601Utils.TIMEZONE_Z;
        arg1 = api.com.fasterxml.jackson.databind.util.ISO8601Utils.format(arg1, i0, o1);
        return arg1;
    }

    /** format(Ljava/util/Date;Z)Ljava/lang/String; */
    public static Object format$2(Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.util.ISO8601Utils.TIMEZONE_Z;
        arg1 = api.com.fasterxml.jackson.databind.util.ISO8601Utils.format(arg1, arg2, o0);
        return arg1;
    }

    /** format(Ljava/util/Date;ZLjava/util/TimeZone;)Ljava/lang/String; */
    public static Object format$3(Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = api.java.util.Locale.US;
        arg1 = api.com.fasterxml.jackson.databind.util.ISO8601Utils.format(arg1, arg2, arg3, o0);
        return arg1;
    }

    /** format(Ljava/util/Date;ZLjava/util/TimeZone;Ljava/util/Locale;)Ljava/lang/String; */
    public static Object format$4(Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, oA1 = null;
        int i1 = 0, iA2 = 0, iA3 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.GregorianCalendar.$allocate();
                    ((api.java.util.GregorianCalendar) o0).$init(arg3, arg4);
                    ((api.java.util.Calendar) o0).setTime(arg1);
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    iA3 = 30;
                    ((api.java.lang.StringBuilder) arg1).$init(iA3);
                    iA3 = 1;
                    i1 = ((api.java.util.Calendar) o0).get(iA3);
                    o2 = api.java.lang.Integer.valueOf(i1);
                    i1 = 2;
                    i1 = ((api.java.util.Calendar) o0).get(i1);
                    i1 = i1 + iA3;
                    o3 = api.java.lang.Integer.valueOf(i1);
                    iA3 = 5;
                    iA3 = ((api.java.util.Calendar) o0).get(iA3);
                    o4 = api.java.lang.Integer.valueOf(iA3);
                    iA3 = 11;
                    iA3 = ((api.java.util.Calendar) o0).get(iA3);
                    o5 = api.java.lang.Integer.valueOf(iA3);
                    iA3 = 12;
                    iA3 = ((api.java.util.Calendar) o0).get(iA3);
                    o6 = api.java.lang.Integer.valueOf(iA3);
                    iA3 = 13;
                    iA3 = ((api.java.util.Calendar) o0).get(iA3);
                    o7 = api.java.lang.Integer.valueOf(iA3);
                    arg4 = new api.java.lang.Object[] {(api.java.lang.Object) o2, (api.java.lang.Object) o3, (api.java.lang.Object) o4, (api.java.lang.Object) o5, (api.java.lang.Object) o6, (api.java.lang.Object) o7};
                    o1 = "%04d-%02d-%02dT%02d:%02d:%02d";
                    arg4 = api.java.lang.String.format(o1, arg4);
                    ((api.java.lang.StringBuilder) arg1).append(arg4);
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg2 = 14;
                    arg2 = ((api.java.util.Calendar) o0).get(arg2);
                    oA1 = api.java.lang.Integer.valueOf(arg2);
                    oA1 = new api.java.lang.Object[] {(api.java.lang.Object) oA1};
                    arg4 = ".%03d";
                    oA1 = api.java.lang.String.format(arg4, oA1);
                    ((api.java.lang.StringBuilder) arg1).append(oA1);
                case 2:
                    l0 = ((api.java.util.Calendar) o0).getTimeInMillis();
                    arg2 = ((api.java.util.TimeZone) arg3).getOffset(l0);
                    if (arg2 == 0) { block = 7; continue; }
                case 3:
                    iA2 = 60000;
                    iA2 = arg2 / iA2;
                    iA3 = iA2 / 60;
                    iA3 = api.java.lang.Math.abs(iA3);
                    iA2 = iA2 % 60;
                    iA2 = api.java.lang.Math.abs(iA2);
                    if (arg2 >= 0) { block = 5; continue; }
                case 4:
                    arg2 = 45;
                    block = 6; continue;
                case 5:
                    arg2 = 43;
                case 6:
                    oA1 = api.java.lang.Character.valueOf(arg2);
                    arg4 = api.java.lang.Integer.valueOf(iA3);
                    arg3 = api.java.lang.Integer.valueOf(iA2);
                    oA1 = new api.java.lang.Object[] {(api.java.lang.Object) oA1, (api.java.lang.Object) arg4, (api.java.lang.Object) arg3};
                    arg3 = "%c%02d:%02d";
                    oA1 = api.java.lang.String.format(arg3, oA1);
                    ((api.java.lang.StringBuilder) arg1).append(oA1);
                    block = 8; continue;
                case 7:
                    arg2 = 90;
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                case 8:
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    return arg1;
            }
        }
    }

    /** indexOfNonDigit(Ljava/lang/String;I)I */
    public static int indexOfNonDigit(Object arg1, int arg2) throws Throwable {
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).length();
                    if (arg2 >= i0) { block = 6; continue; }
                case 1:
                    i0 = ((api.java.lang.String) arg1).charAt(arg2);
                    i1 = 48;
                    if (i0 < i1) { block = 5; continue; }
                case 2:
                    i1 = 57;
                    if (i0 <= i1) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    arg2 = arg2 + 1;
                    block = 0; continue;
                case 5:
                    return arg2;
                case 6:
                    iA0 = ((api.java.lang.String) arg1).length();
                    return iA0;
            }
        }
    }

    /** parse(Ljava/lang/String;Ljava/text/ParsePosition;)Ljava/util/Date; */
    public static Object parse(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = arg1;
                    o2 = arg2;
                case 1:
                    try {
                        i0 = ((api.java.text.ParsePosition) arg2).getIndex();
                        i3 = i0 + 4;
                        i4 = api.com.fasterxml.jackson.databind.util.ISO8601Utils.parseInt(o1, i0, i3);
                        i5 = 45;
                        i6 = api.com.fasterxml.jackson.databind.util.ISO8601Utils.checkOffset(o1, i3, i5);
                        i7 = 5;
                        if (i6 == 0) { block = 3; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 2:
                    try {
                        i3 = i0 + 5;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 3:
                    try {
                        i0 = i3 + 2;
                        i6 = api.com.fasterxml.jackson.databind.util.ISO8601Utils.parseInt(o1, i3, i0);
                        i8 = api.com.fasterxml.jackson.databind.util.ISO8601Utils.checkOffset(o1, i0, i5);
                        if (i8 == 0) { block = 5; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 4:
                    try {
                        i0 = i3 + 3;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    try {
                        i3 = i0 + 2;
                        i8 = api.com.fasterxml.jackson.databind.util.ISO8601Utils.parseInt(o1, i0, i3);
                        i9 = 84;
                        i9 = api.com.fasterxml.jackson.databind.util.ISO8601Utils.checkOffset(o1, i3, i9);
                        i10 = 1;
                        if (i9 != 0) { block = 9; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    try {
                        i11 = ((api.java.lang.String) arg1).length();
                        if (i11 > i3) { block = 9; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    try {
                        o0 = api.java.util.GregorianCalendar.$allocate();
                        i6 = i6 - i10;
                        ((api.java.util.GregorianCalendar) o0).$init(i4, i6, i8);
                        ((api.java.text.ParsePosition) o2).setIndex(i3);
                        o0 = ((api.java.util.Calendar) o0).getTime();
                        return o0;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        o0 = caughtError;
                        block = 49; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 9:
                    try {
                        i11 = 43;
                        i12 = 90;
                        i13 = 0;
                        o13 = null;
                        i14 = 2;
                        if (i9 == 0) { block = 30; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    try {
                        i3 = i0 + 3;
                        i9 = i0 + 5;
                        i3 = api.com.fasterxml.jackson.databind.util.ISO8601Utils.parseInt(o1, i3, i9);
                        i15 = 58;
                        i16 = api.com.fasterxml.jackson.databind.util.ISO8601Utils.checkOffset(o1, i9, i15);
                        if (i16 == 0) { block = 12; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 11:
                    try {
                        i9 = i0 + 6;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 12:
                    try {
                        i0 = i9 + 2;
                        i16 = api.com.fasterxml.jackson.databind.util.ISO8601Utils.parseInt(o1, i9, i0);
                        i15 = api.com.fasterxml.jackson.databind.util.ISO8601Utils.checkOffset(o1, i0, i15);
                        if (i15 == 0) { block = 14; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 13:
                    try {
                        i9 = i9 + 3;
                        i0 = i9;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 14:
                    try {
                        i9 = ((api.java.lang.String) arg1).length();
                        if (i9 <= i0) { block = 29; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 15:
                    try {
                        i9 = ((api.java.lang.String) o1).charAt(i0);
                        if (i9 == i12) { block = 29; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 16:
                    try {
                        if (i9 == i11) { block = 29; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 17:
                    try {
                        if (i9 == i5) { block = 29; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 18:
                    try {
                        i9 = i0 + 2;
                        i15 = api.com.fasterxml.jackson.databind.util.ISO8601Utils.parseInt(o1, i0, i9);
                        i7 = 59;
                        if (i15 <= i7) { block = 21; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 19:
                    try {
                        i7 = 63;
                        if (i15 >= i7) { block = 21; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 20:
                    try {
                        i15 = 59;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 21:
                    try {
                        i7 = 46;
                        i7 = api.com.fasterxml.jackson.databind.util.ISO8601Utils.checkOffset(o1, i9, i7);
                        if (i7 == 0) { block = 28; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 22:
                    try {
                        i7 = i0 + 3;
                        i9 = i0 + 4;
                        i9 = api.com.fasterxml.jackson.databind.util.ISO8601Utils.indexOfNonDigit(o1, i9);
                        i0 = i0 + 6;
                        i0 = api.java.lang.Math.min(i9, i0);
                        i17 = api.com.fasterxml.jackson.databind.util.ISO8601Utils.parseInt(o1, i7, i0);
                        i0 = i0 - i7;
                        if (i0 == i10) { block = 26; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 23:
                    try {
                        if (i0 == i14) { block = 25; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 24:
                    try {
                        block = 27; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 25:
                    try {
                        i17 = i17 * 10;
                        block = 27; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 26:
                    try {
                        i17 = i17 * 100;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 27:
                    try {
                        i0 = i3;
                        i3 = i9;
                        i7 = i16;
                        i9 = i17;
                        block = 31; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 28:
                    try {
                        i0 = i3;
                        i3 = i9;
                        i9 = i13;
                        i7 = i16;
                        block = 31; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 29:
                    try {
                        i9 = i13;
                        i15 = i9;
                        i7 = i16;
                        i18 = i3;
                        i3 = i0;
                        i0 = i18;
                        block = 31; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 30:
                    try {
                        i0 = i13;
                        i7 = i0;
                        i9 = i7;
                        i15 = i9;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 31:
                    try {
                        i14 = ((api.java.lang.String) arg1).length();
                        if (i14 <= i3) { block = 48; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 32:
                    try {
                        i14 = ((api.java.lang.String) o1).charAt(i3);
                        if (i14 != i12) { block = 34; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 33:
                    try {
                        o5 = api.com.fasterxml.jackson.databind.util.ISO8601Utils.TIMEZONE_Z;
                        i3 = i3 + i10;
                        block = 47; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 34:
                    try {
                        if (i14 == i11) { block = 38; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 35:
                    try {
                        if (i14 != i5) { block = 37; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 36:
                    try {
                        block = 38; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 37:
                    try {
                        o0 = api.java.lang.IndexOutOfBoundsException.$allocate();
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = "Invalid time zone indicator \'";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        ((api.java.lang.StringBuilder) o3).append$2(i14);
                        o4 = "\'";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        o3 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.java.lang.IndexOutOfBoundsException) o0).$init(o3);
                        throw (Throwable) o0;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 38:
                    try {
                        o5 = ((api.java.lang.String) o1).substring(i3);
                        i11 = ((api.java.lang.String) o5).length();
                        i3 = i3 + i11;
                        o11 = "+0000";
                        i11 = ((api.java.lang.String) o11).$equals(o5);
                        if (i11 != 0) { block = 46; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 39:
                    try {
                        o11 = "+00:00";
                        i11 = ((api.java.lang.String) o11).$equals(o5);
                        if (i11 == 0) { block = 41; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 40:
                    try {
                        block = 46; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 41:
                    try {
                        o11 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o11).$init();
                        o12 = "GMT";
                        ((api.java.lang.StringBuilder) o11).append(o12);
                        ((api.java.lang.StringBuilder) o11).append(o5);
                        o5 = ((api.java.lang.StringBuilder) o11).$toString();
                        o11 = api.java.util.TimeZone.getTimeZone(o5);
                        o12 = ((api.java.util.TimeZone) o11).getID();
                        i14 = ((api.java.lang.String) o12).$equals(o5);
                        if (i14 != 0) { block = 45; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 42:
                    try {
                        o14 = ":";
                        o10 = "";
                        o10 = ((api.java.lang.String) o12).replace(o14, o10);
                        i10 = ((api.java.lang.String) o10).$equals(o5);
                        if (i10 == 0) { block = 44; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 43:
                    try {
                        block = 45; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 44:
                    try {
                        o0 = api.java.lang.IndexOutOfBoundsException.$allocate();
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = "Mismatching time zone indicator: ";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        ((api.java.lang.StringBuilder) o3).append(o5);
                        o4 = " given, resolves to ";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        o4 = ((api.java.util.TimeZone) o11).getID();
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        o3 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.java.lang.IndexOutOfBoundsException) o0).$init(o3);
                        throw (Throwable) o0;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 45:
                    try {
                        o5 = o11;
                        block = 47; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 46:
                    try {
                        o5 = api.com.fasterxml.jackson.databind.util.ISO8601Utils.TIMEZONE_Z;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 47:
                    try {
                        o10 = api.java.util.GregorianCalendar.$allocate();
                        ((api.java.util.GregorianCalendar) o10).$init(o5);
                        ((api.java.util.Calendar) o10).setLenient(i13);
                        i5 = 1;
                        ((api.java.util.Calendar) o10).set(i5, i4);
                        i6 = i6 - i5;
                        i4 = 2;
                        ((api.java.util.Calendar) o10).set(i4, i6);
                        i4 = 5;
                        ((api.java.util.Calendar) o10).set(i4, i8);
                        i4 = 11;
                        ((api.java.util.Calendar) o10).set(i4, i0);
                        i0 = 12;
                        ((api.java.util.Calendar) o10).set(i0, i7);
                        i0 = 13;
                        ((api.java.util.Calendar) o10).set(i0, i15);
                        i0 = 14;
                        ((api.java.util.Calendar) o10).set(i0, i9);
                        ((api.java.text.ParsePosition) o2).setIndex(i3);
                        o0 = ((api.java.util.Calendar) o10).getTime();
                        return o0;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 48:
                    try {
                        o0 = api.java.lang.IllegalArgumentException.$allocate();
                        o3 = "No time zone indicator";
                        ((api.java.lang.IllegalArgumentException) o0).$init(o3);
                        throw (Throwable) o0;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 49:
                    if (o1 != null) { block = 51; continue; }
                case 50:
                    i1 = 0;
                    o1 = null;
                    block = 52; continue;
                case 51:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    i4 = 34;
                    ((api.java.lang.StringBuilder) o3).append$2(i4);
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    ((api.java.lang.StringBuilder) o3).append$2(i4);
                    o1 = ((api.java.lang.StringBuilder) o3).$toString();
                case 52:
                    o3 = ((api.java.lang.Throwable) o0).getMessage();
                    if (o3 == null) { block = 54; continue; }
                case 53:
                    i4 = ((api.java.lang.String) o3).isEmpty();
                    if (i4 == 0) { block = 55; continue; }
                case 54:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "(";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    o4 = ((api.java.lang.Object) o0).$getClass();
                    o4 = ((api.java.lang.Class) o4).getName();
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    o4 = ")";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    o3 = ((api.java.lang.StringBuilder) o3).$toString();
                case 55:
                    o4 = api.java.text.ParseException.$allocate();
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "Failed to parse date ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(o1);
                    o1 = ": ";
                    ((api.java.lang.StringBuilder) o5).append(o1);
                    ((api.java.lang.StringBuilder) o5).append(o3);
                    o1 = ((api.java.lang.StringBuilder) o5).$toString();
                    i2 = ((api.java.text.ParsePosition) arg2).getIndex();
                    ((api.java.text.ParseException) o4).$init(o1, i2);
                    ((api.java.lang.Throwable) o4).initCause(o0);
                    throw (Throwable) o4;
            }
        }
    }

    /** parseInt(Ljava/lang/String;II)I */
    public static int parseInt(Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 < 0) { block = 13; continue; }
                case 1:
                    i0 = ((api.java.lang.String) arg1).length();
                    if (arg3 > i0) { block = 13; continue; }
                case 2:
                    if (arg2 > arg3) { block = 13; continue; }
                case 3:
                    o0 = "Invalid number: ";
                    i1 = 10;
                    if (arg2 >= arg3) { block = 7; continue; }
                case 4:
                    i2 = arg2 + 1;
                    i3 = ((api.java.lang.String) arg1).charAt(arg2);
                    i3 = api.java.lang.Character.digit(i3, i1);
                    if (i3 < 0) { block = 6; continue; }
                case 5:
                    i3 = -i3;
                    block = 8; continue;
                case 6:
                    o1 = api.java.lang.NumberFormatException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    arg1 = ((api.java.lang.String) arg1).substring(arg2, arg3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.NumberFormatException) o1).$init(arg1);
                    throw (Throwable) o1;
                case 7:
                    i3 = 0;
                    o3 = null;
                    i2 = arg2;
                case 8:
                    if (i2 >= arg3) { block = 12; continue; }
                case 9:
                    i4 = i2 + 1;
                    i2 = ((api.java.lang.String) arg1).charAt(i2);
                    i2 = api.java.lang.Character.digit(i2, i1);
                    if (i2 < 0) { block = 11; continue; }
                case 10:
                    i3 = i3 * 10;
                    i3 = i3 - i2;
                    i2 = i4;
                    block = 8; continue;
                case 11:
                    o1 = api.java.lang.NumberFormatException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    arg1 = ((api.java.lang.String) arg1).substring(arg2, arg3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.NumberFormatException) o1).$init(arg1);
                    throw (Throwable) o1;
                case 12:
                    iA0 = -i3;
                    return iA0;
                case 13:
                    oA1 = api.java.lang.NumberFormatException.$allocate();
                    ((api.java.lang.NumberFormatException) oA1).$init(arg1);
                    throw (Throwable) oA1;
            }
        }
    }
}
