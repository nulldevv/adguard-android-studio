package lowered.io.sentry.metrics;

/** io.sentry.metrics.h */
public final class h {
    /** Ljava/util/regex/Pattern; */
    public static Object a;
    /** Ljava/util/regex/Pattern; */
    public static Object b;
    /** Ljava/util/regex/Pattern; */
    public static Object c;
    public static long d;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L;
        o0 = "\\W+";
        o0 = api.java.util.regex.Pattern.compile(o0);
        api.io.sentry.metrics.h.a = o0;
        o0 = "[^\\w\\-.]+";
        o0 = api.java.util.regex.Pattern.compile(o0);
        api.io.sentry.metrics.h.b = o0;
        o0 = "[^\\w\\-./]+";
        o0 = api.java.util.regex.Pattern.compile(o0);
        api.io.sentry.metrics.h.c = o0;
        o0 = api.io.sentry.util.s.$allocate();
        ((api.io.sentry.util.s) o0).$init();
        i0 = Float.floatToRawIntBits(((api.io.sentry.util.s) o0).d());
        i1 = 0x461c4000;
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i1));
        l0 = (long) Float.intBitsToFloat(i0);
        api.io.sentry.metrics.h.d = l0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(JLjava/util/Collection;Ljava/lang/StringBuilder;)V */
    public static void a(long arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.java.util.Collection) arg2).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 13; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o0 = bridge.Runtime.cast(o0, api.io.sentry.metrics.e.class);
                    o1 = ((api.io.sentry.metrics.e) o0).a();
                    o1 = api.io.sentry.metrics.h.e(o1);
                    ((api.java.lang.StringBuilder) arg3).append(o1);
                    o1 = "@";
                    ((api.java.lang.StringBuilder) arg3).append(o1);
                    o1 = ((api.io.sentry.metrics.e) o0).d();
                    o1 = api.io.sentry.metrics.h.d(o1);
                    o1 = api.io.sentry.metrics.h.h(o1);
                    ((api.java.lang.StringBuilder) arg3).append(o1);
                    o1 = ((api.io.sentry.metrics.e) o0).f();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    o3 = ":";
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o1).next();
                    ((api.java.lang.StringBuilder) arg3).append(o3);
                    ((api.java.lang.StringBuilder) arg3).append$2(o2);
                    block = 3; continue;
                case 5:
                    o1 = "|";
                    ((api.java.lang.StringBuilder) arg3).append(o1);
                    o1 = ((api.io.sentry.metrics.e) o0).c();
                    o1 = ((api.io.sentry.metrics.f) o1).statsdCode;
                    ((api.java.lang.StringBuilder) arg3).append(o1);
                    o0 = ((api.io.sentry.metrics.e) o0).b();
                    if (o0 == null) { block = 12; continue; }
                case 6:
                    o1 = "|#";
                    ((api.java.lang.StringBuilder) arg3).append(o1);
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                    i1 = 1;
                case 7:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 12; continue; }
                case 8:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o4 = ((api.java.util.Map$Entry) o2).getKey();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    o4 = api.io.sentry.metrics.h.f(o4);
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    i1 = 0;
                    o1 = null;
                    block = 11; continue;
                case 10:
                    o5 = ",";
                    ((api.java.lang.StringBuilder) arg3).append(o5);
                case 11:
                    ((api.java.lang.StringBuilder) arg3).append(o4);
                    ((api.java.lang.StringBuilder) arg3).append(o3);
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o2 = api.io.sentry.metrics.h.g(o2);
                    ((api.java.lang.StringBuilder) arg3).append(o2);
                    block = 7; continue;
                case 12:
                    o0 = "|T";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    o0 = "\n";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    block = 1; continue;
                case 13:
                    return;
            }
        }
    }

    /** b(J)J */
    public static long b(long arg1) throws Throwable {
        long l0 = 0L;
        l0 = 10000L;
        arg1 = arg1 - l0;
        l0 = api.io.sentry.metrics.h.d;
        arg1 = arg1 - l0;
        return arg1;
    }

    /** c(J)J */
    public static long c(long arg1) throws Throwable {
        int iA0 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = 1000L;
                    l0 = arg1 / l0;
                    l2 = 10L;
                    l0 = l0 / l2;
                    l0 = l0 * l2;
                    l2 = 0L;
                    iA0 = Long.compare(arg1, l2);
                    if (iA0 < 0) { block = 2; continue; }
                case 1:
                    return l0;
                case 2:
                    arg1 = 1L;
                    l0 = l0 - arg1;
                    return l0;
            }
        }
    }

    /** d(Lio/sentry/u0;)Ljava/lang/String; */
    public static Object d(Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.io.sentry.u0) arg1).apiName();
                    block = 3; continue;
                case 2:
                    arg1 = "none";
                case 3:
                    return arg1;
            }
        }
    }

    /** e(Ljava/lang/String;)Ljava/lang/String; */
    public static Object e(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.metrics.h.b;
        arg1 = ((api.java.util.regex.Pattern) o0).matcher(arg1);
        o0 = "_";
        arg1 = ((api.java.util.regex.Matcher) arg1).replaceAll(o0);
        return arg1;
    }

    /** f(Ljava/lang/String;)Ljava/lang/String; */
    public static Object f(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.metrics.h.c;
        arg1 = ((api.java.util.regex.Pattern) o0).matcher(arg1);
        o0 = "";
        arg1 = ((api.java.util.regex.Matcher) arg1).replaceAll(o0);
        return arg1;
    }

    /** g(Ljava/lang/String;)Ljava/lang/String; */
    public static Object g(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    i1 = ((api.java.lang.String) arg1).length();
                    ((api.java.lang.StringBuilder) o0).$init(i1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = ((api.java.lang.String) arg1).length();
                    if (i1 >= i2) { block = 16; continue; }
                case 2:
                    i2 = ((api.java.lang.String) arg1).charAt(i1);
                    i3 = 10;
                    if (i2 != i3) { block = 4; continue; }
                case 3:
                    o2 = "\\n";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    block = 15; continue;
                case 4:
                    i3 = 13;
                    if (i2 != i3) { block = 6; continue; }
                case 5:
                    o2 = "\\r";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    block = 15; continue;
                case 6:
                    i3 = 9;
                    if (i2 != i3) { block = 8; continue; }
                case 7:
                    o2 = "\\t";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    block = 15; continue;
                case 8:
                    i3 = 92;
                    if (i2 != i3) { block = 10; continue; }
                case 9:
                    o2 = "\\\\";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    block = 15; continue;
                case 10:
                    i3 = 124;
                    if (i2 != i3) { block = 12; continue; }
                case 11:
                    o2 = "\\u{7c}";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    block = 15; continue;
                case 12:
                    i3 = 44;
                    if (i2 != i3) { block = 14; continue; }
                case 13:
                    o2 = "\\u{2c}";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    block = 15; continue;
                case 14:
                    ((api.java.lang.StringBuilder) o0).append$2(i2);
                case 15:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 16:
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    return arg1;
            }
        }
    }

    /** h(Ljava/lang/String;)Ljava/lang/String; */
    public static Object h(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.metrics.h.a;
        arg1 = ((api.java.util.regex.Pattern) o0).matcher(arg1);
        o0 = "";
        arg1 = ((api.java.util.regex.Matcher) arg1).replaceAll(o0);
        return arg1;
    }
}
