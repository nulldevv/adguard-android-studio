package lowered.ch.qos.logback.classic.net;

/** ch.qos.logback.classic.net.SSLSocketReceiver */
public final class SSLSocketReceiver {
    /** Ljavax/net/SocketFactory; */
    public Object socketFactory;
    /** Lch/qos/logback/core/net/ssl/SSLConfiguration; */
    public Object ssl;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.ch.qos.logback.classic.net.SocketReceiver) self).$init();
        return;
    }

    /** getSocketFactory()Ljavax/net/SocketFactory; */
    public static Object getSocketFactory(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.classic.net.SSLSocketReceiver) self).socketFactory;
        return o0;
    }

    /** getSsl()Lch/qos/logback/core/net/ssl/SSLConfiguration; */
    public static Object getSsl(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.net.SSLSocketReceiver) self).ssl;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.ch.qos.logback.core.net.ssl.SSLConfiguration.$allocate();
                    ((api.ch.qos.logback.core.net.ssl.SSLConfiguration) o0).$init();
                    ((api.ch.qos.logback.classic.net.SSLSocketReceiver) self).ssl = o0;
                case 2:
                    o0 = ((api.ch.qos.logback.classic.net.SSLSocketReceiver) self).ssl;
                    return o0;
            }
        }
    }

    /** setSsl(Lch/qos/logback/core/net/ssl/SSLConfiguration;)V */
    public static void setSsl(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.classic.net.SSLSocketReceiver) self).ssl = arg1;
        return;
    }

    /** shouldStart()Z */
    public static int shouldStart(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.ch.qos.logback.classic.net.SSLSocketReceiver) self).getSsl();
                        o0 = ((api.ch.qos.logback.core.net.ssl.SSLContextFactoryBean) o0).createContext(self);
                        o1 = ((api.ch.qos.logback.classic.net.SSLSocketReceiver) self).getSsl();
                        o1 = ((api.ch.qos.logback.core.net.ssl.SSLConfiguration) o1).getParameters();
                        o2 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).getContext();
                        ((api.ch.qos.logback.core.spi.ContextAwareBase) o1).setContext(o2);
                        o2 = api.ch.qos.logback.core.net.ssl.ConfigurableSSLSocketFactory.$allocate();
                        o0 = ((api.javax.net.ssl.SSLContext) o0).getSocketFactory();
                        ((api.ch.qos.logback.core.net.ssl.ConfigurableSSLSocketFactory) o2).$init(o1, o0);
                        ((api.ch.qos.logback.classic.net.SSLSocketReceiver) self).socketFactory = o2;
                        i0 = ((api.ch.qos.logback.classic.net.SocketReceiver) self).$parent$shouldStart();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return i0;
                case 2:
                    o0 = caughtError;
                    o1 = ((api.java.lang.Throwable) o0).getMessage();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o1, o0);
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }
}
