package ch.qos.logback.core.net.server;

import ch.qos.logback.core.net.ssl.ConfigurableSSLServerSocketFactory;
import ch.qos.logback.core.net.ssl.SSLComponent;
import ch.qos.logback.core.net.ssl.SSLConfiguration;
import ch.qos.logback.core.net.ssl.SSLParametersConfiguration;
import javax.net.ServerSocketFactory;
import javax.net.ssl.SSLContext;

public abstract class SSLServerSocketAppenderBase extends AbstractServerSocketAppender implements SSLComponent {
    private ServerSocketFactory socketFactory;
    private SSLConfiguration ssl;

    public ServerSocketFactory getServerSocketFactory() {
        return this.socketFactory;
    }

    public SSLConfiguration getSsl() {
        if (this.ssl == null) {
            this.ssl = new SSLConfiguration();
        }

        return this.ssl;
    }

    public void setSsl(SSLConfiguration ssl) {
        this.ssl = ssl;
    }

    public void start() {
        try {
            SSLContext ssl = this.getSsl().createContext(this);
            SSLParametersConfiguration ssl2 = this.getSsl().getParameters();
            ssl2.setContext(this.getContext());
            ConfigurableSSLServerSocketFactory configurableSSLServerSocketFactory = new ConfigurableSSLServerSocketFactory(ssl2, ssl.getServerSocketFactory());
            this.socketFactory = configurableSSLServerSocketFactory;
            super.start();
        } catch (Exception error) {
            this.addError(error.getMessage(), error);
        }
    }
}
