package ch.qos.logback.classic.util;

public class DefaultNestedComponentRules {
    public DefaultNestedComponentRules() {}

    public static void addDefaultNestedComponentRegistryRules(ch.qos.logback.core.joran.spi.DefaultNestedComponentRegistry defaultNestedComponentRegistry) {
        Class type = ch.qos.logback.core.AppenderBase.class;
        Class type2 = ch.qos.logback.classic.PatternLayout.class;
        defaultNestedComponentRegistry.add(type, "layout", type2);
        Class type3 = ch.qos.logback.core.UnsynchronizedAppenderBase.class;
        defaultNestedComponentRegistry.add(type3, "layout", type2);
        Class type4 = ch.qos.logback.classic.encoder.PatternLayoutEncoder.class;
        defaultNestedComponentRegistry.add(type, "encoder", type4);
        defaultNestedComponentRegistry.add(type3, "encoder", type4);
        ch.qos.logback.core.net.ssl.SSLNestedComponentRegistryRules.addDefaultNestedComponentRegistryRules(defaultNestedComponentRegistry);
    }
}
