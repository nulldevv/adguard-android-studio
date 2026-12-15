package lowered.x6;

/** TimeCodeParser.kt (x6.f) */
public final class TimeCodeParser {
    /** Lx6/f; */
    public static Object a;
    /** Ljava/util/regex/Pattern; */
    public static Object durationPattern;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.x6.TimeCodeParser.$allocate();
        ((api.x6.TimeCodeParser) o0).$init();
        api.x6.TimeCodeParser.a = o0;
        o0 = "(?:(\\d+)h)?(?:(\\d+)m)?(?:(\\d+)s)?";
        o0 = api.java.util.regex.Pattern.compile(o0);
        api.x6.TimeCodeParser.durationPattern = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/lang/String;)F */
    public static float a(Object self, Object timeParam) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        long l1 = 0L, l3 = 0L, l5 = 0L, l7 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (timeParam != null) { block = 2; continue; }
                case 1:
                    return Float.intBitsToFloat(i0);
                case 2:
                    o1 = api.N8.o.k(timeParam);
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    iA1 = Float.floatToRawIntBits(((api.java.lang.Number) o1).floatValue());
                    return Float.intBitsToFloat(iA1);
                case 4:
                    o1 = api.x6.TimeCodeParser.durationPattern;
                    timeParam = ((api.java.util.regex.Pattern) o1).matcher(timeParam);
                    i1 = ((api.java.util.regex.Matcher) timeParam).matches();
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return Float.intBitsToFloat(i0);
                case 6:
                    i0 = 1;
                    o0 = ((api.java.util.regex.Matcher) timeParam).group(i0);
                    l1 = 0L;
                    if (o0 == null) { block = 9; continue; }
                case 7:
                    o0 = api.N8.o.o(o0);
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    l3 = ((api.java.lang.Long) o0).longValue();
                    block = 10; continue;
                case 9:
                    l3 = l1;
                case 10:
                    i0 = 2;
                    o0 = ((api.java.util.regex.Matcher) timeParam).group(i0);
                    if (o0 == null) { block = 13; continue; }
                case 11:
                    o0 = api.N8.o.o(o0);
                    if (o0 == null) { block = 13; continue; }
                case 12:
                    l5 = ((api.java.lang.Long) o0).longValue();
                    block = 14; continue;
                case 13:
                    l5 = l1;
                case 14:
                    i0 = 3;
                    timeParam = ((api.java.util.regex.Matcher) timeParam).group(i0);
                    if (timeParam == null) { block = 17; continue; }
                case 15:
                    timeParam = api.N8.o.o(timeParam);
                    if (timeParam == null) { block = 17; continue; }
                case 16:
                    l1 = ((api.java.lang.Long) timeParam).longValue();
                case 17:
                    l7 = 3600L;
                    l3 = l3 * l7;
                    l7 = 60L;
                    l5 = l5 * l7;
                    l3 = l3 + l5;
                    l3 = l3 + l1;
                    iA1 = Float.floatToRawIntBits((float) l3);
                    return Float.intBitsToFloat(iA1);
            }
        }
    }
}
