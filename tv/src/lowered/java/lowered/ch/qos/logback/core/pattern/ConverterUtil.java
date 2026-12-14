package lowered.ch.qos.logback.core.pattern;

/** ch.qos.logback.core.pattern.ConverterUtil */
public final class ConverterUtil {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** findTail(Lch/qos/logback/core/pattern/Converter;)Lch/qos/logback/core/pattern/Converter; */
    public static Object findTail(Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.ch.qos.logback.core.pattern.Converter) arg1).getNext();
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = o0;
                    block = 0; continue;
                case 4:
                    return arg1;
            }
        }
    }

    /** setContextForConverters(Lch/qos/logback/core/Context;Lch/qos/logback/core/pattern/Converter;)V */
    public static void setContextForConverters(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 4; continue; }
                case 1:
                    i0 = (arg2 instanceof api.ch.qos.logback.core.spi.ContextAware ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = arg2;
                    o0 = bridge.Runtime.cast(o0, api.ch.qos.logback.core.spi.ContextAware.class);
                    ((api.ch.qos.logback.core.spi.ContextAware) o0).setContext(arg1);
                case 3:
                    arg2 = ((api.ch.qos.logback.core.pattern.Converter) arg2).getNext();
                    block = 0; continue;
                case 4:
                    return;
            }
        }
    }

    /** startConverters(Lch/qos/logback/core/pattern/Converter;)V */
    public static void startConverters(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 7; continue; }
                case 1:
                    i0 = (arg1 instanceof api.ch.qos.logback.core.pattern.CompositeConverter ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.ch.qos.logback.core.pattern.CompositeConverter.class);
                    o1 = ((api.ch.qos.logback.core.pattern.CompositeConverter) o0).childConverter;
                    api.ch.qos.logback.core.pattern.ConverterUtil.startConverters(o1);
                case 3:
                    ((api.ch.qos.logback.core.pattern.DynamicConverter) o0).start();
                    block = 6; continue;
                case 4:
                    i0 = (arg1 instanceof api.ch.qos.logback.core.pattern.DynamicConverter ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.ch.qos.logback.core.pattern.DynamicConverter.class);
                    block = 3; continue;
                case 6:
                    arg1 = ((api.ch.qos.logback.core.pattern.Converter) arg1).getNext();
                    block = 0; continue;
                case 7:
                    return;
            }
        }
    }
}
