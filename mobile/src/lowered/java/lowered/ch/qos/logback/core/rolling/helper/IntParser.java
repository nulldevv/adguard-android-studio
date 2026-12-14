package lowered.ch.qos.logback.core.rolling.helper;

/** ch.qos.logback.core.rolling.helper.IntParser */
public final class IntParser {
    /** Ljava/util/regex/Pattern; */
    public Object pathPattern;

    /** <init>(Lch/qos/logback/core/rolling/helper/FileNamePattern;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        i1 = 1;
        arg1 = ((api.ch.qos.logback.core.rolling.helper.FileNamePattern) arg1).toRegex(i0, i1);
        arg1 = api.ch.qos.logback.core.rolling.helper.FileFinder.unescapePath(arg1);
        arg1 = api.java.util.regex.Pattern.compile(arg1);
        ((api.ch.qos.logback.core.rolling.helper.IntParser) self).pathPattern = arg1;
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
                    o0 = ((api.ch.qos.logback.core.rolling.helper.IntParser) self).pathPattern;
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

    /** parseFilename(Ljava/lang/String;)Ljava/lang/Comparable; */
    public static Object parseFilename(Object self, Object arg1) throws Throwable {
        arg1 = ((api.ch.qos.logback.core.rolling.helper.IntParser) self).parseFilename(arg1);
        return arg1;
    }

    /** parseFilename(Ljava/lang/String;)Ljava/lang/Integer; */
    public static Object parseFilename$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                    o0 = api.java.lang.Integer.valueOf(i0);
                case 1:
                    try {
                        arg1 = ((api.ch.qos.logback.core.rolling.helper.IntParser) self).findToken(arg1);
                        i1 = 10;
                        iA1 = api.java.lang.Integer.parseInt(arg1, i1);
                        o0 = api.java.lang.Integer.valueOf(iA1);
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    return o0;
            }
        }
    }
}
