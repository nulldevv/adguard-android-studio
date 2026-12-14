package lowered.ch.qos.logback.core.net;

/** ch.qos.logback.core.net.SocketConnectorBase */
public final class SocketConnectorBase {
    /** Ljava/net/InetAddress; */
    public Object address;
    /** Ljava/util/concurrent/locks/Condition; */
    public Object connectCondition;
    /** Lch/qos/logback/core/net/SocketConnectorBase$DelayStrategy; */
    public Object delayStrategy;
    /** Lch/qos/logback/core/net/SocketConnector$ExceptionHandler; */
    public Object exceptionHandler;
    /** Ljava/util/concurrent/locks/Lock; */
    public Object lock;
    public int port;
    /** Ljava/net/Socket; */
    public Object socket;
    /** Ljavax/net/SocketFactory; */
    public Object socketFactory;

    /** <init>(Ljava/net/InetAddress;III)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null;
        o0 = api.ch.qos.logback.core.net.SocketConnectorBase$FixedDelay.$allocate();
        ((api.ch.qos.logback.core.net.SocketConnectorBase$FixedDelay) o0).$init(arg3, arg4);
        ((api.ch.qos.logback.core.net.SocketConnectorBase) self).$init(arg1, arg2, o0);
        return;
    }

    /** <init>(Ljava/net/InetAddress;ILch/qos/logback/core/net/SocketConnectorBase$DelayStrategy;)V */
    public static void initialize$2(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.concurrent.locks.ReentrantLock.$allocate();
        ((api.java.util.concurrent.locks.ReentrantLock) o0).$init();
        ((api.ch.qos.logback.core.net.SocketConnectorBase) self).lock = o0;
        o0 = ((api.java.util.concurrent.locks.Lock) o0).newCondition();
        ((api.ch.qos.logback.core.net.SocketConnectorBase) self).connectCondition = o0;
        ((api.ch.qos.logback.core.net.SocketConnectorBase) self).address = arg1;
        ((api.ch.qos.logback.core.net.SocketConnectorBase) self).port = arg2;
        ((api.ch.qos.logback.core.net.SocketConnectorBase) self).delayStrategy = arg3;
        return;
    }

    /** signalConnected()V */
    public static void signalConnected(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.net.SocketConnectorBase) self).lock;
                    ((api.java.util.concurrent.locks.Lock) o0).lock();
                case 1:
                    try {
                        o0 = ((api.ch.qos.logback.core.net.SocketConnectorBase) self).connectCondition;
                        ((api.java.util.concurrent.locks.Condition) o0).signalAll();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    o0 = ((api.ch.qos.logback.core.net.SocketConnectorBase) self).lock;
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    return;
                case 3:
                    o0 = caughtError;
                    o1 = ((api.ch.qos.logback.core.net.SocketConnectorBase) self).lock;
                    ((api.java.util.concurrent.locks.Lock) o1).unlock();
                    throw (Throwable) o0;
            }
        }
    }

    /** awaitConnection()Ljava/net/Socket; */
    public static Object awaitConnection(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        l0 = 9223372036854775807L;
        o0 = ((api.ch.qos.logback.core.net.SocketConnectorBase) self).awaitConnection(l0);
        return o0;
    }

    /** awaitConnection(J)Ljava/net/Socket; */
    public static Object awaitConnection$2(Object self, long arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.net.SocketConnectorBase) self).lock;
                    ((api.java.util.concurrent.locks.Lock) o0).lock();
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = ((api.ch.qos.logback.core.net.SocketConnectorBase) self).socket;
                        if (o1 != null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        if (i0 != 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o0 = ((api.ch.qos.logback.core.net.SocketConnectorBase) self).connectCondition;
                        o1 = api.java.util.concurrent.TimeUnit.MILLISECONDS;
                        i0 = ((api.java.util.concurrent.locks.Condition) o0).await(arg1, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    i0 = i0 ^ 1;
                    block = 1; continue;
                case 5:
                    oA1 = caughtError;
                    block = 7; continue;
                case 6:
                    oA1 = ((api.ch.qos.logback.core.net.SocketConnectorBase) self).lock;
                    ((api.java.util.concurrent.locks.Lock) oA1).unlock();
                    return o1;
                case 7:
                    oA2 = ((api.ch.qos.logback.core.net.SocketConnectorBase) self).lock;
                    ((api.java.util.concurrent.locks.Lock) oA2).unlock();
                    throw (Throwable) oA1;
            }
        }
    }

    /** call()Ljava/lang/Object; */
    public static Object call(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.net.SocketConnectorBase) self).call();
        return o0;
    }

    /** call()Ljava/net/Socket; */
    public static Object call$2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l0 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.net.SocketConnectorBase) self).socket;
                    if (o0 != null) { block = 14; continue; }
                case 1:
                    o0 = ((api.ch.qos.logback.core.net.SocketConnectorBase) self).exceptionHandler;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = api.ch.qos.logback.core.net.SocketConnectorBase$ConsoleExceptionHandler.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.ch.qos.logback.core.net.SocketConnectorBase$ConsoleExceptionHandler) o0).$init(o1);
                    ((api.ch.qos.logback.core.net.SocketConnectorBase) self).exceptionHandler = o0;
                case 3:
                    o0 = ((api.ch.qos.logback.core.net.SocketConnectorBase) self).socketFactory;
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    o0 = api.javax.net.SocketFactory.getDefault();
                    ((api.ch.qos.logback.core.net.SocketConnectorBase) self).socketFactory = o0;
                case 5:
                    try {
                        o0 = api.java.lang.Thread.currentThread();
                        i0 = ((api.java.lang.Thread) o0).isInterrupted();
                        if (i0 != 0) { block = 13; continue; }
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 6:
                    try {
                        o0 = ((api.ch.qos.logback.core.net.SocketConnectorBase) self).delayStrategy;
                        i0 = ((api.ch.qos.logback.core.net.SocketConnectorBase$DelayStrategy) o0).nextDelay();
                        l0 = (long) i0;
                        api.java.lang.Thread.sleep(l0);
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 7:
                    try {
                        o0 = ((api.ch.qos.logback.core.net.SocketConnectorBase) self).socketFactory;
                        o1 = ((api.ch.qos.logback.core.net.SocketConnectorBase) self).address;
                        i2 = ((api.ch.qos.logback.core.net.SocketConnectorBase) self).port;
                        o0 = ((api.javax.net.SocketFactory) o0).createSocket(o1, i2);
                        ((api.ch.qos.logback.core.net.SocketConnectorBase) self).socket = o0;
                        ((api.ch.qos.logback.core.net.SocketConnectorBase) self).signalConnected();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    block = 13; continue;
                case 9:
                    o0 = caughtError;
                case 10:
                    try {
                        o1 = ((api.ch.qos.logback.core.net.SocketConnectorBase) self).exceptionHandler;
                        ((api.ch.qos.logback.core.net.SocketConnector$ExceptionHandler) o1).connectionFailed(self, o0);
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 11:
                    block = 5; continue;
                case 12:
                    o0 = caughtError;
                    o1 = ((api.ch.qos.logback.core.net.SocketConnectorBase) self).exceptionHandler;
                    ((api.ch.qos.logback.core.net.SocketConnector$ExceptionHandler) o1).connectionFailed(self, o0);
                case 13:
                    return;
                case 14:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "connector cannot be reused";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** setExceptionHandler(Lch/qos/logback/core/net/SocketConnector$ExceptionHandler;)V */
    public static void setExceptionHandler(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.net.SocketConnectorBase) self).exceptionHandler = arg1;
        return;
    }

    /** setSocketFactory(Ljavax/net/SocketFactory;)V */
    public static void setSocketFactory(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.net.SocketConnectorBase) self).socketFactory = arg1;
        return;
    }
}
