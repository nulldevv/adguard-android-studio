package ch.qos.logback.core.net.ssl;

public class SSLConfigurableSocket implements ch.qos.logback.core.net.ssl.SSLConfigurable {
    private final javax.net.ssl.SSLSocket delegate;

    public SSLConfigurableSocket(javax.net.ssl.SSLSocket sSLSocket) {
        this.delegate = sSLSocket;
    }

    public String[] getDefaultCipherSuites() {
        javax.net.ssl.SSLSocket sSLSocket = this.delegate;
        return sSLSocket.getEnabledCipherSuites();
    }

    public String[] getDefaultProtocols() {
        javax.net.ssl.SSLSocket sSLSocket = this.delegate;
        return sSLSocket.getEnabledProtocols();
    }

    public String[] getSupportedCipherSuites() {
        javax.net.ssl.SSLSocket sSLSocket = this.delegate;
        return sSLSocket.getSupportedCipherSuites();
    }

    public String[] getSupportedProtocols() {
        javax.net.ssl.SSLSocket sSLSocket = this.delegate;
        return sSLSocket.getSupportedProtocols();
    }

    public void setEnabledCipherSuites(String[] array) {
        javax.net.ssl.SSLSocket sSLSocket = this.delegate;
        sSLSocket.setEnabledCipherSuites(array);
    }

    public void setEnabledProtocols(String[] array) {
        javax.net.ssl.SSLSocket sSLSocket = this.delegate;
        sSLSocket.setEnabledProtocols(array);
    }

    public void setNeedClientAuth(boolean flag) {
        javax.net.ssl.SSLSocket sSLSocket = this.delegate;
        sSLSocket.setNeedClientAuth(flag);
    }

    public void setWantClientAuth(boolean flag) {
        javax.net.ssl.SSLSocket sSLSocket = this.delegate;
        sSLSocket.setWantClientAuth(flag);
    }
}
