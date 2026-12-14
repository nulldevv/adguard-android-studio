package ch.qos.logback.core.net.ssl;

public class SSLNestedComponentRegistryRules {
    public SSLNestedComponentRegistryRules() {}

    public static void addDefaultNestedComponentRegistryRules(ch.qos.logback.core.joran.spi.DefaultNestedComponentRegistry defaultNestedComponentRegistry) {
        Class type = ch.qos.logback.core.net.ssl.SSLComponent.class;
        Class type2 = ch.qos.logback.core.net.ssl.SSLConfiguration.class;
        defaultNestedComponentRegistry.add(type, "ssl", type2);
        Class type3 = ch.qos.logback.core.net.ssl.SSLParametersConfiguration.class;
        defaultNestedComponentRegistry.add(type2, "parameters", type3);
        Class type4 = ch.qos.logback.core.net.ssl.KeyStoreFactoryBean.class;
        defaultNestedComponentRegistry.add(type2, "keyStore", type4);
        defaultNestedComponentRegistry.add(type2, "trustStore", type4);
        Class type5 = ch.qos.logback.core.net.ssl.KeyManagerFactoryFactoryBean.class;
        defaultNestedComponentRegistry.add(type2, "keyManagerFactory", type5);
        Class type6 = ch.qos.logback.core.net.ssl.TrustManagerFactoryFactoryBean.class;
        defaultNestedComponentRegistry.add(type2, "trustManagerFactory", type6);
        Class type7 = ch.qos.logback.core.net.ssl.SecureRandomFactoryBean.class;
        defaultNestedComponentRegistry.add(type2, "secureRandom", type7);
    }
}
