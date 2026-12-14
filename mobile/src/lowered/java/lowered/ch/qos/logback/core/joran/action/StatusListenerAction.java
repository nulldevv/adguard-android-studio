package lowered.ch.qos.logback.core.joran.action;

/** ch.qos.logback.core.joran.action.StatusListenerAction */
public final class StatusListenerAction {
    /** Ljava/lang/Boolean; */
    public Object effectivelyAdded;
    public boolean inError;
    /** Lch/qos/logback/core/status/StatusListener; */
    public Object statusListener;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.ch.qos.logback.core.joran.action.Action) self).$init();
        i0 = 0;
        o0 = null;
        ((api.ch.qos.logback.core.joran.action.StatusListenerAction) self).inError = i0;
        i0 = 0;
        o0 = null;
        ((api.ch.qos.logback.core.joran.action.StatusListenerAction) self).effectivelyAdded = o0;
        ((api.ch.qos.logback.core.joran.action.StatusListenerAction) self).statusListener = o0;
        return;
    }

    /** isEffectivelyAdded()Z */
    public static int isEffectivelyAdded(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.joran.action.StatusListenerAction) self).effectivelyAdded;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 2:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    return i0;
            }
        }
    }

    /** begin(Lch/qos/logback/core/joran/spi/InterpretationContext;Ljava/lang/String;Lorg/xml/sax/Attributes;)V */
    public static void begin(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.ch.qos.logback.core.joran.action.StatusListenerAction) self).inError = i0;
                    i0 = 0;
                    o0 = null;
                    ((api.ch.qos.logback.core.joran.action.StatusListenerAction) self).effectivelyAdded = o0;
                    o0 = "class";
                    arg3 = ((api.org.xml.sax.Attributes) arg3).getValue(o0);
                    i0 = api.ch.qos.logback.core.util.OptionHelper.isEmpty(arg3);
                    i1 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o0 = "Missing class name for statusListener. Near [";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    arg2 = "] line ";
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    iA1 = ((api.ch.qos.logback.core.joran.action.Action) self).getLineNumber(arg1);
                    ((api.java.lang.StringBuilder) arg3).append(iA1);
                    arg1 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(arg1);
                    ((api.ch.qos.logback.core.joran.action.StatusListenerAction) self).inError = i1;
                    return;
                case 2:
                    try {
                        arg2 = api.ch.qos.logback.core.status.StatusListener.class;
                        o0 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                        arg2 = api.ch.qos.logback.core.util.OptionHelper.instantiateByClassName(arg3, arg2, o0);
                        arg2 = bridge.Runtime.cast(arg2, api.ch.qos.logback.core.status.StatusListener.class);
                        ((api.ch.qos.logback.core.joran.action.StatusListenerAction) self).statusListener = arg2;
                        arg2 = ((api.ch.qos.logback.core.spi.ContextAwareBase) arg1).getContext();
                        arg2 = ((api.ch.qos.logback.core.Context) arg2).getStatusManager();
                        o0 = ((api.ch.qos.logback.core.joran.action.StatusListenerAction) self).statusListener;
                        iA2 = ((api.ch.qos.logback.core.status.StatusManager) arg2).add$2(o0);
                        arg2 = api.java.lang.Boolean.valueOf(iA2);
                        ((api.ch.qos.logback.core.joran.action.StatusListenerAction) self).effectivelyAdded = arg2;
                        arg2 = ((api.ch.qos.logback.core.joran.action.StatusListenerAction) self).statusListener;
                        i0 = (arg2 instanceof api.ch.qos.logback.core.spi.ContextAware ? 1 : 0);
                        if (i0 == 0) { block = 5; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        arg2 = bridge.Runtime.cast(arg2, api.ch.qos.logback.core.spi.ContextAware.class);
                        o0 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                        ((api.ch.qos.logback.core.spi.ContextAware) arg2).setContext(o0);
                        block = 5; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        arg1 = caughtError;
                        block = 7; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        arg2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) arg2).$init();
                        o0 = "Added status listener of type [";
                        ((api.java.lang.StringBuilder) arg2).append(o0);
                        ((api.java.lang.StringBuilder) arg2).append(arg3);
                        o0 = "]";
                        ((api.java.lang.StringBuilder) arg2).append(o0);
                        arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(arg2);
                        arg2 = ((api.ch.qos.logback.core.joran.action.StatusListenerAction) self).statusListener;
                        ((api.ch.qos.logback.core.joran.spi.InterpretationContext) arg1).pushObject(arg2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    return;
                case 7:
                    ((api.ch.qos.logback.core.joran.action.StatusListenerAction) self).inError = i1;
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o0 = "Could not create an StatusListener of type [";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    arg3 = "].";
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(arg2, arg1);
                    arg2 = api.ch.qos.logback.core.joran.spi.ActionException.$allocate();
                    ((api.ch.qos.logback.core.joran.spi.ActionException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** end(Lch/qos/logback/core/joran/spi/InterpretationContext;Ljava/lang/String;)V */
    public static void end(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA2 = ((api.ch.qos.logback.core.joran.action.StatusListenerAction) self).inError;
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    iA2 = ((api.ch.qos.logback.core.joran.action.StatusListenerAction) self).isEffectivelyAdded();
                    if (iA2 == 0) { block = 5; continue; }
                case 3:
                    arg2 = ((api.ch.qos.logback.core.joran.action.StatusListenerAction) self).statusListener;
                    i0 = (arg2 instanceof api.ch.qos.logback.core.spi.LifeCycle ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    arg2 = bridge.Runtime.cast(arg2, api.ch.qos.logback.core.spi.LifeCycle.class);
                    ((api.ch.qos.logback.core.spi.LifeCycle) arg2).start();
                case 5:
                    arg2 = ((api.ch.qos.logback.core.joran.spi.InterpretationContext) arg1).peekObject();
                    o0 = ((api.ch.qos.logback.core.joran.action.StatusListenerAction) self).statusListener;
                    if (arg2 == o0) { block = 7; continue; }
                case 6:
                    arg1 = "The object at the of the stack is not the statusListener pushed earlier.";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addWarn(arg1);
                    block = 8; continue;
                case 7:
                    ((api.ch.qos.logback.core.joran.spi.InterpretationContext) arg1).popObject();
                case 8:
                    return;
            }
        }
    }

    /** finish(Lch/qos/logback/core/joran/spi/InterpretationContext;)V */
    public static void finish(Object self, Object arg1) throws Throwable {
        return;
    }
}
