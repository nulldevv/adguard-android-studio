package lowered.A5;

/** MinimalEncoder.java (A5.f$d) */
public final class MinimalEncoder$d {
    /** [LA5/f$d; */
    public static Object[] $VALUES;
    /** LA5/f$d; */
    public static Object LARGE;
    /** LA5/f$d; */
    public static Object MEDIUM;
    /** LA5/f$d; */
    public static Object SMALL;
    public String description;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        o0 = api.A5.MinimalEncoder$d.$allocate();
        i1 = 0;
        o1 = null;
        o2 = "version 1-9";
        o3 = "SMALL";
        ((api.A5.MinimalEncoder$d) o0).$init(o3, i1, o2);
        api.A5.MinimalEncoder$d.SMALL = o0;
        o1 = api.A5.MinimalEncoder$d.$allocate();
        i2 = 1;
        o3 = "version 10-26";
        o4 = "MEDIUM";
        ((api.A5.MinimalEncoder$d) o1).$init(o4, i2, o3);
        api.A5.MinimalEncoder$d.MEDIUM = o1;
        o2 = api.A5.MinimalEncoder$d.$allocate();
        i3 = 2;
        o4 = "version 27-40";
        o5 = "LARGE";
        ((api.A5.MinimalEncoder$d) o2).$init(o5, i3, o4);
        api.A5.MinimalEncoder$d.LARGE = o2;
        o0 = new api.A5.MinimalEncoder$d[] {(api.A5.MinimalEncoder$d) o0, (api.A5.MinimalEncoder$d) o1, (api.A5.MinimalEncoder$d) o2};
        api.A5.MinimalEncoder$d.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;ILjava/lang/String;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.A5.MinimalEncoder$d) self).description = arg3;
        return;
    }

    /** valueOf(Ljava/lang/String;)LA5/f$d; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.A5.MinimalEncoder$d.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.A5.MinimalEncoder$d.class);
        return arg1;
    }

    /** values()[LA5/f$d; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.A5.MinimalEncoder$d.$VALUES;
        o0 = ((api.arrays.api_A5_f$d$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.A5.MinimalEncoder$d[].class);
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.A5.MinimalEncoder$d) self).description;
        return o0;
    }
}
