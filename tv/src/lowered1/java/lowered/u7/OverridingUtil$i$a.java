package lowered.u7;

/** OverridingUtil.java (u7.l$i$a) */
public final class OverridingUtil$i$a {
    /** [Lu7/l$i$a; */
    public static Object[] $VALUES;
    /** Lu7/l$i$a; */
    public static Object CONFLICT;
    /** Lu7/l$i$a; */
    public static Object INCOMPATIBLE;
    /** Lu7/l$i$a; */
    public static Object OVERRIDABLE;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o0 = api.u7.OverridingUtil$i$a.$allocate();
        o1 = "OVERRIDABLE";
        i2 = 0;
        o2 = null;
        ((api.u7.OverridingUtil$i$a) o0).$init(o1, i2);
        api.u7.OverridingUtil$i$a.OVERRIDABLE = o0;
        o1 = api.u7.OverridingUtil$i$a.$allocate();
        o2 = "INCOMPATIBLE";
        i3 = 1;
        ((api.u7.OverridingUtil$i$a) o1).$init(o2, i3);
        api.u7.OverridingUtil$i$a.INCOMPATIBLE = o1;
        o2 = api.u7.OverridingUtil$i$a.$allocate();
        o3 = "CONFLICT";
        i4 = 2;
        ((api.u7.OverridingUtil$i$a) o2).$init(o3, i4);
        api.u7.OverridingUtil$i$a.CONFLICT = o2;
        o0 = new api.u7.OverridingUtil$i$a[] {(api.u7.OverridingUtil$i$a) o0, (api.u7.OverridingUtil$i$a) o1, (api.u7.OverridingUtil$i$a) o2};
        api.u7.OverridingUtil$i$a.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Lu7/l$i$a; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.u7.OverridingUtil$i$a.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.u7.OverridingUtil$i$a.class);
        return arg1;
    }

    /** values()[Lu7/l$i$a; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.u7.OverridingUtil$i$a.$VALUES;
        o0 = ((api.arrays.api_u7_l$i$a$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.u7.OverridingUtil$i$a[].class);
        return o0;
    }
}
