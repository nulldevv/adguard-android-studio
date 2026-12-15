package lowered.ch.qos.logback.classic.boolex;

/** ch.qos.logback.classic.boolex.OnMarkerEvaluator */
public final class OnMarkerEvaluator {
    /** Ljava/util/List; */
    public Object markerList;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.ch.qos.logback.core.boolex.EventEvaluatorBase) self).$init();
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.ch.qos.logback.classic.boolex.OnMarkerEvaluator) self).markerList = o0;
        return;
    }

    /** addMarker(Ljava/lang/String;)V */
    public static void addMarker(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.classic.boolex.OnMarkerEvaluator) self).markerList;
        ((api.java.util.List) o0).add(arg1);
        return;
    }

    /** evaluate(Lch/qos/logback/classic/spi/ILoggingEvent;)Z */
    public static int evaluate(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.ch.qos.logback.classic.spi.ILoggingEvent) arg1).getMarker();
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    o1 = ((api.ch.qos.logback.classic.boolex.OnMarkerEvaluator) self).markerList;
                    o1 = ((api.java.util.List) o1).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    i2 = ((api.r8.Marker) arg1).contains(o2);
                    if (i2 == 0) { block = 3; continue; }
                case 5:
                    iA1 = 1;
                    return iA1;
                case 6:
                    return i0;
            }
        }
    }

    /** evaluate(Ljava/lang/Object;)Z */
    public static int evaluate$2(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.ch.qos.logback.classic.spi.ILoggingEvent.class);
        iA1 = ((api.ch.qos.logback.classic.boolex.OnMarkerEvaluator) self).evaluate(arg1);
        return iA1;
    }
}
