package lowered.ch.qos.logback.core.joran.action;

/** ch.qos.logback.core.joran.action.ConversionRuleAction */
public final class ConversionRuleAction {
    public boolean inError;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.ch.qos.logback.core.joran.action.Action) self).$init();
        i0 = 0;
        o0 = null;
        ((api.ch.qos.logback.core.joran.action.ConversionRuleAction) self).inError = i0;
        return;
    }

    /** begin(Lch/qos/logback/core/joran/spi/InterpretationContext;Ljava/lang/String;Lorg/xml/sax/Attributes;)V */
    public static void begin(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = "PATTERN_RULE_REGISTRY";
                    i0 = 0;
                    o0 = null;
                    ((api.ch.qos.logback.core.joran.action.ConversionRuleAction) self).inError = i0;
                    o0 = "conversionWord";
                    o0 = ((api.org.xml.sax.Attributes) arg3).getValue(o0);
                    o1 = "converterClass";
                    arg3 = ((api.org.xml.sax.Attributes) arg3).getValue(o1);
                    i1 = api.ch.qos.logback.core.util.OptionHelper.isEmpty(o0);
                    i2 = 1;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    ((api.ch.qos.logback.core.joran.action.ConversionRuleAction) self).inError = i2;
                    arg1 = "No \'conversionWord\' attribute in <conversionRule>";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(arg1);
                    return;
                case 2:
                    i1 = api.ch.qos.logback.core.util.OptionHelper.isEmpty(arg3);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    ((api.ch.qos.logback.core.joran.action.ConversionRuleAction) self).inError = i2;
                    arg2 = "No \'converterClass\' attribute in <conversionRule>";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) arg1).addError(arg2);
                    return;
                case 4:
                    try {
                        arg1 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                        arg1 = ((api.ch.qos.logback.core.Context) arg1).getObject(arg2);
                        arg1 = bridge.Runtime.cast(arg1, api.java.util.Map.class);
                        if (arg1 != null) { block = 6; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    try {
                        arg1 = api.java.util.HashMap.$allocate();
                        ((api.java.util.HashMap) arg1).$init();
                        o1 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                        ((api.ch.qos.logback.core.Context) o1).putObject(arg2, arg1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    try {
                        arg2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) arg2).$init();
                        o1 = "registering conversion word ";
                        ((api.java.lang.StringBuilder) arg2).append(o1);
                        ((api.java.lang.StringBuilder) arg2).append(o0);
                        o1 = " with class [";
                        ((api.java.lang.StringBuilder) arg2).append(o1);
                        ((api.java.lang.StringBuilder) arg2).append(arg3);
                        o1 = "]";
                        ((api.java.lang.StringBuilder) arg2).append(o1);
                        arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(arg2);
                        ((api.java.util.Map) arg1).put(o0, arg3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    block = 9; continue;
                case 8:
                    ((api.ch.qos.logback.core.joran.action.ConversionRuleAction) self).inError = i2;
                    arg1 = "Could not add conversion rule to PatternLayout.";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(arg1);
                case 9:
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
