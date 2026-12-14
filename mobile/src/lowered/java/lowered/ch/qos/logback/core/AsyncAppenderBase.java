package lowered.ch.qos.logback.core;

/** ch.qos.logback.core.AsyncAppenderBase */
public final class AsyncAppenderBase {
    public static final int DEFAULT_MAX_FLUSH_TIME = 1000;
    public static final int DEFAULT_QUEUE_SIZE = 256;
    public static final int UNDEFINED = -1;
    /** Lch/qos/logback/core/spi/AppenderAttachableImpl; */
    public Object aai;
    public int appenderCount;
    /** Ljava/util/concurrent/BlockingQueue; */
    public Object blockingQueue;
    public int discardingThreshold;
    public int maxFlushTime;
    public boolean neverBlock;
    public int queueSize;
    /** Lch/qos/logback/core/AsyncAppenderBase$Worker; */
    public Object worker;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) self).$init();
        o0 = api.ch.qos.logback.core.spi.AppenderAttachableImpl.$allocate();
        ((api.ch.qos.logback.core.spi.AppenderAttachableImpl) o0).$init();
        ((api.ch.qos.logback.core.AsyncAppenderBase) self).aai = o0;
        i0 = 256;
        ((api.ch.qos.logback.core.AsyncAppenderBase) self).queueSize = i0;
        i0 = 0;
        o0 = null;
        ((api.ch.qos.logback.core.AsyncAppenderBase) self).appenderCount = i0;
        i1 = -1;
        ((api.ch.qos.logback.core.AsyncAppenderBase) self).discardingThreshold = i1;
        ((api.ch.qos.logback.core.AsyncAppenderBase) self).neverBlock = i0;
        o0 = api.ch.qos.logback.core.AsyncAppenderBase$Worker.$allocate();
        ((api.ch.qos.logback.core.AsyncAppenderBase$Worker) o0).$init(self);
        ((api.ch.qos.logback.core.AsyncAppenderBase) self).worker = o0;
        i0 = 1000;
        ((api.ch.qos.logback.core.AsyncAppenderBase) self).maxFlushTime = i0;
        return;
    }

    /** isQueueBelowDiscardingThreshold()Z */
    public static int isQueueBelowDiscardingThreshold(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.AsyncAppenderBase) self).blockingQueue;
                    i0 = ((api.java.util.concurrent.BlockingQueue) o0).remainingCapacity();
                    i1 = ((api.ch.qos.logback.core.AsyncAppenderBase) self).discardingThreshold;
                    if (i0 >= i1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** put(Ljava/lang/Object;)V */
    public static void put(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.ch.qos.logback.core.AsyncAppenderBase) self).neverBlock;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.ch.qos.logback.core.AsyncAppenderBase) self).blockingQueue;
                    ((api.java.util.concurrent.BlockingQueue) o0).offer(arg1);
                    block = 3; continue;
                case 2:
                    ((api.ch.qos.logback.core.AsyncAppenderBase) self).putUninterruptibly(arg1);
                case 3:
                    return;
            }
        }
    }

    /** putUninterruptibly(Ljava/lang/Object;)V */
    public static void putUninterruptibly(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = ((api.ch.qos.logback.core.AsyncAppenderBase) self).blockingQueue;
                        ((api.java.util.concurrent.BlockingQueue) o1).put(arg1);
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.java.lang.Thread.currentThread();
                    ((api.java.lang.Thread) arg1).interrupt();
                case 4:
                    return;
                case 5:
                    arg1 = caughtError;
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    o0 = api.java.lang.Thread.currentThread();
                    ((api.java.lang.Thread) o0).interrupt();
                case 7:
                    throw (Throwable) arg1;
                case 8:
                    i0 = 1;
                    block = 1; continue;
            }
        }
    }

    /** addAppender(Lch/qos/logback/core/Appender;)V */
    public static void addAppender(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.ch.qos.logback.core.AsyncAppenderBase) self).appenderCount;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = i0 + 1;
                    ((api.ch.qos.logback.core.AsyncAppenderBase) self).appenderCount = i0;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Attaching appender named [";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.ch.qos.logback.core.Appender) arg1).getName();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = "] to AsyncAppender.";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(o0);
                    o0 = ((api.ch.qos.logback.core.AsyncAppenderBase) self).aai;
                    ((api.ch.qos.logback.core.spi.AppenderAttachableImpl) o0).addAppender(arg1);
                    block = 3; continue;
                case 2:
                    o0 = "One and only one appender may be attached to AsyncAppender.";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addWarn(o0);
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Ignoring additional appender named [";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    arg1 = ((api.ch.qos.logback.core.Appender) arg1).getName();
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = "]";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addWarn(arg1);
                case 3:
                    return;
            }
        }
    }

    /** append(Ljava/lang/Object;)V */
    public static void append(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.ch.qos.logback.core.AsyncAppenderBase) self).isQueueBelowDiscardingThreshold();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.ch.qos.logback.core.AsyncAppenderBase) self).isDiscardable(arg1);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    ((api.ch.qos.logback.core.AsyncAppenderBase) self).preprocess(arg1);
                    ((api.ch.qos.logback.core.AsyncAppenderBase) self).put(arg1);
                    return;
            }
        }
    }

    /** detachAndStopAllAppenders()V */
    public static void detachAndStopAllAppenders(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.AsyncAppenderBase) self).aai;
        ((api.ch.qos.logback.core.spi.AppenderAttachableImpl) o0).detachAndStopAllAppenders();
        return;
    }

    /** detachAppender(Lch/qos/logback/core/Appender;)Z */
    public static int detachAppender(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.ch.qos.logback.core.AsyncAppenderBase) self).aai;
        iA1 = ((api.ch.qos.logback.core.spi.AppenderAttachableImpl) o0).detachAppender(arg1);
        return iA1;
    }

    /** detachAppender(Ljava/lang/String;)Z */
    public static int detachAppender$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.ch.qos.logback.core.AsyncAppenderBase) self).aai;
        iA1 = ((api.ch.qos.logback.core.spi.AppenderAttachableImpl) o0).detachAppender$2(arg1);
        return iA1;
    }

    /** getAppender(Ljava/lang/String;)Lch/qos/logback/core/Appender; */
    public static Object getAppender(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.AsyncAppenderBase) self).aai;
        arg1 = ((api.ch.qos.logback.core.spi.AppenderAttachableImpl) o0).getAppender(arg1);
        return arg1;
    }

    /** getDiscardingThreshold()I */
    public static int getDiscardingThreshold(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.core.AsyncAppenderBase) self).discardingThreshold;
        return i0;
    }

    /** getMaxFlushTime()I */
    public static int getMaxFlushTime(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.core.AsyncAppenderBase) self).maxFlushTime;
        return i0;
    }

    /** getNumberOfElementsInQueue()I */
    public static int getNumberOfElementsInQueue(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.ch.qos.logback.core.AsyncAppenderBase) self).blockingQueue;
        i0 = ((api.java.util.Collection) o0).size();
        return i0;
    }

    /** getQueueSize()I */
    public static int getQueueSize(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.core.AsyncAppenderBase) self).queueSize;
        return i0;
    }

    /** getRemainingCapacity()I */
    public static int getRemainingCapacity(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.ch.qos.logback.core.AsyncAppenderBase) self).blockingQueue;
        i0 = ((api.java.util.concurrent.BlockingQueue) o0).remainingCapacity();
        return i0;
    }

    /** isAttached(Lch/qos/logback/core/Appender;)Z */
    public static int isAttached(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.ch.qos.logback.core.AsyncAppenderBase) self).aai;
        iA1 = ((api.ch.qos.logback.core.spi.AppenderAttachableImpl) o0).isAttached(arg1);
        return iA1;
    }

    /** isDiscardable(Ljava/lang/Object;)Z */
    public static int isDiscardable(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return iA1;
    }

    /** isNeverBlock()Z */
    public static int isNeverBlock(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.core.AsyncAppenderBase) self).neverBlock;
        return i0;
    }

    /** iteratorForAppenders()Ljava/util/Iterator; */
    public static Object iteratorForAppenders(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.AsyncAppenderBase) self).aai;
        o0 = ((api.ch.qos.logback.core.spi.AppenderAttachableImpl) o0).iteratorForAppenders();
        return o0;
    }

    /** preprocess(Ljava/lang/Object;)V */
    public static void preprocess(Object self, Object arg1) throws Throwable {
        return;
    }

    /** setDiscardingThreshold(I)V */
    public static void setDiscardingThreshold(Object self, int arg1) throws Throwable {
        ((api.ch.qos.logback.core.AsyncAppenderBase) self).discardingThreshold = arg1;
        return;
    }

    /** setMaxFlushTime(I)V */
    public static void setMaxFlushTime(Object self, int arg1) throws Throwable {
        ((api.ch.qos.logback.core.AsyncAppenderBase) self).maxFlushTime = arg1;
        return;
    }

    /** setNeverBlock(Z)V */
    public static void setNeverBlock(Object self, int arg1) throws Throwable {
        ((api.ch.qos.logback.core.AsyncAppenderBase) self).neverBlock = arg1;
        return;
    }

    /** setQueueSize(I)V */
    public static void setQueueSize(Object self, int arg1) throws Throwable {
        ((api.ch.qos.logback.core.AsyncAppenderBase) self).queueSize = arg1;
        return;
    }

    /** start()V */
    public static void start(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) self).isStarted();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = ((api.ch.qos.logback.core.AsyncAppenderBase) self).appenderCount;
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    o0 = "No attached appenders found.";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o0);
                    return;
                case 4:
                    i0 = ((api.ch.qos.logback.core.AsyncAppenderBase) self).queueSize;
                    i1 = 1;
                    if (i0 >= i1) { block = 6; continue; }
                case 5:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Invalid queue size [";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.ch.qos.logback.core.AsyncAppenderBase) self).queueSize;
                    ((api.java.lang.StringBuilder) o0).append(i1);
                    o1 = "]";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o0);
                    return;
                case 6:
                    o0 = api.java.util.concurrent.ArrayBlockingQueue.$allocate();
                    i2 = ((api.ch.qos.logback.core.AsyncAppenderBase) self).queueSize;
                    ((api.java.util.concurrent.ArrayBlockingQueue) o0).$init(i2);
                    ((api.ch.qos.logback.core.AsyncAppenderBase) self).blockingQueue = o0;
                    i0 = ((api.ch.qos.logback.core.AsyncAppenderBase) self).discardingThreshold;
                    i2 = -1;
                    if (i0 != i2) { block = 8; continue; }
                case 7:
                    i0 = ((api.ch.qos.logback.core.AsyncAppenderBase) self).queueSize;
                    i0 = i0 / 5;
                    ((api.ch.qos.logback.core.AsyncAppenderBase) self).discardingThreshold = i0;
                case 8:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "Setting discardingThreshold to ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    i2 = ((api.ch.qos.logback.core.AsyncAppenderBase) self).discardingThreshold;
                    ((api.java.lang.StringBuilder) o0).append(i2);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(o0);
                    o0 = ((api.ch.qos.logback.core.AsyncAppenderBase) self).worker;
                    ((api.java.lang.Thread) o0).setDaemon(i1);
                    o0 = ((api.ch.qos.logback.core.AsyncAppenderBase) self).worker;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "AsyncAppender-Worker-";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) self).getName();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.Thread) o0).setName(o1);
                    ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) self).$parent$start();
                    o0 = ((api.ch.qos.logback.core.AsyncAppenderBase) self).worker;
                    ((api.java.lang.Thread) o0).start();
                    return;
            }
        }
    }

    /** stop()V */
    public static void stop(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) self).isStarted();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) self).$parent$stop();
                    o0 = ((api.ch.qos.logback.core.AsyncAppenderBase) self).worker;
                    ((api.java.lang.Thread) o0).interrupt();
                    o0 = api.ch.qos.logback.core.util.InterruptUtil.$allocate();
                    o1 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                    ((api.ch.qos.logback.core.util.InterruptUtil) o0).$init(o1);
                case 3:
                    try {
                        ((api.ch.qos.logback.core.util.InterruptUtil) o0).maskInterruptFlag();
                        o1 = ((api.ch.qos.logback.core.AsyncAppenderBase) self).worker;
                        i2 = ((api.ch.qos.logback.core.AsyncAppenderBase) self).maxFlushTime;
                        l2 = (long) i2;
                        ((api.java.lang.Thread) o1).join(l2);
                        o1 = ((api.ch.qos.logback.core.AsyncAppenderBase) self).worker;
                        i1 = ((api.java.lang.Thread) o1).isAlive();
                        if (i1 == 0) { block = 7; continue; }
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        o1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o1).$init();
                        o2 = "Max queue flush timeout (";
                        ((api.java.lang.StringBuilder) o1).append(o2);
                        i2 = ((api.ch.qos.logback.core.AsyncAppenderBase) self).maxFlushTime;
                        ((api.java.lang.StringBuilder) o1).append(i2);
                        o2 = " ms) exceeded. ";
                        ((api.java.lang.StringBuilder) o1).append(o2);
                        o2 = ((api.ch.qos.logback.core.AsyncAppenderBase) self).blockingQueue;
                        i2 = ((api.java.util.Collection) o2).size();
                        ((api.java.lang.StringBuilder) o1).append(i2);
                        o2 = " queued events were possibly discarded.";
                        ((api.java.lang.StringBuilder) o1).append(o2);
                        o1 = ((api.java.lang.StringBuilder) o1).$toString();
                        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addWarn(o1);
                        block = 8; continue;
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        o1 = caughtError;
                        block = 12; continue;
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        o1 = caughtError;
                        block = 9; continue;
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        o1 = "Queue flush finished successfully within timeout.";
                        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(o1);
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    ((api.ch.qos.logback.core.util.InterruptUtil) o0).unmaskInterruptFlag();
                    block = 11; continue;
                case 9:
                    try {
                        o2 = ((api.ch.qos.logback.core.AsyncAppenderBase) self).blockingQueue;
                        i2 = ((api.java.util.Collection) o2).size();
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = "Failed to join worker thread. ";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        ((api.java.lang.StringBuilder) o3).append(i2);
                        o2 = " queued events may be discarded.";
                        ((api.java.lang.StringBuilder) o3).append(o2);
                        o2 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o2, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 10:
                    block = 8; continue;
                case 11:
                    return;
                case 12:
                    ((api.ch.qos.logback.core.util.InterruptUtil) o0).unmaskInterruptFlag();
                    throw (Throwable) o1;
            }
        }
    }
}
