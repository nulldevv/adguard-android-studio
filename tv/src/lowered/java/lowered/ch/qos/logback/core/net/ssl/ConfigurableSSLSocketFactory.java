package lowered.ch.qos.logback.core.net.ssl;

/** ch.qos.logback.core.net.ssl.ConfigurableSSLSocketFactory */
public final class ConfigurableSSLSocketFactory {
    /** Ljavax/net/ssl/SSLSocketFactory; */
    public Object delegate;
    /** Lch/qos/logback/core/net/ssl/SSLParametersConfiguration; */
    public Object parameters;

    /** <init>(Lch/qos/logback/core/net/ssl/SSLParametersConfiguration;Ljavax/net/ssl/SSLSocketFactory;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.javax.net.SocketFactory) self).$init();
        ((api.ch.qos.logback.core.net.ssl.ConfigurableSSLSocketFactory) self).parameters = arg1;
        ((api.ch.qos.logback.core.net.ssl.ConfigurableSSLSocketFactory) self).delegate = arg2;
        return;
    }

    /** createSocket(Ljava/lang/String;I)Ljava/net/Socket; */
    public static Object createSocket(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        o0 = ((api.ch.qos.logback.core.net.ssl.ConfigurableSSLSocketFactory) self).delegate;
        arg1 = ((api.javax.net.SocketFactory) o0).createSocket$2(arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.javax.net.ssl.SSLSocket.class);
        oA2 = ((api.ch.qos.logback.core.net.ssl.ConfigurableSSLSocketFactory) self).parameters;
        o0 = api.ch.qos.logback.core.net.ssl.SSLConfigurableSocket.$allocate();
        ((api.ch.qos.logback.core.net.ssl.SSLConfigurableSocket) o0).$init(arg1);
        ((api.ch.qos.logback.core.net.ssl.SSLParametersConfiguration) oA2).configure(o0);
        return arg1;
    }

    /** createSocket(Ljava/lang/String;ILjava/net/InetAddress;I)Ljava/net/Socket; */
    public static Object createSocket$2(Object self, Object arg1, int arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, oA2 = null;
        o0 = ((api.ch.qos.logback.core.net.ssl.ConfigurableSSLSocketFactory) self).delegate;
        arg1 = ((api.javax.net.SocketFactory) o0).createSocket(arg1, arg2, arg3, arg4);
        arg1 = bridge.Runtime.cast(arg1, api.javax.net.ssl.SSLSocket.class);
        oA2 = ((api.ch.qos.logback.core.net.ssl.ConfigurableSSLSocketFactory) self).parameters;
        arg3 = api.ch.qos.logback.core.net.ssl.SSLConfigurableSocket.$allocate();
        ((api.ch.qos.logback.core.net.ssl.SSLConfigurableSocket) arg3).$init(arg1);
        ((api.ch.qos.logback.core.net.ssl.SSLParametersConfiguration) oA2).configure(arg3);
        return arg1;
    }

    /** createSocket(Ljava/net/InetAddress;I)Ljava/net/Socket; */
    public static Object createSocket$3(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        o0 = ((api.ch.qos.logback.core.net.ssl.ConfigurableSSLSocketFactory) self).delegate;
        arg1 = ((api.javax.net.SocketFactory) o0).createSocket(arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.javax.net.ssl.SSLSocket.class);
        oA2 = ((api.ch.qos.logback.core.net.ssl.ConfigurableSSLSocketFactory) self).parameters;
        o0 = api.ch.qos.logback.core.net.ssl.SSLConfigurableSocket.$allocate();
        ((api.ch.qos.logback.core.net.ssl.SSLConfigurableSocket) o0).$init(arg1);
        ((api.ch.qos.logback.core.net.ssl.SSLParametersConfiguration) oA2).configure(o0);
        return arg1;
    }

    /** createSocket(Ljava/net/InetAddress;ILjava/net/InetAddress;I)Ljava/net/Socket; */
    public static Object createSocket$4(Object self, Object arg1, int arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, oA2 = null;
        o0 = ((api.ch.qos.logback.core.net.ssl.ConfigurableSSLSocketFactory) self).delegate;
        arg1 = ((api.javax.net.SocketFactory) o0).createSocket$2(arg1, arg2, arg3, arg4);
        arg1 = bridge.Runtime.cast(arg1, api.javax.net.ssl.SSLSocket.class);
        oA2 = ((api.ch.qos.logback.core.net.ssl.ConfigurableSSLSocketFactory) self).parameters;
        arg3 = api.ch.qos.logback.core.net.ssl.SSLConfigurableSocket.$allocate();
        ((api.ch.qos.logback.core.net.ssl.SSLConfigurableSocket) arg3).$init(arg1);
        ((api.ch.qos.logback.core.net.ssl.SSLParametersConfiguration) oA2).configure(arg3);
        return arg1;
    }
}
