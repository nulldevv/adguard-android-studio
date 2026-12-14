package lowered.ch.qos.logback.core.joran.action;

/** ch.qos.logback.core.joran.action.ParamAction */
public final class ParamAction {
    public static String NO_NAME;
    public static String NO_VALUE;
    public boolean inError;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.ch.qos.logback.core.joran.action.Action) self).$init();
        i0 = 0;
        o0 = null;
        ((api.ch.qos.logback.core.joran.action.ParamAction) self).inError = i0;
        return;
    }

    /** begin(Lch/qos/logback/core/joran/spi/InterpretationContext;Ljava/lang/String;Lorg/xml/sax/Attributes;)V */
    public static void begin(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = "name";
                    arg2 = ((api.org.xml.sax.Attributes) arg3).getValue(arg2);
                    o0 = "value";
                    arg3 = ((api.org.xml.sax.Attributes) arg3).getValue(o0);
                    i0 = 1;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    ((api.ch.qos.logback.core.joran.action.ParamAction) self).inError = i0;
                    arg1 = api.ch.qos.logback.core.joran.action.ParamAction.NO_NAME;
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(arg1);
                    return;
                case 2:
                    if (arg3 != null) { block = 4; continue; }
                case 3:
                    ((api.ch.qos.logback.core.joran.action.ParamAction) self).inError = i0;
                    arg1 = api.ch.qos.logback.core.joran.action.ParamAction.NO_VALUE;
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(arg1);
                    return;
                case 4:
                    arg3 = ((api.java.lang.String) arg3).trim();
                    o0 = ((api.ch.qos.logback.core.joran.spi.InterpretationContext) arg1).peekObject();
                    o1 = api.ch.qos.logback.core.joran.util.PropertySetter.$allocate();
                    ((api.ch.qos.logback.core.joran.util.PropertySetter) o1).$init(o0);
                    o0 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) o1).setContext(o0);
                    arg3 = ((api.ch.qos.logback.core.joran.spi.InterpretationContext) arg1).subst(arg3);
                    arg1 = ((api.ch.qos.logback.core.joran.spi.InterpretationContext) arg1).subst(arg2);
                    ((api.ch.qos.logback.core.joran.util.PropertySetter) o1).setProperty(arg1, arg3);
                    return;
            }
        }
    }

    /** end(Lch/qos/logback/core/joran/spi/InterpretationContext;Ljava/lang/String;)V */
    public static void end(Object self, Object arg1, Object arg2) throws Throwable {
        return;
    }

    /** finish(Lch/qos/logback/core/joran/spi/InterpretationContext;)V */
    public static void finish(Object self, Object arg1) throws Throwable {
        return;
    }
}
