package lowered.io.sentry.protocol;

/** io.sentry.protocol.e$b */
public final class e$b {
    /** [Lio/sentry/protocol/e$b; */
    public static Object[] $VALUES;
    /** Lio/sentry/protocol/e$b; */
    public static Object LANDSCAPE;
    /** Lio/sentry/protocol/e$b; */
    public static Object PORTRAIT;

    /** $values()[Lio/sentry/protocol/e$b; */
    public static Object $values() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.io.sentry.protocol.e$b.PORTRAIT;
        o1 = api.io.sentry.protocol.e$b.LANDSCAPE;
        o0 = new api.io.sentry.protocol.e$b[] {(api.io.sentry.protocol.e$b) o0, (api.io.sentry.protocol.e$b) o1};
        return o0;
    }

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.io.sentry.protocol.e$b.$allocate();
        o1 = "PORTRAIT";
        i2 = 0;
        o2 = null;
        ((api.io.sentry.protocol.e$b) o0).$init(o1, i2);
        api.io.sentry.protocol.e$b.PORTRAIT = o0;
        o0 = api.io.sentry.protocol.e$b.$allocate();
        o1 = "LANDSCAPE";
        i2 = 1;
        ((api.io.sentry.protocol.e$b) o0).$init(o1, i2);
        api.io.sentry.protocol.e$b.LANDSCAPE = o0;
        o0 = api.io.sentry.protocol.e$b.$values();
        api.io.sentry.protocol.e$b.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Lio/sentry/protocol/e$b; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.protocol.e$b.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.protocol.e$b.class);
        return arg1;
    }

    /** values()[Lio/sentry/protocol/e$b; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.protocol.e$b.$VALUES;
        o0 = ((api.arrays.api_io_sentry_protocol_e$b$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.io.sentry.protocol.e$b[].class);
        return o0;
    }

    /** serialize(Lio/sentry/N0;Lio/sentry/ILogger;)V */
    public static void serialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        arg2 = ((api.java.lang.Object) self).$toString();
        o0 = api.java.util.Locale.ROOT;
        arg2 = ((api.java.lang.String) arg2).toLowerCase(o0);
        ((api.io.sentry.N0) arg1).c(arg2);
        return;
    }
}
