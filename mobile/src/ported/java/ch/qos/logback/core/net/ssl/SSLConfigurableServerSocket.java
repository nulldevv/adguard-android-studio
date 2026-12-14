package ch.qos.logback.core.net.ssl;

public class SSLConfigurableServerSocket implements ch.qos.logback.core.net.ssl.SSLConfigurable {
    private final javax.net.ssl.SSLServerSocket delegate;

    public SSLConfigurableServerSocket(javax.net.ssl.SSLServerSocket sSLServerSocket) {
        this.delegate = sSLServerSocket;
    }

    public String[] getDefaultCipherSuites() {
        javax.net.ssl.SSLServerSocket sSLServerSocket = this.delegate;
        return sSLServerSocket.getEnabledCipherSuites();
    }

    public String[] getDefaultProtocols() {
        javax.net.ssl.SSLServerSocket sSLServerSocket = this.delegate;
        return sSLServerSocket.getEnabledProtocols();
    }

    public String[] getSupportedCipherSuites() {
        javax.net.ssl.SSLServerSocket sSLServerSocket = this.delegate;
        return sSLServerSocket.getSupportedCipherSuites();
    }

    public String[] getSupportedProtocols() {
        javax.net.ssl.SSLServerSocket sSLServerSocket = this.delegate;
        return sSLServerSocket.getSupportedProtocols();
    }

    public void setEnabledCipherSuites(String[] array) {
        javax.net.ssl.SSLServerSocket sSLServerSocket = this.delegate;
        sSLServerSocket.setEnabledCipherSuites(array);
    }

    public void setEnabledProtocols(String[] array) {
        javax.net.ssl.SSLServerSocket sSLServerSocket = this.delegate;
        sSLServerSocket.setEnabledProtocols(array);
    }

    public void setNeedClientAuth(boolean flag) {
        javax.net.ssl.SSLServerSocket sSLServerSocket = this.delegate;
        sSLServerSocket.setNeedClientAuth(flag);
    }

    public void setWantClientAuth(boolean flag) {
        javax.net.ssl.SSLServerSocket sSLServerSocket = this.delegate;
        sSLServerSocket.setWantClientAuth(flag);
    }
}
