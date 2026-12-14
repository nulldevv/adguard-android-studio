package ch.qos.logback.classic.spi;

public interface Configurator extends ch.qos.logback.core.spi.ContextAware {
    void configure(ch.qos.logback.classic.LoggerContext loggerContext);
}
