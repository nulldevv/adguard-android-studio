package ch.qos.logback.core.net.ssl;

public class SSLConfiguration extends ch.qos.logback.core.net.ssl.SSLContextFactoryBean {
    private ch.qos.logback.core.net.ssl.SSLParametersConfiguration parameters;

    public SSLConfiguration() {
        super();
    }

    public ch.qos.logback.core.net.ssl.SSLParametersConfiguration getParameters() {
        ch.qos.logback.core.net.ssl.SSLParametersConfiguration sSLParametersConfiguration = this.parameters;
        if (sSLParametersConfiguration != null) {
            return this.parameters;
        }
        ch.qos.logback.core.net.ssl.SSLParametersConfiguration sSLParametersConfiguration2 = new ch.qos.logback.core.net.ssl.SSLParametersConfiguration();
        this.parameters = sSLParametersConfiguration2;
        return this.parameters;
    }

    public void setParameters(ch.qos.logback.core.net.ssl.SSLParametersConfiguration sSLParametersConfiguration) {
        this.parameters = sSLParametersConfiguration;
    }
}
