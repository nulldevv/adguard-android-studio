package ch.qos.logback.core.boolex;

public interface EventEvaluator extends ch.qos.logback.core.spi.ContextAware, ch.qos.logback.core.spi.LifeCycle {
    boolean evaluate(Object object);

    String getName();

    void setName(String text);
}
