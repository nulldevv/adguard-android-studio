package lowered.ch.qos.logback.core.joran.action;

/** ch.qos.logback.core.joran.action.NewRuleAction */
public final class NewRuleAction {
    public boolean inError;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.ch.qos.logback.core.joran.action.Action) self).$init();
        i0 = 0;
        o0 = null;
        ((api.ch.qos.logback.core.joran.action.NewRuleAction) self).inError = i0;
        return;
    }

    /** begin(Lch/qos/logback/core/joran/spi/InterpretationContext;Ljava/lang/String;Lorg/xml/sax/Attributes;)V */
    public static void begin(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ",";
                    i0 = 0;
                    o0 = null;
                    ((api.ch.qos.logback.core.joran.action.NewRuleAction) self).inError = i0;
                    o0 = "pattern";
                    o0 = ((api.org.xml.sax.Attributes) arg3).getValue(o0);
                    o1 = "actionClass";
                    arg3 = ((api.org.xml.sax.Attributes) arg3).getValue(o1);
                    i1 = api.ch.qos.logback.core.util.OptionHelper.isEmpty(o0);
                    i2 = 1;
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    ((api.ch.qos.logback.core.joran.action.NewRuleAction) self).inError = i2;
                    arg1 = "No \'pattern\' attribute in <newRule>";
                case 2:
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(arg1);
                    return;
                case 3:
                    i1 = api.ch.qos.logback.core.util.OptionHelper.isEmpty(arg3);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    ((api.ch.qos.logback.core.joran.action.NewRuleAction) self).inError = i2;
                    arg1 = "No \'actionClass\' attribute in <newRule>";
                    block = 2; continue;
                case 5:
                    try {
                        o1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o1).$init();
                        o3 = "About to add new Joran parsing rule [";
                        ((api.java.lang.StringBuilder) o1).append(o3);
                        ((api.java.lang.StringBuilder) o1).append(o0);
                        ((api.java.lang.StringBuilder) o1).append(arg2);
                        ((api.java.lang.StringBuilder) o1).append(arg3);
                        o3 = "].";
                        ((api.java.lang.StringBuilder) o1).append(o3);
                        o1 = ((api.java.lang.StringBuilder) o1).$toString();
                        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(o1);
                        arg1 = ((api.ch.qos.logback.core.joran.spi.InterpretationContext) arg1).getJoranInterpreter();
                        arg1 = ((api.ch.qos.logback.core.joran.spi.Interpreter) arg1).getRuleStore();
                        o1 = api.ch.qos.logback.core.joran.spi.ElementSelector.$allocate();
                        ((api.ch.qos.logback.core.joran.spi.ElementSelector) o1).$init(o0);
                        ((api.ch.qos.logback.core.joran.spi.RuleStore) arg1).addRule(o1, arg3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    block = 8; continue;
                case 7:
                    ((api.ch.qos.logback.core.joran.action.NewRuleAction) self).inError = i2;
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o1 = "Could not add new Joran parsing rule [";
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    ((api.java.lang.StringBuilder) arg1).append(arg3);
                    arg2 = "]";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(arg1);
                case 8:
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
