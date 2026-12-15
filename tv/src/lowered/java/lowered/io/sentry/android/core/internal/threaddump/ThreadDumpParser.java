package lowered.io.sentry.android.core.internal.threaddump;

/** ThreadDumpParser.java (io.sentry.android.core.internal.threaddump.c) */
public final class ThreadDumpParser {
    /** Ljava/util/regex/Pattern; */
    public static Object d;
    /** Ljava/util/regex/Pattern; */
    public static Object e;
    /** Ljava/util/regex/Pattern; */
    public static Object f;
    /** Ljava/util/regex/Pattern; */
    public static Object g;
    /** Ljava/util/regex/Pattern; */
    public static Object h;
    /** Ljava/util/regex/Pattern; */
    public static Object i;
    /** Ljava/util/regex/Pattern; */
    public static Object j;
    /** Ljava/util/regex/Pattern; */
    public static Object k;
    /** Ljava/util/regex/Pattern; */
    public static Object l;
    /** Ljava/util/regex/Pattern; */
    public static Object m;
    /** Ljava/util/regex/Pattern; */
    public static Object n;
    /** Ljava/util/regex/Pattern; */
    public static Object o;
    /** Ljava/util/regex/Pattern; */
    public static Object p;
    /** Lio/sentry/q2; */
    public Object a;
    public boolean b;
    /** Lio/sentry/w2; */
    public Object c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = "\"(.*)\" (.*) ?prio=(\\d+)\\s+tid=(\\d+)\\s*(.*)";
        o0 = api.java.util.regex.Pattern.compile(o0);
        api.io.sentry.android.core.internal.threaddump.ThreadDumpParser.d = o0;
        o0 = "\"(.*)\" (.*) ?sysTid=(\\d+)";
        o0 = api.java.util.regex.Pattern.compile(o0);
        api.io.sentry.android.core.internal.threaddump.ThreadDumpParser.e = o0;
        o0 = " *(?:native: )?#\\d+ \\S+ [0-9a-fA-F]+\\s+(.*?)\\s+\\((.*)\\+(\\d+)\\)(?: \\(.*\\))?";
        o0 = api.java.util.regex.Pattern.compile(o0);
        api.io.sentry.android.core.internal.threaddump.ThreadDumpParser.f = o0;
        o0 = " *(?:native: )?#\\d+ \\S+ [0-9a-fA-F]+\\s+(.*)\\s*\\(?(.*)\\)?(?: \\(.*\\))?";
        o0 = api.java.util.regex.Pattern.compile(o0);
        api.io.sentry.android.core.internal.threaddump.ThreadDumpParser.g = o0;
        o0 = " *at (?:(.+)\\.)?([^.]+)\\.([^.]+)\\((.*):([\\d-]+)\\)";
        o0 = api.java.util.regex.Pattern.compile(o0);
        api.io.sentry.android.core.internal.threaddump.ThreadDumpParser.h = o0;
        o0 = " *at (?:(.+)\\.)?([^.]+)\\.([^.]+)\\(Native method\\)";
        o0 = api.java.util.regex.Pattern.compile(o0);
        api.io.sentry.android.core.internal.threaddump.ThreadDumpParser.i = o0;
        o0 = " *- locked \\<([0x0-9a-fA-F]{1,16})\\> \\(a (?:(.+)\\.)?([^.]+)\\)";
        o0 = api.java.util.regex.Pattern.compile(o0);
        api.io.sentry.android.core.internal.threaddump.ThreadDumpParser.j = o0;
        o0 = " *- sleeping on \\<([0x0-9a-fA-F]{1,16})\\> \\(a (?:(.+)\\.)?([^.]+)\\)";
        o0 = api.java.util.regex.Pattern.compile(o0);
        api.io.sentry.android.core.internal.threaddump.ThreadDumpParser.k = o0;
        o0 = " *- waiting on \\<([0x0-9a-fA-F]{1,16})\\> \\(a (?:(.+)\\.)?([^.]+)\\)";
        o0 = api.java.util.regex.Pattern.compile(o0);
        api.io.sentry.android.core.internal.threaddump.ThreadDumpParser.l = o0;
        o0 = " *- waiting to lock \\<([0x0-9a-fA-F]{1,16})\\> \\(a (?:(.+)\\.)?([^.]+)\\)";
        o0 = api.java.util.regex.Pattern.compile(o0);
        api.io.sentry.android.core.internal.threaddump.ThreadDumpParser.m = o0;
        o0 = " *- waiting to lock \\<([0x0-9a-fA-F]{1,16})\\> \\(a (?:(.+)\\.)?([^.]+)\\)(?: held by thread (\\d+))";
        o0 = api.java.util.regex.Pattern.compile(o0);
        api.io.sentry.android.core.internal.threaddump.ThreadDumpParser.n = o0;
        o0 = " *- waiting to lock an unknown object";
        o0 = api.java.util.regex.Pattern.compile(o0);
        api.io.sentry.android.core.internal.threaddump.ThreadDumpParser.o = o0;
        o0 = "\\s+";
        o0 = api.java.util.regex.Pattern.compile(o0);
        api.io.sentry.android.core.internal.threaddump.ThreadDumpParser.p = o0;
        return;
    }

    /** <init>(Lio/sentry/q2;Z)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        Object oA2 = null;
        ((api.java.lang.Object) self).$init();
        ((api.io.sentry.android.core.internal.threaddump.ThreadDumpParser) self).a = arg1;
        ((api.io.sentry.android.core.internal.threaddump.ThreadDumpParser) self).b = arg2;
        oA2 = api.io.sentry.SentryStackTraceFactory.$allocate();
        ((api.io.sentry.SentryStackTraceFactory) oA2).$init(arg1);
        ((api.io.sentry.android.core.internal.threaddump.ThreadDumpParser) self).c = oA2;
        return;
    }

    /** a(Lio/sentry/protocol/x;Lio/sentry/i2;)V */
    public static void a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.protocol.SentryThread) arg1).k();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                case 2:
                    o1 = ((api.io.sentry.SentryLockReason) arg2).f();
                    o1 = ((api.java.util.Map) o0).get(o1);
                    o1 = bridge.Runtime.cast(o1, api.io.sentry.SentryLockReason.class);
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    i2 = ((api.io.sentry.SentryLockReason) o1).g();
                    iA2 = ((api.io.sentry.SentryLockReason) arg2).g();
                    iA2 = api.java.lang.Math.max(i2, iA2);
                    ((api.io.sentry.SentryLockReason) o1).l(iA2);
                    block = 5; continue;
                case 4:
                    o1 = ((api.io.sentry.SentryLockReason) arg2).f();
                    o2 = api.io.sentry.SentryLockReason.$allocate();
                    ((api.io.sentry.SentryLockReason) o2).$init(arg2);
                    ((api.java.util.Map) o0).put(o1, o2);
                case 5:
                    ((api.io.sentry.protocol.SentryThread) arg1).t(o0);
                    return;
            }
        }
    }

    /** b(Ljava/util/regex/Matcher;ILjava/lang/Integer;)Ljava/lang/Integer; */
    public static Object b(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.util.regex.Matcher) arg1).group(arg2);
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    arg2 = ((api.java.lang.String) arg1).length();
                    if (arg2 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = api.java.lang.Integer.parseInt(arg1);
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    return arg1;
                case 4:
                    return arg3;
            }
        }
    }

    /** c(Ljava/util/regex/Matcher;ILjava/lang/Long;)Ljava/lang/Long; */
    public static Object c(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        long lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.util.regex.Matcher) arg1).group(arg2);
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    arg2 = ((api.java.lang.String) arg1).length();
                    if (arg2 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    lA1 = api.java.lang.Long.parseLong(arg1);
                    arg1 = api.java.lang.Long.valueOf(lA1);
                    return arg1;
                case 4:
                    return arg3;
            }
        }
    }

    /** d(Ljava/util/regex/Matcher;ILjava/lang/Integer;)Ljava/lang/Integer; */
    public static Object d(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object oA2 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.util.regex.Matcher) arg1).group(arg2);
                    if (arg1 == null) { block = 5; continue; }
                case 1:
                    arg2 = ((api.java.lang.String) arg1).length();
                    if (arg2 != 0) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    iA1 = api.java.lang.Integer.parseInt(arg1);
                    oA2 = api.java.lang.Integer.valueOf(iA1);
                    if (iA1 < 0) { block = 5; continue; }
                case 4:
                    arg3 = oA2;
                case 5:
                    return arg3;
            }
        }
    }

    /** e(Ljava/util/regex/Matcher;Ljava/lang/String;)Z */
    public static int e(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.java.util.regex.Matcher) arg1).reset(arg2);
        iA1 = ((api.java.util.regex.Matcher) arg1).matches();
        return iA1;
    }

    /** f(Lio/sentry/android/core/internal/threaddump/b;)Ljava/util/List; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = api.io.sentry.android.core.internal.threaddump.ThreadDumpParser.d;
                    o2 = "";
                    o1 = ((api.java.util.regex.Pattern) o1).matcher(o2);
                    o3 = api.io.sentry.android.core.internal.threaddump.ThreadDumpParser.e;
                    o2 = ((api.java.util.regex.Pattern) o3).matcher(o2);
                case 1:
                    i3 = ((api.io.sentry.android.core.internal.threaddump.Lines) arg1).a();
                    if (i3 == 0) { block = 8; continue; }
                case 2:
                    o3 = ((api.io.sentry.android.core.internal.threaddump.Lines) arg1).b();
                    if (o3 != null) { block = 4; continue; }
                case 3:
                    arg1 = ((api.io.sentry.android.core.internal.threaddump.ThreadDumpParser) self).a;
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    o1 = api.io.sentry.SentryLevel.WARNING;
                    i2 = 0;
                    o2 = null;
                    o2 = new api.java.lang.Object[i2];
                    o3 = "Internal error while parsing thread dump.";
                    ((api.io.sentry.ILogger) arg1).c(o1, o3, o2);
                    return o0;
                case 4:
                    o3 = ((api.io.sentry.android.core.internal.threaddump.Line) o3).b;
                    i4 = ((api.io.sentry.android.core.internal.threaddump.ThreadDumpParser) self).e(o1, o3);
                    if (i4 != 0) { block = 6; continue; }
                case 5:
                    i3 = ((api.io.sentry.android.core.internal.threaddump.ThreadDumpParser) self).e(o2, o3);
                    if (i3 == 0) { block = 1; continue; }
                case 6:
                    ((api.io.sentry.android.core.internal.threaddump.Lines) arg1).d();
                    o3 = ((api.io.sentry.android.core.internal.threaddump.ThreadDumpParser) self).h(arg1);
                    if (o3 == null) { block = 1; continue; }
                case 7:
                    ((api.java.util.List) o0).add(o3);
                    block = 1; continue;
                case 8:
                    return o0;
            }
        }
    }

    /** g(Lio/sentry/android/core/internal/threaddump/b;Lio/sentry/protocol/x;)Lio/sentry/protocol/w; */
    public static Object g(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o18 = null, o19 = null;
        int i3 = 0, i4 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg2;
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o3 = api.io.sentry.android.core.internal.threaddump.ThreadDumpParser.f;
                    o4 = "";
                    o3 = ((api.java.util.regex.Pattern) o3).matcher(o4);
                    o5 = api.io.sentry.android.core.internal.threaddump.ThreadDumpParser.g;
                    o5 = ((api.java.util.regex.Pattern) o5).matcher(o4);
                    o6 = api.io.sentry.android.core.internal.threaddump.ThreadDumpParser.h;
                    o6 = ((api.java.util.regex.Pattern) o6).matcher(o4);
                    o7 = api.io.sentry.android.core.internal.threaddump.ThreadDumpParser.i;
                    o7 = ((api.java.util.regex.Pattern) o7).matcher(o4);
                    o8 = api.io.sentry.android.core.internal.threaddump.ThreadDumpParser.j;
                    o8 = ((api.java.util.regex.Pattern) o8).matcher(o4);
                    o9 = api.io.sentry.android.core.internal.threaddump.ThreadDumpParser.l;
                    o9 = ((api.java.util.regex.Pattern) o9).matcher(o4);
                    o10 = api.io.sentry.android.core.internal.threaddump.ThreadDumpParser.k;
                    o10 = ((api.java.util.regex.Pattern) o10).matcher(o4);
                    o11 = api.io.sentry.android.core.internal.threaddump.ThreadDumpParser.n;
                    o11 = ((api.java.util.regex.Pattern) o11).matcher(o4);
                    o12 = api.io.sentry.android.core.internal.threaddump.ThreadDumpParser.m;
                    o12 = ((api.java.util.regex.Pattern) o12).matcher(o4);
                    o13 = api.io.sentry.android.core.internal.threaddump.ThreadDumpParser.o;
                    o13 = ((api.java.util.regex.Pattern) o13).matcher(o4);
                    o14 = api.io.sentry.android.core.internal.threaddump.ThreadDumpParser.p;
                    o4 = ((api.java.util.regex.Pattern) o14).matcher(o4);
                    i15 = 0;
                    o15 = null;
                case 1:
                    i16 = ((api.io.sentry.android.core.internal.threaddump.Lines) arg1).a();
                    if (i16 == 0) { block = 37; continue; }
                case 2:
                    o14 = ((api.io.sentry.android.core.internal.threaddump.Lines) arg1).b();
                    if (o14 != null) { block = 4; continue; }
                case 3:
                    o1 = ((api.io.sentry.android.core.internal.threaddump.ThreadDumpParser) o0).a;
                    o1 = ((api.io.sentry.SentryOptions) o1).getLogger();
                    o3 = api.io.sentry.SentryLevel.WARNING;
                    i4 = 0;
                    o4 = null;
                    o4 = new api.java.lang.Object[i4];
                    o5 = "Internal error while parsing thread dump.";
                    ((api.io.sentry.ILogger) o1).c(o3, o5, o4);
                    block = 37; continue;
                case 4:
                    o14 = ((api.io.sentry.android.core.internal.threaddump.Line) o14).b;
                    i17 = ((api.io.sentry.android.core.internal.threaddump.ThreadDumpParser) o0).e(o3, o14);
                    o18 = o4;
                    i4 = 1;
                    if (i17 == 0) { block = 7; continue; }
                case 5:
                    o14 = api.io.sentry.protocol.SentryStackFrame.$allocate();
                    ((api.io.sentry.protocol.SentryStackFrame) o14).$init();
                    o4 = ((api.java.util.regex.Matcher) o3).group(i4);
                    ((api.io.sentry.protocol.SentryStackFrame) o14).A(o4);
                    i4 = 2;
                    o4 = ((api.java.util.regex.Matcher) o3).group(i4);
                    ((api.io.sentry.protocol.SentryStackFrame) o14).u(o4);
                    i4 = 0;
                    o4 = null;
                    i15 = 3;
                    o15 = ((api.io.sentry.android.core.internal.threaddump.ThreadDumpParser) o0).b(o3, i15, o4);
                    ((api.io.sentry.protocol.SentryStackFrame) o14).w(o15);
                    ((api.java.util.List) o2).add(o14);
                case 6:
                    o19 = o3;
                    o4 = o18;
                    i3 = 0;
                    o3 = null;
                    i15 = 0;
                    o15 = null;
                    block = 36; continue;
                case 7:
                    i17 = ((api.io.sentry.android.core.internal.threaddump.ThreadDumpParser) o0).e(o5, o14);
                    if (i17 == 0) { block = 9; continue; }
                case 8:
                    o14 = api.io.sentry.protocol.SentryStackFrame.$allocate();
                    ((api.io.sentry.protocol.SentryStackFrame) o14).$init();
                    o4 = ((api.java.util.regex.Matcher) o5).group(i4);
                    ((api.io.sentry.protocol.SentryStackFrame) o14).A(o4);
                    i4 = 2;
                    o4 = ((api.java.util.regex.Matcher) o5).group(i4);
                    ((api.io.sentry.protocol.SentryStackFrame) o14).u(o4);
                    ((api.java.util.List) o2).add(o14);
                    block = 6; continue;
                case 9:
                    i17 = ((api.io.sentry.android.core.internal.threaddump.ThreadDumpParser) o0).e(o6, o14);
                    o4 = "%s.%s";
                    o19 = o3;
                    if (i17 == 0) { block = 12; continue; }
                case 10:
                    o15 = api.io.sentry.protocol.SentryStackFrame.$allocate();
                    ((api.io.sentry.protocol.SentryStackFrame) o15).$init();
                    i14 = 1;
                    o14 = ((api.java.util.regex.Matcher) o6).group(i14);
                    i3 = 2;
                    o3 = ((api.java.util.regex.Matcher) o6).group(i3);
                    o3 = new api.java.lang.Object[] {(api.java.lang.Object) o14, (api.java.lang.Object) o3};
                    o3 = api.java.lang.String.format(o4, o3);
                    ((api.io.sentry.protocol.SentryStackFrame) o15).y(o3);
                    i4 = 3;
                    o4 = ((api.java.util.regex.Matcher) o6).group(i4);
                    ((api.io.sentry.protocol.SentryStackFrame) o15).u(o4);
                    i4 = 4;
                    o4 = ((api.java.util.regex.Matcher) o6).group(i4);
                    ((api.io.sentry.protocol.SentryStackFrame) o15).t(o4);
                    i4 = 5;
                    i14 = 0;
                    o14 = null;
                    o4 = ((api.io.sentry.android.core.internal.threaddump.ThreadDumpParser) o0).d(o6, i4, o14);
                    ((api.io.sentry.protocol.SentryStackFrame) o15).w(o4);
                    o4 = ((api.io.sentry.android.core.internal.threaddump.ThreadDumpParser) o0).c;
                    o3 = ((api.io.sentry.SentryStackTraceFactory) o4).f(o3);
                    ((api.io.sentry.protocol.SentryStackFrame) o15).v(o3);
                    ((api.java.util.List) o2).add(o15);
                case 11:
                    o4 = o18;
                    i3 = 0;
                    o3 = null;
                    block = 36; continue;
                case 12:
                    i3 = ((api.io.sentry.android.core.internal.threaddump.ThreadDumpParser) o0).e(o7, o14);
                    if (i3 == 0) { block = 14; continue; }
                case 13:
                    o15 = api.io.sentry.protocol.SentryStackFrame.$allocate();
                    ((api.io.sentry.protocol.SentryStackFrame) o15).$init();
                    i3 = 1;
                    o3 = ((api.java.util.regex.Matcher) o7).group(i3);
                    i14 = 2;
                    o14 = ((api.java.util.regex.Matcher) o7).group(i14);
                    o3 = new api.java.lang.Object[] {(api.java.lang.Object) o3, (api.java.lang.Object) o14};
                    o3 = api.java.lang.String.format(o4, o3);
                    ((api.io.sentry.protocol.SentryStackFrame) o15).y(o3);
                    i4 = 3;
                    o4 = ((api.java.util.regex.Matcher) o7).group(i4);
                    ((api.io.sentry.protocol.SentryStackFrame) o15).u(o4);
                    o4 = ((api.io.sentry.android.core.internal.threaddump.ThreadDumpParser) o0).c;
                    o3 = ((api.io.sentry.SentryStackTraceFactory) o4).f(o3);
                    ((api.io.sentry.protocol.SentryStackFrame) o15).v(o3);
                    ((api.java.util.List) o2).add(o15);
                    block = 11; continue;
                case 14:
                    i3 = ((api.io.sentry.android.core.internal.threaddump.ThreadDumpParser) o0).e(o8, o14);
                    if (i3 == 0) { block = 17; continue; }
                case 15:
                    if (o15 == null) { block = 11; continue; }
                case 16:
                    o3 = api.io.sentry.SentryLockReason.$allocate();
                    ((api.io.sentry.SentryLockReason) o3).$init();
                    i4 = 1;
                    ((api.io.sentry.SentryLockReason) o3).l(i4);
                    o4 = ((api.java.util.regex.Matcher) o8).group(i4);
                    ((api.io.sentry.SentryLockReason) o3).h(o4);
                    i4 = 2;
                    o4 = ((api.java.util.regex.Matcher) o8).group(i4);
                    ((api.io.sentry.SentryLockReason) o3).j(o4);
                    i4 = 3;
                    o4 = ((api.java.util.regex.Matcher) o8).group(i4);
                    ((api.io.sentry.SentryLockReason) o3).i(o4);
                    ((api.io.sentry.protocol.SentryStackFrame) o15).x(o3);
                    ((api.io.sentry.android.core.internal.threaddump.ThreadDumpParser) o0).a(o1, o3);
                    block = 11; continue;
                case 17:
                    i3 = ((api.io.sentry.android.core.internal.threaddump.ThreadDumpParser) o0).e(o9, o14);
                    if (i3 == 0) { block = 20; continue; }
                case 18:
                    if (o15 == null) { block = 11; continue; }
                case 19:
                    o3 = api.io.sentry.SentryLockReason.$allocate();
                    ((api.io.sentry.SentryLockReason) o3).$init();
                    i4 = 2;
                    ((api.io.sentry.SentryLockReason) o3).l(i4);
                    i14 = 1;
                    o14 = ((api.java.util.regex.Matcher) o9).group(i14);
                    ((api.io.sentry.SentryLockReason) o3).h(o14);
                    o4 = ((api.java.util.regex.Matcher) o9).group(i4);
                    ((api.io.sentry.SentryLockReason) o3).j(o4);
                    i4 = 3;
                    o4 = ((api.java.util.regex.Matcher) o9).group(i4);
                    ((api.io.sentry.SentryLockReason) o3).i(o4);
                    ((api.io.sentry.protocol.SentryStackFrame) o15).x(o3);
                    ((api.io.sentry.android.core.internal.threaddump.ThreadDumpParser) o0).a(o1, o3);
                    block = 11; continue;
                case 20:
                    i3 = ((api.io.sentry.android.core.internal.threaddump.ThreadDumpParser) o0).e(o10, o14);
                    if (i3 == 0) { block = 23; continue; }
                case 21:
                    if (o15 == null) { block = 11; continue; }
                case 22:
                    o3 = api.io.sentry.SentryLockReason.$allocate();
                    ((api.io.sentry.SentryLockReason) o3).$init();
                    i4 = 4;
                    ((api.io.sentry.SentryLockReason) o3).l(i4);
                    i4 = 1;
                    o4 = ((api.java.util.regex.Matcher) o10).group(i4);
                    ((api.io.sentry.SentryLockReason) o3).h(o4);
                    i4 = 2;
                    o4 = ((api.java.util.regex.Matcher) o10).group(i4);
                    ((api.io.sentry.SentryLockReason) o3).j(o4);
                    i4 = 3;
                    o4 = ((api.java.util.regex.Matcher) o10).group(i4);
                    ((api.io.sentry.SentryLockReason) o3).i(o4);
                    ((api.io.sentry.protocol.SentryStackFrame) o15).x(o3);
                    ((api.io.sentry.android.core.internal.threaddump.ThreadDumpParser) o0).a(o1, o3);
                    block = 11; continue;
                case 23:
                    i3 = ((api.io.sentry.android.core.internal.threaddump.ThreadDumpParser) o0).e(o11, o14);
                    i4 = 8;
                    if (i3 == 0) { block = 27; continue; }
                case 24:
                    if (o15 == null) { block = 11; continue; }
                case 25:
                    o3 = api.io.sentry.SentryLockReason.$allocate();
                    ((api.io.sentry.SentryLockReason) o3).$init();
                    ((api.io.sentry.SentryLockReason) o3).l(i4);
                    i4 = 1;
                    o4 = ((api.java.util.regex.Matcher) o11).group(i4);
                    ((api.io.sentry.SentryLockReason) o3).h(o4);
                    i4 = 2;
                    o4 = ((api.java.util.regex.Matcher) o11).group(i4);
                    ((api.io.sentry.SentryLockReason) o3).j(o4);
                    i4 = 3;
                    o4 = ((api.java.util.regex.Matcher) o11).group(i4);
                    ((api.io.sentry.SentryLockReason) o3).i(o4);
                    i4 = 0;
                    o4 = null;
                    i14 = 4;
                    o14 = ((api.io.sentry.android.core.internal.threaddump.ThreadDumpParser) o0).c(o11, i14, o4);
                    ((api.io.sentry.SentryLockReason) o3).k(o14);
                    ((api.io.sentry.protocol.SentryStackFrame) o15).x(o3);
                    ((api.io.sentry.android.core.internal.threaddump.ThreadDumpParser) o0).a(o1, o3);
                    o3 = o4;
                case 26:
                    o4 = o18;
                    block = 36; continue;
                case 27:
                    i3 = 0;
                    o3 = null;
                    i16 = ((api.io.sentry.android.core.internal.threaddump.ThreadDumpParser) o0).e(o12, o14);
                    if (i16 == 0) { block = 30; continue; }
                case 28:
                    if (o15 == null) { block = 26; continue; }
                case 29:
                    o14 = api.io.sentry.SentryLockReason.$allocate();
                    ((api.io.sentry.SentryLockReason) o14).$init();
                    ((api.io.sentry.SentryLockReason) o14).l(i4);
                    i4 = 1;
                    o4 = ((api.java.util.regex.Matcher) o12).group(i4);
                    ((api.io.sentry.SentryLockReason) o14).h(o4);
                    i4 = 2;
                    o4 = ((api.java.util.regex.Matcher) o12).group(i4);
                    ((api.io.sentry.SentryLockReason) o14).j(o4);
                    i4 = 3;
                    o4 = ((api.java.util.regex.Matcher) o12).group(i4);
                    ((api.io.sentry.SentryLockReason) o14).i(o4);
                    ((api.io.sentry.protocol.SentryStackFrame) o15).x(o14);
                    ((api.io.sentry.android.core.internal.threaddump.ThreadDumpParser) o0).a(o1, o14);
                    block = 26; continue;
                case 30:
                    i16 = ((api.io.sentry.android.core.internal.threaddump.ThreadDumpParser) o0).e(o13, o14);
                    if (i16 == 0) { block = 33; continue; }
                case 31:
                    if (o15 == null) { block = 26; continue; }
                case 32:
                    o14 = api.io.sentry.SentryLockReason.$allocate();
                    ((api.io.sentry.SentryLockReason) o14).$init();
                    ((api.io.sentry.SentryLockReason) o14).l(i4);
                    ((api.io.sentry.protocol.SentryStackFrame) o15).x(o14);
                    ((api.io.sentry.android.core.internal.threaddump.ThreadDumpParser) o0).a(o1, o14);
                    block = 26; continue;
                case 33:
                    i4 = ((api.java.lang.String) o14).length();
                    if (i4 == 0) { block = 37; continue; }
                case 34:
                    o4 = o18;
                    i14 = ((api.io.sentry.android.core.internal.threaddump.ThreadDumpParser) o0).e(o4, o14);
                    if (i14 == 0) { block = 36; continue; }
                case 35:
                    block = 37; continue;
                case 36:
                    o3 = o19;
                    block = 1; continue;
                case 37:
                    api.java.util.Collections.reverse(o2);
                    o1 = api.io.sentry.protocol.SentryStackTrace.$allocate();
                    ((api.io.sentry.protocol.SentryStackTrace) o1).$init(o2);
                    o2 = api.java.lang.Boolean.TRUE;
                    ((api.io.sentry.protocol.SentryStackTrace) o1).e(o2);
                    return o1;
            }
        }
    }

    /** h(Lio/sentry/android/core/internal/threaddump/b;)Lio/sentry/protocol/x; */
    public static Object h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.protocol.SentryThread.$allocate();
                    ((api.io.sentry.protocol.SentryThread) o0).$init();
                    o1 = api.io.sentry.android.core.internal.threaddump.ThreadDumpParser.d;
                    o2 = "";
                    o1 = ((api.java.util.regex.Pattern) o1).matcher(o2);
                    o3 = api.io.sentry.android.core.internal.threaddump.ThreadDumpParser.e;
                    o2 = ((api.java.util.regex.Pattern) o3).matcher(o2);
                    i3 = ((api.io.sentry.android.core.internal.threaddump.Lines) arg1).a();
                    i4 = 0;
                    o4 = null;
                    if (i3 != 0) { block = 2; continue; }
                case 1:
                    return o4;
                case 2:
                    o3 = ((api.io.sentry.android.core.internal.threaddump.Lines) arg1).b();
                    i5 = 0;
                    o5 = null;
                    if (o3 != null) { block = 4; continue; }
                case 3:
                    arg1 = ((api.io.sentry.android.core.internal.threaddump.ThreadDumpParser) self).a;
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    o0 = api.io.sentry.SentryLevel.WARNING;
                    o1 = "Internal error while parsing thread dump.";
                    o2 = new api.java.lang.Object[i5];
                    ((api.io.sentry.ILogger) arg1).c(o0, o1, o2);
                    return o4;
                case 4:
                    o6 = ((api.io.sentry.android.core.internal.threaddump.Line) o3).b;
                    i6 = ((api.io.sentry.android.core.internal.threaddump.ThreadDumpParser) self).e(o1, o6);
                    o7 = "No thread id in the dump, skipping thread.";
                    i8 = 1;
                    if (i6 == 0) { block = 11; continue; }
                case 5:
                    i2 = 4;
                    o2 = ((api.io.sentry.android.core.internal.threaddump.ThreadDumpParser) self).c(o1, i2, o4);
                    if (o2 != null) { block = 7; continue; }
                case 6:
                    arg1 = ((api.io.sentry.android.core.internal.threaddump.ThreadDumpParser) self).a;
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    o0 = api.io.sentry.SentryLevel.DEBUG;
                    o1 = new api.java.lang.Object[i5];
                    ((api.io.sentry.ILogger) arg1).c(o0, o7, o1);
                    return o4;
                case 7:
                    ((api.io.sentry.protocol.SentryThread) o0).u(o2);
                    o2 = ((api.java.util.regex.Matcher) o1).group(i8);
                    ((api.io.sentry.protocol.SentryThread) o0).w(o2);
                    i2 = 5;
                    o1 = ((api.java.util.regex.Matcher) o1).group(i2);
                    if (o1 == null) { block = 15; continue; }
                case 8:
                    o2 = " ";
                    i2 = ((api.java.lang.String) o1).contains(o2);
                    if (i2 == 0) { block = 10; continue; }
                case 9:
                    i2 = 32;
                    i2 = ((api.java.lang.String) o1).indexOf(i2);
                    o1 = ((api.java.lang.String) o1).substring(i5, i2);
                    ((api.io.sentry.protocol.SentryThread) o0).z(o1);
                    block = 15; continue;
                case 10:
                    ((api.io.sentry.protocol.SentryThread) o0).z(o1);
                    block = 15; continue;
                case 11:
                    o1 = ((api.io.sentry.android.core.internal.threaddump.Line) o3).b;
                    i1 = ((api.io.sentry.android.core.internal.threaddump.ThreadDumpParser) self).e(o2, o1);
                    if (i1 == 0) { block = 15; continue; }
                case 12:
                    i1 = 3;
                    o1 = ((api.io.sentry.android.core.internal.threaddump.ThreadDumpParser) self).c(o2, i1, o4);
                    if (o1 != null) { block = 14; continue; }
                case 13:
                    arg1 = ((api.io.sentry.android.core.internal.threaddump.ThreadDumpParser) self).a;
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    o0 = api.io.sentry.SentryLevel.DEBUG;
                    o1 = new api.java.lang.Object[i5];
                    ((api.io.sentry.ILogger) arg1).c(o0, o7, o1);
                    return o4;
                case 14:
                    ((api.io.sentry.protocol.SentryThread) o0).u(o1);
                    o1 = ((api.java.util.regex.Matcher) o2).group(i8);
                    ((api.io.sentry.protocol.SentryThread) o0).w(o1);
                case 15:
                    o1 = ((api.io.sentry.protocol.SentryThread) o0).m();
                    if (o1 == null) { block = 20; continue; }
                case 16:
                    o2 = "main";
                    i1 = ((api.java.lang.String) o1).$equals(o2);
                    o2 = api.java.lang.Boolean.valueOf(i1);
                    ((api.io.sentry.protocol.SentryThread) o0).v(o2);
                    o2 = api.java.lang.Boolean.valueOf(i1);
                    ((api.io.sentry.protocol.SentryThread) o0).q(o2);
                    if (i1 == 0) { block = 19; continue; }
                case 17:
                    i1 = ((api.io.sentry.android.core.internal.threaddump.ThreadDumpParser) self).b;
                    if (i1 != 0) { block = 19; continue; }
                case 18:
                    i5 = i8;
                case 19:
                    o1 = api.java.lang.Boolean.valueOf(i5);
                    ((api.io.sentry.protocol.SentryThread) o0).r(o1);
                case 20:
                    arg1 = ((api.io.sentry.android.core.internal.threaddump.ThreadDumpParser) self).g(arg1, o0);
                    ((api.io.sentry.protocol.SentryThread) o0).y(arg1);
                    return o0;
            }
        }
    }
}
