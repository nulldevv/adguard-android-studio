package ch.qos.logback.core.joran.spi;

public interface RuleStore {
    void addRule(ch.qos.logback.core.joran.spi.ElementSelector elementSelector, ch.qos.logback.core.joran.action.Action action);

    void addRule(ch.qos.logback.core.joran.spi.ElementSelector elementSelector, String text);

    java.util.List matchActions(ch.qos.logback.core.joran.spi.ElementPath elementPath);
}
