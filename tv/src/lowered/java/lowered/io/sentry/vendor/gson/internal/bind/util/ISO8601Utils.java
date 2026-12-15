package lowered.io.sentry.vendor.gson.internal.bind.util;

/** ISO8601Utils.java (io.sentry.vendor.gson.internal.bind.util.a) */
public final class ISO8601Utils {
    /** Ljava/util/TimeZone; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = "UTC";
        o0 = api.java.util.TimeZone.getTimeZone(o0);
        api.io.sentry.vendor.gson.internal.bind.util.ISO8601Utils.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/lang/String;IC)Z */
    public static int a(Object arg1, int arg2, int arg3) throws Throwable {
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

    /** b(Ljava/util/Date;Z)Ljava/lang/String; */
    public static Object b(Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.vendor.gson.internal.bind.util.ISO8601Utils.a;
        arg1 = api.io.sentry.vendor.gson.internal.bind.util.ISO8601Utils.c(arg1, arg2, o0);
        return arg1;
    }

    /** c(Ljava/util/Date;ZLjava/util/TimeZone;)Ljava/lang/String; */
    public static Object c(Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA0 = 0, iA2 = 0;
        long l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.GregorianCalendar.$allocate();
                    o1 = api.java.util.Locale.US;
                    ((api.java.util.GregorianCalendar) o0).$init(arg3, o1);
                    ((api.java.util.Calendar) o0).setTime(arg1);
                    iA0 = 4;
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    i1 = iA0;
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    i2 = 19;
                    i2 = i2 + i1;
                    i1 = ((api.java.util.TimeZone) arg3).getRawOffset();
                    i3 = 1;
                    if (i1 != 0) { block = 5; continue; }
                case 4:
                    i1 = i3;
                    block = 6; continue;
                case 5:
                    i1 = 6;
                case 6:
                    i2 = i2 + i1;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init(i2);
                    i2 = ((api.java.util.Calendar) o0).get(i3);
                    api.io.sentry.vendor.gson.internal.bind.util.ISO8601Utils.e(o1, i2, iA0);
                    iA0 = 45;
                    ((api.java.lang.StringBuilder) o1).append$2(iA0);
                    i2 = 2;
                    i4 = ((api.java.util.Calendar) o0).get(i2);
                    i4 = i4 + i3;
                    api.io.sentry.vendor.gson.internal.bind.util.ISO8601Utils.e(o1, i4, i2);
                    ((api.java.lang.StringBuilder) o1).append$2(iA0);
                    i3 = 5;
                    i3 = ((api.java.util.Calendar) o0).get(i3);
                    api.io.sentry.vendor.gson.internal.bind.util.ISO8601Utils.e(o1, i3, i2);
                    i3 = 84;
                    ((api.java.lang.StringBuilder) o1).append$2(i3);
                    i3 = 11;
                    i3 = ((api.java.util.Calendar) o0).get(i3);
                    api.io.sentry.vendor.gson.internal.bind.util.ISO8601Utils.e(o1, i3, i2);
                    i3 = 58;
                    ((api.java.lang.StringBuilder) o1).append$2(i3);
                    i4 = 12;
                    i4 = ((api.java.util.Calendar) o0).get(i4);
                    api.io.sentry.vendor.gson.internal.bind.util.ISO8601Utils.e(o1, i4, i2);
                    ((api.java.lang.StringBuilder) o1).append$2(i3);
                    i4 = 13;
                    i4 = ((api.java.util.Calendar) o0).get(i4);
                    api.io.sentry.vendor.gson.internal.bind.util.ISO8601Utils.e(o1, i4, i2);
                    if (arg2 == 0) { block = 8; continue; }
                case 7:
                    arg2 = 46;
                    ((api.java.lang.StringBuilder) o1).append$2(arg2);
                    arg2 = 14;
                    arg2 = ((api.java.util.Calendar) o0).get(arg2);
                    i4 = 3;
                    api.io.sentry.vendor.gson.internal.bind.util.ISO8601Utils.e(o1, arg2, i4);
                case 8:
                    l4 = ((api.java.util.Calendar) o0).getTimeInMillis();
                    arg2 = ((api.java.util.TimeZone) arg3).getOffset(l4);
                    if (arg2 == 0) { block = 13; continue; }
                case 9:
                    iA2 = 60000;
                    iA2 = arg2 / iA2;
                    i0 = iA2 / 60;
                    i0 = api.java.lang.Math.abs(i0);
                    iA2 = iA2 % 60;
                    iA2 = api.java.lang.Math.abs(iA2);
                    if (arg2 >= 0) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    iA0 = 43;
                case 12:
                    ((api.java.lang.StringBuilder) o1).append$2(iA0);
                    api.io.sentry.vendor.gson.internal.bind.util.ISO8601Utils.e(o1, i0, i2);
                    ((api.java.lang.StringBuilder) o1).append$2(i3);
                    api.io.sentry.vendor.gson.internal.bind.util.ISO8601Utils.e(o1, iA2, i2);
                    block = 14; continue;
                case 13:
                    iA0 = 90;
                    ((api.java.lang.StringBuilder) o1).append$2(iA0);
                case 14:
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    return arg1;
            }
        }
    }

    /** d(Ljava/lang/String;I)I */
    public static int d(Object arg1, int arg2) throws Throwable {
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

    /** e(Ljava/lang/StringBuilder;II)V */
    public static void e(Object arg1, int arg2, int arg3) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA1 = api.java.lang.Integer.$toString(arg2);
                    i0 = ((api.java.lang.String) oA1).length();
                    arg3 = arg3 - i0;
                case 1:
                    if (arg3 <= 0) { block = 3; continue; }
                case 2:
                    i0 = 48;
                    ((api.java.lang.StringBuilder) arg1).append$2(i0);
                    arg3 = arg3 + -1;
                    block = 1; continue;
                case 3:
                    ((api.java.lang.StringBuilder) arg1).append(oA1);
                    return;
            }
        }
    }

    /** f(Ljava/lang/String;Ljava/text/ParsePosition;)Ljava/util/Date; */
    public static Object f(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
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
                        i4 = api.io.sentry.vendor.gson.internal.bind.util.ISO8601Utils.g(o1, i0, i3);
                        i5 = 45;
                        i6 = api.io.sentry.vendor.gson.internal.bind.util.ISO8601Utils.a(o1, i3, i5);
                        i7 = 5;
                        if (i6 == 0) { block = 3; continue; }
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 2:
                    try {
                        i3 = i0 + 5;
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 3:
                    try {
                        i0 = i3 + 2;
                        i6 = api.io.sentry.vendor.gson.internal.bind.util.ISO8601Utils.g(o1, i3, i0);
                        i8 = api.io.sentry.vendor.gson.internal.bind.util.ISO8601Utils.a(o1, i0, i5);
                        if (i8 == 0) { block = 5; continue; }
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 4:
                    try {
                        i0 = i3 + 3;
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    try {
                        i3 = i0 + 2;
                        i8 = api.io.sentry.vendor.gson.internal.bind.util.ISO8601Utils.g(o1, i0, i3);
                        i9 = 84;
                        i9 = api.io.sentry.vendor.gson.internal.bind.util.ISO8601Utils.a(o1, i3, i9);
                        i10 = 1;
                        if (i9 != 0) { block = 11; continue; }
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    try {
                        i11 = ((api.java.lang.String) arg1).length();
                        if (i11 > i3) { block = 11; continue; }
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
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
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        o0 = caughtError;
                        block = 54; continue;
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 9:
                    try {
                        o0 = caughtError;
                        block = 54; continue;
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    try {
                        o0 = caughtError;
                        block = 54; continue;
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 11:
                    try {
                        i11 = 43;
                        i12 = 90;
                        i14 = 2;
                        if (i9 == 0) { block = 32; continue; }
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 12:
                    try {
                        i3 = i0 + 3;
                        i9 = i0 + 5;
                        i3 = api.io.sentry.vendor.gson.internal.bind.util.ISO8601Utils.g(o1, i3, i9);
                        i15 = 58;
                        i16 = api.io.sentry.vendor.gson.internal.bind.util.ISO8601Utils.a(o1, i9, i15);
                        if (i16 == 0) { block = 14; continue; }
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 13:
                    try {
                        i9 = i0 + 6;
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 14:
                    try {
                        i0 = i9 + 2;
                        i16 = api.io.sentry.vendor.gson.internal.bind.util.ISO8601Utils.g(o1, i9, i0);
                        i15 = api.io.sentry.vendor.gson.internal.bind.util.ISO8601Utils.a(o1, i0, i15);
                        if (i15 == 0) { block = 16; continue; }
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 15:
                    try {
                        i9 = i9 + 3;
                        i0 = i9;
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 16:
                    try {
                        i9 = ((api.java.lang.String) arg1).length();
                        if (i9 <= i0) { block = 31; continue; }
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 17:
                    try {
                        i9 = ((api.java.lang.String) o1).charAt(i0);
                        if (i9 == i12) { block = 31; continue; }
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 18:
                    try {
                        if (i9 == i11) { block = 31; continue; }
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 19:
                    try {
                        if (i9 == i5) { block = 31; continue; }
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 20:
                    try {
                        i9 = i0 + 2;
                        i15 = api.io.sentry.vendor.gson.internal.bind.util.ISO8601Utils.g(o1, i0, i9);
                        i13 = 59;
                        if (i15 <= i13) { block = 23; continue; }
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 21:
                    try {
                        i13 = 63;
                        if (i15 >= i13) { block = 23; continue; }
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 22:
                    try {
                        i15 = 59;
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 23:
                    try {
                        i13 = 46;
                        i13 = api.io.sentry.vendor.gson.internal.bind.util.ISO8601Utils.a(o1, i9, i13);
                        if (i13 == 0) { block = 30; continue; }
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 24:
                    try {
                        i9 = i0 + 3;
                        i13 = i0 + 4;
                        i13 = api.io.sentry.vendor.gson.internal.bind.util.ISO8601Utils.d(o1, i13);
                        i0 = i0 + 6;
                        i0 = api.java.lang.Math.min(i13, i0);
                        i17 = api.io.sentry.vendor.gson.internal.bind.util.ISO8601Utils.g(o1, i9, i0);
                        i0 = i0 - i9;
                        if (i0 == i10) { block = 28; continue; }
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 25:
                    try {
                        if (i0 == i14) { block = 27; continue; }
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 26:
                    try {
                        block = 29; continue;
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 27:
                    try {
                        i17 = i17 * 10;
                        block = 29; continue;
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 28:
                    try {
                        i17 = i17 * 100;
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 29:
                    try {
                        i0 = i3;
                        i3 = i13;
                        i9 = i16;
                        i13 = i17;
                        block = 33; continue;
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 30:
                    try {
                        i0 = i3;
                        i3 = i9;
                        i9 = i16;
                        i13 = 0;
                        o13 = null;
                        block = 33; continue;
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 31:
                    try {
                        i9 = i16;
                        i13 = 0;
                        o13 = null;
                        i15 = 0;
                        o15 = null;
                        i18 = i3;
                        i3 = i0;
                        i0 = i18;
                        block = 33; continue;
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 32:
                    try {
                        i0 = 0;
                        o0 = null;
                        i9 = 0;
                        o9 = null;
                        i13 = 0;
                        o13 = null;
                        i15 = 0;
                        o15 = null;
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 33:
                    try {
                        i14 = ((api.java.lang.String) arg1).length();
                        if (i14 <= i3) { block = 53; continue; }
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 34:
                    try {
                        i14 = ((api.java.lang.String) o1).charAt(i3);
                        if (i14 != i12) { block = 36; continue; }
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 35:
                    try {
                        o5 = api.io.sentry.vendor.gson.internal.bind.util.ISO8601Utils.a;
                        i3 = i3 + i10;
                        block = 52; continue;
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 36:
                    try {
                        if (i14 == i11) { block = 40; continue; }
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 37:
                    try {
                        if (i14 != i5) { block = 39; continue; }
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 38:
                    try {
                        block = 40; continue;
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 39:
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
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 40:
                    try {
                        o5 = ((api.java.lang.String) o1).substring(i3);
                        i11 = ((api.java.lang.String) o5).length();
                        if (i11 < i7) { block = 42; continue; }
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 41:
                    try {
                        block = 43; continue;
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 42:
                    try {
                        o11 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o11).$init();
                        ((api.java.lang.StringBuilder) o11).append(o5);
                        o5 = "00";
                        ((api.java.lang.StringBuilder) o11).append(o5);
                        o5 = ((api.java.lang.StringBuilder) o11).$toString();
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 43:
                    try {
                        i11 = ((api.java.lang.String) o5).length();
                        i3 = i3 + i11;
                        o11 = "+0000";
                        i11 = ((api.java.lang.String) o11).$equals(o5);
                        if (i11 != 0) { block = 51; continue; }
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 44:
                    try {
                        o11 = "+00:00";
                        i11 = ((api.java.lang.String) o11).$equals(o5);
                        if (i11 == 0) { block = 46; continue; }
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 45:
                    try {
                        block = 51; continue;
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 46:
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
                        if (i14 != 0) { block = 50; continue; }
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 47:
                    try {
                        o14 = ":";
                        o7 = "";
                        o7 = ((api.java.lang.String) o12).replace(o14, o7);
                        i7 = ((api.java.lang.String) o7).$equals(o5);
                        if (i7 == 0) { block = 49; continue; }
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 48:
                    try {
                        block = 50; continue;
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 49:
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
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 50:
                    try {
                        o5 = o11;
                        block = 52; continue;
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 51:
                    try {
                        o5 = api.io.sentry.vendor.gson.internal.bind.util.ISO8601Utils.a;
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 52:
                    try {
                        o7 = api.java.util.GregorianCalendar.$allocate();
                        ((api.java.util.GregorianCalendar) o7).$init(o5);
                        i5 = 0;
                        o5 = null;
                        ((api.java.util.Calendar) o7).setLenient(i5);
                        ((api.java.util.Calendar) o7).set(i10, i4);
                        i6 = i6 - i10;
                        i4 = 2;
                        ((api.java.util.Calendar) o7).set(i4, i6);
                        i4 = 5;
                        ((api.java.util.Calendar) o7).set(i4, i8);
                        i4 = 11;
                        ((api.java.util.Calendar) o7).set(i4, i0);
                        i0 = 12;
                        ((api.java.util.Calendar) o7).set(i0, i9);
                        i0 = 13;
                        ((api.java.util.Calendar) o7).set(i0, i15);
                        i0 = 14;
                        ((api.java.util.Calendar) o7).set(i0, i13);
                        ((api.java.text.ParsePosition) o2).setIndex(i3);
                        o0 = ((api.java.util.Calendar) o7).getTime();
                        return o0;
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 53:
                    try {
                        o0 = api.java.lang.IllegalArgumentException.$allocate();
                        o3 = "No time zone indicator";
                        ((api.java.lang.IllegalArgumentException) o0).$init(o3);
                        throw (Throwable) o0;
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 54:
                    if (o1 != null) { block = 56; continue; }
                case 55:
                    i1 = 0;
                    o1 = null;
                    block = 57; continue;
                case 56:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    i4 = 34;
                    ((api.java.lang.StringBuilder) o3).append$2(i4);
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    ((api.java.lang.StringBuilder) o3).append$2(i4);
                    o1 = ((api.java.lang.StringBuilder) o3).$toString();
                case 57:
                    o3 = ((api.java.lang.Throwable) o0).getMessage();
                    if (o3 == null) { block = 59; continue; }
                case 58:
                    i4 = ((api.java.lang.String) o3).isEmpty();
                    if (i4 == 0) { block = 60; continue; }
                case 59:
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
                case 60:
                    o4 = api.java.text.ParseException.$allocate();
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "Failed to parse date [";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(o1);
                    o1 = "]: ";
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

    /** g(Ljava/lang/String;II)I */
    public static int g(Object arg1, int arg2, int arg3) throws Throwable {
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
