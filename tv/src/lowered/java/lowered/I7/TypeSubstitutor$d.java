package lowered.I7;

/** TypeSubstitutor.java (I7.q0$d) */
public final class TypeSubstitutor$d {
    /** [LI7/q0$d; */
    public static Object[] $VALUES;
    /** LI7/q0$d; */
    public static Object IN_IN_OUT_POSITION;
    /** LI7/q0$d; */
    public static Object NO_CONFLICT;
    /** LI7/q0$d; */
    public static Object OUT_IN_IN_POSITION;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o0 = api.I7.TypeSubstitutor$d.$allocate();
        o1 = "NO_CONFLICT";
        i2 = 0;
        o2 = null;
        ((api.I7.TypeSubstitutor$d) o0).$init(o1, i2);
        api.I7.TypeSubstitutor$d.NO_CONFLICT = o0;
        o1 = api.I7.TypeSubstitutor$d.$allocate();
        o2 = "IN_IN_OUT_POSITION";
        i3 = 1;
        ((api.I7.TypeSubstitutor$d) o1).$init(o2, i3);
        api.I7.TypeSubstitutor$d.IN_IN_OUT_POSITION = o1;
        o2 = api.I7.TypeSubstitutor$d.$allocate();
        o3 = "OUT_IN_IN_POSITION";
        i4 = 2;
        ((api.I7.TypeSubstitutor$d) o2).$init(o3, i4);
        api.I7.TypeSubstitutor$d.OUT_IN_IN_POSITION = o2;
        o0 = new api.I7.TypeSubstitutor$d[] {(api.I7.TypeSubstitutor$d) o0, (api.I7.TypeSubstitutor$d) o1, (api.I7.TypeSubstitutor$d) o2};
        api.I7.TypeSubstitutor$d.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)LI7/q0$d; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.I7.TypeSubstitutor$d.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.I7.TypeSubstitutor$d.class);
        return arg1;
    }

    /** values()[LI7/q0$d; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.I7.TypeSubstitutor$d.$VALUES;
        o0 = ((api.arrays.api_I7_q0$d$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.I7.TypeSubstitutor$d[].class);
        return o0;
    }
}
