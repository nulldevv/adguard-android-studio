package lowered.m8;

/** m8.g$a */
public final class g$a {
    /** [Lm8/g$a; */
    public static Object[] $VALUES;
    /** Lm8/g$a; */
    public static Object BOTH;
    /** Lm8/g$a; */
    public static Object CONFLICTS_ONLY;
    /** Lm8/g$a; */
    public static Object SUCCESS_ONLY;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o0 = api.m8.g$a.$allocate();
        o1 = "CONFLICTS_ONLY";
        i2 = 0;
        o2 = null;
        ((api.m8.g$a) o0).$init(o1, i2);
        api.m8.g$a.CONFLICTS_ONLY = o0;
        o1 = api.m8.g$a.$allocate();
        o2 = "SUCCESS_ONLY";
        i3 = 1;
        ((api.m8.g$a) o1).$init(o2, i3);
        api.m8.g$a.SUCCESS_ONLY = o1;
        o2 = api.m8.g$a.$allocate();
        o3 = "BOTH";
        i4 = 2;
        ((api.m8.g$a) o2).$init(o3, i4);
        api.m8.g$a.BOTH = o2;
        o0 = new api.m8.g$a[] {(api.m8.g$a) o0, (api.m8.g$a) o1, (api.m8.g$a) o2};
        api.m8.g$a.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Lm8/g$a; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.m8.g$a.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.m8.g$a.class);
        return arg1;
    }

    /** values()[Lm8/g$a; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.m8.g$a.$VALUES;
        o0 = ((api.arrays.api_m8_g$a$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.m8.g$a[].class);
        return o0;
    }
}
