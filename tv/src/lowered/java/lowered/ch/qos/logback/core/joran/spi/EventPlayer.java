package lowered.ch.qos.logback.core.joran.spi;

/** ch.qos.logback.core.joran.spi.EventPlayer */
public final class EventPlayer {
    public int currentIndex;
    /** Ljava/util/List; */
    public Object eventList;
    /** Lch/qos/logback/core/joran/spi/Interpreter; */
    public Object interpreter;

    /** <init>(Lch/qos/logback/core/joran/spi/Interpreter;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.ch.qos.logback.core.joran.spi.EventPlayer) self).interpreter = arg1;
        return;
    }

    /** addEventsDynamically(Ljava/util/List;I)V */
    public static void addEventsDynamically(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.ch.qos.logback.core.joran.spi.EventPlayer) self).eventList;
        i1 = ((api.ch.qos.logback.core.joran.spi.EventPlayer) self).currentIndex;
        i1 = i1 + arg2;
        ((api.java.util.List) o0).addAll(i1, arg1);
        return;
    }

    /** getCopyOfPlayerEventList()Ljava/util/List; */
    public static Object getCopyOfPlayerEventList(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.util.ArrayList.$allocate();
        o1 = ((api.ch.qos.logback.core.joran.spi.EventPlayer) self).eventList;
        ((api.java.util.ArrayList) o0).$init(o1);
        return o0;
    }

    /** play(Ljava/util/List;)V */
    public static void play(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.ch.qos.logback.core.joran.spi.EventPlayer) self).eventList = arg1;
                    iA1 = 0;
                    arg1 = null;
                case 1:
                    ((api.ch.qos.logback.core.joran.spi.EventPlayer) self).currentIndex = iA1;
                    iA1 = ((api.ch.qos.logback.core.joran.spi.EventPlayer) self).currentIndex;
                    o0 = ((api.ch.qos.logback.core.joran.spi.EventPlayer) self).eventList;
                    i0 = ((api.java.util.List) o0).size();
                    if (iA1 >= i0) { block = 9; continue; }
                case 2:
                    arg1 = ((api.ch.qos.logback.core.joran.spi.EventPlayer) self).eventList;
                    i0 = ((api.ch.qos.logback.core.joran.spi.EventPlayer) self).currentIndex;
                    arg1 = ((api.java.util.List) arg1).get(i0);
                    arg1 = bridge.Runtime.cast(arg1, api.ch.qos.logback.core.joran.event.SaxEvent.class);
                    i0 = (arg1 instanceof api.ch.qos.logback.core.joran.event.StartEvent ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.ch.qos.logback.core.joran.spi.EventPlayer) self).interpreter;
                    o1 = arg1;
                    o1 = bridge.Runtime.cast(o1, api.ch.qos.logback.core.joran.event.StartEvent.class);
                    ((api.ch.qos.logback.core.joran.spi.Interpreter) o0).startElement(o1);
                    o0 = ((api.ch.qos.logback.core.joran.spi.EventPlayer) self).interpreter;
                    o0 = ((api.ch.qos.logback.core.joran.spi.Interpreter) o0).getInterpretationContext();
                    ((api.ch.qos.logback.core.joran.spi.InterpretationContext) o0).fireInPlay(arg1);
                case 4:
                    i0 = (arg1 instanceof api.ch.qos.logback.core.joran.event.BodyEvent ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.ch.qos.logback.core.joran.spi.EventPlayer) self).interpreter;
                    o0 = ((api.ch.qos.logback.core.joran.spi.Interpreter) o0).getInterpretationContext();
                    ((api.ch.qos.logback.core.joran.spi.InterpretationContext) o0).fireInPlay(arg1);
                    o0 = ((api.ch.qos.logback.core.joran.spi.EventPlayer) self).interpreter;
                    o1 = arg1;
                    o1 = bridge.Runtime.cast(o1, api.ch.qos.logback.core.joran.event.BodyEvent.class);
                    ((api.ch.qos.logback.core.joran.spi.Interpreter) o0).characters(o1);
                case 6:
                    i0 = (arg1 instanceof api.ch.qos.logback.core.joran.event.EndEvent ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    o0 = ((api.ch.qos.logback.core.joran.spi.EventPlayer) self).interpreter;
                    o0 = ((api.ch.qos.logback.core.joran.spi.Interpreter) o0).getInterpretationContext();
                    ((api.ch.qos.logback.core.joran.spi.InterpretationContext) o0).fireInPlay(arg1);
                    o0 = ((api.ch.qos.logback.core.joran.spi.EventPlayer) self).interpreter;
                    arg1 = bridge.Runtime.cast(arg1, api.ch.qos.logback.core.joran.event.EndEvent.class);
                    ((api.ch.qos.logback.core.joran.spi.Interpreter) o0).endElement(arg1);
                case 8:
                    iA1 = ((api.ch.qos.logback.core.joran.spi.EventPlayer) self).currentIndex;
                    iA1 = iA1 + 1;
                    block = 1; continue;
                case 9:
                    return;
            }
        }
    }
}
