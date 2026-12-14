package lowered.ch.qos.logback.core.net.ssl;

/** ch.qos.logback.core.net.ssl.ConfigurableSSLServerSocketFactory */
public final class ConfigurableSSLServerSocketFactory {
    /** Ljavax/net/ssl/SSLServerSocketFactory; */
    public Object delegate;
    /** Lch/qos/logback/core/net/ssl/SSLParametersConfiguration; */
    public Object parameters;

    /** <init>(Lch/qos/logback/core/net/ssl/SSLParametersConfiguration;Ljavax/net/ssl/SSLServerSocketFactory;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.javax.net.ServerSocketFactory) self).$init();
        ((api.ch.qos.logback.core.net.ssl.ConfigurableSSLServerSocketFactory) self).parameters = arg1;
        ((api.ch.qos.logback.core.net.ssl.ConfigurableSSLServerSocketFactory) self).delegate = arg2;
        return;
    }

    /** createServerSocket(I)Ljava/net/ServerSocket; */
    public static Object createServerSocket(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.ch.qos.logback.core.net.ssl.ConfigurableSSLServerSocketFactory) self).delegate;
        oA1 = ((api.javax.net.ServerSocketFactory) o0).createServerSocket(arg1);
        oA1 = bridge.Runtime.cast(oA1, api.javax.net.ssl.SSLServerSocket.class);
        o0 = ((api.ch.qos.logback.core.net.ssl.ConfigurableSSLServerSocketFactory) self).parameters;
        o1 = api.ch.qos.logback.core.net.ssl.SSLConfigurableServerSocket.$allocate();
        ((api.ch.qos.logback.core.net.ssl.SSLConfigurableServerSocket) o1).$init(oA1);
        ((api.ch.qos.logback.core.net.ssl.SSLParametersConfiguration) o0).configure(o1);
        return oA1;
    }

    /** createServerSocket(II)Ljava/net/ServerSocket; */
    public static Object createServerSocket$2(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        o0 = ((api.ch.qos.logback.core.net.ssl.ConfigurableSSLServerSocketFactory) self).delegate;
        oA1 = ((api.javax.net.ServerSocketFactory) o0).createServerSocket(arg1, arg2);
        oA1 = bridge.Runtime.cast(oA1, api.javax.net.ssl.SSLServerSocket.class);
        oA2 = ((api.ch.qos.logback.core.net.ssl.ConfigurableSSLServerSocketFactory) self).parameters;
        o0 = api.ch.qos.logback.core.net.ssl.SSLConfigurableServerSocket.$allocate();
        ((api.ch.qos.logback.core.net.ssl.SSLConfigurableServerSocket) o0).$init(oA1);
        ((api.ch.qos.logback.core.net.ssl.SSLParametersConfiguration) oA2).configure(o0);
        return oA1;
    }

    /** createServerSocket(IILjava/net/InetAddress;)Ljava/net/ServerSocket; */
    public static Object createServerSocket$3(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        o0 = ((api.ch.qos.logback.core.net.ssl.ConfigurableSSLServerSocketFactory) self).delegate;
        oA1 = ((api.javax.net.ServerSocketFactory) o0).createServerSocket(arg1, arg2, arg3);
        oA1 = bridge.Runtime.cast(oA1, api.javax.net.ssl.SSLServerSocket.class);
        oA2 = ((api.ch.qos.logback.core.net.ssl.ConfigurableSSLServerSocketFactory) self).parameters;
        arg3 = api.ch.qos.logback.core.net.ssl.SSLConfigurableServerSocket.$allocate();
        ((api.ch.qos.logback.core.net.ssl.SSLConfigurableServerSocket) arg3).$init(oA1);
        ((api.ch.qos.logback.core.net.ssl.SSLParametersConfiguration) oA2).configure(arg3);
        return oA1;
    }
}
