package lowered.io.sentry.protocol;

/** SdkInfo.java (io.sentry.protocol.o) */
public final class SdkInfo {
    public String e;
    /** Ljava/lang/Integer; */
    public Object i;
    /** Ljava/lang/Integer; */
    public Object j;
    /** Ljava/lang/Integer; */
    public Object k;
    /** Ljava/util/Map; */
    public Object l;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lio/sentry/protocol/o;Ljava/lang/String;)Ljava/lang/String; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.SdkInfo) arg1).e = arg2;
        return arg2;
    }

    /** b(Lio/sentry/protocol/o;Ljava/lang/Integer;)Ljava/lang/Integer; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.SdkInfo) arg1).i = arg2;
        return arg2;
    }

    /** c(Lio/sentry/protocol/o;Ljava/lang/Integer;)Ljava/lang/Integer; */
    public static Object c(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.SdkInfo) arg1).j = arg2;
        return arg2;
    }

    /** d(Lio/sentry/protocol/o;Ljava/lang/Integer;)Ljava/lang/Integer; */
    public static Object d(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.SdkInfo) arg1).k = arg2;
        return arg2;
    }

    /** e(Ljava/util/Map;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.SdkInfo) self).l = arg1;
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
                    o0 = ((api.io.sentry.protocol.SdkInfo) self).e;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = "sdk_name";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.SdkInfo) self).e;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 2:
                    o0 = ((api.io.sentry.protocol.SdkInfo) self).i;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = "version_major";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.SdkInfo) self).i;
                    ((api.io.sentry.ObjectWriter) o0).f(o1);
                case 4:
                    o0 = ((api.io.sentry.protocol.SdkInfo) self).j;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o0 = "version_minor";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.SdkInfo) self).j;
                    ((api.io.sentry.ObjectWriter) o0).f(o1);
                case 6:
                    o0 = ((api.io.sentry.protocol.SdkInfo) self).k;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o0 = "version_patchlevel";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.SdkInfo) self).k;
                    ((api.io.sentry.ObjectWriter) o0).f(o1);
                case 8:
                    o0 = ((api.io.sentry.protocol.SdkInfo) self).l;
                    if (o0 == null) { block = 12; continue; }
                case 9:
                    o0 = ((api.java.util.Map) o0).keySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 10:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 12; continue; }
                case 11:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = ((api.io.sentry.protocol.SdkInfo) self).l;
                    o2 = ((api.java.util.Map) o2).get(o1);
                    o1 = ((api.io.sentry.ObjectWriter) arg1).n(o1);
                    ((api.io.sentry.ObjectWriter) o1).g(arg2, o2);
                    block = 10; continue;
                case 12:
                    ((api.io.sentry.ObjectWriter) arg1).j();
                    return;
            }
        }
    }
}
