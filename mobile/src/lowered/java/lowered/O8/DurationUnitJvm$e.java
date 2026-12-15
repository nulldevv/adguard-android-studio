package lowered.O8;

/** DurationUnitJvm.kt (O8.e) */
public final class DurationUnitJvm$e {
    /** Lm7/a; */
    public static Object $ENTRIES;
    /** [LO8/e; */
    public static Object[] $VALUES;
    /** LO8/e; */
    public static Object DAYS;
    /** LO8/e; */
    public static Object HOURS;
    /** LO8/e; */
    public static Object MICROSECONDS;
    /** LO8/e; */
    public static Object MILLISECONDS;
    /** LO8/e; */
    public static Object MINUTES;
    /** LO8/e; */
    public static Object NANOSECONDS;
    /** LO8/e; */
    public static Object SECONDS;
    /** Ljava/util/concurrent/TimeUnit; */
    public Object timeUnit;

    /** $values()[LO8/e; */
    public static Object $values() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o0 = api.O8.DurationUnitJvm$e.NANOSECONDS;
        o1 = api.O8.DurationUnitJvm$e.MICROSECONDS;
        o2 = api.O8.DurationUnitJvm$e.MILLISECONDS;
        o3 = api.O8.DurationUnitJvm$e.SECONDS;
        o4 = api.O8.DurationUnitJvm$e.MINUTES;
        o5 = api.O8.DurationUnitJvm$e.HOURS;
        o6 = api.O8.DurationUnitJvm$e.DAYS;
        o0 = new api.O8.DurationUnitJvm$e[] {(api.O8.DurationUnitJvm$e) o0, (api.O8.DurationUnitJvm$e) o1, (api.O8.DurationUnitJvm$e) o2, (api.O8.DurationUnitJvm$e) o3, (api.O8.DurationUnitJvm$e) o4, (api.O8.DurationUnitJvm$e) o5, (api.O8.DurationUnitJvm$e) o6};
        return o0;
    }

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        o0 = api.O8.DurationUnitJvm$e.$allocate();
        i1 = 0;
        o1 = null;
        o2 = api.java.util.concurrent.TimeUnit.NANOSECONDS;
        o3 = "NANOSECONDS";
        ((api.O8.DurationUnitJvm$e) o0).$init(o3, i1, o2);
        api.O8.DurationUnitJvm$e.NANOSECONDS = o0;
        o0 = api.O8.DurationUnitJvm$e.$allocate();
        i1 = 1;
        o2 = api.java.util.concurrent.TimeUnit.MICROSECONDS;
        o3 = "MICROSECONDS";
        ((api.O8.DurationUnitJvm$e) o0).$init(o3, i1, o2);
        api.O8.DurationUnitJvm$e.MICROSECONDS = o0;
        o0 = api.O8.DurationUnitJvm$e.$allocate();
        i1 = 2;
        o2 = api.java.util.concurrent.TimeUnit.MILLISECONDS;
        o3 = "MILLISECONDS";
        ((api.O8.DurationUnitJvm$e) o0).$init(o3, i1, o2);
        api.O8.DurationUnitJvm$e.MILLISECONDS = o0;
        o0 = api.O8.DurationUnitJvm$e.$allocate();
        i1 = 3;
        o2 = api.java.util.concurrent.TimeUnit.SECONDS;
        o3 = "SECONDS";
        ((api.O8.DurationUnitJvm$e) o0).$init(o3, i1, o2);
        api.O8.DurationUnitJvm$e.SECONDS = o0;
        o0 = api.O8.DurationUnitJvm$e.$allocate();
        i1 = 4;
        o2 = api.java.util.concurrent.TimeUnit.MINUTES;
        o3 = "MINUTES";
        ((api.O8.DurationUnitJvm$e) o0).$init(o3, i1, o2);
        api.O8.DurationUnitJvm$e.MINUTES = o0;
        o0 = api.O8.DurationUnitJvm$e.$allocate();
        i1 = 5;
        o2 = api.java.util.concurrent.TimeUnit.HOURS;
        o3 = "HOURS";
        ((api.O8.DurationUnitJvm$e) o0).$init(o3, i1, o2);
        api.O8.DurationUnitJvm$e.HOURS = o0;
        o0 = api.O8.DurationUnitJvm$e.$allocate();
        i1 = 6;
        o2 = api.java.util.concurrent.TimeUnit.DAYS;
        o3 = "DAYS";
        ((api.O8.DurationUnitJvm$e) o0).$init(o3, i1, o2);
        api.O8.DurationUnitJvm$e.DAYS = o0;
        o0 = api.O8.DurationUnitJvm$e.$values();
        api.O8.DurationUnitJvm$e.$VALUES = o0;
        o0 = api.m7.EnumEntries$b.a(o0);
        api.O8.DurationUnitJvm$e.$ENTRIES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;ILjava/util/concurrent/TimeUnit;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.O8.DurationUnitJvm$e) self).timeUnit = arg3;
        return;
    }

    /** getEntries()Lm7/a; */
    public static Object getEntries() throws Throwable {
        Object o0 = null;
        o0 = api.O8.DurationUnitJvm$e.$ENTRIES;
        return o0;
    }

    /** valueOf(Ljava/lang/String;)LO8/e; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.O8.DurationUnitJvm$e.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.O8.DurationUnitJvm$e.class);
        return arg1;
    }

    /** values()[LO8/e; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.O8.DurationUnitJvm$e.$VALUES;
        o0 = ((api.arrays.api_java_lang_Object$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.O8.DurationUnitJvm$e[].class);
        return o0;
    }

    /** getTimeUnit$kotlin_stdlib()Ljava/util/concurrent/TimeUnit; */
    public static Object getTimeUnit(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.O8.DurationUnitJvm$e) self).timeUnit;
        return o0;
    }
}
