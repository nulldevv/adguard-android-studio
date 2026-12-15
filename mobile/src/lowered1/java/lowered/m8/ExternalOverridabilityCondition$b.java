package lowered.m8;

/** ExternalOverridabilityCondition.java (m8.g$b) */
public final class ExternalOverridabilityCondition$b {
    /** [Lm8/g$b; */
    public static Object[] $VALUES;
    /** Lm8/g$b; */
    public static Object CONFLICT;
    /** Lm8/g$b; */
    public static Object INCOMPATIBLE;
    /** Lm8/g$b; */
    public static Object OVERRIDABLE;
    /** Lm8/g$b; */
    public static Object UNKNOWN;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        o0 = api.m8.ExternalOverridabilityCondition$b.$allocate();
        o1 = "OVERRIDABLE";
        i2 = 0;
        o2 = null;
        ((api.m8.ExternalOverridabilityCondition$b) o0).$init(o1, i2);
        api.m8.ExternalOverridabilityCondition$b.OVERRIDABLE = o0;
        o1 = api.m8.ExternalOverridabilityCondition$b.$allocate();
        o2 = "CONFLICT";
        i3 = 1;
        ((api.m8.ExternalOverridabilityCondition$b) o1).$init(o2, i3);
        api.m8.ExternalOverridabilityCondition$b.CONFLICT = o1;
        o2 = api.m8.ExternalOverridabilityCondition$b.$allocate();
        o3 = "INCOMPATIBLE";
        i4 = 2;
        ((api.m8.ExternalOverridabilityCondition$b) o2).$init(o3, i4);
        api.m8.ExternalOverridabilityCondition$b.INCOMPATIBLE = o2;
        o3 = api.m8.ExternalOverridabilityCondition$b.$allocate();
        o4 = "UNKNOWN";
        i5 = 3;
        ((api.m8.ExternalOverridabilityCondition$b) o3).$init(o4, i5);
        api.m8.ExternalOverridabilityCondition$b.UNKNOWN = o3;
        o0 = new api.m8.ExternalOverridabilityCondition$b[] {(api.m8.ExternalOverridabilityCondition$b) o0, (api.m8.ExternalOverridabilityCondition$b) o1, (api.m8.ExternalOverridabilityCondition$b) o2, (api.m8.ExternalOverridabilityCondition$b) o3};
        api.m8.ExternalOverridabilityCondition$b.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Lm8/g$b; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.m8.ExternalOverridabilityCondition$b.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.m8.ExternalOverridabilityCondition$b.class);
        return arg1;
    }

    /** values()[Lm8/g$b; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.m8.ExternalOverridabilityCondition$b.$VALUES;
        o0 = ((api.arrays.api_m8_g$b$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.m8.ExternalOverridabilityCondition$b[].class);
        return o0;
    }
}
