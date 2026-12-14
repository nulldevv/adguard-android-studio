package lowered.ch.qos.logback.classic.spi;

/** ch.qos.logback.classic.spi.TurboFilterList */
public final class TurboFilterList {
    public static final long serialVersionUID = 1L;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.util.concurrent.CopyOnWriteArrayList) self).$init();
        return;
    }

    /** getTurboFilterChainDecision(Lr8/f;Lch/qos/logback/classic/Logger;Lch/qos/logback/classic/Level;Ljava/lang/String;[Ljava/lang/Object;Ljava/lang/Throwable;)Lch/qos/logback/core/spi/FilterReply; */
    public static Object getTurboFilterChainDecision(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.concurrent.CopyOnWriteArrayList) self).size();
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    if (i0 != i1) { block = 5; continue; }
                case 1:
                    o0 = self;
                case 2:
                    try {
                        o1 = ((api.java.util.concurrent.CopyOnWriteArrayList) self).get(i2);
                        o2 = o1;
                        o2 = bridge.Runtime.cast(o2, api.ch.qos.logback.classic.turbo.TurboFilter.class);
                        o3 = arg1;
                        o4 = arg2;
                        o5 = arg3;
                        o6 = arg4;
                        o7 = arg5;
                        o8 = arg6;
                        o1 = ((api.ch.qos.logback.classic.turbo.TurboFilter) o2).decide(o3, o4, o5, o6, o7, o8);
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    return o1;
                case 4:
                    o1 = api.ch.qos.logback.core.spi.FilterReply.NEUTRAL;
                    return o1;
                case 5:
                    o0 = self;
                    o1 = ((api.java.util.concurrent.CopyOnWriteArrayList) self).toArray();
                    i3 = java.lang.reflect.Array.getLength(o1);
                case 6:
                    if (i2 >= i3) { block = 12; continue; }
                case 7:
                    o4 = ((Object[]) o1)[i2];
                    o5 = o4;
                    o5 = bridge.Runtime.cast(o5, api.ch.qos.logback.classic.turbo.TurboFilter.class);
                    o6 = arg1;
                    o7 = arg2;
                    o8 = arg3;
                    o9 = arg4;
                    o10 = arg5;
                    o11 = arg6;
                    o4 = ((api.ch.qos.logback.classic.turbo.TurboFilter) o5).decide(o6, o7, o8, o9, o10, o11);
                    o5 = api.ch.qos.logback.core.spi.FilterReply.DENY;
                    if (o4 == o5) { block = 11; continue; }
                case 8:
                    o5 = api.ch.qos.logback.core.spi.FilterReply.ACCEPT;
                    if (o4 != o5) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    i2 = i2 + 1;
                    block = 6; continue;
                case 11:
                    return o4;
                case 12:
                    o1 = api.ch.qos.logback.core.spi.FilterReply.NEUTRAL;
                    return o1;
            }
        }
    }
}
