package lowered.ch.qos.logback.core.joran.action;

/** ch.qos.logback.core.joran.action.AppenderAction */
public final class AppenderAction {
    /** Lch/qos/logback/core/Appender; */
    public Object appender;
    public boolean inError;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.ch.qos.logback.core.joran.action.Action) self).$init();
        i0 = 0;
        o0 = null;
        ((api.ch.qos.logback.core.joran.action.AppenderAction) self).inError = i0;
        return;
    }

    /** warnDeprecated(Ljava/lang/String;)V */
    public static void warnDeprecated(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "ch.qos.logback.core.ConsoleAppender";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = "ConsoleAppender is deprecated for LogcatAppender";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addWarn(arg1);
                case 2:
                    return;
            }
        }
    }

    /** begin(Lch/qos/logback/core/joran/spi/InterpretationContext;Ljava/lang/String;Lorg/xml/sax/Attributes;)V */
    public static void begin(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0, i4 = 0, iA1 = 0, iA3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "].";
                    o1 = "]";
                    i2 = 0;
                    o2 = null;
                    ((api.ch.qos.logback.core.joran.action.AppenderAction) self).appender = o2;
                    i2 = 0;
                    o2 = null;
                    ((api.ch.qos.logback.core.joran.action.AppenderAction) self).inError = i2;
                    o2 = "class";
                    o2 = ((api.org.xml.sax.Attributes) arg3).getValue(o2);
                    i3 = api.ch.qos.logback.core.util.OptionHelper.isEmpty(o2);
                    i4 = 1;
                    if (i3 == 0) { block = 2; continue; }
                case 1:
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o0 = "Missing class name for appender. Near [";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    arg2 = "] line ";
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    iA1 = ((api.ch.qos.logback.core.joran.action.Action) self).getLineNumber(arg1);
                    ((api.java.lang.StringBuilder) arg3).append(iA1);
                    arg1 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(arg1);
                    ((api.ch.qos.logback.core.joran.action.AppenderAction) self).inError = i4;
                    return;
                case 2:
                    try {
                        arg2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) arg2).$init();
                        o3 = "About to instantiate appender of type [";
                        ((api.java.lang.StringBuilder) arg2).append(o3);
                        ((api.java.lang.StringBuilder) arg2).append(o2);
                        ((api.java.lang.StringBuilder) arg2).append(o1);
                        arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(arg2);
                        ((api.ch.qos.logback.core.joran.action.AppenderAction) self).warnDeprecated(o2);
                        arg2 = api.ch.qos.logback.core.Appender.class;
                        o3 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                        arg2 = api.ch.qos.logback.core.util.OptionHelper.instantiateByClassName(o2, arg2, o3);
                        arg2 = bridge.Runtime.cast(arg2, api.ch.qos.logback.core.Appender.class);
                        ((api.ch.qos.logback.core.joran.action.AppenderAction) self).appender = arg2;
                        o3 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                        ((api.ch.qos.logback.core.spi.ContextAware) arg2).setContext(o3);
                        arg2 = "name";
                        arg2 = ((api.org.xml.sax.Attributes) arg3).getValue(arg2);
                        arg2 = ((api.ch.qos.logback.core.joran.spi.InterpretationContext) arg1).subst(arg2);
                        iA3 = api.ch.qos.logback.core.util.OptionHelper.isEmpty(arg2);
                        if (iA3 == 0) { block = 5; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        arg3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) arg3).$init();
                        o1 = "No appender name given for appender of type ";
                        ((api.java.lang.StringBuilder) arg3).append(o1);
                        ((api.java.lang.StringBuilder) arg3).append(o2);
                        ((api.java.lang.StringBuilder) arg3).append(o0);
                        arg3 = ((api.java.lang.StringBuilder) arg3).$toString();
                        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addWarn(arg3);
                        block = 6; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        arg1 = caughtError;
                        block = 8; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        arg3 = ((api.ch.qos.logback.core.joran.action.AppenderAction) self).appender;
                        ((api.ch.qos.logback.core.Appender) arg3).setName(arg2);
                        arg3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) arg3).$init();
                        o3 = "Naming appender as [";
                        ((api.java.lang.StringBuilder) arg3).append(o3);
                        ((api.java.lang.StringBuilder) arg3).append(arg2);
                        ((api.java.lang.StringBuilder) arg3).append(o1);
                        arg3 = ((api.java.lang.StringBuilder) arg3).$toString();
                        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(arg3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        arg3 = ((api.ch.qos.logback.core.joran.spi.InterpretationContext) arg1).getObjectMap();
                        o1 = "APPENDER_BAG";
                        arg3 = ((api.java.util.Map) arg3).get(o1);
                        arg3 = bridge.Runtime.cast(arg3, api.java.util.HashMap.class);
                        o1 = ((api.ch.qos.logback.core.joran.action.AppenderAction) self).appender;
                        ((api.java.util.HashMap) arg3).put(arg2, o1);
                        arg2 = ((api.ch.qos.logback.core.joran.action.AppenderAction) self).appender;
                        ((api.ch.qos.logback.core.joran.spi.InterpretationContext) arg1).pushObject(arg2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    return;
                case 8:
                    ((api.ch.qos.logback.core.joran.action.AppenderAction) self).inError = i4;
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    arg3 = "Could not create an Appender of type [";
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    ((api.java.lang.StringBuilder) arg2).append(o2);
                    ((api.java.lang.StringBuilder) arg2).append(o0);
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
                    iA2 = ((api.ch.qos.logback.core.joran.action.AppenderAction) self).inError;
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg2 = ((api.ch.qos.logback.core.joran.action.AppenderAction) self).appender;
                    i0 = (arg2 instanceof api.ch.qos.logback.core.spi.LifeCycle ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    ((api.ch.qos.logback.core.spi.LifeCycle) arg2).start();
                case 4:
                    arg2 = ((api.ch.qos.logback.core.joran.spi.InterpretationContext) arg1).peekObject();
                    o0 = ((api.ch.qos.logback.core.joran.action.AppenderAction) self).appender;
                    if (arg2 == o0) { block = 6; continue; }
                case 5:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    arg2 = "The object at the of the stack is not the appender named [";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg2 = ((api.ch.qos.logback.core.joran.action.AppenderAction) self).appender;
                    arg2 = ((api.ch.qos.logback.core.Appender) arg2).getName();
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg2 = "] pushed earlier.";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addWarn(arg1);
                    block = 7; continue;
                case 6:
                    ((api.ch.qos.logback.core.joran.spi.InterpretationContext) arg1).popObject();
                case 7:
                    return;
            }
        }
    }
}
