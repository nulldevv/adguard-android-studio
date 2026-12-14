package lowered.ch.qos.logback.core.joran.action;

/** ch.qos.logback.core.joran.action.IncludeAction */
public final class IncludeAction {
    public static final String CONFIG_TAG = "configuration";
    public static final String INCLUDED_TAG = "included";
    public int eventOffset;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        ((api.ch.qos.logback.core.joran.action.AbstractIncludeAction) self).$init();
        i0 = 2;
        ((api.ch.qos.logback.core.joran.action.IncludeAction) self).eventOffset = i0;
        return;
    }

    /** getEventName(Lch/qos/logback/core/joran/event/SaxEvent;)Ljava/lang/String; */
    public static Object getEventName(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.joran.event.SaxEvent) arg1).qName;
                    i0 = ((api.java.lang.String) o0).length();
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.ch.qos.logback.core.joran.event.SaxEvent) arg1).qName;
                    block = 3; continue;
                case 2:
                    arg1 = ((api.ch.qos.logback.core.joran.event.SaxEvent) arg1).localName;
                case 3:
                    return arg1;
            }
        }
    }

    /** openURL(Ljava/net/URL;)Ljava/io/InputStream; */
    public static Object openURL(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = ((api.java.net.URL) arg1).openStream();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    o0 = caughtError;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Failed to open [";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    arg1 = ((api.java.net.URL) arg1).$toString();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = "]";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.ch.qos.logback.core.joran.action.AbstractIncludeAction) self).optionalWarning(arg1, o0);
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** trimHeadAndTail(Lch/qos/logback/core/joran/event/SaxEventRecorder;)V */
    public static void trimHeadAndTail(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.ch.qos.logback.core.joran.event.SaxEventRecorder) arg1).getSaxEventList();
                    i0 = ((api.java.util.List) arg1).size();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 0;
                    o0 = null;
                    o1 = ((api.java.util.List) arg1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.ch.qos.logback.core.joran.event.SaxEvent.class);
                    o2 = "configuration";
                    o3 = "included";
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.ch.qos.logback.core.joran.action.IncludeAction) self).getEventName(o1);
                    i4 = ((api.java.lang.String) o3).equalsIgnoreCase(o1);
                    i1 = ((api.java.lang.String) o2).equalsIgnoreCase(o1);
                    block = 5; continue;
                case 4:
                    i1 = i0;
                    i4 = i1;
                case 5:
                    if (i4 != 0) { block = 7; continue; }
                case 6:
                    if (i1 == 0) { block = 15; continue; }
                case 7:
                    ((api.java.util.List) arg1).remove(i0);
                    i0 = ((api.java.util.List) arg1).size();
                    if (i0 != 0) { block = 9; continue; }
                case 8:
                    return;
                case 9:
                    i0 = i0 + -1;
                    o5 = ((api.java.util.List) arg1).get(i0);
                    o5 = bridge.Runtime.cast(o5, api.ch.qos.logback.core.joran.event.SaxEvent.class);
                    if (o5 == null) { block = 15; continue; }
                case 10:
                    o5 = ((api.ch.qos.logback.core.joran.action.IncludeAction) self).getEventName(o5);
                    if (i4 == 0) { block = 12; continue; }
                case 11:
                    i3 = ((api.java.lang.String) o3).equalsIgnoreCase(o5);
                    if (i3 != 0) { block = 14; continue; }
                case 12:
                    if (i1 == 0) { block = 15; continue; }
                case 13:
                    i1 = ((api.java.lang.String) o2).equalsIgnoreCase(o5);
                    if (i1 == 0) { block = 15; continue; }
                case 14:
                    ((api.java.util.List) arg1).remove(i0);
                case 15:
                    return;
            }
        }
    }

    /** createRecorder(Ljava/io/InputStream;Ljava/net/URL;)Lch/qos/logback/core/joran/event/SaxEventRecorder; */
    public static Object createRecorder(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = api.ch.qos.logback.core.joran.event.SaxEventRecorder.$allocate();
        arg2 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).getContext();
        ((api.ch.qos.logback.core.joran.event.SaxEventRecorder) arg1).$init(arg2);
        return arg1;
    }

    /** processInclude(Lch/qos/logback/core/joran/spi/InterpretationContext;Ljava/net/URL;)V */
    public static void processInclude(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.joran.action.IncludeAction) self).openURL(arg2);
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    try {
                        o1 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).getContext();
                        api.ch.qos.logback.core.joran.util.ConfigurationWatchListUtil.addToWatchList(o1, arg2);
                        o1 = ((api.ch.qos.logback.core.joran.action.IncludeAction) self).createRecorder(o0, arg2);
                        o2 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).getContext();
                        ((api.ch.qos.logback.core.joran.event.SaxEventRecorder) o1).setContext(o2);
                        ((api.ch.qos.logback.core.joran.event.SaxEventRecorder) o1).recordEvents$2(o0);
                        ((api.ch.qos.logback.core.joran.action.IncludeAction) self).trimHeadAndTail(o1);
                        arg1 = ((api.ch.qos.logback.core.joran.spi.InterpretationContext) arg1).getJoranInterpreter();
                        arg1 = ((api.ch.qos.logback.core.joran.spi.Interpreter) arg1).getEventPlayer();
                        o1 = ((api.ch.qos.logback.core.joran.event.SaxEventRecorder) o1).getSaxEventList();
                        i2 = ((api.ch.qos.logback.core.joran.action.IncludeAction) self).eventOffset;
                        ((api.ch.qos.logback.core.joran.spi.EventPlayer) arg1).addEventsDynamically(o1, i2);
                    } catch (caught.api.ch.qos.logback.core.joran.spi.JoranException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 6; continue;
                case 3:
                    arg1 = caughtError;
                    block = 7; continue;
                case 4:
                    arg1 = caughtError;
                case 5:
                    try {
                        o1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o1).$init();
                        o2 = "Failed processing [";
                        ((api.java.lang.StringBuilder) o1).append(o2);
                        arg2 = ((api.java.net.URL) arg2).$toString();
                        ((api.java.lang.StringBuilder) o1).append(arg2);
                        arg2 = "]";
                        ((api.java.lang.StringBuilder) o1).append(arg2);
                        arg2 = ((api.java.lang.StringBuilder) o1).$toString();
                        ((api.ch.qos.logback.core.joran.action.AbstractIncludeAction) self).optionalWarning(arg2, arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    ((api.ch.qos.logback.core.joran.action.AbstractIncludeAction) self).close(o0);
                    block = 8; continue;
                case 7:
                    ((api.ch.qos.logback.core.joran.action.AbstractIncludeAction) self).close(o0);
                    throw (Throwable) arg1;
                case 8:
                    return;
            }
        }
    }

    /** setEventOffset(I)V */
    public static void setEventOffset(Object self, int arg1) throws Throwable {
        ((api.ch.qos.logback.core.joran.action.IncludeAction) self).eventOffset = arg1;
        return;
    }
}
