package lowered.ch.qos.logback.core.util;

/** ch.qos.logback.core.util.InterruptUtil */
public final class InterruptUtil {
    public boolean previouslyInterrupted;

    /** <init>(Lch/qos/logback/core/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).$init();
        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).setContext(arg1);
        arg1 = api.java.lang.Thread.currentThread();
        iA1 = ((api.java.lang.Thread) arg1).isInterrupted();
        ((api.ch.qos.logback.core.util.InterruptUtil) self).previouslyInterrupted = iA1;
        return;
    }

    /** maskInterruptFlag()V */
    public static void maskInterruptFlag(Object self) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.ch.qos.logback.core.util.InterruptUtil) self).previouslyInterrupted;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    api.java.lang.Thread.interrupted();
                case 2:
                    return;
            }
        }
    }

    /** unmaskInterruptFlag()V */
    public static void unmaskInterruptFlag(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.ch.qos.logback.core.util.InterruptUtil) self).previouslyInterrupted;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    try {
                        o0 = api.java.lang.Thread.currentThread();
                        ((api.java.lang.Thread) o0).interrupt();
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = caughtError;
                    o1 = "Failed to intrreupt current thread";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o1, o0);
                case 4:
                    return;
            }
        }
    }
}
