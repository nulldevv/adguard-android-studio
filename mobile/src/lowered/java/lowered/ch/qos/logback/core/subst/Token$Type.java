package lowered.ch.qos.logback.core.subst;

/** ch.qos.logback.core.subst.Token$Type */
public final class Token$Type {
    /** [Lch/qos/logback/core/subst/Token$Type; */
    public static Object[] $VALUES;
    /** Lch/qos/logback/core/subst/Token$Type; */
    public static Object CURLY_LEFT;
    /** Lch/qos/logback/core/subst/Token$Type; */
    public static Object CURLY_RIGHT;
    /** Lch/qos/logback/core/subst/Token$Type; */
    public static Object DEFAULT;
    /** Lch/qos/logback/core/subst/Token$Type; */
    public static Object LITERAL;
    /** Lch/qos/logback/core/subst/Token$Type; */
    public static Object START;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        o0 = api.ch.qos.logback.core.subst.Token$Type.$allocate();
        o1 = "LITERAL";
        i2 = 0;
        o2 = null;
        ((api.ch.qos.logback.core.subst.Token$Type) o0).$init(o1, i2);
        api.ch.qos.logback.core.subst.Token$Type.LITERAL = o0;
        o1 = api.ch.qos.logback.core.subst.Token$Type.$allocate();
        o2 = "START";
        i3 = 1;
        ((api.ch.qos.logback.core.subst.Token$Type) o1).$init(o2, i3);
        api.ch.qos.logback.core.subst.Token$Type.START = o1;
        o2 = api.ch.qos.logback.core.subst.Token$Type.$allocate();
        o3 = "CURLY_LEFT";
        i4 = 2;
        ((api.ch.qos.logback.core.subst.Token$Type) o2).$init(o3, i4);
        api.ch.qos.logback.core.subst.Token$Type.CURLY_LEFT = o2;
        o3 = api.ch.qos.logback.core.subst.Token$Type.$allocate();
        o4 = "CURLY_RIGHT";
        i5 = 3;
        ((api.ch.qos.logback.core.subst.Token$Type) o3).$init(o4, i5);
        api.ch.qos.logback.core.subst.Token$Type.CURLY_RIGHT = o3;
        o4 = api.ch.qos.logback.core.subst.Token$Type.$allocate();
        o5 = "DEFAULT";
        i6 = 4;
        ((api.ch.qos.logback.core.subst.Token$Type) o4).$init(o5, i6);
        api.ch.qos.logback.core.subst.Token$Type.DEFAULT = o4;
        o0 = new api.ch.qos.logback.core.subst.Token$Type[] {(api.ch.qos.logback.core.subst.Token$Type) o0, (api.ch.qos.logback.core.subst.Token$Type) o1, (api.ch.qos.logback.core.subst.Token$Type) o2, (api.ch.qos.logback.core.subst.Token$Type) o3, (api.ch.qos.logback.core.subst.Token$Type) o4};
        api.ch.qos.logback.core.subst.Token$Type.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Lch/qos/logback/core/subst/Token$Type; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.ch.qos.logback.core.subst.Token$Type.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.ch.qos.logback.core.subst.Token$Type.class);
        return arg1;
    }

    /** values()[Lch/qos/logback/core/subst/Token$Type; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.ch.qos.logback.core.subst.Token$Type.$VALUES;
        o0 = ((api.arrays.api_ch_qos_logback_core_subst_Token$Type$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.ch.qos.logback.core.subst.Token$Type[].class);
        return o0;
    }
}
