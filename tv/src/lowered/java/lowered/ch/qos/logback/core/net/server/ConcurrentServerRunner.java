package lowered.ch.qos.logback.core.net.server;

/** ch.qos.logback.core.net.server.ConcurrentServerRunner */
public abstract class ConcurrentServerRunner {
    /** Ljava/util/Collection; */
    public Object clients;
    /** Ljava/util/concurrent/locks/Lock; */
    public Object clientsLock;
    /** Ljava/util/concurrent/Executor; */
    public Object executor;
    /** Lch/qos/logback/core/net/server/ServerListener; */
    public Object listener;
    public boolean running;

    /** configureClient(Lch/qos/logback/core/net/server/Client;)Z */
    public abstract boolean configureClient(Object arg1);

    /** <init>(Lch/qos/logback/core/net/server/ServerListener;Ljava/util/concurrent/Executor;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).$init();
        o0 = api.java.util.concurrent.locks.ReentrantLock.$allocate();
        ((api.java.util.concurrent.locks.ReentrantLock) o0).$init();
        ((api.ch.qos.logback.core.net.server.ConcurrentServerRunner) self).clientsLock = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.ch.qos.logback.core.net.server.ConcurrentServerRunner) self).clients = o0;
        ((api.ch.qos.logback.core.net.server.ConcurrentServerRunner) self).listener = arg1;
        ((api.ch.qos.logback.core.net.server.ConcurrentServerRunner) self).executor = arg2;
        return;
    }

    /** access$000(Lch/qos/logback/core/net/server/ConcurrentServerRunner;Lch/qos/logback/core/net/server/Client;)V */
    public static void access$000(Object arg1, Object arg2) throws Throwable {
        ((api.ch.qos.logback.core.net.server.ConcurrentServerRunner) arg1).addClient(arg2);
        return;
    }

    /** access$100(Lch/qos/logback/core/net/server/ConcurrentServerRunner;Lch/qos/logback/core/net/server/Client;)V */
    public static void access$100(Object arg1, Object arg2) throws Throwable {
        ((api.ch.qos.logback.core.net.server.ConcurrentServerRunner) arg1).removeClient(arg2);
        return;
    }

    /** addClient(Lch/qos/logback/core/net/server/Client;)V */
    public static void addClient(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.net.server.ConcurrentServerRunner) self).clientsLock;
                    ((api.java.util.concurrent.locks.Lock) o0).lock();
                case 1:
                    try {
                        o0 = ((api.ch.qos.logback.core.net.server.ConcurrentServerRunner) self).clients;
                        ((api.java.util.Collection) o0).add(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    arg1 = ((api.ch.qos.logback.core.net.server.ConcurrentServerRunner) self).clientsLock;
                    ((api.java.util.concurrent.locks.Lock) arg1).unlock();
                    return;
                case 3:
                    arg1 = caughtError;
                    o0 = ((api.ch.qos.logback.core.net.server.ConcurrentServerRunner) self).clientsLock;
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    throw (Throwable) arg1;
            }
        }
    }

    /** copyClients()Ljava/util/Collection; */
    public static Object copyClients(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.net.server.ConcurrentServerRunner) self).clientsLock;
                    ((api.java.util.concurrent.locks.Lock) o0).lock();
                case 1:
                    try {
                        o0 = api.java.util.ArrayList.$allocate();
                        o1 = ((api.ch.qos.logback.core.net.server.ConcurrentServerRunner) self).clients;
                        ((api.java.util.ArrayList) o0).$init(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    o1 = ((api.ch.qos.logback.core.net.server.ConcurrentServerRunner) self).clientsLock;
                    ((api.java.util.concurrent.locks.Lock) o1).unlock();
                    return o0;
                case 3:
                    o0 = caughtError;
                    o1 = ((api.ch.qos.logback.core.net.server.ConcurrentServerRunner) self).clientsLock;
                    ((api.java.util.concurrent.locks.Lock) o1).unlock();
                    throw (Throwable) o0;
            }
        }
    }

    /** removeClient(Lch/qos/logback/core/net/server/Client;)V */
    public static void removeClient(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.net.server.ConcurrentServerRunner) self).clientsLock;
                    ((api.java.util.concurrent.locks.Lock) o0).lock();
                case 1:
                    try {
                        o0 = ((api.ch.qos.logback.core.net.server.ConcurrentServerRunner) self).clients;
                        ((api.java.util.Collection) o0).remove(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    arg1 = ((api.ch.qos.logback.core.net.server.ConcurrentServerRunner) self).clientsLock;
                    ((api.java.util.concurrent.locks.Lock) arg1).unlock();
                    return;
                case 3:
                    arg1 = caughtError;
                    o0 = ((api.ch.qos.logback.core.net.server.ConcurrentServerRunner) self).clientsLock;
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    throw (Throwable) arg1;
            }
        }
    }

    /** accept(Lch/qos/logback/core/net/server/ClientVisitor;)V */
    public static void accept(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.net.server.ConcurrentServerRunner) self).copyClients();
                    o0 = ((api.java.util.Collection) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.ch.qos.logback.core.net.server.Client.class);
                case 3:
                    try {
                        ((api.ch.qos.logback.core.net.server.ClientVisitor) arg1).visit(o1);
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 1; continue;
                case 5:
                    o2 = caughtError;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append$2(o1);
                    o1 = ": ";
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    ((api.java.lang.StringBuilder) o3).append$2(o2);
                    o1 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o1);
                    block = 1; continue;
                case 6:
                    return;
            }
        }
    }

    /** isRunning()Z */
    public static int isRunning(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.core.net.server.ConcurrentServerRunner) self).running;
        return i0;
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    ((api.ch.qos.logback.core.net.server.ConcurrentServerRunner) self).setRunning(i0);
                case 1:
                    try {
                        o0 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o0).$init();
                        o1 = "listening on ";
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        o1 = ((api.ch.qos.logback.core.net.server.ConcurrentServerRunner) self).listener;
                        ((api.java.lang.StringBuilder) o0).append$2(o1);
                        o0 = ((api.java.lang.StringBuilder) o0).$toString();
                        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(o0);
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 2:
                    try {
                        o0 = api.java.lang.Thread.currentThread();
                        i0 = ((api.java.lang.Thread) o0).isInterrupted();
                        if (i0 != 0) { block = 14; continue; }
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 3:
                    try {
                        o0 = ((api.ch.qos.logback.core.net.server.ConcurrentServerRunner) self).listener;
                        o0 = ((api.ch.qos.logback.core.net.server.ServerListener) o0).acceptClient();
                        i1 = ((api.ch.qos.logback.core.net.server.ConcurrentServerRunner) self).configureClient(o0);
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 4:
                    o2 = ": connection dropped";
                    if (i1 != 0) { block = 9; continue; }
                case 5:
                    try {
                        o1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o1).$init();
                        ((api.java.lang.StringBuilder) o1).append$2(o0);
                        ((api.java.lang.StringBuilder) o1).append(o2);
                        o1 = ((api.java.lang.StringBuilder) o1).$toString();
                        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o1);
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    try {
                        ((api.ch.qos.logback.core.net.server.Client) o0).close();
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    block = 2; continue;
                case 8:
                    o0 = caughtError;
                    block = 13; continue;
                case 9:
                    try {
                        o1 = ((api.ch.qos.logback.core.net.server.ConcurrentServerRunner) self).executor;
                        o3 = api.ch.qos.logback.core.net.server.ConcurrentServerRunner$ClientWrapper.$allocate();
                        ((api.ch.qos.logback.core.net.server.ConcurrentServerRunner$ClientWrapper) o3).$init(self, o0);
                        ((api.java.util.concurrent.Executor) o1).execute(o3);
                    } catch (caught.api.java.util.concurrent.RejectedExecutionException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    block = 2; continue;
                case 11:
                    try {
                        o1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o1).$init();
                        ((api.java.lang.StringBuilder) o1).append$2(o0);
                        ((api.java.lang.StringBuilder) o1).append(o2);
                        o1 = ((api.java.lang.StringBuilder) o1).$toString();
                        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o1);
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 12:
                    block = 6; continue;
                case 13:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "listener: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o0);
                case 14:
                    i0 = 0;
                    o0 = null;
                    ((api.ch.qos.logback.core.net.server.ConcurrentServerRunner) self).setRunning(i0);
                    o0 = "shutting down";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(o0);
                    o0 = ((api.ch.qos.logback.core.net.server.ConcurrentServerRunner) self).listener;
                    ((api.ch.qos.logback.core.net.server.ServerListener) o0).close();
                    return;
            }
        }
    }

    /** setRunning(Z)V */
    public static void setRunning(Object self, int arg1) throws Throwable {
        ((api.ch.qos.logback.core.net.server.ConcurrentServerRunner) self).running = arg1;
        return;
    }

    /** stop()V */
    public static void stop(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.net.server.ConcurrentServerRunner) self).listener;
        ((api.ch.qos.logback.core.net.server.ServerListener) o0).close();
        o0 = api.ch.qos.logback.core.net.server.ConcurrentServerRunner$1.$allocate();
        ((api.ch.qos.logback.core.net.server.ConcurrentServerRunner$1) o0).$init(self);
        ((api.ch.qos.logback.core.net.server.ConcurrentServerRunner) self).accept(o0);
        return;
    }
}
