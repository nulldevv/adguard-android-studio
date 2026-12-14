package lowered.ch.qos.logback.core.net;

/** ch.qos.logback.core.net.AbstractSSLSocketAppender */
public final class AbstractSSLSocketAppender {
    /** Ljavax/net/SocketFactory; */
    public Object socketFactory;
    /** Lch/qos/logback/core/net/ssl/SSLConfiguration; */
    public Object ssl;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).$init();
        return;
    }

    /** getSocketFactory()Ljavax/net/SocketFactory; */
    public static Object getSocketFactory(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.net.AbstractSSLSocketAppender) self).socketFactory;
        return o0;
    }

    /** getSsl()Lch/qos/logback/core/net/ssl/SSLConfiguration; */
    public static Object getSsl(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.net.AbstractSSLSocketAppender) self).ssl;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.ch.qos.logback.core.net.ssl.SSLConfiguration.$allocate();
                    ((api.ch.qos.logback.core.net.ssl.SSLConfiguration) o0).$init();
                    ((api.ch.qos.logback.core.net.AbstractSSLSocketAppender) self).ssl = o0;
                case 2:
                    o0 = ((api.ch.qos.logback.core.net.AbstractSSLSocketAppender) self).ssl;
                    return o0;
            }
        }
    }

    /** setSsl(Lch/qos/logback/core/net/ssl/SSLConfiguration;)V */
    public static void setSsl(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.net.AbstractSSLSocketAppender) self).ssl = arg1;
        return;
    }

    /** start()V */
    public static void start(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.ch.qos.logback.core.net.AbstractSSLSocketAppender) self).getSsl();
                        o0 = ((api.ch.qos.logback.core.net.ssl.SSLContextFactoryBean) o0).createContext(self);
                        o1 = ((api.ch.qos.logback.core.net.AbstractSSLSocketAppender) self).getSsl();
                        o1 = ((api.ch.qos.logback.core.net.ssl.SSLConfiguration) o1).getParameters();
                        o2 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).getContext();
                        ((api.ch.qos.logback.core.spi.ContextAwareBase) o1).setContext(o2);
                        o2 = api.ch.qos.logback.core.net.ssl.ConfigurableSSLSocketFactory.$allocate();
                        o0 = ((api.javax.net.ssl.SSLContext) o0).getSocketFactory();
                        ((api.ch.qos.logback.core.net.ssl.ConfigurableSSLSocketFactory) o2).$init(o1, o0);
                        ((api.ch.qos.logback.core.net.AbstractSSLSocketAppender) self).socketFactory = o2;
                        ((api.ch.qos.logback.core.net.AbstractSocketAppender) self).$parent$start();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = caughtError;
                    o1 = ((api.java.lang.Throwable) o0).getMessage();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o1, o0);
                case 3:
                    return;
            }
        }
    }
}
