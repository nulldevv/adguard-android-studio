package lowered.ch.qos.logback.classic.joran.action;

/** ch.qos.logback.classic.joran.action.FindIncludeAction */
public final class FindIncludeAction {
    public static final int EVENT_OFFSET = 1;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        ((api.ch.qos.logback.core.joran.action.IncludeAction) self).$init();
        i0 = 1;
        ((api.ch.qos.logback.core.joran.action.IncludeAction) self).setEventOffset(i0);
        return;
    }

    /** begin(Lch/qos/logback/core/joran/spi/InterpretationContext;Ljava/lang/String;Lorg/xml/sax/Attributes;)V */
    public static void begin(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        return;
    }

    /** createRecorder(Ljava/io/InputStream;Ljava/net/URL;)Lch/qos/logback/core/joran/event/SaxEventRecorder; */
    public static Object createRecorder(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = api.ch.qos.logback.core.joran.event.SaxEventRecorder.$allocate();
        arg2 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).getContext();
        ((api.ch.qos.logback.core.joran.event.SaxEventRecorder) arg1).$init(arg2);
        return arg1;
    }

    /** end(Lch/qos/logback/core/joran/spi/InterpretationContext;Ljava/lang/String;)V */
    public static void end(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA2 = ((api.ch.qos.logback.core.joran.spi.InterpretationContext) arg1).isEmpty();
                    if (iA2 != 0) { block = 8; continue; }
                case 1:
                    arg2 = ((api.ch.qos.logback.core.joran.spi.InterpretationContext) arg1).peekObject();
                    iA2 = (arg2 instanceof api.ch.qos.logback.classic.joran.action.ConditionalIncludeAction$State ? 1 : 0);
                    if (iA2 == 0) { block = 8; continue; }
                case 2:
                    arg2 = ((api.ch.qos.logback.core.joran.spi.InterpretationContext) arg1).popObject();
                    arg2 = bridge.Runtime.cast(arg2, api.ch.qos.logback.classic.joran.action.ConditionalIncludeAction$State.class);
                    arg2 = ((api.ch.qos.logback.classic.joran.action.ConditionalIncludeAction$State) arg2).getUrl();
                    if (arg2 == null) { block = 7; continue; }
                case 3:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Path found [";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.java.net.URL) arg2).$toString();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = "]";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(o0);
                case 4:
                    try {
                        ((api.ch.qos.logback.core.joran.action.IncludeAction) self).processInclude(arg1, arg2);
                    } catch (caught.api.ch.qos.logback.core.joran.spi.JoranException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 8; continue;
                case 6:
                    arg1 = caughtError;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "Failed to process include [";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    arg2 = ((api.java.net.URL) arg2).$toString();
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(arg2, arg1);
                    block = 8; continue;
                case 7:
                    arg1 = "No paths found from includes";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(arg1);
                case 8:
                    return;
            }
        }
    }
}
