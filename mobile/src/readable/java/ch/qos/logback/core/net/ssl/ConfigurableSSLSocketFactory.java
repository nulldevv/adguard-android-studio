package ch.qos.logback.core.net.ssl;

import java.net.InetAddress;
import java.net.Socket;
import javax.net.SocketFactory;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

public class ConfigurableSSLSocketFactory extends SocketFactory {
    private final SSLSocketFactory delegate;
    private final SSLParametersConfiguration parameters;

    public ConfigurableSSLSocketFactory(SSLParametersConfiguration parameters, SSLSocketFactory delegate) {
        this.parameters = parameters;
        this.delegate = delegate;
    }

    public Socket createSocket(String text, int number) throws java.io.IOException {
        SSLSocket sSLSocket = (SSLSocket)this.delegate.createSocket(text, number);
        this.parameters.configure(new SSLConfigurableSocket(sSLSocket));
        return sSLSocket;
    }

    public Socket createSocket(String text, int number, InetAddress inetAddress, int number2) throws java.io.IOException {
        SSLSocket sSLSocket = (SSLSocket)this.delegate.createSocket(text, number, inetAddress, number2);
        this.parameters.configure(new SSLConfigurableSocket(sSLSocket));
        return sSLSocket;
    }

    public Socket createSocket(InetAddress inetAddress, int number) throws java.io.IOException {
        SSLSocket sSLSocket = (SSLSocket)this.delegate.createSocket(inetAddress, number);
        this.parameters.configure(new SSLConfigurableSocket(sSLSocket));
        return sSLSocket;
    }

    public Socket createSocket(InetAddress inetAddress, int number, InetAddress inetAddress2, int number2) throws java.io.IOException {
        SSLSocket sSLSocket = (SSLSocket)this.delegate.createSocket(inetAddress, number, inetAddress2, number2);
        this.parameters.configure(new SSLConfigurableSocket(sSLSocket));
        return sSLSocket;
    }
}
