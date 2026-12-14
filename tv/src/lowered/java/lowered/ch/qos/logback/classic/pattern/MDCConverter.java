package lowered.ch.qos.logback.classic.pattern;

/** ch.qos.logback.classic.pattern.MDCConverter */
public final class MDCConverter {
    public String defaultValue;
    public String key;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.ch.qos.logback.classic.pattern.ClassicConverter) self).$init();
        o0 = "";
        ((api.ch.qos.logback.classic.pattern.MDCConverter) self).defaultValue = o0;
        return;
    }

    /** outputMDCForAllKeys(Ljava/util/Map;)Ljava/lang/String; */
    public static Object outputMDCForAllKeys(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    arg1 = ((api.java.util.Map) arg1).entrySet();
                    arg1 = ((api.java.util.Set) arg1).iterator();
                    i1 = 1;
                case 1:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    i1 = 0;
                    o1 = null;
                    block = 5; continue;
                case 4:
                    o3 = ", ";
                    ((api.java.lang.StringBuilder) o0).append(o3);
                case 5:
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    i3 = 61;
                    ((api.java.lang.StringBuilder) o0).append$2(i3);
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    block = 1; continue;
                case 6:
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    return arg1;
            }
        }
    }

    /** convert(Lch/qos/logback/classic/spi/ILoggingEvent;)Ljava/lang/String; */
    public static Object convert(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.ch.qos.logback.classic.spi.ILoggingEvent) arg1).getMDCPropertyMap();
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.ch.qos.logback.classic.pattern.MDCConverter) self).defaultValue;
                    return arg1;
                case 2:
                    o0 = ((api.ch.qos.logback.classic.pattern.MDCConverter) self).key;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    arg1 = ((api.ch.qos.logback.classic.pattern.MDCConverter) self).outputMDCForAllKeys(arg1);
                    return arg1;
                case 4:
                    arg1 = ((api.java.util.Map) arg1).get(o0);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    return arg1;
                case 6:
                    arg1 = ((api.ch.qos.logback.classic.pattern.MDCConverter) self).defaultValue;
                    return arg1;
            }
        }
    }

    /** convert(Ljava/lang/Object;)Ljava/lang/String; */
    public static Object convert$2(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.ch.qos.logback.classic.spi.ILoggingEvent.class);
        arg1 = ((api.ch.qos.logback.classic.pattern.MDCConverter) self).convert(arg1);
        return arg1;
    }

    /** start()V */
    public static void start(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.pattern.DynamicConverter) self).getFirstOption();
                    o0 = api.ch.qos.logback.core.util.OptionHelper.extractDefaultReplacement(o0);
                    i1 = 0;
                    o1 = null;
                    o1 = ((Object[]) o0)[i1];
                    ((api.ch.qos.logback.classic.pattern.MDCConverter) self).key = o1;
                    i1 = 1;
                    o0 = ((Object[]) o0)[i1];
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.ch.qos.logback.classic.pattern.MDCConverter) self).defaultValue = o0;
                case 2:
                    ((api.ch.qos.logback.core.pattern.DynamicConverter) self).$parent$start();
                    return;
            }
        }
    }

    /** stop()V */
    public static void stop(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.ch.qos.logback.classic.pattern.MDCConverter) self).key = o0;
        ((api.ch.qos.logback.core.pattern.DynamicConverter) self).$parent$stop();
        return;
    }
}
