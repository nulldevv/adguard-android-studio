package lowered.kotlinx.datetime;

/** UtcOffsetJvm.kt (kotlinx.datetime.UtcOffsetJvmKt) */
public final class UtcOffsetJvmKt {
    /** Lm6/g; */
    public static Object fourDigitsFormat;
    /** Lm6/g; */
    public static Object isoBasicFormat;
    /** Lm6/g; */
    public static Object isoFormat;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.UtcOffsetJvmKt$isoFormat$2.INSTANCE;
        o0 = api.m6.h.a(o0);
        api.kotlinx.datetime.UtcOffsetJvmKt.isoFormat = o0;
        o0 = api.kotlinx.datetime.UtcOffsetJvmKt$isoBasicFormat$2.INSTANCE;
        o0 = api.m6.h.a(o0);
        api.kotlinx.datetime.UtcOffsetJvmKt.isoBasicFormat = o0;
        o0 = api.kotlinx.datetime.UtcOffsetJvmKt$fourDigitsFormat$2.INSTANCE;
        o0 = api.m6.h.a(o0);
        api.kotlinx.datetime.UtcOffsetJvmKt.fourDigitsFormat = o0;
        return;
    }

    /** UtcOffset(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Lkotlinx/datetime/UtcOffset; */
    public static Object UtcOffset(Object hours, Object minutes, Object seconds) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, iA0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "ofHoursMinutesSeconds(...)";
                    i1 = 0;
                    o1 = null;
                    if (hours == null) { block = 8; continue; }
                case 1:
                    try {
                        o2 = api.kotlinx.datetime.UtcOffset.$allocate();
                        iA0 = ((api.java.lang.Integer) hours).intValue();
                        if (minutes == null) { block = 4; continue; }
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        iA1 = ((api.java.lang.Integer) minutes).intValue();
                        block = 5; continue;
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        hours = caughtError;
                        block = 16; continue;
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        iA1 = i1;
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        if (seconds == null) { block = 7; continue; }
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        i1 = ((api.java.lang.Integer) seconds).intValue();
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        hours = api.java.time.ZoneOffset.ofHoursMinutesSeconds(iA0, iA1, i1);
                        api.kotlin.jvm.internal.Intrinsics.e(hours, o0);
                        ((api.kotlinx.datetime.UtcOffset) o2).$init(hours);
                        block = 15; continue;
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    try {
                        if (minutes == null) { block = 12; continue; }
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 9:
                    try {
                        o2 = api.kotlinx.datetime.UtcOffset.$allocate();
                        iA0 = ((api.java.lang.Integer) minutes).intValue();
                        iA0 = iA0 / 60;
                        iA1 = ((api.java.lang.Integer) minutes).intValue();
                        iA1 = iA1 % 60;
                        if (seconds == null) { block = 11; continue; }
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 10:
                    try {
                        i1 = ((api.java.lang.Integer) seconds).intValue();
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 11:
                    try {
                        hours = api.java.time.ZoneOffset.ofHoursMinutesSeconds(iA0, iA1, i1);
                        api.kotlin.jvm.internal.Intrinsics.e(hours, o0);
                        ((api.kotlinx.datetime.UtcOffset) o2).$init(hours);
                        block = 15; continue;
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 12:
                    try {
                        o2 = api.kotlinx.datetime.UtcOffset.$allocate();
                        if (seconds == null) { block = 14; continue; }
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 13:
                    try {
                        i1 = ((api.java.lang.Integer) seconds).intValue();
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 14:
                    try {
                        hours = api.java.time.ZoneOffset.ofTotalSeconds(i1);
                        minutes = "ofTotalSeconds(...)";
                        api.kotlin.jvm.internal.Intrinsics.e(hours, minutes);
                        ((api.kotlinx.datetime.UtcOffset) o2).$init(hours);
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 15:
                    return o2;
                case 16:
                    minutes = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) minutes).$init$2(hours);
                    throw (Throwable) minutes;
            }
        }
    }

    /** UtcOffset$default(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;ILjava/lang/Object;)Lkotlinx/datetime/UtcOffset; */
    public static Object UtcOffset$default(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA4 = arg4 & 1;
                    i0 = 0;
                    o0 = null;
                    if (iA4 == 0) { block = 2; continue; }
                case 1:
                    arg1 = o0;
                case 2:
                    iA4 = arg4 & 2;
                    if (iA4 == 0) { block = 4; continue; }
                case 3:
                    arg2 = o0;
                case 4:
                    arg4 = arg4 & 4;
                    if (arg4 == 0) { block = 6; continue; }
                case 5:
                    arg3 = o0;
                case 6:
                    arg1 = api.kotlinx.datetime.UtcOffsetJvmKt.UtcOffset(arg1, arg2, arg3);
                    return arg1;
            }
        }
    }

    /** access$getFourDigitsFormat()Ljava/time/format/DateTimeFormatter; */
    public static Object access$getFourDigitsFormat() throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.UtcOffsetJvmKt.getFourDigitsFormat();
        return o0;
    }

    /** access$getIsoBasicFormat()Ljava/time/format/DateTimeFormatter; */
    public static Object access$getIsoBasicFormat() throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.UtcOffsetJvmKt.getIsoBasicFormat();
        return o0;
    }

    /** access$getIsoFormat()Ljava/time/format/DateTimeFormatter; */
    public static Object access$getIsoFormat() throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.UtcOffsetJvmKt.getIsoFormat();
        return o0;
    }

    /** access$parseWithFormat(Ljava/lang/CharSequence;Ljava/time/format/DateTimeFormatter;)Lkotlinx/datetime/UtcOffset; */
    public static Object access$parseWithFormat(Object arg1, Object arg2) throws Throwable {
        arg1 = api.kotlinx.datetime.UtcOffsetJvmKt.parseWithFormat(arg1, arg2);
        return arg1;
    }

    /** getFourDigitsFormat()Ljava/time/format/DateTimeFormatter; */
    public static Object getFourDigitsFormat() throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.UtcOffsetJvmKt.fourDigitsFormat;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.java.time.format.DateTimeFormatter.class);
        return o0;
    }

    /** getIsoBasicFormat()Ljava/time/format/DateTimeFormatter; */
    public static Object getIsoBasicFormat() throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.UtcOffsetJvmKt.isoBasicFormat;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.java.time.format.DateTimeFormatter.class);
        return o0;
    }

    /** getIsoFormat()Ljava/time/format/DateTimeFormatter; */
    public static Object getIsoFormat() throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.UtcOffsetJvmKt.isoFormat;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.java.time.format.DateTimeFormatter.class);
        return o0;
    }

    /** parseWithFormat(Ljava/lang/CharSequence;Ljava/time/format/DateTimeFormatter;)Lkotlinx/datetime/UtcOffset; */
    public static Object parseWithFormat(Object input, Object format) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.kotlinx.datetime.a.$allocate();
                        ((api.kotlinx.datetime.a) o0).$init();
                        input = ((api.java.time.format.DateTimeFormatter) format).parse(input, o0);
                        input = bridge.Runtime.cast(input, api.java.time.ZoneOffset.class);
                        format = api.kotlinx.datetime.UtcOffset.$allocate();
                        ((api.kotlinx.datetime.UtcOffset) format).$init(input);
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return format;
                case 2:
                    input = caughtError;
                    format = api.kotlinx.datetime.DateTimeFormatException.$allocate();
                    ((api.kotlinx.datetime.DateTimeFormatException) format).$init$2(input);
                    throw (Throwable) format;
            }
        }
    }
}
