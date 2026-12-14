package lowered.ch.qos.logback.core.rolling.helper;

/** ch.qos.logback.core.rolling.helper.CompressionMode */
public final class CompressionMode {
    /** [Lch/qos/logback/core/rolling/helper/CompressionMode; */
    public static Object[] $VALUES;
    /** Lch/qos/logback/core/rolling/helper/CompressionMode; */
    public static Object GZ;
    /** Lch/qos/logback/core/rolling/helper/CompressionMode; */
    public static Object NONE;
    /** Lch/qos/logback/core/rolling/helper/CompressionMode; */
    public static Object ZIP;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o0 = api.ch.qos.logback.core.rolling.helper.CompressionMode.$allocate();
        o1 = "NONE";
        i2 = 0;
        o2 = null;
        ((api.ch.qos.logback.core.rolling.helper.CompressionMode) o0).$init(o1, i2);
        api.ch.qos.logback.core.rolling.helper.CompressionMode.NONE = o0;
        o1 = api.ch.qos.logback.core.rolling.helper.CompressionMode.$allocate();
        o2 = "GZ";
        i3 = 1;
        ((api.ch.qos.logback.core.rolling.helper.CompressionMode) o1).$init(o2, i3);
        api.ch.qos.logback.core.rolling.helper.CompressionMode.GZ = o1;
        o2 = api.ch.qos.logback.core.rolling.helper.CompressionMode.$allocate();
        o3 = "ZIP";
        i4 = 2;
        ((api.ch.qos.logback.core.rolling.helper.CompressionMode) o2).$init(o3, i4);
        api.ch.qos.logback.core.rolling.helper.CompressionMode.ZIP = o2;
        o0 = new api.ch.qos.logback.core.rolling.helper.CompressionMode[] {(api.ch.qos.logback.core.rolling.helper.CompressionMode) o0, (api.ch.qos.logback.core.rolling.helper.CompressionMode) o1, (api.ch.qos.logback.core.rolling.helper.CompressionMode) o2};
        api.ch.qos.logback.core.rolling.helper.CompressionMode.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Lch/qos/logback/core/rolling/helper/CompressionMode; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.ch.qos.logback.core.rolling.helper.CompressionMode.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.ch.qos.logback.core.rolling.helper.CompressionMode.class);
        return arg1;
    }

    /** values()[Lch/qos/logback/core/rolling/helper/CompressionMode; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.ch.qos.logback.core.rolling.helper.CompressionMode.$VALUES;
        o0 = ((api.arrays.api_ch_qos_logback_core_rolling_helper_CompressionMode$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.ch.qos.logback.core.rolling.helper.CompressionMode[].class);
        return o0;
    }
}
