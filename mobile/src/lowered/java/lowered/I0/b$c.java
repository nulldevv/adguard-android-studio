package lowered.I0;

/** I0.b$c */
public final class b$c {
    /** Lm7/a; */
    public static Object $ENTRIES;
    /** [LI0/b$c; */
    public static Object[] $VALUES;
    /** LI0/b$c$a; */
    public static Object Companion;
    /** LI0/b$c; */
    public static Object Started;
    /** LI0/b$c; */
    public static Object Starting;
    /** LI0/b$c; */
    public static Object Stopped;
    /** LI0/b$c; */
    public static Object Stopping;
    /** LI0/b$c; */
    public static Object Unavailable;
    public String status;

    /** $values()[LI0/b$c; */
    public static Object $values() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        o0 = api.I0.b$c.Stopped;
        o1 = api.I0.b$c.Starting;
        o2 = api.I0.b$c.Started;
        o3 = api.I0.b$c.Stopping;
        o4 = api.I0.b$c.Unavailable;
        o0 = new api.I0.b$c[] {(api.I0.b$c) o0, (api.I0.b$c) o1, (api.I0.b$c) o2, (api.I0.b$c) o3, (api.I0.b$c) o4};
        return o0;
    }

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        o0 = api.I0.b$c.$allocate();
        i1 = 0;
        o1 = null;
        o2 = "OFF";
        o3 = "Stopped";
        ((api.I0.b$c) o0).$init(o3, i1, o2);
        api.I0.b$c.Stopped = o0;
        o0 = api.I0.b$c.$allocate();
        i1 = 1;
        o2 = "STARTING";
        o3 = "Starting";
        ((api.I0.b$c) o0).$init(o3, i1, o2);
        api.I0.b$c.Starting = o0;
        o0 = api.I0.b$c.$allocate();
        i1 = 2;
        o2 = "ON";
        o3 = "Started";
        ((api.I0.b$c) o0).$init(o3, i1, o2);
        api.I0.b$c.Started = o0;
        o0 = api.I0.b$c.$allocate();
        i1 = 3;
        o2 = "STOPPING";
        o3 = "Stopping";
        ((api.I0.b$c) o0).$init(o3, i1, o2);
        api.I0.b$c.Stopping = o0;
        o0 = api.I0.b$c.$allocate();
        i1 = 4;
        o2 = api.I0.b.a();
        o3 = "Unavailable";
        ((api.I0.b$c) o0).$init(o3, i1, o2);
        api.I0.b$c.Unavailable = o0;
        o0 = api.I0.b$c.$values();
        api.I0.b$c.$VALUES = o0;
        o0 = api.m7.b.a(o0);
        api.I0.b$c.$ENTRIES = o0;
        o0 = api.I0.b$c$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.I0.b$c$a) o0).$init(o1);
        api.I0.b$c.Companion = o0;
        return;
    }

    /** <init>(Ljava/lang/String;ILjava/lang/String;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.I0.b$c) self).status = arg3;
        return;
    }

    /** getEntries()Lm7/a; */
    public static Object getEntries() throws Throwable {
        Object o0 = null;
        o0 = api.I0.b$c.$ENTRIES;
        return o0;
    }

    /** valueOf(Ljava/lang/String;)LI0/b$c; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.I0.b$c.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.I0.b$c.class);
        return arg1;
    }

    /** values()[LI0/b$c; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.I0.b$c.$VALUES;
        o0 = ((api.arrays.api_java_lang_Object$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.I0.b$c[].class);
        return o0;
    }

    /** getStatus()Ljava/lang/String; */
    public static Object getStatus(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I0.b$c) self).status;
        return o0;
    }
}
