package lowered.io.sentry;

/** ProfilingTraceData.java (io.sentry.V0) */
public final class ProfilingTraceData {
    public String A;
    public String B;
    public String C;
    public String D;
    public String E;
    public String F;
    /** Ljava/util/Date; */
    public Object G;
    /** Ljava/util/Map; */
    public Object H;
    public String I;
    /** Ljava/util/Map; */
    public Object J;
    /** Ljava/io/File; */
    public Object e;
    /** Ljava/util/concurrent/Callable; */
    public Object i;
    public int j;
    public String k;
    public String l;
    public String m;
    public String n;
    public String o;
    public String p;
    public boolean q;
    public String r;
    /** Ljava/util/List; */
    public Object s;
    public String t;
    public String u;
    public String v;
    /** Ljava/util/List; */
    public Object w;
    public String x;
    public String y;
    public String z;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.io.File.$allocate();
        o1 = "dummy";
        ((api.java.io.File) o0).$init(o1);
        o1 = api.io.sentry.NoOpTransaction.y();
        ((api.io.sentry.ProfilingTraceData) self).$init(o0, o1);
        return;
    }

    /** <init>(Lio/sentry/V0$a;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.ProfilingTraceData) self).$init();
        return;
    }

    /** <init>(Ljava/io/File;Lio/sentry/b0;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null;
        int i8 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0;
        o0 = self;
        o1 = arg1;
        o2 = api.io.sentry.DateUtils.c();
        o4 = api.java.util.ArrayList.$allocate();
        o3 = o4;
        ((api.java.util.ArrayList) o4).$init();
        o4 = ((api.io.sentry.ITransaction) arg2).getName();
        o5 = ((api.io.sentry.ITransaction) arg2).n();
        o5 = ((api.io.sentry.protocol.SentryId) o5).$toString();
        o6 = ((api.io.sentry.ISpan) arg2).q();
        o6 = ((api.io.sentry.SpanContext) o6).k();
        o6 = ((api.io.sentry.protocol.SentryId) o6).$toString();
        o7 = api.io.sentry.U0.$allocate();
        o10 = o7;
        ((api.io.sentry.U0) o7).$init();
        o7 = api.java.util.HashMap.$allocate();
        o20 = o7;
        ((api.java.util.HashMap) o7).$init();
        o7 = "0";
        i8 = 0;
        o8 = null;
        o9 = "";
        i11 = 0;
        o11 = null;
        i12 = 0;
        o12 = null;
        i13 = 0;
        o13 = null;
        i14 = 0;
        o14 = null;
        i15 = 0;
        o15 = null;
        i16 = 0;
        o16 = null;
        i17 = 0;
        o17 = null;
        i18 = 0;
        o18 = null;
        o19 = "normal";
        ((api.io.sentry.ProfilingTraceData) o0).$init(o1, o2, o3, o4, o5, o6, o7, i8, o9, o10, o11, o12, o13, o14, o15, o16, o17, o18, o19, o20);
        return;
    }

    /** <init>(Ljava/io/File;Ljava/util/Date;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/util/concurrent/Callable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, int arg8, Object arg9, Object arg10, Object arg11, Object arg12, Object arg13, Object arg14, Object arg15, Object arg16, Object arg17, Object arg18, Object arg19, Object arg20) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    ((api.java.lang.Object) self).$init();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    ((api.io.sentry.ProfilingTraceData) o0).s = o1;
                    i1 = 0;
                    o1 = null;
                    ((api.io.sentry.ProfilingTraceData) o0).I = o1;
                    o1 = arg1;
                    ((api.io.sentry.ProfilingTraceData) o0).e = o1;
                    o1 = arg2;
                    ((api.io.sentry.ProfilingTraceData) o0).G = o1;
                    o1 = arg9;
                    ((api.io.sentry.ProfilingTraceData) o0).r = o1;
                    o1 = arg10;
                    ((api.io.sentry.ProfilingTraceData) o0).i = o1;
                    i1 = arg8;
                    ((api.io.sentry.ProfilingTraceData) o0).j = i1;
                    o1 = api.java.util.Locale.getDefault();
                    o1 = ((api.java.util.Locale) o1).$toString();
                    ((api.io.sentry.ProfilingTraceData) o0).k = o1;
                    o1 = "";
                    if (arg11 == null) { block = 2; continue; }
                case 1:
                    o2 = arg11;
                    block = 3; continue;
                case 2:
                    o2 = o1;
                case 3:
                    ((api.io.sentry.ProfilingTraceData) o0).l = o2;
                    if (arg12 == null) { block = 5; continue; }
                case 4:
                    o2 = arg12;
                    block = 6; continue;
                case 5:
                    o2 = o1;
                case 6:
                    ((api.io.sentry.ProfilingTraceData) o0).m = o2;
                    if (arg13 == null) { block = 8; continue; }
                case 7:
                    o2 = arg13;
                    block = 9; continue;
                case 8:
                    o2 = o1;
                case 9:
                    ((api.io.sentry.ProfilingTraceData) o0).p = o2;
                    if (arg14 == null) { block = 11; continue; }
                case 10:
                    i2 = ((api.java.lang.Boolean) arg14).booleanValue();
                    block = 12; continue;
                case 11:
                    i2 = 0;
                    o2 = null;
                case 12:
                    ((api.io.sentry.ProfilingTraceData) o0).q = i2;
                    if (arg15 == null) { block = 14; continue; }
                case 13:
                    o2 = arg15;
                    block = 15; continue;
                case 14:
                    o2 = "0";
                case 15:
                    ((api.io.sentry.ProfilingTraceData) o0).t = o2;
                    ((api.io.sentry.ProfilingTraceData) o0).n = o1;
                    o2 = "android";
                    ((api.io.sentry.ProfilingTraceData) o0).o = o2;
                    ((api.io.sentry.ProfilingTraceData) o0).u = o2;
                    if (arg16 == null) { block = 17; continue; }
                case 16:
                    o2 = arg16;
                    block = 18; continue;
                case 17:
                    o2 = o1;
                case 18:
                    ((api.io.sentry.ProfilingTraceData) o0).v = o2;
                    o2 = arg3;
                    ((api.io.sentry.ProfilingTraceData) o0).w = o2;
                    i2 = ((api.java.lang.String) arg4).isEmpty();
                    if (i2 == 0) { block = 20; continue; }
                case 19:
                    o2 = "unknown";
                    block = 21; continue;
                case 20:
                    o2 = arg4;
                case 21:
                    ((api.io.sentry.ProfilingTraceData) o0).x = o2;
                    o2 = arg7;
                    ((api.io.sentry.ProfilingTraceData) o0).y = o2;
                    ((api.io.sentry.ProfilingTraceData) o0).z = o1;
                    if (arg17 == null) { block = 23; continue; }
                case 22:
                    o1 = arg17;
                case 23:
                    ((api.io.sentry.ProfilingTraceData) o0).A = o1;
                    o1 = arg5;
                    ((api.io.sentry.ProfilingTraceData) o0).B = o1;
                    o1 = arg6;
                    ((api.io.sentry.ProfilingTraceData) o0).C = o1;
                    o1 = api.java.util.UUID.randomUUID();
                    o1 = ((api.java.util.UUID) o1).$toString();
                    ((api.io.sentry.ProfilingTraceData) o0).D = o1;
                    if (arg18 == null) { block = 25; continue; }
                case 24:
                    o1 = arg18;
                    block = 26; continue;
                case 25:
                    o1 = "production";
                case 26:
                    ((api.io.sentry.ProfilingTraceData) o0).E = o1;
                    o1 = arg19;
                    ((api.io.sentry.ProfilingTraceData) o0).F = o1;
                    i1 = ((api.io.sentry.ProfilingTraceData) self).D();
                    if (i1 != 0) { block = 28; continue; }
                case 27:
                    o1 = "normal";
                    ((api.io.sentry.ProfilingTraceData) o0).F = o1;
                case 28:
                    o1 = arg20;
                    ((api.io.sentry.ProfilingTraceData) o0).H = o1;
                    return;
            }
        }
    }

    /** A(Lio/sentry/V0;Ljava/lang/String;)Ljava/lang/String; */
    public static Object A(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.ProfilingTraceData) arg1).r = arg2;
        return arg2;
    }

    /** E()Ljava/util/List; */
    public static Object E() throws Throwable {
        Object o0 = null;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        return o0;
    }

    /** a()Ljava/util/List; */
    public static Object a() throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.ProfilingTraceData.E();
        return o0;
    }

    /** b(Lio/sentry/V0;Ljava/util/List;)Ljava/util/List; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.ProfilingTraceData) arg1).s = arg2;
        return arg2;
    }

    /** c(Lio/sentry/V0;I)I */
    public static int c(Object arg1, int arg2) throws Throwable {
        ((api.io.sentry.ProfilingTraceData) arg1).j = arg2;
        return arg2;
    }

    /** d(Lio/sentry/V0;Ljava/lang/String;)Ljava/lang/String; */
    public static Object d(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.ProfilingTraceData) arg1).t = arg2;
        return arg2;
    }

    /** e(Lio/sentry/V0;Ljava/lang/String;)Ljava/lang/String; */
    public static Object e(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.ProfilingTraceData) arg1).u = arg2;
        return arg2;
    }

    /** f(Lio/sentry/V0;Ljava/lang/String;)Ljava/lang/String; */
    public static Object f(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.ProfilingTraceData) arg1).v = arg2;
        return arg2;
    }

    /** g(Lio/sentry/V0;Ljava/lang/String;)Ljava/lang/String; */
    public static Object g(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.ProfilingTraceData) arg1).x = arg2;
        return arg2;
    }

    /** h(Lio/sentry/V0;Ljava/lang/String;)Ljava/lang/String; */
    public static Object h(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.ProfilingTraceData) arg1).y = arg2;
        return arg2;
    }

    /** i(Lio/sentry/V0;Ljava/lang/String;)Ljava/lang/String; */
    public static Object i(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.ProfilingTraceData) arg1).z = arg2;
        return arg2;
    }

    /** j(Lio/sentry/V0;Ljava/lang/String;)Ljava/lang/String; */
    public static Object j(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.ProfilingTraceData) arg1).A = arg2;
        return arg2;
    }

    /** k(Lio/sentry/V0;)Ljava/util/List; */
    public static Object k(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.ProfilingTraceData) arg1).w;
        return arg1;
    }

    /** l(Lio/sentry/V0;Ljava/lang/String;)Ljava/lang/String; */
    public static Object l(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.ProfilingTraceData) arg1).B = arg2;
        return arg2;
    }

    /** m(Lio/sentry/V0;Ljava/lang/String;)Ljava/lang/String; */
    public static Object m(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.ProfilingTraceData) arg1).C = arg2;
        return arg2;
    }

    /** n(Lio/sentry/V0;Ljava/lang/String;)Ljava/lang/String; */
    public static Object n(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.ProfilingTraceData) arg1).k = arg2;
        return arg2;
    }

    /** o(Lio/sentry/V0;Ljava/lang/String;)Ljava/lang/String; */
    public static Object o(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.ProfilingTraceData) arg1).D = arg2;
        return arg2;
    }

    /** p(Lio/sentry/V0;Ljava/lang/String;)Ljava/lang/String; */
    public static Object p(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.ProfilingTraceData) arg1).E = arg2;
        return arg2;
    }

    /** q(Lio/sentry/V0;Ljava/lang/String;)Ljava/lang/String; */
    public static Object q(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.ProfilingTraceData) arg1).F = arg2;
        return arg2;
    }

    /** r(Lio/sentry/V0;)Ljava/util/Map; */
    public static Object r(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.ProfilingTraceData) arg1).H;
        return arg1;
    }

    /** s(Lio/sentry/V0;Ljava/util/Date;)Ljava/util/Date; */
    public static Object s(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.ProfilingTraceData) arg1).G = arg2;
        return arg2;
    }

    /** t(Lio/sentry/V0;Ljava/lang/String;)Ljava/lang/String; */
    public static Object t(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.ProfilingTraceData) arg1).I = arg2;
        return arg2;
    }

    /** u(Lio/sentry/V0;Ljava/lang/String;)Ljava/lang/String; */
    public static Object u(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.ProfilingTraceData) arg1).l = arg2;
        return arg2;
    }

    /** v(Lio/sentry/V0;Ljava/lang/String;)Ljava/lang/String; */
    public static Object v(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.ProfilingTraceData) arg1).m = arg2;
        return arg2;
    }

    /** w(Lio/sentry/V0;Ljava/lang/String;)Ljava/lang/String; */
    public static Object w(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.ProfilingTraceData) arg1).n = arg2;
        return arg2;
    }

    /** x(Lio/sentry/V0;Ljava/lang/String;)Ljava/lang/String; */
    public static Object x(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.ProfilingTraceData) arg1).o = arg2;
        return arg2;
    }

    /** y(Lio/sentry/V0;Ljava/lang/String;)Ljava/lang/String; */
    public static Object y(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.ProfilingTraceData) arg1).p = arg2;
        return arg2;
    }

    /** z(Lio/sentry/V0;Z)Z */
    public static int z(Object arg1, int arg2) throws Throwable {
        ((api.io.sentry.ProfilingTraceData) arg1).q = arg2;
        return arg2;
    }

    /** B()Ljava/lang/String; */
    public static Object B(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.ProfilingTraceData) self).D;
        return o0;
    }

    /** C()Ljava/io/File; */
    public static Object C(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.ProfilingTraceData) self).e;
        return o0;
    }

    /** D()Z */
    public static int D(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.ProfilingTraceData) self).F;
                    o1 = "normal";
                    i0 = ((api.java.lang.String) o0).$equals(o1);
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.io.sentry.ProfilingTraceData) self).F;
                    o1 = "timeout";
                    i0 = ((api.java.lang.String) o0).$equals(o1);
                    if (i0 != 0) { block = 5; continue; }
                case 2:
                    o0 = ((api.io.sentry.ProfilingTraceData) self).F;
                    o1 = "backgrounded";
                    i0 = ((api.java.lang.String) o0).$equals(o1);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                    block = 6; continue;
                case 5:
                    i0 = 1;
                case 6:
                    return i0;
            }
        }
    }

    /** F()V */
    public static void F(Object self) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.io.sentry.ProfilingTraceData) self).i;
                        o0 = ((api.java.util.concurrent.Callable) o0).call();
                        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                        ((api.io.sentry.ProfilingTraceData) self).s = o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 1; continue;
                    }
                case 1:
                    return;
            }
        }
    }

    /** G(Ljava/lang/String;)V */
    public static void G(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.ProfilingTraceData) self).I = arg1;
        return;
    }

    /** H(Ljava/util/Map;)V */
    public static void H(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.ProfilingTraceData) self).J = arg1;
        return;
    }

    /** serialize(Lio/sentry/N0;Lio/sentry/ILogger;)V */
    public static void serialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.ObjectWriter) arg1).m();
                    o0 = "android_api_level";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    i1 = ((api.io.sentry.ProfilingTraceData) self).j;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                    o0 = "device_locale";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.ProfilingTraceData) self).k;
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                    o0 = "device_manufacturer";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.ProfilingTraceData) self).l;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                    o0 = "device_model";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.ProfilingTraceData) self).m;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                    o0 = "device_os_build_number";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.ProfilingTraceData) self).n;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                    o0 = "device_os_name";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.ProfilingTraceData) self).o;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                    o0 = "device_os_version";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.ProfilingTraceData) self).p;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                    o0 = "device_is_emulator";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    i1 = ((api.io.sentry.ProfilingTraceData) self).q;
                    ((api.io.sentry.ObjectWriter) o0).d(i1);
                    o0 = "architecture";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.ProfilingTraceData) self).r;
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                    o0 = "device_cpu_frequencies";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.ProfilingTraceData) self).s;
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                    o0 = "device_physical_memory_bytes";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.ProfilingTraceData) self).t;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                    o0 = "platform";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.ProfilingTraceData) self).u;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                    o0 = "build_id";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.ProfilingTraceData) self).v;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                    o0 = "transaction_name";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.ProfilingTraceData) self).x;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                    o0 = "duration_ns";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.ProfilingTraceData) self).y;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                    o0 = "version_name";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.ProfilingTraceData) self).A;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                    o0 = "version_code";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.ProfilingTraceData) self).z;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                    o0 = ((api.io.sentry.ProfilingTraceData) self).w;
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = "transactions";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.ProfilingTraceData) self).w;
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                case 2:
                    o0 = "transaction_id";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.ProfilingTraceData) self).B;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                    o0 = "trace_id";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.ProfilingTraceData) self).C;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                    o0 = "profile_id";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.ProfilingTraceData) self).D;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                    o0 = "environment";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.ProfilingTraceData) self).E;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                    o0 = "truncation_reason";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.ProfilingTraceData) self).F;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                    o0 = ((api.io.sentry.ProfilingTraceData) self).I;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = "sampled_profile";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.ProfilingTraceData) self).I;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 4:
                    o0 = "measurements";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.ProfilingTraceData) self).H;
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                    o0 = "timestamp";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.ProfilingTraceData) self).G;
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                    o0 = ((api.io.sentry.ProfilingTraceData) self).J;
                    if (o0 == null) { block = 8; continue; }
                case 5:
                    o0 = ((api.java.util.Map) o0).keySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 6:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = ((api.io.sentry.ProfilingTraceData) self).J;
                    o2 = ((api.java.util.Map) o2).get(o1);
                    ((api.io.sentry.ObjectWriter) arg1).n(o1);
                    ((api.io.sentry.ObjectWriter) arg1).g(arg2, o2);
                    block = 6; continue;
                case 8:
                    ((api.io.sentry.ObjectWriter) arg1).k();
                    return;
            }
        }
    }
}
