package ch.qos.logback.classic.net;

import ch.qos.logback.classic.LoggerContext;
import ch.qos.logback.core.net.ssl.ConfigurableSSLServerSocketFactory;
import ch.qos.logback.core.net.ssl.SSLParametersConfiguration;
import javax.net.ServerSocketFactory;
import javax.net.ssl.SSLContext;

public class SimpleSSLSocketServer extends SimpleSocketServer {
    private final ServerSocketFactory socketFactory;

    public SimpleSSLSocketServer(LoggerContext loggerContext, int number) throws java.security.NoSuchAlgorithmException {
        this(loggerContext, number, SSLContext.getDefault());
    }

    public SimpleSSLSocketServer(LoggerContext loggerContext, int number, SSLContext sSLContext) {
        super(loggerContext, number);
        if (sSLContext != null) {
            SSLParametersConfiguration sSLParametersConfiguration = new SSLParametersConfiguration();
            sSLParametersConfiguration.setContext(loggerContext);
            this.socketFactory = new ConfigurableSSLServerSocketFactory(sSLParametersConfiguration, sSLContext.getServerSocketFactory());
        } else {
            throw new NullPointerException("SSL context required");
        }
    }

    public static void main(String[] strings) {
        SimpleSocketServer.doMain(SimpleSSLSocketServer.class, strings);
    }

    public ServerSocketFactory getServerSocketFactory() {
        return this.socketFactory;
    }
}
