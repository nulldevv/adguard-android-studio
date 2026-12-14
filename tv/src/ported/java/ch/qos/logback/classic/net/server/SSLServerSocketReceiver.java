package ch.qos.logback.classic.net.server;

public class SSLServerSocketReceiver extends ch.qos.logback.classic.net.server.ServerSocketReceiver implements ch.qos.logback.core.net.ssl.SSLComponent {
    private javax.net.ServerSocketFactory socketFactory;
    private ch.qos.logback.core.net.ssl.SSLConfiguration ssl;

    public SSLServerSocketReceiver() {
        super();
    }

    public javax.net.ServerSocketFactory getServerSocketFactory() {
        javax.net.ServerSocketFactory serverSocketFactory = this.socketFactory;
        if (serverSocketFactory != null) {
            return this.socketFactory;
        }
        ch.qos.logback.core.net.ssl.SSLConfiguration sSLConfiguration = this.getSsl();
        javax.net.ssl.SSLContext sSLContext = ((ch.qos.logback.core.net.ssl.SSLContextFactoryBean) sSLConfiguration).createContext((ch.qos.logback.core.spi.ContextAware) this);
        ch.qos.logback.core.net.ssl.SSLConfiguration sSLConfiguration2 = this.getSsl();
        ch.qos.logback.core.net.ssl.SSLParametersConfiguration sSLParametersConfiguration = sSLConfiguration2.getParameters();
        ch.qos.logback.core.Context context = this.getContext();
        ((ch.qos.logback.core.spi.ContextAwareBase) sSLParametersConfiguration).setContext(context);
        javax.net.ssl.SSLServerSocketFactory sSLServerSocketFactory = sSLContext.getServerSocketFactory();
        ch.qos.logback.core.net.ssl.ConfigurableSSLServerSocketFactory configurableSSLServerSocketFactory = new ch.qos.logback.core.net.ssl.ConfigurableSSLServerSocketFactory(sSLParametersConfiguration, sSLServerSocketFactory);
        this.socketFactory = configurableSSLServerSocketFactory;
        return this.socketFactory;
    }

    public ch.qos.logback.core.net.ssl.SSLConfiguration getSsl() {
        ch.qos.logback.core.net.ssl.SSLConfiguration sSLConfiguration = this.ssl;
        if (sSLConfiguration != null) {
            return this.ssl;
        }
        ch.qos.logback.core.net.ssl.SSLConfiguration sSLConfiguration2 = new ch.qos.logback.core.net.ssl.SSLConfiguration();
        this.ssl = sSLConfiguration2;
        return this.ssl;
    }

    public void setSsl(ch.qos.logback.core.net.ssl.SSLConfiguration sSLConfiguration) {
        this.ssl = sSLConfiguration;
    }
}
