package lowered.ch.qos.logback.classic.joran.action;

/** ch.qos.logback.classic.joran.action.ReceiverAction */
public final class ReceiverAction {
    public boolean inError;
    /** Lch/qos/logback/classic/net/ReceiverBase; */
    public Object receiver;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.ch.qos.logback.core.joran.action.Action) self).$init();
        return;
    }

    /** begin(Lch/qos/logback/core/joran/spi/InterpretationContext;Ljava/lang/String;Lorg/xml/sax/Attributes;)V */
    public static void begin(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "class";
                    arg3 = ((api.org.xml.sax.Attributes) arg3).getValue(o0);
                    i0 = api.ch.qos.logback.core.util.OptionHelper.isEmpty(arg3);
                    i1 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o0 = "Missing class name for receiver. Near [";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    arg2 = "] line ";
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    iA1 = ((api.ch.qos.logback.core.joran.action.Action) self).getLineNumber(arg1);
                    ((api.java.lang.StringBuilder) arg3).append(iA1);
                    arg1 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(arg1);
                    ((api.ch.qos.logback.classic.joran.action.ReceiverAction) self).inError = i1;
                    return;
                case 2:
                    try {
                        arg2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) arg2).$init();
                        o0 = "About to instantiate receiver of type [";
                        ((api.java.lang.StringBuilder) arg2).append(o0);
                        ((api.java.lang.StringBuilder) arg2).append(arg3);
                        o0 = "]";
                        ((api.java.lang.StringBuilder) arg2).append(o0);
                        arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(arg2);
                        arg2 = api.ch.qos.logback.classic.net.ReceiverBase.class;
                        o0 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                        arg2 = api.ch.qos.logback.core.util.OptionHelper.instantiateByClassName(arg3, arg2, o0);
                        arg2 = bridge.Runtime.cast(arg2, api.ch.qos.logback.classic.net.ReceiverBase.class);
                        ((api.ch.qos.logback.classic.joran.action.ReceiverAction) self).receiver = arg2;
                        o0 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                        ((api.ch.qos.logback.core.spi.ContextAwareBase) arg2).setContext(o0);
                        arg2 = ((api.ch.qos.logback.classic.joran.action.ReceiverAction) self).receiver;
                        ((api.ch.qos.logback.core.joran.spi.InterpretationContext) arg1).pushObject(arg2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    return;
                case 4:
                    arg1 = caughtError;
                    ((api.ch.qos.logback.classic.joran.action.ReceiverAction) self).inError = i1;
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o0 = "Could not create a receiver of type [";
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
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA2 = ((api.ch.qos.logback.classic.joran.action.ReceiverAction) self).inError;
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg2 = ((api.ch.qos.logback.core.spi.ContextAwareBase) arg1).getContext();
                    o0 = ((api.ch.qos.logback.classic.joran.action.ReceiverAction) self).receiver;
                    ((api.ch.qos.logback.core.Context) arg2).register(o0);
                    arg2 = ((api.ch.qos.logback.classic.joran.action.ReceiverAction) self).receiver;
                    ((api.ch.qos.logback.classic.net.ReceiverBase) arg2).start();
                    arg2 = ((api.ch.qos.logback.core.joran.spi.InterpretationContext) arg1).peekObject();
                    o0 = ((api.ch.qos.logback.classic.joran.action.ReceiverAction) self).receiver;
                    if (arg2 == o0) { block = 4; continue; }
                case 3:
                    arg1 = "The object at the of the stack is not the remote pushed earlier.";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addWarn(arg1);
                    block = 5; continue;
                case 4:
                    ((api.ch.qos.logback.core.joran.spi.InterpretationContext) arg1).popObject();
                case 5:
                    return;
            }
        }
    }
}
