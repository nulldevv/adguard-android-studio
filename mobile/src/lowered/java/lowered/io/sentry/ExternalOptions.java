package lowered.io.sentry;

/** ExternalOptions.java (io.sentry.A) */
public final class ExternalOptions {
    /** Ljava/util/List; */
    public Object A;
    /** Ljava/lang/Boolean; */
    public Object B;
    /** Ljava/lang/Boolean; */
    public Object C;
    /** Lio/sentry/q2$g; */
    public Object D;
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    /** Ljava/lang/Boolean; */
    public Object f;
    /** Ljava/lang/Boolean; */
    public Object g;
    /** Ljava/lang/Boolean; */
    public Object h;
    /** Ljava/lang/Boolean; */
    public Object i;
    /** Ljava/lang/Double; */
    public Object j;
    /** Ljava/lang/Double; */
    public Object k;
    /** Lio/sentry/q2$j; */
    public Object l;
    /** Ljava/util/Map; */
    public Object m;
    /** Lio/sentry/q2$i; */
    public Object n;
    /** Ljava/util/List; */
    public Object o;
    /** Ljava/util/List; */
    public Object p;
    /** Ljava/util/List; */
    public Object q;
    /** Ljava/util/List; */
    public Object r;
    public String s;
    /** Ljava/lang/Long; */
    public Object t;
    /** Ljava/util/Set; */
    public Object u;
    /** Ljava/lang/Boolean; */
    public Object v;
    /** Ljava/lang/Boolean; */
    public Object w;
    /** Ljava/util/Set; */
    public Object x;
    /** Ljava/lang/Boolean; */
    public Object y;
    /** Ljava/lang/Boolean; */
    public Object z;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
        ((api.java.util.concurrent.ConcurrentHashMap) o0).$init();
        ((api.io.sentry.ExternalOptions) self).m = o0;
        o0 = api.java.util.concurrent.CopyOnWriteArrayList.$allocate();
        ((api.java.util.concurrent.CopyOnWriteArrayList) o0).$init();
        ((api.io.sentry.ExternalOptions) self).o = o0;
        o0 = api.java.util.concurrent.CopyOnWriteArrayList.$allocate();
        ((api.java.util.concurrent.CopyOnWriteArrayList) o0).$init();
        ((api.io.sentry.ExternalOptions) self).p = o0;
        i0 = 0;
        o0 = null;
        ((api.io.sentry.ExternalOptions) self).q = o0;
        o0 = api.java.util.concurrent.CopyOnWriteArrayList.$allocate();
        ((api.java.util.concurrent.CopyOnWriteArrayList) o0).$init();
        ((api.io.sentry.ExternalOptions) self).r = o0;
        o0 = api.java.util.concurrent.CopyOnWriteArraySet.$allocate();
        ((api.java.util.concurrent.CopyOnWriteArraySet) o0).$init();
        ((api.io.sentry.ExternalOptions) self).u = o0;
        o0 = api.java.util.concurrent.CopyOnWriteArraySet.$allocate();
        ((api.java.util.concurrent.CopyOnWriteArraySet) o0).$init();
        ((api.io.sentry.ExternalOptions) self).x = o0;
        return;
    }

    /** g(Lio/sentry/config/f;Lio/sentry/ILogger;)Lio/sentry/A; */
    public static Object g(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.ExternalOptions.$allocate();
                    ((api.io.sentry.ExternalOptions) o0).$init();
                    o1 = "dsn";
                    o1 = ((api.io.sentry.config.PropertiesProvider) arg1).getProperty(o1);
                    ((api.io.sentry.ExternalOptions) o0).N(o1);
                    o1 = "environment";
                    o1 = ((api.io.sentry.config.PropertiesProvider) arg1).getProperty(o1);
                    ((api.io.sentry.ExternalOptions) o0).U(o1);
                    o1 = "release";
                    o1 = ((api.io.sentry.config.PropertiesProvider) arg1).getProperty(o1);
                    ((api.io.sentry.ExternalOptions) o0).c0(o1);
                    o1 = "dist";
                    o1 = ((api.io.sentry.config.PropertiesProvider) arg1).getProperty(o1);
                    ((api.io.sentry.ExternalOptions) o0).M(o1);
                    o1 = "servername";
                    o1 = ((api.io.sentry.config.PropertiesProvider) arg1).getProperty(o1);
                    ((api.io.sentry.ExternalOptions) o0).f0(o1);
                    o1 = "uncaught.handler.enabled";
                    o1 = ((api.io.sentry.config.PropertiesProvider) arg1).b(o1);
                    ((api.io.sentry.ExternalOptions) o0).S(o1);
                    o1 = "uncaught.handler.print-stacktrace";
                    o1 = ((api.io.sentry.config.PropertiesProvider) arg1).b(o1);
                    ((api.io.sentry.ExternalOptions) o0).Y(o1);
                    o1 = "enable-tracing";
                    o1 = ((api.io.sentry.config.PropertiesProvider) arg1).b(o1);
                    ((api.io.sentry.ExternalOptions) o0).R(o1);
                    o1 = "traces-sample-rate";
                    o1 = ((api.io.sentry.config.PropertiesProvider) arg1).d(o1);
                    ((api.io.sentry.ExternalOptions) o0).h0(o1);
                    o1 = "profiles-sample-rate";
                    o1 = ((api.io.sentry.config.PropertiesProvider) arg1).d(o1);
                    ((api.io.sentry.ExternalOptions) o0).Z(o1);
                    o1 = "debug";
                    o1 = ((api.io.sentry.config.PropertiesProvider) arg1).b(o1);
                    ((api.io.sentry.ExternalOptions) o0).L(o1);
                    o1 = "enable-deduplication";
                    o1 = ((api.io.sentry.config.PropertiesProvider) arg1).b(o1);
                    ((api.io.sentry.ExternalOptions) o0).P(o1);
                    o1 = "send-client-reports";
                    o1 = ((api.io.sentry.config.PropertiesProvider) arg1).b(o1);
                    ((api.io.sentry.ExternalOptions) o0).d0(o1);
                    o1 = "max-request-body-size";
                    o1 = ((api.io.sentry.config.PropertiesProvider) arg1).getProperty(o1);
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o2 = api.java.util.Locale.ROOT;
                    o1 = ((api.java.lang.String) o1).toUpperCase(o2);
                    o1 = api.io.sentry.SentryOptions$j.valueOf(o1);
                    ((api.io.sentry.ExternalOptions) o0).X(o1);
                case 2:
                    o1 = "tags";
                    o1 = ((api.io.sentry.config.PropertiesProvider) arg1).a(o1);
                    o1 = ((api.java.util.Map) o1).entrySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    ((api.io.sentry.ExternalOptions) o0).g0(o3, o2);
                    block = 3; continue;
                case 5:
                    o1 = "proxy.host";
                    o1 = ((api.io.sentry.config.PropertiesProvider) arg1).getProperty(o1);
                    o2 = "proxy.user";
                    o2 = ((api.io.sentry.config.PropertiesProvider) arg1).getProperty(o2);
                    o3 = "proxy.pass";
                    o3 = ((api.io.sentry.config.PropertiesProvider) arg1).getProperty(o3);
                    o4 = "proxy.port";
                    o5 = "80";
                    o4 = ((api.io.sentry.config.PropertiesProvider) arg1).e(o4, o5);
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    o5 = api.io.sentry.SentryOptions$i.$allocate();
                    ((api.io.sentry.SentryOptions$i) o5).$init(o1, o4, o2, o3);
                    ((api.io.sentry.ExternalOptions) o0).b0(o5);
                case 7:
                    o1 = "in-app-includes";
                    o1 = ((api.io.sentry.config.PropertiesProvider) arg1).f(o1);
                    o1 = ((api.java.util.List) o1).iterator();
                case 8:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 10; continue; }
                case 9:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    ((api.io.sentry.ExternalOptions) o0).e(o2);
                    block = 8; continue;
                case 10:
                    o1 = "in-app-excludes";
                    o1 = ((api.io.sentry.config.PropertiesProvider) arg1).f(o1);
                    o1 = ((api.java.util.List) o1).iterator();
                case 11:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 13; continue; }
                case 12:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    ((api.io.sentry.ExternalOptions) o0).d(o2);
                    block = 11; continue;
                case 13:
                    o1 = "trace-propagation-targets";
                    o2 = ((api.io.sentry.config.PropertiesProvider) arg1).getProperty(o1);
                    if (o2 == null) { block = 15; continue; }
                case 14:
                    o1 = ((api.io.sentry.config.PropertiesProvider) arg1).f(o1);
                    block = 16; continue;
                case 15:
                    i1 = 0;
                    o1 = null;
                case 16:
                    if (o1 != null) { block = 19; continue; }
                case 17:
                    o2 = "tracing-origins";
                    o3 = ((api.io.sentry.config.PropertiesProvider) arg1).getProperty(o2);
                    if (o3 == null) { block = 19; continue; }
                case 18:
                    o1 = ((api.io.sentry.config.PropertiesProvider) arg1).f(o2);
                case 19:
                    if (o1 == null) { block = 23; continue; }
                case 20:
                    o1 = ((api.java.util.List) o1).iterator();
                case 21:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 23; continue; }
                case 22:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    ((api.io.sentry.ExternalOptions) o0).f(o2);
                    block = 21; continue;
                case 23:
                    o1 = "context-tags";
                    o1 = ((api.io.sentry.config.PropertiesProvider) arg1).f(o1);
                    o1 = ((api.java.util.List) o1).iterator();
                case 24:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 26; continue; }
                case 25:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    ((api.io.sentry.ExternalOptions) o0).b(o2);
                    block = 24; continue;
                case 26:
                    o1 = "proguard-uuid";
                    o1 = ((api.io.sentry.config.PropertiesProvider) arg1).getProperty(o1);
                    ((api.io.sentry.ExternalOptions) o0).a0(o1);
                    o1 = "bundle-ids";
                    o1 = ((api.io.sentry.config.PropertiesProvider) arg1).f(o1);
                    o1 = ((api.java.util.List) o1).iterator();
                case 27:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 29; continue; }
                case 28:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    ((api.io.sentry.ExternalOptions) o0).a(o2);
                    block = 27; continue;
                case 29:
                    o1 = "idle-timeout";
                    o1 = ((api.io.sentry.config.PropertiesProvider) arg1).c(o1);
                    ((api.io.sentry.ExternalOptions) o0).V(o1);
                    o1 = "enabled";
                    o1 = ((api.io.sentry.config.PropertiesProvider) arg1).b(o1);
                    ((api.io.sentry.ExternalOptions) o0).T(o1);
                    o1 = "enable-pretty-serialization-output";
                    o1 = ((api.io.sentry.config.PropertiesProvider) arg1).b(o1);
                    ((api.io.sentry.ExternalOptions) o0).Q(o1);
                    o1 = "send-modules";
                    o1 = ((api.io.sentry.config.PropertiesProvider) arg1).b(o1);
                    ((api.io.sentry.ExternalOptions) o0).e0(o1);
                    o1 = "ignored-checkins";
                    o1 = ((api.io.sentry.config.PropertiesProvider) arg1).f(o1);
                    ((api.io.sentry.ExternalOptions) o0).W(o1);
                    o1 = "enable-backpressure-handling";
                    o1 = ((api.io.sentry.config.PropertiesProvider) arg1).b(o1);
                    ((api.io.sentry.ExternalOptions) o0).O(o1);
                    o1 = "ignored-exceptions-for-type";
                    o1 = ((api.io.sentry.config.PropertiesProvider) arg1).f(o1);
                    o1 = ((api.java.util.List) o1).iterator();
                case 30:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 37; continue; }
                case 31:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                case 32:
                    try {
                        o3 = api.java.lang.Class.forName(o2);
                        o4 = api.java.lang.Throwable.class;
                        i4 = ((api.java.lang.Class) o4).isAssignableFrom(o3);
                        if (i4 == 0) { block = 34; continue; }
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 36; continue;
                    }
                case 33:
                    try {
                        ((api.io.sentry.ExternalOptions) o0).c(o3);
                        block = 30; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 36; continue;
                    }
                case 34:
                    try {
                        o3 = api.io.sentry.SentryLevel.WARNING;
                        o4 = "Skipping setting %s as ignored-exception-for-type. Reason: %s does not extend Throwable";
                        o5 = new api.java.lang.Object[] {(api.java.lang.Object) o2, (api.java.lang.Object) o2};
                        ((api.io.sentry.ILogger) arg2).c(o3, o4, o5);
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 36; continue;
                    }
                case 35:
                    block = 30; continue;
                case 36:
                    o3 = api.io.sentry.SentryLevel.WARNING;
                    o4 = "Skipping setting %s as ignored-exception-for-type. Reason: %s class is not found";
                    o2 = new api.java.lang.Object[] {(api.java.lang.Object) o2, (api.java.lang.Object) o2};
                    ((api.io.sentry.ILogger) arg2).c(o3, o4, o2);
                    block = 30; continue;
                case 37:
                    arg2 = "cron.default-checkin-margin";
                    arg2 = ((api.io.sentry.config.PropertiesProvider) arg1).c(arg2);
                    o1 = "cron.default-max-runtime";
                    o1 = ((api.io.sentry.config.PropertiesProvider) arg1).c(o1);
                    o2 = "cron.default-timezone";
                    o2 = ((api.io.sentry.config.PropertiesProvider) arg1).getProperty(o2);
                    o3 = "cron.default-failure-issue-threshold";
                    o3 = ((api.io.sentry.config.PropertiesProvider) arg1).c(o3);
                    o4 = "cron.default-recovery-threshold";
                    arg1 = ((api.io.sentry.config.PropertiesProvider) arg1).c(o4);
                    if (arg2 != null) { block = 42; continue; }
                case 38:
                    if (o1 != null) { block = 42; continue; }
                case 39:
                    if (o2 != null) { block = 42; continue; }
                case 40:
                    if (o3 != null) { block = 42; continue; }
                case 41:
                    if (arg1 == null) { block = 43; continue; }
                case 42:
                    o4 = api.io.sentry.SentryOptions$g.$allocate();
                    ((api.io.sentry.SentryOptions$g) o4).$init();
                    ((api.io.sentry.SentryOptions$g) o4).f(arg2);
                    ((api.io.sentry.SentryOptions$g) o4).h(o1);
                    ((api.io.sentry.SentryOptions$g) o4).j(o2);
                    ((api.io.sentry.SentryOptions$g) o4).g(o3);
                    ((api.io.sentry.SentryOptions$g) o4).i(arg1);
                    ((api.io.sentry.ExternalOptions) o0).K(o4);
                case 43:
                    return o0;
            }
        }
    }

    /** A()Ljava/lang/String; */
    public static Object A(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.ExternalOptions) self).c;
        return o0;
    }

    /** B()Ljava/lang/Boolean; */
    public static Object B(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.ExternalOptions) self).w;
        return o0;
    }

    /** C()Ljava/lang/String; */
    public static Object C(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.ExternalOptions) self).e;
        return o0;
    }

    /** D()Ljava/util/Map; */
    public static Object D(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.ExternalOptions) self).m;
        return o0;
    }

    /** E()Ljava/util/List; */
    public static Object E(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.ExternalOptions) self).q;
        return o0;
    }

    /** F()Ljava/lang/Double; */
    public static Object F(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.ExternalOptions) self).j;
        return o0;
    }

    /** G()Ljava/lang/Boolean; */
    public static Object G(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.ExternalOptions) self).C;
        return o0;
    }

    /** H()Ljava/lang/Boolean; */
    public static Object H(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.ExternalOptions) self).z;
        return o0;
    }

    /** I()Ljava/lang/Boolean; */
    public static Object I(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.ExternalOptions) self).y;
        return o0;
    }

    /** J()Ljava/lang/Boolean; */
    public static Object J(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.ExternalOptions) self).B;
        return o0;
    }

    /** K(Lio/sentry/q2$g;)V */
    public static void K(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.ExternalOptions) self).D = arg1;
        return;
    }

    /** L(Ljava/lang/Boolean;)V */
    public static void L(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.ExternalOptions) self).g = arg1;
        return;
    }

    /** M(Ljava/lang/String;)V */
    public static void M(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.ExternalOptions) self).d = arg1;
        return;
    }

    /** N(Ljava/lang/String;)V */
    public static void N(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.ExternalOptions) self).a = arg1;
        return;
    }

    /** O(Ljava/lang/Boolean;)V */
    public static void O(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.ExternalOptions) self).C = arg1;
        return;
    }

    /** P(Ljava/lang/Boolean;)V */
    public static void P(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.ExternalOptions) self).h = arg1;
        return;
    }

    /** Q(Ljava/lang/Boolean;)V */
    public static void Q(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.ExternalOptions) self).z = arg1;
        return;
    }

    /** R(Ljava/lang/Boolean;)V */
    public static void R(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.ExternalOptions) self).i = arg1;
        return;
    }

    /** S(Ljava/lang/Boolean;)V */
    public static void S(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.ExternalOptions) self).f = arg1;
        return;
    }

    /** T(Ljava/lang/Boolean;)V */
    public static void T(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.ExternalOptions) self).y = arg1;
        return;
    }

    /** U(Ljava/lang/String;)V */
    public static void U(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.ExternalOptions) self).b = arg1;
        return;
    }

    /** V(Ljava/lang/Long;)V */
    public static void V(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.ExternalOptions) self).t = arg1;
        return;
    }

    /** W(Ljava/util/List;)V */
    public static void W(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.ExternalOptions) self).A = arg1;
        return;
    }

    /** X(Lio/sentry/q2$j;)V */
    public static void X(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.ExternalOptions) self).l = arg1;
        return;
    }

    /** Y(Ljava/lang/Boolean;)V */
    public static void Y(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.ExternalOptions) self).v = arg1;
        return;
    }

    /** Z(Ljava/lang/Double;)V */
    public static void Z(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.ExternalOptions) self).k = arg1;
        return;
    }

    /** a(Ljava/lang/String;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.ExternalOptions) self).x;
        ((api.java.util.Set) o0).add(arg1);
        return;
    }

    /** a0(Ljava/lang/String;)V */
    public static void a0(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.ExternalOptions) self).s = arg1;
        return;
    }

    /** b(Ljava/lang/String;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.ExternalOptions) self).r;
        ((api.java.util.List) o0).add(arg1);
        return;
    }

    /** b0(Lio/sentry/q2$i;)V */
    public static void b0(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.ExternalOptions) self).n = arg1;
        return;
    }

    /** c(Ljava/lang/Class;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.ExternalOptions) self).u;
        ((api.java.util.Set) o0).add(arg1);
        return;
    }

    /** c0(Ljava/lang/String;)V */
    public static void c0(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.ExternalOptions) self).c = arg1;
        return;
    }

    /** d(Ljava/lang/String;)V */
    public static void d(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.ExternalOptions) self).o;
        ((api.java.util.List) o0).add(arg1);
        return;
    }

    /** d0(Ljava/lang/Boolean;)V */
    public static void d0(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.ExternalOptions) self).w = arg1;
        return;
    }

    /** e(Ljava/lang/String;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.ExternalOptions) self).p;
        ((api.java.util.List) o0).add(arg1);
        return;
    }

    /** e0(Ljava/lang/Boolean;)V */
    public static void e0(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.ExternalOptions) self).B = arg1;
        return;
    }

    /** f(Ljava/lang/String;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.ExternalOptions) self).q;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.concurrent.CopyOnWriteArrayList.$allocate();
                    ((api.java.util.concurrent.CopyOnWriteArrayList) o0).$init();
                    ((api.io.sentry.ExternalOptions) self).q = o0;
                case 2:
                    i0 = ((api.java.lang.String) arg1).isEmpty();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.io.sentry.ExternalOptions) self).q;
                    ((api.java.util.List) o0).add(arg1);
                case 4:
                    return;
            }
        }
    }

    /** f0(Ljava/lang/String;)V */
    public static void f0(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.ExternalOptions) self).e = arg1;
        return;
    }

    /** g0(Ljava/lang/String;Ljava/lang/String;)V */
    public static void g0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.ExternalOptions) self).m;
        ((api.java.util.Map) o0).put(arg1, arg2);
        return;
    }

    /** h()Ljava/util/Set; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.ExternalOptions) self).x;
        return o0;
    }

    /** h0(Ljava/lang/Double;)V */
    public static void h0(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.ExternalOptions) self).j = arg1;
        return;
    }

    /** i()Ljava/util/List; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.ExternalOptions) self).r;
        return o0;
    }

    /** j()Lio/sentry/q2$g; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.ExternalOptions) self).D;
        return o0;
    }

    /** k()Ljava/lang/Boolean; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.ExternalOptions) self).g;
        return o0;
    }

    /** l()Ljava/lang/String; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.ExternalOptions) self).d;
        return o0;
    }

    /** m()Ljava/lang/String; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.ExternalOptions) self).a;
        return o0;
    }

    /** n()Ljava/lang/Boolean; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.ExternalOptions) self).h;
        return o0;
    }

    /** o()Ljava/lang/Boolean; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.ExternalOptions) self).i;
        return o0;
    }

    /** p()Ljava/lang/Boolean; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.ExternalOptions) self).f;
        return o0;
    }

    /** q()Ljava/lang/String; */
    public static Object q(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.ExternalOptions) self).b;
        return o0;
    }

    /** r()Ljava/lang/Long; */
    public static Object r(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.ExternalOptions) self).t;
        return o0;
    }

    /** s()Ljava/util/List; */
    public static Object s(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.ExternalOptions) self).A;
        return o0;
    }

    /** t()Ljava/util/Set; */
    public static Object t(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.ExternalOptions) self).u;
        return o0;
    }

    /** u()Ljava/util/List; */
    public static Object u(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.ExternalOptions) self).o;
        return o0;
    }

    /** v()Ljava/util/List; */
    public static Object v(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.ExternalOptions) self).p;
        return o0;
    }

    /** w()Ljava/lang/Boolean; */
    public static Object w(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.ExternalOptions) self).v;
        return o0;
    }

    /** x()Ljava/lang/Double; */
    public static Object x(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.ExternalOptions) self).k;
        return o0;
    }

    /** y()Ljava/lang/String; */
    public static Object y(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.ExternalOptions) self).s;
        return o0;
    }

    /** z()Lio/sentry/q2$i; */
    public static Object z(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.ExternalOptions) self).n;
        return o0;
    }
}
