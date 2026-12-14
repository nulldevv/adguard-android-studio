package lowered.ch.qos.logback.core.util;

/** ch.qos.logback.core.util.AggregationType */
public final class AggregationType {
    /** [Lch/qos/logback/core/util/AggregationType; */
    public static Object[] $VALUES;
    /** Lch/qos/logback/core/util/AggregationType; */
    public static Object AS_BASIC_PROPERTY;
    /** Lch/qos/logback/core/util/AggregationType; */
    public static Object AS_BASIC_PROPERTY_COLLECTION;
    /** Lch/qos/logback/core/util/AggregationType; */
    public static Object AS_COMPLEX_PROPERTY;
    /** Lch/qos/logback/core/util/AggregationType; */
    public static Object AS_COMPLEX_PROPERTY_COLLECTION;
    /** Lch/qos/logback/core/util/AggregationType; */
    public static Object NOT_FOUND;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        o0 = api.ch.qos.logback.core.util.AggregationType.$allocate();
        o1 = "NOT_FOUND";
        i2 = 0;
        o2 = null;
        ((api.ch.qos.logback.core.util.AggregationType) o0).$init(o1, i2);
        api.ch.qos.logback.core.util.AggregationType.NOT_FOUND = o0;
        o1 = api.ch.qos.logback.core.util.AggregationType.$allocate();
        o2 = "AS_BASIC_PROPERTY";
        i3 = 1;
        ((api.ch.qos.logback.core.util.AggregationType) o1).$init(o2, i3);
        api.ch.qos.logback.core.util.AggregationType.AS_BASIC_PROPERTY = o1;
        o2 = api.ch.qos.logback.core.util.AggregationType.$allocate();
        o3 = "AS_COMPLEX_PROPERTY";
        i4 = 2;
        ((api.ch.qos.logback.core.util.AggregationType) o2).$init(o3, i4);
        api.ch.qos.logback.core.util.AggregationType.AS_COMPLEX_PROPERTY = o2;
        o3 = api.ch.qos.logback.core.util.AggregationType.$allocate();
        o4 = "AS_BASIC_PROPERTY_COLLECTION";
        i5 = 3;
        ((api.ch.qos.logback.core.util.AggregationType) o3).$init(o4, i5);
        api.ch.qos.logback.core.util.AggregationType.AS_BASIC_PROPERTY_COLLECTION = o3;
        o4 = api.ch.qos.logback.core.util.AggregationType.$allocate();
        o5 = "AS_COMPLEX_PROPERTY_COLLECTION";
        i6 = 4;
        ((api.ch.qos.logback.core.util.AggregationType) o4).$init(o5, i6);
        api.ch.qos.logback.core.util.AggregationType.AS_COMPLEX_PROPERTY_COLLECTION = o4;
        o0 = new api.ch.qos.logback.core.util.AggregationType[] {(api.ch.qos.logback.core.util.AggregationType) o0, (api.ch.qos.logback.core.util.AggregationType) o1, (api.ch.qos.logback.core.util.AggregationType) o2, (api.ch.qos.logback.core.util.AggregationType) o3, (api.ch.qos.logback.core.util.AggregationType) o4};
        api.ch.qos.logback.core.util.AggregationType.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Lch/qos/logback/core/util/AggregationType; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.ch.qos.logback.core.util.AggregationType.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.ch.qos.logback.core.util.AggregationType.class);
        return arg1;
    }

    /** values()[Lch/qos/logback/core/util/AggregationType; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.ch.qos.logback.core.util.AggregationType.$VALUES;
        o0 = ((api.arrays.api_ch_qos_logback_core_util_AggregationType$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.ch.qos.logback.core.util.AggregationType[].class);
        return o0;
    }
}
