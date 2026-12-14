package lowered.ch.qos.logback.core;

/** ch.qos.logback.core.AsyncAppenderBase$Worker */
public final class AsyncAppenderBase$Worker {
    /** Lch/qos/logback/core/AsyncAppenderBase; */
    public Object this$0;

    /** <init>(Lch/qos/logback/core/AsyncAppenderBase;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.AsyncAppenderBase$Worker) self).this$0 = arg1;
        ((api.java.lang.Thread) self).$init();
        return;
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.AsyncAppenderBase$Worker) self).this$0;
                    o1 = ((api.ch.qos.logback.core.AsyncAppenderBase) o0).aai;
                case 1:
                    i2 = ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) o0).isStarted();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    try {
                        o2 = ((api.ch.qos.logback.core.AsyncAppenderBase) o0).blockingQueue;
                        o2 = ((api.java.util.concurrent.BlockingQueue) o2).take();
                        ((api.ch.qos.logback.core.spi.AppenderAttachableImpl) o1).appendLoopOnAppenders(o2);
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 1; continue;
                case 4:
                    o2 = ((api.ch.qos.logback.core.AsyncAppenderBase$Worker) self).this$0;
                    o3 = "Worker thread will flush remaining events before exiting.";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) o2).addInfo(o3);
                    o2 = ((api.ch.qos.logback.core.AsyncAppenderBase) o0).blockingQueue;
                    o2 = ((api.java.util.Collection) o2).iterator();
                case 5:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 7; continue; }
                case 6:
                    o3 = ((api.java.util.Iterator) o2).next();
                    ((api.ch.qos.logback.core.spi.AppenderAttachableImpl) o1).appendLoopOnAppenders(o3);
                    o4 = ((api.ch.qos.logback.core.AsyncAppenderBase) o0).blockingQueue;
                    ((api.java.util.concurrent.BlockingQueue) o4).remove(o3);
                    block = 5; continue;
                case 7:
                    ((api.ch.qos.logback.core.spi.AppenderAttachableImpl) o1).detachAndStopAllAppenders();
                    return;
            }
        }
    }
}
