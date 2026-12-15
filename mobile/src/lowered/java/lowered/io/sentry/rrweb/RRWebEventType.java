package lowered.io.sentry.rrweb;

/** RRWebEventType.java (io.sentry.rrweb.c) */
public final class RRWebEventType {
    /** [Lio/sentry/rrweb/c; */
    public static Object[] $VALUES;
    /** Lio/sentry/rrweb/c; */
    public static Object Custom;
    /** Lio/sentry/rrweb/c; */
    public static Object DomContentLoaded;
    /** Lio/sentry/rrweb/c; */
    public static Object FullSnapshot;
    /** Lio/sentry/rrweb/c; */
    public static Object IncrementalSnapshot;
    /** Lio/sentry/rrweb/c; */
    public static Object Load;
    /** Lio/sentry/rrweb/c; */
    public static Object Meta;
    /** Lio/sentry/rrweb/c; */
    public static Object Plugin;

    /** $values()[Lio/sentry/rrweb/c; */
    public static Object $values() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o0 = api.io.sentry.rrweb.RRWebEventType.DomContentLoaded;
        o1 = api.io.sentry.rrweb.RRWebEventType.Load;
        o2 = api.io.sentry.rrweb.RRWebEventType.FullSnapshot;
        o3 = api.io.sentry.rrweb.RRWebEventType.IncrementalSnapshot;
        o4 = api.io.sentry.rrweb.RRWebEventType.Meta;
        o5 = api.io.sentry.rrweb.RRWebEventType.Custom;
        o6 = api.io.sentry.rrweb.RRWebEventType.Plugin;
        o0 = new api.io.sentry.rrweb.RRWebEventType[] {(api.io.sentry.rrweb.RRWebEventType) o0, (api.io.sentry.rrweb.RRWebEventType) o1, (api.io.sentry.rrweb.RRWebEventType) o2, (api.io.sentry.rrweb.RRWebEventType) o3, (api.io.sentry.rrweb.RRWebEventType) o4, (api.io.sentry.rrweb.RRWebEventType) o5, (api.io.sentry.rrweb.RRWebEventType) o6};
        return o0;
    }

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.io.sentry.rrweb.RRWebEventType.$allocate();
        o1 = "DomContentLoaded";
        i2 = 0;
        o2 = null;
        ((api.io.sentry.rrweb.RRWebEventType) o0).$init(o1, i2);
        api.io.sentry.rrweb.RRWebEventType.DomContentLoaded = o0;
        o0 = api.io.sentry.rrweb.RRWebEventType.$allocate();
        o1 = "Load";
        i2 = 1;
        ((api.io.sentry.rrweb.RRWebEventType) o0).$init(o1, i2);
        api.io.sentry.rrweb.RRWebEventType.Load = o0;
        o0 = api.io.sentry.rrweb.RRWebEventType.$allocate();
        o1 = "FullSnapshot";
        i2 = 2;
        ((api.io.sentry.rrweb.RRWebEventType) o0).$init(o1, i2);
        api.io.sentry.rrweb.RRWebEventType.FullSnapshot = o0;
        o0 = api.io.sentry.rrweb.RRWebEventType.$allocate();
        o1 = "IncrementalSnapshot";
        i2 = 3;
        ((api.io.sentry.rrweb.RRWebEventType) o0).$init(o1, i2);
        api.io.sentry.rrweb.RRWebEventType.IncrementalSnapshot = o0;
        o0 = api.io.sentry.rrweb.RRWebEventType.$allocate();
        o1 = "Meta";
        i2 = 4;
        ((api.io.sentry.rrweb.RRWebEventType) o0).$init(o1, i2);
        api.io.sentry.rrweb.RRWebEventType.Meta = o0;
        o0 = api.io.sentry.rrweb.RRWebEventType.$allocate();
        o1 = "Custom";
        i2 = 5;
        ((api.io.sentry.rrweb.RRWebEventType) o0).$init(o1, i2);
        api.io.sentry.rrweb.RRWebEventType.Custom = o0;
        o0 = api.io.sentry.rrweb.RRWebEventType.$allocate();
        o1 = "Plugin";
        i2 = 6;
        ((api.io.sentry.rrweb.RRWebEventType) o0).$init(o1, i2);
        api.io.sentry.rrweb.RRWebEventType.Plugin = o0;
        o0 = api.io.sentry.rrweb.RRWebEventType.$values();
        api.io.sentry.rrweb.RRWebEventType.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Lio/sentry/rrweb/c; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.rrweb.RRWebEventType.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.rrweb.RRWebEventType.class);
        return arg1;
    }

    /** values()[Lio/sentry/rrweb/c; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.rrweb.RRWebEventType.$VALUES;
        o0 = ((api.arrays.api_io_sentry_rrweb_c$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.io.sentry.rrweb.RRWebEventType[].class);
        return o0;
    }

    /** serialize(Lio/sentry/N0;Lio/sentry/ILogger;)V */
    public static void serialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA2 = 0;
        long l0 = 0L;
        iA2 = ((api.java.lang.Enum) self).ordinal();
        l0 = (long) iA2;
        ((api.io.sentry.ObjectWriter) arg1).a(l0);
        return;
    }
}
