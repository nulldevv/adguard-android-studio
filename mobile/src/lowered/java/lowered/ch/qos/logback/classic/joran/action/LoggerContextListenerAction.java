package lowered.ch.qos.logback.classic.joran.action;

/** ch.qos.logback.classic.joran.action.LoggerContextListenerAction */
public final class LoggerContextListenerAction {
    public boolean inError;
    /** Lch/qos/logback/classic/spi/LoggerContextListener; */
    public Object lcl;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.ch.qos.logback.core.joran.action.Action) self).$init();
        i0 = 0;
        o0 = null;
        ((api.ch.qos.logback.classic.joran.action.LoggerContextListenerAction) self).inError = i0;
        return;
    }

    /** begin(Lch/qos/logback/core/joran/spi/InterpretationContext;Ljava/lang/String;Lorg/xml/sax/Attributes;)V */
    public static void begin(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA2 = 0, iA3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA2 = 0;
                    arg2 = null;
                    ((api.ch.qos.logback.classic.joran.action.LoggerContextListenerAction) self).inError = iA2;
                    arg2 = "class";
                    arg2 = ((api.org.xml.sax.Attributes) arg3).getValue(arg2);
                    iA3 = api.ch.qos.logback.core.util.OptionHelper.isEmpty(arg2);
                    i0 = 1;
                    if (iA3 == 0) { block = 2; continue; }
                case 1:
                    arg1 = "Mandatory \"class\" attribute not set for <loggerContextListener> element";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(arg1);
                    ((api.ch.qos.logback.classic.joran.action.LoggerContextListenerAction) self).inError = i0;
                    return;
                case 2:
                    try {
                        arg3 = api.ch.qos.logback.classic.spi.LoggerContextListener.class;
                        o1 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                        arg3 = api.ch.qos.logback.core.util.OptionHelper.instantiateByClassName(arg2, arg3, o1);
                        arg3 = bridge.Runtime.cast(arg3, api.ch.qos.logback.classic.spi.LoggerContextListener.class);
                        ((api.ch.qos.logback.classic.joran.action.LoggerContextListenerAction) self).lcl = arg3;
                        i1 = (arg3 instanceof api.ch.qos.logback.core.spi.ContextAware ? 1 : 0);
                        if (i1 == 0) { block = 5; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        arg3 = bridge.Runtime.cast(arg3, api.ch.qos.logback.core.spi.ContextAware.class);
                        o1 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                        ((api.ch.qos.logback.core.spi.ContextAware) arg3).setContext(o1);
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
                        arg3 = ((api.ch.qos.logback.classic.joran.action.LoggerContextListenerAction) self).lcl;
                        ((api.ch.qos.logback.core.joran.spi.InterpretationContext) arg1).pushObject(arg3);
                        arg1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) arg1).$init();
                        arg3 = "Adding LoggerContextListener of type [";
                        ((api.java.lang.StringBuilder) arg1).append(arg3);
                        ((api.java.lang.StringBuilder) arg1).append(arg2);
                        arg3 = "] to the object stack";
                        ((api.java.lang.StringBuilder) arg1).append(arg3);
                        arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(arg1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    block = 8; continue;
                case 7:
                    ((api.ch.qos.logback.classic.joran.action.LoggerContextListenerAction) self).inError = i0;
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o0 = "Could not create LoggerContextListener of type ";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    arg2 = "].";
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(arg2, arg1);
                case 8:
                    return;
            }
        }
    }

    /** end(Lch/qos/logback/core/joran/spi/InterpretationContext;Ljava/lang/String;)V */
    public static void end(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA2 = ((api.ch.qos.logback.classic.joran.action.LoggerContextListenerAction) self).inError;
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg2 = ((api.ch.qos.logback.core.joran.spi.InterpretationContext) arg1).peekObject();
                    o0 = ((api.ch.qos.logback.classic.joran.action.LoggerContextListenerAction) self).lcl;
                    if (arg2 == o0) { block = 4; continue; }
                case 3:
                    arg1 = "The object on the top the of the stack is not the LoggerContextListener pushed earlier.";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addWarn(arg1);
                    block = 7; continue;
                case 4:
                    iA2 = (o0 instanceof api.ch.qos.logback.core.spi.LifeCycle ? 1 : 0);
                    if (iA2 == 0) { block = 6; continue; }
                case 5:
                    o0 = bridge.Runtime.cast(o0, api.ch.qos.logback.core.spi.LifeCycle.class);
                    ((api.ch.qos.logback.core.spi.LifeCycle) o0).start();
                    arg2 = "Starting LoggerContextListener";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(arg2);
                case 6:
                    arg2 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                    arg2 = bridge.Runtime.cast(arg2, api.ch.qos.logback.classic.LoggerContext.class);
                    o0 = ((api.ch.qos.logback.classic.joran.action.LoggerContextListenerAction) self).lcl;
                    ((api.ch.qos.logback.classic.LoggerContext) arg2).addListener(o0);
                    ((api.ch.qos.logback.core.joran.spi.InterpretationContext) arg1).popObject();
                case 7:
                    return;
            }
        }
    }
}
