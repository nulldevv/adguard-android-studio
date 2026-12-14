package lowered.ch.qos.logback.classic.joran.action;

/** ch.qos.logback.classic.joran.action.ContextNameAction */
public final class ContextNameAction {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.ch.qos.logback.core.joran.action.Action) self).$init();
        return;
    }

    /** begin(Lch/qos/logback/core/joran/spi/InterpretationContext;Ljava/lang/String;Lorg/xml/sax/Attributes;)V */
    public static void begin(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        return;
    }

    /** body(Lch/qos/logback/core/joran/spi/InterpretationContext;Ljava/lang/String;)V */
    public static void body(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.ch.qos.logback.core.joran.spi.InterpretationContext) arg1).subst(arg2);
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o0 = "Setting logger context name as [";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                    o0 = "]";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(arg2);
                case 1:
                    try {
                        arg2 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                        ((api.ch.qos.logback.core.Context) arg2).setName(arg1);
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg2 = caughtError;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Failed to rename context [";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                    o2 = ((api.ch.qos.logback.core.Context) o2).getName();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = "] as [";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(arg1, arg2);
                case 4:
                    return;
            }
        }
    }

    /** end(Lch/qos/logback/core/joran/spi/InterpretationContext;Ljava/lang/String;)V */
    public static void end(Object self, Object arg1, Object arg2) throws Throwable {
        return;
    }
}
