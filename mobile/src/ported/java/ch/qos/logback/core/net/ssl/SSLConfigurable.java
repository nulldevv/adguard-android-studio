package ch.qos.logback.core.net.ssl;

public interface SSLConfigurable {
    String[] getDefaultCipherSuites();

    String[] getDefaultProtocols();

    String[] getSupportedCipherSuites();

    String[] getSupportedProtocols();

    void setEnabledCipherSuites(String[] array);

    void setEnabledProtocols(String[] array);

    void setNeedClientAuth(boolean flag);

    void setWantClientAuth(boolean flag);
}
