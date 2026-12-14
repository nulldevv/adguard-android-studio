package lowered.ch.qos.logback.core.rolling;

/** ch.qos.logback.core.rolling.SizeAndTimeBasedFNATP$Usage */
public final class SizeAndTimeBasedFNATP$Usage {
    /** [Lch/qos/logback/core/rolling/SizeAndTimeBasedFNATP$Usage; */
    public static Object[] $VALUES;
    /** Lch/qos/logback/core/rolling/SizeAndTimeBasedFNATP$Usage; */
    public static Object DIRECT;
    /** Lch/qos/logback/core/rolling/SizeAndTimeBasedFNATP$Usage; */
    public static Object EMBEDDED;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, i3 = 0;
        o0 = api.ch.qos.logback.core.rolling.SizeAndTimeBasedFNATP$Usage.$allocate();
        o1 = "EMBEDDED";
        i2 = 0;
        o2 = null;
        ((api.ch.qos.logback.core.rolling.SizeAndTimeBasedFNATP$Usage) o0).$init(o1, i2);
        api.ch.qos.logback.core.rolling.SizeAndTimeBasedFNATP$Usage.EMBEDDED = o0;
        o1 = api.ch.qos.logback.core.rolling.SizeAndTimeBasedFNATP$Usage.$allocate();
        o2 = "DIRECT";
        i3 = 1;
        ((api.ch.qos.logback.core.rolling.SizeAndTimeBasedFNATP$Usage) o1).$init(o2, i3);
        api.ch.qos.logback.core.rolling.SizeAndTimeBasedFNATP$Usage.DIRECT = o1;
        o0 = new api.ch.qos.logback.core.rolling.SizeAndTimeBasedFNATP$Usage[] {(api.ch.qos.logback.core.rolling.SizeAndTimeBasedFNATP$Usage) o0, (api.ch.qos.logback.core.rolling.SizeAndTimeBasedFNATP$Usage) o1};
        api.ch.qos.logback.core.rolling.SizeAndTimeBasedFNATP$Usage.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Lch/qos/logback/core/rolling/SizeAndTimeBasedFNATP$Usage; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.ch.qos.logback.core.rolling.SizeAndTimeBasedFNATP$Usage.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.ch.qos.logback.core.rolling.SizeAndTimeBasedFNATP$Usage.class);
        return arg1;
    }

    /** values()[Lch/qos/logback/core/rolling/SizeAndTimeBasedFNATP$Usage; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.ch.qos.logback.core.rolling.SizeAndTimeBasedFNATP$Usage.$VALUES;
        o0 = ((api.arrays.api_ch_qos_logback_core_rolling_SizeAndTimeBasedFNATP$Usage$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.ch.qos.logback.core.rolling.SizeAndTimeBasedFNATP$Usage[].class);
        return o0;
    }
}
