package lowered.io.sentry;

/** TraceContext.java (io.sentry.V2) */
public final class TraceContext {
    /** Lio/sentry/protocol/r; */
    public Object e;
    public String i;
    public String j;
    public String k;
    public String l;
    public String m;
    public String n;
    public String o;
    public String p;
    /** Lio/sentry/protocol/r; */
    public Object q;
    /** Ljava/util/Map; */
    public Object r;

    /** <init>(Lio/sentry/protocol/r;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        i8 = 0;
        o8 = null;
        i9 = 0;
        o9 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        ((api.io.sentry.TraceContext) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, o9);
        return;
    }

    /** <init>(Lio/sentry/protocol/r;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lio/sentry/protocol/r;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i6 = 0;
        i6 = 0;
        o6 = null;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        o4 = arg4;
        o5 = arg5;
        o7 = arg6;
        o8 = arg7;
        o9 = arg8;
        o10 = arg9;
        ((api.io.sentry.TraceContext) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, o9, o10);
        return;
    }

    /** <init>(Lio/sentry/protocol/r;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lio/sentry/protocol/r;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, Object arg10) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.io.sentry.TraceContext) self).e = arg1;
        ((api.io.sentry.TraceContext) self).i = arg2;
        ((api.io.sentry.TraceContext) self).j = arg3;
        ((api.io.sentry.TraceContext) self).k = arg4;
        ((api.io.sentry.TraceContext) self).l = arg5;
        ((api.io.sentry.TraceContext) self).m = arg6;
        ((api.io.sentry.TraceContext) self).n = arg7;
        ((api.io.sentry.TraceContext) self).o = arg8;
        ((api.io.sentry.TraceContext) self).p = arg9;
        ((api.io.sentry.TraceContext) self).q = arg10;
        return;
    }

    /** a()Ljava/lang/String; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.TraceContext) self).o;
        return o0;
    }

    /** b(Ljava/util/Map;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.TraceContext) self).r = arg1;
        return;
    }

    /** serialize(Lio/sentry/N0;Lio/sentry/ILogger;)V */
    public static void serialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.ObjectWriter) arg1).l();
                    o0 = "trace_id";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.TraceContext) self).e;
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                    o0 = "public_key";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.TraceContext) self).i;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                    o0 = ((api.io.sentry.TraceContext) self).j;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = "release";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.TraceContext) self).j;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 2:
                    o0 = ((api.io.sentry.TraceContext) self).k;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = "environment";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.TraceContext) self).k;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 4:
                    o0 = ((api.io.sentry.TraceContext) self).l;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o0 = "user_id";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.TraceContext) self).l;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 6:
                    o0 = ((api.io.sentry.TraceContext) self).m;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o0 = "user_segment";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.TraceContext) self).m;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 8:
                    o0 = ((api.io.sentry.TraceContext) self).n;
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    o0 = "transaction";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.TraceContext) self).n;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 10:
                    o0 = ((api.io.sentry.TraceContext) self).o;
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    o0 = "sample_rate";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.TraceContext) self).o;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 12:
                    o0 = ((api.io.sentry.TraceContext) self).p;
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    o0 = "sampled";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.TraceContext) self).p;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 14:
                    o0 = ((api.io.sentry.TraceContext) self).q;
                    if (o0 == null) { block = 16; continue; }
                case 15:
                    o0 = "replay_id";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.TraceContext) self).q;
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                case 16:
                    o0 = ((api.io.sentry.TraceContext) self).r;
                    if (o0 == null) { block = 20; continue; }
                case 17:
                    o0 = ((api.java.util.Map) o0).keySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 18:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 20; continue; }
                case 19:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = ((api.io.sentry.TraceContext) self).r;
                    o2 = ((api.java.util.Map) o2).get(o1);
                    ((api.io.sentry.ObjectWriter) arg1).n(o1);
                    ((api.io.sentry.ObjectWriter) arg1).g(arg2, o2);
                    block = 18; continue;
                case 20:
                    ((api.io.sentry.ObjectWriter) arg1).j();
                    return;
            }
        }
    }
}
