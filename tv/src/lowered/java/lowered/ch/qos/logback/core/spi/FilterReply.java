package lowered.ch.qos.logback.core.spi;

/** ch.qos.logback.core.spi.FilterReply */
public final class FilterReply {
    /** [Lch/qos/logback/core/spi/FilterReply; */
    public static Object[] $VALUES;
    /** Lch/qos/logback/core/spi/FilterReply; */
    public static Object ACCEPT;
    /** Lch/qos/logback/core/spi/FilterReply; */
    public static Object DENY;
    /** Lch/qos/logback/core/spi/FilterReply; */
    public static Object NEUTRAL;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o0 = api.ch.qos.logback.core.spi.FilterReply.$allocate();
        o1 = "DENY";
        i2 = 0;
        o2 = null;
        ((api.ch.qos.logback.core.spi.FilterReply) o0).$init(o1, i2);
        api.ch.qos.logback.core.spi.FilterReply.DENY = o0;
        o1 = api.ch.qos.logback.core.spi.FilterReply.$allocate();
        o2 = "NEUTRAL";
        i3 = 1;
        ((api.ch.qos.logback.core.spi.FilterReply) o1).$init(o2, i3);
        api.ch.qos.logback.core.spi.FilterReply.NEUTRAL = o1;
        o2 = api.ch.qos.logback.core.spi.FilterReply.$allocate();
        o3 = "ACCEPT";
        i4 = 2;
        ((api.ch.qos.logback.core.spi.FilterReply) o2).$init(o3, i4);
        api.ch.qos.logback.core.spi.FilterReply.ACCEPT = o2;
        o0 = new api.ch.qos.logback.core.spi.FilterReply[] {(api.ch.qos.logback.core.spi.FilterReply) o0, (api.ch.qos.logback.core.spi.FilterReply) o1, (api.ch.qos.logback.core.spi.FilterReply) o2};
        api.ch.qos.logback.core.spi.FilterReply.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Lch/qos/logback/core/spi/FilterReply; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.ch.qos.logback.core.spi.FilterReply.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.ch.qos.logback.core.spi.FilterReply.class);
        return arg1;
    }

    /** values()[Lch/qos/logback/core/spi/FilterReply; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.ch.qos.logback.core.spi.FilterReply.$VALUES;
        o0 = ((api.arrays.api_ch_qos_logback_core_spi_FilterReply$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.ch.qos.logback.core.spi.FilterReply[].class);
        return o0;
    }
}
