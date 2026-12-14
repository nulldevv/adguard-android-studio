package lowered.ch.qos.logback.classic.joran.action;

/** ch.qos.logback.classic.joran.action.LevelAction */
public final class LevelAction {
    public boolean inError;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.ch.qos.logback.core.joran.action.Action) self).$init();
        i0 = 0;
        o0 = null;
        ((api.ch.qos.logback.classic.joran.action.LevelAction) self).inError = i0;
        return;
    }

    /** begin(Lch/qos/logback/core/joran/spi/InterpretationContext;Ljava/lang/String;Lorg/xml/sax/Attributes;)V */
    public static void begin(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.ch.qos.logback.core.joran.spi.InterpretationContext) arg1).peekObject();
                    i0 = (arg2 instanceof api.ch.qos.logback.classic.Logger ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    ((api.ch.qos.logback.classic.joran.action.LevelAction) self).inError = iA1;
                    arg1 = "For element <level>, could not find a logger at the top of execution stack.";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(arg1);
                    return;
                case 2:
                    arg2 = bridge.Runtime.cast(arg2, api.ch.qos.logback.classic.Logger.class);
                    o0 = ((api.ch.qos.logback.classic.Logger) arg2).getName();
                    o1 = "value";
                    arg3 = ((api.org.xml.sax.Attributes) arg3).getValue(o1);
                    arg1 = ((api.ch.qos.logback.core.joran.spi.InterpretationContext) arg1).subst(arg3);
                    arg3 = "INHERITED";
                    iA3 = ((api.java.lang.String) arg3).equalsIgnoreCase(arg1);
                    if (iA3 != 0) { block = 7; continue; }
                case 3:
                    arg3 = "NULL";
                    iA3 = ((api.java.lang.String) arg3).equalsIgnoreCase(arg1);
                    if (iA3 == 0) { block = 5; continue; }
                case 4:
                    block = 7; continue;
                case 5:
                    arg3 = api.ch.qos.logback.classic.Level.DEBUG;
                    arg1 = api.ch.qos.logback.classic.Level.toLevel(arg1, arg3);
                case 6:
                    ((api.ch.qos.logback.classic.Logger) arg2).setLevel(arg1);
                    block = 8; continue;
                case 7:
                    iA1 = 0;
                    arg1 = null;
                    block = 6; continue;
                case 8:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg3 = " level set to ";
                    ((api.java.lang.StringBuilder) arg1).append(arg3);
                    arg2 = ((api.ch.qos.logback.classic.Logger) arg2).getLevel();
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(arg1);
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
