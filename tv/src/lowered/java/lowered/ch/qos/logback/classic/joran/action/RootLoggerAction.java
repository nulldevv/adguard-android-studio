package lowered.ch.qos.logback.classic.joran.action;

/** ch.qos.logback.classic.joran.action.RootLoggerAction */
public final class RootLoggerAction {
    public boolean inError;
    /** Lch/qos/logback/classic/Logger; */
    public Object root;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.ch.qos.logback.core.joran.action.Action) self).$init();
        i0 = 0;
        o0 = null;
        ((api.ch.qos.logback.classic.joran.action.RootLoggerAction) self).inError = i0;
        return;
    }

    /** begin(Lch/qos/logback/core/joran/spi/InterpretationContext;Ljava/lang/String;Lorg/xml/sax/Attributes;)V */
    public static void begin(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA2 = 0;
                    arg2 = null;
                    ((api.ch.qos.logback.classic.joran.action.RootLoggerAction) self).inError = iA2;
                    arg2 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                    arg2 = bridge.Runtime.cast(arg2, api.ch.qos.logback.classic.LoggerContext.class);
                    o0 = "ROOT";
                    arg2 = ((api.ch.qos.logback.classic.LoggerContext) arg2).getLogger(o0);
                    ((api.ch.qos.logback.classic.joran.action.RootLoggerAction) self).root = arg2;
                    arg2 = "level";
                    arg2 = ((api.org.xml.sax.Attributes) arg3).getValue(arg2);
                    arg2 = ((api.ch.qos.logback.core.joran.spi.InterpretationContext) arg1).subst(arg2);
                    iA3 = api.ch.qos.logback.core.util.OptionHelper.isEmpty(arg2);
                    if (iA3 != 0) { block = 2; continue; }
                case 1:
                    arg2 = api.ch.qos.logback.classic.Level.toLevel(arg2);
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o0 = "Setting level of ROOT logger to ";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    ((api.java.lang.StringBuilder) arg3).append$2(arg2);
                    arg3 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(arg3);
                    arg3 = ((api.ch.qos.logback.classic.joran.action.RootLoggerAction) self).root;
                    ((api.ch.qos.logback.classic.Logger) arg3).setLevel(arg2);
                case 2:
                    arg2 = ((api.ch.qos.logback.classic.joran.action.RootLoggerAction) self).root;
                    ((api.ch.qos.logback.core.joran.spi.InterpretationContext) arg1).pushObject(arg2);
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
                    iA2 = ((api.ch.qos.logback.classic.joran.action.RootLoggerAction) self).inError;
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg2 = ((api.ch.qos.logback.core.joran.spi.InterpretationContext) arg1).peekObject();
                    o0 = ((api.ch.qos.logback.classic.joran.action.RootLoggerAction) self).root;
                    if (arg2 == o0) { block = 4; continue; }
                case 3:
                    arg1 = "The object on the top the of the stack is not the root logger";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addWarn(arg1);
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "It is: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addWarn(arg1);
                    block = 5; continue;
                case 4:
                    ((api.ch.qos.logback.core.joran.spi.InterpretationContext) arg1).popObject();
                case 5:
                    return;
            }
        }
    }

    /** finish(Lch/qos/logback/core/joran/spi/InterpretationContext;)V */
    public static void finish(Object self, Object arg1) throws Throwable {
        return;
    }
}
