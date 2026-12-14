package lowered.ch.qos.logback.core.joran.action;

/** ch.qos.logback.core.joran.action.ShutdownHookAction */
public final class ShutdownHookAction {
    /** Lch/qos/logback/core/hook/ShutdownHookBase; */
    public Object hook;
    public boolean inError;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.ch.qos.logback.core.joran.action.Action) self).$init();
        return;
    }

    /** begin(Lch/qos/logback/core/joran/spi/InterpretationContext;Ljava/lang/String;Lorg/xml/sax/Attributes;)V */
    public static void begin(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int iA2 = 0, iA3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA2 = 0;
                    arg2 = null;
                    ((api.ch.qos.logback.core.joran.action.ShutdownHookAction) self).hook = arg2;
                    iA2 = 0;
                    arg2 = null;
                    ((api.ch.qos.logback.core.joran.action.ShutdownHookAction) self).inError = iA2;
                    arg2 = "class";
                    arg2 = ((api.org.xml.sax.Attributes) arg3).getValue(arg2);
                    iA3 = api.ch.qos.logback.core.util.OptionHelper.isEmpty(arg2);
                    o0 = "]";
                    if (iA3 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.ch.qos.logback.core.hook.DefaultShutdownHook.class;
                    arg2 = ((api.java.lang.Class) arg2).getName();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o1 = "Assuming className [";
                    ((api.java.lang.StringBuilder) arg3).append(o1);
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    arg3 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(arg3);
                case 2:
                    try {
                        arg3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) arg3).$init();
                        o1 = "About to instantiate shutdown hook of type [";
                        ((api.java.lang.StringBuilder) arg3).append(o1);
                        ((api.java.lang.StringBuilder) arg3).append(arg2);
                        ((api.java.lang.StringBuilder) arg3).append(o0);
                        arg3 = ((api.java.lang.StringBuilder) arg3).$toString();
                        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(arg3);
                        arg3 = api.ch.qos.logback.core.hook.ShutdownHookBase.class;
                        o0 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                        arg3 = api.ch.qos.logback.core.util.OptionHelper.instantiateByClassName(arg2, arg3, o0);
                        arg3 = bridge.Runtime.cast(arg3, api.ch.qos.logback.core.hook.ShutdownHookBase.class);
                        ((api.ch.qos.logback.core.joran.action.ShutdownHookAction) self).hook = arg3;
                        o0 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                        ((api.ch.qos.logback.core.spi.ContextAwareBase) arg3).setContext(o0);
                        arg3 = ((api.ch.qos.logback.core.joran.action.ShutdownHookAction) self).hook;
                        ((api.ch.qos.logback.core.joran.spi.InterpretationContext) arg1).pushObject(arg3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    return;
                case 4:
                    arg1 = caughtError;
                    iA3 = 1;
                    ((api.ch.qos.logback.core.joran.action.ShutdownHookAction) self).inError = iA3;
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o0 = "Could not create a shutdown hook of type [";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    arg2 = "].";
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(arg2, arg1);
                    arg2 = api.ch.qos.logback.core.joran.spi.ActionException.$allocate();
                    ((api.ch.qos.logback.core.joran.spi.ActionException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** end(Lch/qos/logback/core/joran/spi/InterpretationContext;Ljava/lang/String;)V */
    public static void end(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA2 = ((api.ch.qos.logback.core.joran.action.ShutdownHookAction) self).inError;
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg2 = ((api.ch.qos.logback.core.joran.spi.InterpretationContext) arg1).peekObject();
                    o0 = ((api.ch.qos.logback.core.joran.action.ShutdownHookAction) self).hook;
                    if (arg2 == o0) { block = 4; continue; }
                case 3:
                    arg1 = "The object at the of the stack is not the hook pushed earlier.";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addWarn(arg1);
                    block = 5; continue;
                case 4:
                    ((api.ch.qos.logback.core.joran.spi.InterpretationContext) arg1).popObject();
                    arg1 = api.java.lang.Thread.$allocate();
                    arg2 = ((api.ch.qos.logback.core.joran.action.ShutdownHookAction) self).hook;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Logback shutdown hook [";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                    o1 = ((api.ch.qos.logback.core.Context) o1).getName();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = "]";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.Thread) arg1).$init$2(arg2, o0);
                    arg2 = "Registering shutdown hook with JVM runtime";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(arg2);
                    arg2 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                    o0 = "SHUTDOWN_HOOK";
                    ((api.ch.qos.logback.core.Context) arg2).putObject(o0, arg1);
                    arg2 = api.java.lang.Runtime.getRuntime();
                    ((api.java.lang.Runtime) arg2).addShutdownHook(arg1);
                case 5:
                    return;
            }
        }
    }
}
