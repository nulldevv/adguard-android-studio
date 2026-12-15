package ch.qos.logback.classic.net;

import ch.qos.logback.core.net.ssl.ConfigurableSSLSocketFactory;
import ch.qos.logback.core.net.ssl.SSLComponent;
import ch.qos.logback.core.net.ssl.SSLConfiguration;
import ch.qos.logback.core.net.ssl.SSLParametersConfiguration;
import javax.net.SocketFactory;
import javax.net.ssl.SSLContext;

public class SSLSocketReceiver extends SocketReceiver implements SSLComponent {
    private SocketFactory socketFactory;
    private SSLConfiguration ssl;

    public SocketFactory getSocketFactory() {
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

    public boolean shouldStart() {
        try {
            SSLContext ssl = this.getSsl().createContext(this);
            SSLParametersConfiguration ssl2 = this.getSsl().getParameters();
            ssl2.setContext(this.getContext());
            ConfigurableSSLSocketFactory configurableSSLSocketFactory = new ConfigurableSSLSocketFactory(ssl2, ssl.getSocketFactory());
            this.socketFactory = configurableSSLSocketFactory;
            return super.shouldStart();
        } catch (Exception error) {
            this.addError(error.getMessage(), error);
            return false;
        }
    }
}
