package lowered.ch.qos.logback.core;

/** ch.qos.logback.core.OutputStreamAppender */
public final class OutputStreamAppender {
    /** Lch/qos/logback/core/encoder/Encoder; */
    public Object encoder;
    public boolean immediateFlush;
    /** Ljava/util/concurrent/locks/ReentrantLock; */
    public Object lock;
    /** Ljava/io/OutputStream; */
    public Object outputStream;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) self).$init();
        o0 = api.java.util.concurrent.locks.ReentrantLock.$allocate();
        i1 = 0;
        o1 = null;
        ((api.java.util.concurrent.locks.ReentrantLock) o0).$init(i1);
        ((api.ch.qos.logback.core.OutputStreamAppender) self).lock = o0;
        i0 = 1;
        ((api.ch.qos.logback.core.OutputStreamAppender) self).immediateFlush = i0;
        return;
    }

    /** writeBytes([B)V */
    public static void writeBytes(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 10; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 10; continue;
                case 3:
                    o0 = ((api.ch.qos.logback.core.OutputStreamAppender) self).lock;
                    ((api.java.util.concurrent.locks.ReentrantLock) o0).lock();
                case 4:
                    try {
                        o0 = ((api.ch.qos.logback.core.OutputStreamAppender) self).outputStream;
                        ((api.java.io.OutputStream) o0).write(arg1);
                        iA1 = ((api.ch.qos.logback.core.OutputStreamAppender) self).immediateFlush;
                        if (iA1 == 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        arg1 = ((api.ch.qos.logback.core.OutputStreamAppender) self).outputStream;
                        ((api.java.io.OutputStream) arg1).flush();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    block = 8; continue;
                case 7:
                    arg1 = caughtError;
                    block = 9; continue;
                case 8:
                    arg1 = ((api.ch.qos.logback.core.OutputStreamAppender) self).lock;
                    ((api.java.util.concurrent.locks.ReentrantLock) arg1).unlock();
                    return;
                case 9:
                    o0 = ((api.ch.qos.logback.core.OutputStreamAppender) self).lock;
                    ((api.java.util.concurrent.locks.ReentrantLock) o0).unlock();
                    throw (Throwable) arg1;
                case 10:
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
                    i0 = ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) self).isStarted();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.ch.qos.logback.core.OutputStreamAppender) self).subAppend(arg1);
                    return;
            }
        }
    }

    /** closeOutputStream()V */
    public static void closeOutputStream(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.OutputStreamAppender) self).outputStream;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    try {
                        ((api.ch.qos.logback.core.OutputStreamAppender) self).encoderClose();
                        o0 = ((api.ch.qos.logback.core.OutputStreamAppender) self).outputStream;
                        ((api.java.io.OutputStream) o0).close();
                        i0 = 0;
                        o0 = null;
                        ((api.ch.qos.logback.core.OutputStreamAppender) self).outputStream = o0;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = caughtError;
                    o1 = api.ch.qos.logback.core.status.ErrorStatus.$allocate();
                    o2 = "Could not close output stream for OutputStreamAppender.";
                    ((api.ch.qos.logback.core.status.ErrorStatus) o1).$init(o2, self, o0);
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addStatus(o1);
                case 4:
                    return;
            }
        }
    }

    /** encoderClose()V */
    public static void encoderClose(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.OutputStreamAppender) self).encoder;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    o1 = ((api.ch.qos.logback.core.OutputStreamAppender) self).outputStream;
                    if (o1 == null) { block = 5; continue; }
                case 2:
                    try {
                        o0 = ((api.ch.qos.logback.core.encoder.Encoder) o0).footerBytes();
                        ((api.ch.qos.logback.core.OutputStreamAppender) self).writeBytes(o0);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = caughtError;
                    i1 = 0;
                    o1 = null;
                    ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) self).started = i1;
                    o1 = api.ch.qos.logback.core.status.ErrorStatus.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Failed to write footer for appender named [";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o3 = ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) self).name;
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o3 = "].";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.ch.qos.logback.core.status.ErrorStatus) o1).$init(o2, self, o0);
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addStatus(o1);
                case 5:
                    return;
            }
        }
    }

    /** encoderInit()V */
    public static void encoderInit(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.OutputStreamAppender) self).encoder;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    o1 = ((api.ch.qos.logback.core.OutputStreamAppender) self).outputStream;
                    if (o1 == null) { block = 5; continue; }
                case 2:
                    try {
                        o0 = ((api.ch.qos.logback.core.encoder.Encoder) o0).headerBytes();
                        ((api.ch.qos.logback.core.OutputStreamAppender) self).writeBytes(o0);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = caughtError;
                    i1 = 0;
                    o1 = null;
                    ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) self).started = i1;
                    o1 = api.ch.qos.logback.core.status.ErrorStatus.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Failed to initialize encoder for appender named [";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o3 = ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) self).name;
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o3 = "].";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.ch.qos.logback.core.status.ErrorStatus) o1).$init(o2, self, o0);
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addStatus(o1);
                case 5:
                    return;
            }
        }
    }

    /** getEncoder()Lch/qos/logback/core/encoder/Encoder; */
    public static Object getEncoder(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.OutputStreamAppender) self).encoder;
        return o0;
    }

    /** getOutputStream()Ljava/io/OutputStream; */
    public static Object getOutputStream(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.OutputStreamAppender) self).outputStream;
        return o0;
    }

    /** isImmediateFlush()Z */
    public static int isImmediateFlush(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.core.OutputStreamAppender) self).immediateFlush;
        return i0;
    }

    /** setEncoder(Lch/qos/logback/core/encoder/Encoder;)V */
    public static void setEncoder(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.OutputStreamAppender) self).encoder = arg1;
        return;
    }

    /** setImmediateFlush(Z)V */
    public static void setImmediateFlush(Object self, int arg1) throws Throwable {
        ((api.ch.qos.logback.core.OutputStreamAppender) self).immediateFlush = arg1;
        return;
    }

    /** setLayout(Lch/qos/logback/core/Layout;)V */
    public static void setLayout(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "This appender no longer admits a layout as a sub-component, set an encoder instead.";
        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addWarn(o0);
        o0 = "To ensure compatibility, wrapping your layout in LayoutWrappingEncoder.";
        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addWarn(o0);
        o0 = "See also http://logback.qos.ch/codes.html#layoutInsteadOfEncoder for details";
        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addWarn(o0);
        o0 = api.ch.qos.logback.core.encoder.LayoutWrappingEncoder.$allocate();
        ((api.ch.qos.logback.core.encoder.LayoutWrappingEncoder) o0).$init();
        ((api.ch.qos.logback.core.encoder.LayoutWrappingEncoder) o0).setLayout(arg1);
        arg1 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
        ((api.ch.qos.logback.core.spi.ContextAwareBase) o0).setContext(arg1);
        ((api.ch.qos.logback.core.OutputStreamAppender) self).encoder = o0;
        return;
    }

    /** setOutputStream(Ljava/io/OutputStream;)V */
    public static void setOutputStream(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.OutputStreamAppender) self).lock;
                    ((api.java.util.concurrent.locks.ReentrantLock) o0).lock();
                case 1:
                    try {
                        ((api.ch.qos.logback.core.OutputStreamAppender) self).closeOutputStream();
                        ((api.ch.qos.logback.core.OutputStreamAppender) self).outputStream = arg1;
                        arg1 = ((api.ch.qos.logback.core.OutputStreamAppender) self).encoder;
                        if (arg1 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        arg1 = "Encoder has not been set. Cannot invoke its init method.";
                        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addWarn(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    arg1 = ((api.ch.qos.logback.core.OutputStreamAppender) self).lock;
                    ((api.java.util.concurrent.locks.ReentrantLock) arg1).unlock();
                    return;
                case 4:
                    arg1 = caughtError;
                    block = 7; continue;
                case 5:
                    try {
                        ((api.ch.qos.logback.core.OutputStreamAppender) self).encoderInit();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    arg1 = ((api.ch.qos.logback.core.OutputStreamAppender) self).lock;
                    ((api.java.util.concurrent.locks.ReentrantLock) arg1).unlock();
                    return;
                case 7:
                    o0 = ((api.ch.qos.logback.core.OutputStreamAppender) self).lock;
                    ((api.java.util.concurrent.locks.ReentrantLock) o0).unlock();
                    throw (Throwable) arg1;
            }
        }
    }

    /** start()V */
    public static void start(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.OutputStreamAppender) self).encoder;
                    o1 = "\".";
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.ch.qos.logback.core.status.ErrorStatus.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "No encoder set for the appender named \"";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o3 = ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) self).name;
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.ch.qos.logback.core.status.ErrorStatus) o0).$init(o2, self);
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addStatus(o0);
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o2 = ((api.ch.qos.logback.core.OutputStreamAppender) self).outputStream;
                    if (o2 != null) { block = 5; continue; }
                case 4:
                    o2 = api.ch.qos.logback.core.status.ErrorStatus.$allocate();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "No output stream set for the appender named \"";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    o4 = ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) self).name;
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.ch.qos.logback.core.status.ErrorStatus) o2).$init(o1, self);
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addStatus(o2);
                    i0 = i0 + 1;
                case 5:
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) self).$parent$start();
                case 7:
                    return;
            }
        }
    }

    /** stop()V */
    public static void stop(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.OutputStreamAppender) self).lock;
                    ((api.java.util.concurrent.locks.ReentrantLock) o0).lock();
                case 1:
                    try {
                        ((api.ch.qos.logback.core.OutputStreamAppender) self).closeOutputStream();
                        ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) self).$parent$stop();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    o0 = ((api.ch.qos.logback.core.OutputStreamAppender) self).lock;
                    ((api.java.util.concurrent.locks.ReentrantLock) o0).unlock();
                    return;
                case 3:
                    o0 = caughtError;
                    o1 = ((api.ch.qos.logback.core.OutputStreamAppender) self).lock;
                    ((api.java.util.concurrent.locks.ReentrantLock) o1).unlock();
                    throw (Throwable) o0;
            }
        }
    }

    /** subAppend(Ljava/lang/Object;)V */
    public static void subAppend(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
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
                    try {
                        i0 = (arg1 instanceof api.ch.qos.logback.core.spi.DeferredProcessingAware ? 1 : 0);
                        if (i0 == 0) { block = 5; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o0 = arg1;
                        o0 = bridge.Runtime.cast(o0, api.ch.qos.logback.core.spi.DeferredProcessingAware.class);
                        ((api.ch.qos.logback.core.spi.DeferredProcessingAware) o0).prepareForDeferredProcessing();
                        block = 5; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        arg1 = caughtError;
                        block = 7; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        o0 = ((api.ch.qos.logback.core.OutputStreamAppender) self).encoder;
                        arg1 = ((api.ch.qos.logback.core.encoder.Encoder) o0).encode(arg1);
                        ((api.ch.qos.logback.core.OutputStreamAppender) self).writeBytes(arg1);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    block = 8; continue;
                case 7:
                    i0 = 0;
                    o0 = null;
                    ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) self).started = i0;
                    o0 = api.ch.qos.logback.core.status.ErrorStatus.$allocate();
                    o1 = "IO failure in appender";
                    ((api.ch.qos.logback.core.status.ErrorStatus) o0).$init(o1, self, arg1);
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addStatus(o0);
                case 8:
                    return;
            }
        }
    }

    /** writeOut(Ljava/lang/Object;)V */
    public static void writeOut(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.OutputStreamAppender) self).encoder;
        arg1 = ((api.ch.qos.logback.core.encoder.Encoder) o0).encode(arg1);
        ((api.ch.qos.logback.core.OutputStreamAppender) self).writeBytes(arg1);
        return;
    }
}
