package lowered.ch.qos.logback.core.joran.action;

/** ch.qos.logback.core.joran.action.AbstractEventEvaluatorAction */
public abstract class AbstractEventEvaluatorAction {
    /** Lch/qos/logback/core/boolex/EventEvaluator; */
    public Object evaluator;
    public boolean inError;

    /** defaultClassName()Ljava/lang/String; */
    public abstract String defaultClassName();

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.ch.qos.logback.core.joran.action.Action) self).$init();
        i0 = 0;
        o0 = null;
        ((api.ch.qos.logback.core.joran.action.AbstractEventEvaluatorAction) self).inError = i0;
        return;
    }

    /** begin(Lch/qos/logback/core/joran/spi/InterpretationContext;Ljava/lang/String;Lorg/xml/sax/Attributes;)V */
    public static void begin(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA2 = 0;
                    arg2 = null;
                    ((api.ch.qos.logback.core.joran.action.AbstractEventEvaluatorAction) self).inError = iA2;
                    iA2 = 0;
                    arg2 = null;
                    ((api.ch.qos.logback.core.joran.action.AbstractEventEvaluatorAction) self).evaluator = arg2;
                    arg2 = "class";
                    arg2 = ((api.org.xml.sax.Attributes) arg3).getValue(arg2);
                    i0 = api.ch.qos.logback.core.util.OptionHelper.isEmpty(arg2);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.ch.qos.logback.core.joran.action.AbstractEventEvaluatorAction) self).defaultClassName();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Assuming default evaluator class [";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    o1 = "]";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(o0);
                case 2:
                    i0 = api.ch.qos.logback.core.util.OptionHelper.isEmpty(arg2);
                    i1 = 1;
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    ((api.ch.qos.logback.core.joran.action.AbstractEventEvaluatorAction) self).defaultClassName();
                    ((api.ch.qos.logback.core.joran.action.AbstractEventEvaluatorAction) self).inError = i1;
                    arg1 = "Mandatory \"class\" attribute not set for <evaluator>";
                case 4:
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(arg1);
                    return;
                case 5:
                    o0 = "name";
                    arg3 = ((api.org.xml.sax.Attributes) arg3).getValue(o0);
                    i0 = api.ch.qos.logback.core.util.OptionHelper.isEmpty(arg3);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    ((api.ch.qos.logback.core.joran.action.AbstractEventEvaluatorAction) self).inError = i1;
                    arg1 = "Mandatory \"name\" attribute not set for <evaluator>";
                    block = 4; continue;
                case 7:
                    try {
                        o0 = api.ch.qos.logback.core.boolex.EventEvaluator.class;
                        o2 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                        o0 = api.ch.qos.logback.core.util.OptionHelper.instantiateByClassName(arg2, o0, o2);
                        o0 = bridge.Runtime.cast(o0, api.ch.qos.logback.core.boolex.EventEvaluator.class);
                        ((api.ch.qos.logback.core.joran.action.AbstractEventEvaluatorAction) self).evaluator = o0;
                        o2 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                        ((api.ch.qos.logback.core.spi.ContextAware) o0).setContext(o2);
                        o0 = ((api.ch.qos.logback.core.joran.action.AbstractEventEvaluatorAction) self).evaluator;
                        ((api.ch.qos.logback.core.boolex.EventEvaluator) o0).setName(arg3);
                        o0 = ((api.ch.qos.logback.core.joran.action.AbstractEventEvaluatorAction) self).evaluator;
                        ((api.ch.qos.logback.core.joran.spi.InterpretationContext) arg1).pushObject(o0);
                        arg1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) arg1).$init();
                        o0 = "Adding evaluator named [";
                        ((api.java.lang.StringBuilder) arg1).append(o0);
                        ((api.java.lang.StringBuilder) arg1).append(arg3);
                        arg3 = "] to the object stack";
                        ((api.java.lang.StringBuilder) arg1).append(arg3);
                        arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(arg1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    block = 10; continue;
                case 9:
                    arg1 = caughtError;
                    ((api.ch.qos.logback.core.joran.action.AbstractEventEvaluatorAction) self).inError = i1;
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o0 = "Could not create evaluator of type ";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    arg2 = "].";
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(arg2, arg1);
                case 10:
                    return;
            }
        }
    }

    /** end(Lch/qos/logback/core/joran/spi/InterpretationContext;Ljava/lang/String;)V */
    public static void end(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA2 = ((api.ch.qos.logback.core.joran.action.AbstractEventEvaluatorAction) self).inError;
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg2 = ((api.ch.qos.logback.core.joran.action.AbstractEventEvaluatorAction) self).evaluator;
                    i0 = (arg2 instanceof api.ch.qos.logback.core.spi.LifeCycle ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    ((api.ch.qos.logback.core.spi.LifeCycle) arg2).start();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o0 = "Starting evaluator named [";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    o0 = ((api.ch.qos.logback.core.joran.action.AbstractEventEvaluatorAction) self).evaluator;
                    o0 = ((api.ch.qos.logback.core.boolex.EventEvaluator) o0).getName();
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    o0 = "]";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(arg2);
                case 4:
                    arg2 = ((api.ch.qos.logback.core.joran.spi.InterpretationContext) arg1).peekObject();
                    o0 = ((api.ch.qos.logback.core.joran.action.AbstractEventEvaluatorAction) self).evaluator;
                    if (arg2 == o0) { block = 6; continue; }
                case 5:
                    arg1 = "The object on the top the of the stack is not the evaluator pushed earlier.";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addWarn(arg1);
                    block = 13; continue;
                case 6:
                    ((api.ch.qos.logback.core.joran.spi.InterpretationContext) arg1).popObject();
                case 7:
                    try {
                        arg1 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                        arg2 = "EVALUATOR_MAP";
                        arg1 = ((api.ch.qos.logback.core.Context) arg1).getObject(arg2);
                        arg1 = bridge.Runtime.cast(arg1, api.java.util.Map.class);
                        if (arg1 != null) { block = 10; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    try {
                        arg1 = "Could not find EvaluatorMap";
                        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(arg1);
                        block = 13; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 9:
                    try {
                        arg1 = caughtError;
                        block = 12; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 10:
                    try {
                        arg2 = ((api.ch.qos.logback.core.joran.action.AbstractEventEvaluatorAction) self).evaluator;
                        arg2 = ((api.ch.qos.logback.core.boolex.EventEvaluator) arg2).getName();
                        o0 = ((api.ch.qos.logback.core.joran.action.AbstractEventEvaluatorAction) self).evaluator;
                        ((api.java.util.Map) arg1).put(arg2, o0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 11:
                    block = 13; continue;
                case 12:
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o0 = "Could not set evaluator named [";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    o0 = ((api.ch.qos.logback.core.joran.action.AbstractEventEvaluatorAction) self).evaluator;
                    ((api.java.lang.StringBuilder) arg2).append$2(o0);
                    o0 = "].";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(arg2, arg1);
                case 13:
                    return;
            }
        }
    }

    /** finish(Lch/qos/logback/core/joran/spi/InterpretationContext;)V */
    public static void finish(Object self, Object arg1) throws Throwable {
        return;
    }
}
