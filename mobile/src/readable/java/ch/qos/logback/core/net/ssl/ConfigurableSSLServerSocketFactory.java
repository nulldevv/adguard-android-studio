package ch.qos.logback.core.net.ssl;

import java.net.InetAddress;
import java.net.ServerSocket;
import javax.net.ServerSocketFactory;
import javax.net.ssl.SSLServerSocket;
import javax.net.ssl.SSLServerSocketFactory;

public class ConfigurableSSLServerSocketFactory extends ServerSocketFactory {
    private final SSLServerSocketFactory delegate;
    private final SSLParametersConfiguration parameters;

    public ConfigurableSSLServerSocketFactory(SSLParametersConfiguration parameters, SSLServerSocketFactory delegate) {
        this.parameters = parameters;
        this.delegate = delegate;
    }

    public ServerSocket createServerSocket(int number) throws java.io.IOException {
        SSLServerSocket sSLServerSocket = (SSLServerSocket)this.delegate.createServerSocket(number);
        this.parameters.configure(new SSLConfigurableServerSocket(sSLServerSocket));
        return sSLServerSocket;
    }

    public ServerSocket createServerSocket(int number, int number2) throws java.io.IOException {
        SSLServerSocket sSLServerSocket = (SSLServerSocket)this.delegate.createServerSocket(number, number2);
        this.parameters.configure(new SSLConfigurableServerSocket(sSLServerSocket));
        return sSLServerSocket;
    }

    public ServerSocket createServerSocket(int number, int number2, InetAddress inetAddress) throws java.io.IOException {
        SSLServerSocket sSLServerSocket = (SSLServerSocket)this.delegate.createServerSocket(number, number2, inetAddress);
        this.parameters.configure(new SSLConfigurableServerSocket(sSLServerSocket));
        return sSLServerSocket;
    }
}
