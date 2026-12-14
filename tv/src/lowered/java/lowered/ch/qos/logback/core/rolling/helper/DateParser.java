package lowered.ch.qos.logback.core.rolling.helper;

/** ch.qos.logback.core.rolling.helper.DateParser */
public final class DateParser {
    /** Ljava/text/SimpleDateFormat; */
    public Object dateFormatter;
    /** Ljava/util/regex/Pattern; */
    public Object pathPattern;

    /** <init>(Lch/qos/logback/core/rolling/helper/FileNamePattern;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = ((api.ch.qos.logback.core.rolling.helper.DateParser) self).getDateFormatter(arg1);
        ((api.ch.qos.logback.core.rolling.helper.DateParser) self).dateFormatter = o0;
        i0 = 1;
        i1 = 0;
        o1 = null;
        arg1 = ((api.ch.qos.logback.core.rolling.helper.FileNamePattern) arg1).toRegex(i0, i1);
        arg1 = api.java.util.regex.Pattern.compile(arg1);
        ((api.ch.qos.logback.core.rolling.helper.DateParser) self).pathPattern = arg1;
        return;
    }

    /** findToken(Ljava/lang/String;)Ljava/lang/String; */
    public static Object findToken(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.rolling.helper.DateParser) self).pathPattern;
                    arg1 = ((api.java.util.regex.Pattern) o0).matcher(arg1);
                    i0 = ((api.java.util.regex.Matcher) arg1).find();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.util.regex.Matcher) arg1).groupCount();
                    i1 = 1;
                    if (i0 < i1) { block = 3; continue; }
                case 2:
                    arg1 = ((api.java.util.regex.Matcher) arg1).group(i1);
                    block = 4; continue;
                case 3:
                    arg1 = "";
                case 4:
                    return arg1;
            }
        }
    }

    /** getDateFormatter(Lch/qos/logback/core/rolling/helper/FileNamePattern;)Ljava/text/SimpleDateFormat; */
    public static Object getDateFormatter(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.ch.qos.logback.core.rolling.helper.FileNamePattern) arg1).getPrimaryDateTokenConverter();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.ch.qos.logback.core.rolling.helper.DateTokenConverter) arg1).getDatePattern();
                    block = 3; continue;
                case 2:
                    o0 = "yyyy-MM-dd";
                case 3:
                    o1 = api.java.text.SimpleDateFormat.$allocate();
                    o2 = api.java.util.Locale.US;
                    ((api.java.text.SimpleDateFormat) o1).$init(o0, o2);
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    arg1 = ((api.ch.qos.logback.core.rolling.helper.DateTokenConverter) arg1).getTimeZone();
                    block = 6; continue;
                case 5:
                    arg1 = api.java.util.TimeZone.getDefault();
                case 6:
                    if (arg1 == null) { block = 8; continue; }
                case 7:
                    ((api.java.text.DateFormat) o1).setTimeZone(arg1);
                case 8:
                    return o1;
            }
        }
    }

    /** parseDate(Ljava/lang/String;)Ljava/util/Date; */
    public static Object parseDate(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.rolling.helper.DateParser) self).dateFormatter;
        arg1 = ((api.java.text.DateFormat) o0).parse(arg1);
        return arg1;
    }

    /** parseFilename(Ljava/lang/String;)Ljava/lang/Comparable; */
    public static Object parseFilename(Object self, Object arg1) throws Throwable {
        arg1 = ((api.ch.qos.logback.core.rolling.helper.DateParser) self).parseFilename(arg1);
        return arg1;
    }

    /** parseFilename(Ljava/lang/String;)Ljava/util/Date; */
    public static Object parseFilename$2(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = ((api.ch.qos.logback.core.rolling.helper.DateParser) self).findToken(arg1);
                        arg1 = ((api.ch.qos.logback.core.rolling.helper.DateParser) self).parseDate(arg1);
                    } catch (caught.api.java.text.ParseException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }
}
