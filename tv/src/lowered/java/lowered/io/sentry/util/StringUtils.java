package lowered.io.sentry.util;

/** StringUtils.java (io.sentry.util.v) */
public final class StringUtils {
    /** Ljava/nio/charset/Charset; */
    public static Object a;
    /** Ljava/util/regex/Pattern; */
    public static Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = "UTF-8";
        o0 = api.java.nio.charset.Charset.forName(o0);
        api.io.sentry.util.StringUtils.a = o0;
        o0 = "[\\W_]+";
        o0 = api.java.util.regex.Pattern.compile(o0);
        api.io.sentry.util.StringUtils.b = o0;
        return;
    }

    /** a(J)Ljava/lang/String; */
    public static Object a(long arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, oA0 = null, oA1 = null;
        int i0 = 0, i3 = 0, iA1 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = -1000L;
                    i0 = Long.compare(l0, arg1);
                    l1 = 1000L;
                    if (i0 >= 0) { block = 3; continue; }
                case 1:
                    i0 = Long.compare(arg1, l1);
                    if (i0 >= 0) { block = 3; continue; }
                case 2:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    oA0 = " B";
                    ((api.java.lang.StringBuilder) o0).append(oA0);
                    oA0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return oA0;
                case 3:
                    o0 = api.java.text.StringCharacterIterator.$allocate();
                    o3 = "kMGTPE";
                    ((api.java.text.StringCharacterIterator) o0).$init(o3);
                case 4:
                    l3 = -999950L;
                    i3 = Long.compare(arg1, l3);
                    if (i3 <= 0) { block = 8; continue; }
                case 5:
                    l3 = 999950L;
                    i3 = Long.compare(arg1, l3);
                    if (i3 < 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    o1 = api.java.util.Locale.ROOT;
                    arg1 = Double.doubleToRawLongBits((double) arg1);
                    l2 = 4652007308841189376L;
                    arg1 = Double.doubleToRawLongBits(Double.longBitsToDouble(arg1) / Double.longBitsToDouble(l2));
                    oA0 = api.java.lang.Double.valueOf(Double.longBitsToDouble(arg1));
                    iA1 = ((api.java.text.CharacterIterator) o0).current();
                    oA1 = api.java.lang.Character.valueOf(iA1);
                    oA0 = new api.java.lang.Object[] {(api.java.lang.Object) oA0, (api.java.lang.Object) oA1};
                    oA1 = "%.1f %cB";
                    oA0 = api.java.lang.String.format(o1, oA1, oA0);
                    return oA0;
                case 8:
                    arg1 = arg1 / l1;
                    ((api.java.text.CharacterIterator) o0).next();
                    block = 4; continue;
            }
        }
    }

    /** b(Ljava/lang/String;Lio/sentry/ILogger;)Ljava/lang/String; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 9; continue; }
                case 1:
                    i1 = ((api.java.lang.String) arg1).isEmpty();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 9; continue;
                case 3:
                    try {
                        o1 = "SHA-1";
                        o1 = api.java.security.MessageDigest.getInstance(o1);
                        o2 = api.io.sentry.util.StringUtils.a;
                        o2 = ((api.java.lang.String) arg1).getBytes(o2);
                        o1 = ((api.java.security.MessageDigest) o1).digest(o2);
                        o2 = api.java.math.BigInteger.$allocate();
                        i3 = 1;
                        ((api.java.math.BigInteger) o2).$init(i3, o1);
                        o1 = api.java.lang.StringBuilder.$allocate();
                        i3 = 16;
                        o2 = ((api.java.math.BigInteger) o2).$toString(i3);
                        ((api.java.lang.StringBuilder) o1).$init$2(o2);
                        arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    } catch (caught.api.java.security.NoSuchAlgorithmException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    return arg1;
                case 5:
                    o1 = caughtError;
                    block = 7; continue;
                case 6:
                    arg1 = caughtError;
                    block = 8; continue;
                case 7:
                    o2 = api.io.sentry.SentryLevel.INFO;
                    o3 = "string: %s could not calculate its hash";
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) o1, (api.java.lang.Object) arg1};
                    ((api.io.sentry.ILogger) arg2).c(o2, o3, arg1);
                    block = 9; continue;
                case 8:
                    o1 = api.io.sentry.SentryLevel.INFO;
                    o2 = "SHA-1 isn\'t available to calculate the hash.";
                    ((api.io.sentry.ILogger) arg2).b(o1, o2, arg1);
                case 9:
                    return o0;
            }
        }
    }

    /** c(Ljava/lang/String;)Ljava/lang/String; */
    public static Object c(Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 7; continue; }
                case 1:
                    i0 = ((api.java.lang.String) arg1).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    o0 = api.io.sentry.util.StringUtils.b;
                    i1 = -1;
                    arg1 = ((api.java.util.regex.Pattern) o0).split(arg1, i1);
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 0;
                    o2 = null;
                case 4:
                    if (i2 >= i1) { block = 6; continue; }
                case 5:
                    o3 = ((Object[]) arg1)[i2];
                    o3 = api.io.sentry.util.StringUtils.d(o3);
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    i2 = i2 + 1;
                    block = 4; continue;
                case 6:
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                case 7:
                    return arg1;
            }
        }
    }

    /** d(Ljava/lang/String;)Ljava/lang/String; */
    public static Object d(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.java.lang.String) arg1).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    o1 = ((api.java.lang.String) arg1).substring(i1, i2);
                    o3 = api.java.util.Locale.ROOT;
                    o1 = ((api.java.lang.String) o1).toUpperCase(o3);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    arg1 = ((api.java.lang.String) arg1).substring(i2);
                    arg1 = ((api.java.lang.String) arg1).toLowerCase(o3);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                case 4:
                    return arg1;
            }
        }
    }

    /** e(Ljava/lang/String;)Ljava/lang/String; */
    public static Object e(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 5; continue; }
                case 1:
                    o0 = ".";
                    i0 = ((api.java.lang.String) arg1).lastIndexOf(o0);
                    if (i0 < 0) { block = 4; continue; }
                case 2:
                    i1 = ((api.java.lang.String) arg1).length();
                    i0 = i0 + 1;
                    if (i1 <= i0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.java.lang.String) arg1).substring(i0);
                case 4:
                    return arg1;
                case 5:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** f(Ljava/lang/String;)Ljava/lang/String; */
    public static Object f(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "0000-0000";
                    i0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = "00000000-0000-0000-0000-000000000000";
                case 2:
                    return arg1;
            }
        }
    }

    /** g(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; */
    public static Object g(Object arg1, Object arg2) throws Throwable {
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 5; continue; }
                case 1:
                    if (arg2 == null) { block = 5; continue; }
                case 2:
                    i0 = ((api.java.lang.String) arg1).startsWith(arg2);
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    i0 = ((api.java.lang.String) arg1).endsWith(arg2);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    i0 = ((api.java.lang.String) arg2).length();
                    i1 = ((api.java.lang.String) arg1).length();
                    iA1 = ((api.java.lang.String) arg2).length();
                    i1 = i1 - iA1;
                    arg1 = ((api.java.lang.String) arg1).substring(i0, i1);
                case 5:
                    return arg1;
            }
        }
    }

    /** h(Ljava/lang/Object;)Ljava/lang/String; */
    public static Object h(Object arg1) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    return arg1;
            }
        }
    }
}
