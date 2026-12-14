package lowered.ch.qos.logback.classic.net;

/** ch.qos.logback.classic.net.ReceiverBase */
public abstract class ReceiverBase {
    public boolean started;

    /** getRunnableTask()Ljava/lang/Runnable; */
    public abstract Object getRunnableTask();

    /** onStop()V */
    public abstract void onStop();

    /** shouldStart()Z */
    public abstract boolean shouldStart();

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).$init();
        return;
    }

    /** isStarted()Z */
    public static int isStarted(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.classic.net.ReceiverBase) self).started;
        return i0;
    }

    /** start()V */
    public static void start(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.ch.qos.logback.classic.net.ReceiverBase) self).isStarted();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).getContext();
                    if (o0 == null) { block = 6; continue; }
                case 3:
                    i0 = ((api.ch.qos.logback.classic.net.ReceiverBase) self).shouldStart();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).getContext();
                    o0 = ((api.ch.qos.logback.core.Context) o0).getScheduledExecutorService();
                    o1 = ((api.ch.qos.logback.classic.net.ReceiverBase) self).getRunnableTask();
                    ((api.java.util.concurrent.Executor) o0).execute(o1);
                    i0 = 1;
                    ((api.ch.qos.logback.classic.net.ReceiverBase) self).started = i0;
                case 5:
                    return;
                case 6:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "context not set";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** stop()V */
    public static void stop(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.ch.qos.logback.classic.net.ReceiverBase) self).isStarted();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    try {
                        ((api.ch.qos.logback.classic.net.ReceiverBase) self).onStop();
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = caughtError;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "on stop: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(o0);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o1, o0);
                case 5:
                    i0 = 0;
                    o0 = null;
                    ((api.ch.qos.logback.classic.net.ReceiverBase) self).started = i0;
                    return;
            }
        }
    }
}
