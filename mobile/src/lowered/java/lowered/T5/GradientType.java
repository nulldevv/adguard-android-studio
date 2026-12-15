package lowered.T5;

/** GradientType.java (T5.g) */
public final class GradientType {
    /** [LT5/g; */
    public static Object[] $VALUES;
    /** LT5/g; */
    public static Object LINEAR;
    /** LT5/g; */
    public static Object RADIAL;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, i3 = 0;
        o0 = api.T5.GradientType.$allocate();
        o1 = "LINEAR";
        i2 = 0;
        o2 = null;
        ((api.T5.GradientType) o0).$init(o1, i2);
        api.T5.GradientType.LINEAR = o0;
        o1 = api.T5.GradientType.$allocate();
        o2 = "RADIAL";
        i3 = 1;
        ((api.T5.GradientType) o1).$init(o2, i3);
        api.T5.GradientType.RADIAL = o1;
        o0 = new api.T5.GradientType[] {(api.T5.GradientType) o0, (api.T5.GradientType) o1};
        api.T5.GradientType.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)LT5/g; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.T5.GradientType.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.T5.GradientType.class);
        return arg1;
    }

    /** values()[LT5/g; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.T5.GradientType.$VALUES;
        o0 = ((api.arrays.api_T5_g$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.T5.GradientType[].class);
        return o0;
    }
}
