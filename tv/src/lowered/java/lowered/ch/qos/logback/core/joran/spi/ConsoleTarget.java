package lowered.ch.qos.logback.core.joran.spi;

/** ch.qos.logback.core.joran.spi.ConsoleTarget */
public final class ConsoleTarget {
    /** [Lch/qos/logback/core/joran/spi/ConsoleTarget; */
    public static Object[] $VALUES;
    /** Lch/qos/logback/core/joran/spi/ConsoleTarget; */
    public static Object SystemErr;
    /** Lch/qos/logback/core/joran/spi/ConsoleTarget; */
    public static Object SystemOut;
    public String name;
    /** Ljava/io/OutputStream; */
    public Object stream;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i3 = 0, i4 = 0;
        o0 = api.ch.qos.logback.core.joran.spi.ConsoleTarget.$allocate();
        o1 = api.ch.qos.logback.core.joran.spi.ConsoleTarget$1.$allocate();
        ((api.ch.qos.logback.core.joran.spi.ConsoleTarget$1) o1).$init();
        o2 = "SystemOut";
        i3 = 0;
        o3 = null;
        o4 = "System.out";
        ((api.ch.qos.logback.core.joran.spi.ConsoleTarget) o0).$init(o2, i3, o4, o1);
        api.ch.qos.logback.core.joran.spi.ConsoleTarget.SystemOut = o0;
        o1 = api.ch.qos.logback.core.joran.spi.ConsoleTarget.$allocate();
        o2 = api.ch.qos.logback.core.joran.spi.ConsoleTarget$2.$allocate();
        ((api.ch.qos.logback.core.joran.spi.ConsoleTarget$2) o2).$init();
        o3 = "SystemErr";
        i4 = 1;
        o5 = "System.err";
        ((api.ch.qos.logback.core.joran.spi.ConsoleTarget) o1).$init(o3, i4, o5, o2);
        api.ch.qos.logback.core.joran.spi.ConsoleTarget.SystemErr = o1;
        o0 = new api.ch.qos.logback.core.joran.spi.ConsoleTarget[] {(api.ch.qos.logback.core.joran.spi.ConsoleTarget) o0, (api.ch.qos.logback.core.joran.spi.ConsoleTarget) o1};
        api.ch.qos.logback.core.joran.spi.ConsoleTarget.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;ILjava/lang/String;Ljava/io/OutputStream;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.ch.qos.logback.core.joran.spi.ConsoleTarget) self).name = arg3;
        ((api.ch.qos.logback.core.joran.spi.ConsoleTarget) self).stream = arg4;
        return;
    }

    /** findByName(Ljava/lang/String;)Lch/qos/logback/core/joran/spi/ConsoleTarget; */
    public static Object findByName(Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i4 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.ch.qos.logback.core.joran.spi.ConsoleTarget.values();
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 5; continue; }
                case 2:
                    o3 = ((Object[]) o0)[i2];
                    o4 = ((api.ch.qos.logback.core.joran.spi.ConsoleTarget) o3).name;
                    i4 = ((api.java.lang.String) o4).equalsIgnoreCase(arg1);
                    if (i4 == 0) { block = 4; continue; }
                case 3:
                    return o3;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** valueOf(Ljava/lang/String;)Lch/qos/logback/core/joran/spi/ConsoleTarget; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.ch.qos.logback.core.joran.spi.ConsoleTarget.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.ch.qos.logback.core.joran.spi.ConsoleTarget.class);
        return arg1;
    }

    /** values()[Lch/qos/logback/core/joran/spi/ConsoleTarget; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.ch.qos.logback.core.joran.spi.ConsoleTarget.$VALUES;
        o0 = ((api.arrays.api_ch_qos_logback_core_joran_spi_ConsoleTarget$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.ch.qos.logback.core.joran.spi.ConsoleTarget[].class);
        return o0;
    }

    /** getName()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.joran.spi.ConsoleTarget) self).name;
        return o0;
    }

    /** getStream()Ljava/io/OutputStream; */
    public static Object getStream(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.joran.spi.ConsoleTarget) self).stream;
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.joran.spi.ConsoleTarget) self).name;
        return o0;
    }
}
