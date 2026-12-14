package lowered.ch.qos.logback.classic.joran.action;

/** ch.qos.logback.classic.joran.action.LoggerAction */
public final class LoggerAction {
    public static final String LEVEL_ATTRIBUTE = "level";
    public boolean inError;
    /** Lch/qos/logback/classic/Logger; */
    public Object logger;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.ch.qos.logback.core.joran.action.Action) self).$init();
        i0 = 0;
        o0 = null;
        ((api.ch.qos.logback.classic.joran.action.LoggerAction) self).inError = i0;
        return;
    }

    /** begin(Lch/qos/logback/core/joran/spi/InterpretationContext;Ljava/lang/String;Lorg/xml/sax/Attributes;)V */
    public static void begin(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.ch.qos.logback.classic.joran.action.LoggerAction) self).inError = i0;
                    i0 = 0;
                    o0 = null;
                    ((api.ch.qos.logback.classic.joran.action.LoggerAction) self).logger = o0;
                    o1 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                    o1 = bridge.Runtime.cast(o1, api.ch.qos.logback.classic.LoggerContext.class);
                    o2 = "name";
                    o2 = ((api.org.xml.sax.Attributes) arg3).getValue(o2);
                    o2 = ((api.ch.qos.logback.core.joran.spi.InterpretationContext) arg1).subst(o2);
                    i3 = api.ch.qos.logback.core.util.OptionHelper.isEmpty(o2);
                    if (i3 == 0) { block = 2; continue; }
                case 1:
                    iA3 = 1;
                    ((api.ch.qos.logback.classic.joran.action.LoggerAction) self).inError = iA3;
                    arg1 = ((api.ch.qos.logback.core.joran.action.Action) self).getLineColStr(arg1);
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o0 = "No \'name\' attribute in element ";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    arg2 = ", around ";
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(arg1);
                    return;
                case 2:
                    arg2 = ((api.ch.qos.logback.classic.LoggerContext) o1).getLogger(o2);
                    ((api.ch.qos.logback.classic.joran.action.LoggerAction) self).logger = arg2;
                    arg2 = "level";
                    arg2 = ((api.org.xml.sax.Attributes) arg3).getValue(arg2);
                    arg2 = ((api.ch.qos.logback.core.joran.spi.InterpretationContext) arg1).subst(arg2);
                    i1 = api.ch.qos.logback.core.util.OptionHelper.isEmpty(arg2);
                    o3 = "] to ";
                    if (i1 != 0) { block = 8; continue; }
                case 3:
                    o1 = "INHERITED";
                    i1 = ((api.java.lang.String) o1).equalsIgnoreCase(arg2);
                    o4 = "Setting level of logger [";
                    if (i1 != 0) { block = 7; continue; }
                case 4:
                    o1 = "NULL";
                    i1 = ((api.java.lang.String) o1).equalsIgnoreCase(arg2);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    arg2 = api.ch.qos.logback.classic.Level.toLevel(arg2);
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(o4);
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    ((api.java.lang.StringBuilder) o0).append$2(arg2);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(o0);
                    o0 = ((api.ch.qos.logback.classic.joran.action.LoggerAction) self).logger;
                    ((api.ch.qos.logback.classic.Logger) o0).setLevel(arg2);
                    block = 8; continue;
                case 7:
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    ((api.java.lang.StringBuilder) arg2).append(o4);
                    ((api.java.lang.StringBuilder) arg2).append(o2);
                    o1 = "] to null, i.e. INHERITED";
                    ((api.java.lang.StringBuilder) arg2).append(o1);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(arg2);
                    arg2 = ((api.ch.qos.logback.classic.joran.action.LoggerAction) self).logger;
                    ((api.ch.qos.logback.classic.Logger) arg2).setLevel(o0);
                case 8:
                    arg2 = "additivity";
                    arg2 = ((api.org.xml.sax.Attributes) arg3).getValue(arg2);
                    arg2 = ((api.ch.qos.logback.core.joran.spi.InterpretationContext) arg1).subst(arg2);
                    iA3 = api.ch.qos.logback.core.util.OptionHelper.isEmpty(arg2);
                    if (iA3 != 0) { block = 10; continue; }
                case 9:
                    arg2 = api.java.lang.Boolean.valueOf(arg2);
                    iA2 = ((api.java.lang.Boolean) arg2).booleanValue();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o0 = "Setting additivity of logger [";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    ((api.java.lang.StringBuilder) arg3).append(o2);
                    ((api.java.lang.StringBuilder) arg3).append(o3);
                    ((api.java.lang.StringBuilder) arg3).append$2(iA2);
                    arg3 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(arg3);
                    arg3 = ((api.ch.qos.logback.classic.joran.action.LoggerAction) self).logger;
                    ((api.ch.qos.logback.classic.Logger) arg3).setAdditive(iA2);
                case 10:
                    arg2 = ((api.ch.qos.logback.classic.joran.action.LoggerAction) self).logger;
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
                    iA2 = ((api.ch.qos.logback.classic.joran.action.LoggerAction) self).inError;
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg2 = ((api.ch.qos.logback.core.joran.spi.InterpretationContext) arg1).peekObject();
                    o0 = ((api.ch.qos.logback.classic.joran.action.LoggerAction) self).logger;
                    if (arg2 == o0) { block = 4; continue; }
                case 3:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "The object on the top the of the stack is not ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    o0 = ((api.ch.qos.logback.classic.joran.action.LoggerAction) self).logger;
                    ((api.java.lang.StringBuilder) arg1).append$2(o0);
                    o0 = " pushed earlier";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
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
