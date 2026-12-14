package lowered.ch.qos.logback.core.filter;

/** ch.qos.logback.core.filter.EvaluatorFilter */
public final class EvaluatorFilter {
    /** Lch/qos/logback/core/boolex/EventEvaluator; */
    public Object evaluator;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.ch.qos.logback.core.filter.AbstractMatcherFilter) self).$init();
        return;
    }

    /** decide(Ljava/lang/Object;)Lch/qos/logback/core/spi/FilterReply; */
    public static Object decide(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.ch.qos.logback.core.filter.Filter) self).isStarted();
                    if (i0 == 0) { block = 9; continue; }
                case 1:
                    o0 = ((api.ch.qos.logback.core.filter.EvaluatorFilter) self).evaluator;
                    i0 = ((api.ch.qos.logback.core.spi.LifeCycle) o0).isStarted();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 9; continue;
                case 3:
                    try {
                        o0 = ((api.ch.qos.logback.core.filter.EvaluatorFilter) self).evaluator;
                        iA1 = ((api.ch.qos.logback.core.boolex.EventEvaluator) o0).evaluate(arg1);
                        if (iA1 == 0) { block = 6; continue; }
                    } catch (caught.api.ch.qos.logback.core.boolex.EvaluationException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        arg1 = ((api.ch.qos.logback.core.filter.AbstractMatcherFilter) self).onMatch;
                        return arg1;
                    } catch (caught.api.ch.qos.logback.core.boolex.EvaluationException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        arg1 = caughtError;
                        block = 8; continue;
                    } catch (caught.api.ch.qos.logback.core.boolex.EvaluationException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        arg1 = ((api.ch.qos.logback.core.filter.AbstractMatcherFilter) self).onMismatch;
                    } catch (caught.api.ch.qos.logback.core.boolex.EvaluationException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    return arg1;
                case 8:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Evaluator ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.ch.qos.logback.core.filter.EvaluatorFilter) self).evaluator;
                    o1 = ((api.ch.qos.logback.core.boolex.EventEvaluator) o1).getName();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = " threw an exception";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o0, arg1);
                    arg1 = api.ch.qos.logback.core.spi.FilterReply.NEUTRAL;
                    return arg1;
                case 9:
                    arg1 = api.ch.qos.logback.core.spi.FilterReply.NEUTRAL;
                    return arg1;
            }
        }
    }

    /** getEvaluator()Lch/qos/logback/core/boolex/EventEvaluator; */
    public static Object getEvaluator(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.filter.EvaluatorFilter) self).evaluator;
        return o0;
    }

    /** setEvaluator(Lch/qos/logback/core/boolex/EventEvaluator;)V */
    public static void setEvaluator(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.filter.EvaluatorFilter) self).evaluator = arg1;
        return;
    }

    /** start()V */
    public static void start(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.filter.EvaluatorFilter) self).evaluator;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.ch.qos.logback.core.filter.Filter) self).$parent$start();
                    block = 3; continue;
                case 2:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "No evaluator set for filter ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.ch.qos.logback.core.filter.Filter) self).getName();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o0);
                case 3:
                    return;
            }
        }
    }
}
