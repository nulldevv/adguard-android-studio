package lowered.ch.qos.logback.classic.net;

/** ch.qos.logback.classic.net.SimpleSSLSocketServer */
public final class SimpleSSLSocketServer {
    /** Ljavax/net/ServerSocketFactory; */
    public Object socketFactory;

    /** <init>(Lch/qos/logback/classic/LoggerContext;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = api.javax.net.ssl.SSLContext.getDefault();
        ((api.ch.qos.logback.classic.net.SimpleSSLSocketServer) self).$init(arg1, arg2, o0);
        return;
    }

    /** <init>(Lch/qos/logback/classic/LoggerContext;ILjavax/net/ssl/SSLContext;)V */
    public static void initialize$2(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.ch.qos.logback.classic.net.SimpleSocketServer) self).$init(arg1, arg2);
                    if (arg3 == null) { block = 2; continue; }
                case 1:
                    oA2 = api.ch.qos.logback.core.net.ssl.SSLParametersConfiguration.$allocate();
                    ((api.ch.qos.logback.core.net.ssl.SSLParametersConfiguration) oA2).$init();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) oA2).setContext(arg1);
                    arg1 = api.ch.qos.logback.core.net.ssl.ConfigurableSSLServerSocketFactory.$allocate();
                    arg3 = ((api.javax.net.ssl.SSLContext) arg3).getServerSocketFactory();
                    ((api.ch.qos.logback.core.net.ssl.ConfigurableSSLServerSocketFactory) arg1).$init(oA2, arg3);
                    ((api.ch.qos.logback.classic.net.SimpleSSLSocketServer) self).socketFactory = arg1;
                    return;
                case 2:
                    arg1 = api.java.lang.NullPointerException.$allocate();
                    oA2 = "SSL context required";
                    ((api.java.lang.NullPointerException) arg1).$init(oA2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** main([Ljava/lang/String;)V */
    public static void main(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.ch.qos.logback.classic.net.SimpleSSLSocketServer.class;
        api.ch.qos.logback.classic.net.SimpleSocketServer.doMain(o0, arg1);
        return;
    }

    /** getServerSocketFactory()Ljavax/net/ServerSocketFactory; */
    public static Object getServerSocketFactory(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.classic.net.SimpleSSLSocketServer) self).socketFactory;
        return o0;
    }
}
