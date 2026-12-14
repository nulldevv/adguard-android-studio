package lowered.ch.qos.logback.core.net.server;

/** ch.qos.logback.core.net.server.ConcurrentServerRunner$ClientWrapper */
public final class ConcurrentServerRunner$ClientWrapper {
    /** Lch/qos/logback/core/net/server/Client; */
    public Object delegate;
    /** Lch/qos/logback/core/net/server/ConcurrentServerRunner; */
    public Object this$0;

    /** <init>(Lch/qos/logback/core/net/server/ConcurrentServerRunner;Lch/qos/logback/core/net/server/Client;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.ch.qos.logback.core.net.server.ConcurrentServerRunner$ClientWrapper) self).this$0 = arg1;
        ((api.java.lang.Object) self).$init();
        ((api.ch.qos.logback.core.net.server.ConcurrentServerRunner$ClientWrapper) self).delegate = arg2;
        return;
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.net.server.ConcurrentServerRunner$ClientWrapper) self).delegate;
        ((api.ch.qos.logback.core.net.server.Client) o0).close();
        return;
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.net.server.ConcurrentServerRunner$ClientWrapper) self).this$0;
                    o1 = ((api.ch.qos.logback.core.net.server.ConcurrentServerRunner$ClientWrapper) self).delegate;
                    api.ch.qos.logback.core.net.server.ConcurrentServerRunner.access$000(o0, o1);
                case 1:
                    try {
                        o0 = ((api.ch.qos.logback.core.net.server.ConcurrentServerRunner$ClientWrapper) self).delegate;
                        ((api.java.lang.Runnable) o0).run();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    o0 = ((api.ch.qos.logback.core.net.server.ConcurrentServerRunner$ClientWrapper) self).this$0;
                    o1 = ((api.ch.qos.logback.core.net.server.ConcurrentServerRunner$ClientWrapper) self).delegate;
                    api.ch.qos.logback.core.net.server.ConcurrentServerRunner.access$100(o0, o1);
                    return;
                case 3:
                    o0 = caughtError;
                    o1 = ((api.ch.qos.logback.core.net.server.ConcurrentServerRunner$ClientWrapper) self).this$0;
                    o2 = ((api.ch.qos.logback.core.net.server.ConcurrentServerRunner$ClientWrapper) self).delegate;
                    api.ch.qos.logback.core.net.server.ConcurrentServerRunner.access$100(o1, o2);
                    throw (Throwable) o0;
            }
        }
    }
}
