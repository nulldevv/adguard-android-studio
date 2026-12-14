package ch.qos.logback.classic.joran;

public class JoranConfigurator extends ch.qos.logback.core.joran.JoranConfiguratorBase {
    public JoranConfigurator() {
        super();
    }

    public void addDefaultNestedComponentRegistryRules(ch.qos.logback.core.joran.spi.DefaultNestedComponentRegistry defaultNestedComponentRegistry) {
        ch.qos.logback.classic.util.DefaultNestedComponentRules.addDefaultNestedComponentRegistryRules(defaultNestedComponentRegistry);
    }

    public void addInstanceRules(ch.qos.logback.core.joran.spi.RuleStore ruleStore) {
        super.addInstanceRules(ruleStore);
        ch.qos.logback.core.joran.spi.ElementSelector elementSelector = new ch.qos.logback.core.joran.spi.ElementSelector("configuration");
        ch.qos.logback.classic.joran.action.ConfigurationAction configurationAction = new ch.qos.logback.classic.joran.action.ConfigurationAction();
        ruleStore.addRule(elementSelector, (ch.qos.logback.core.joran.action.Action) configurationAction);
        ch.qos.logback.core.joran.spi.ElementSelector elementSelector2 = new ch.qos.logback.core.joran.spi.ElementSelector("configuration/contextName");
        ch.qos.logback.classic.joran.action.ContextNameAction contextNameAction = new ch.qos.logback.classic.joran.action.ContextNameAction();
        ruleStore.addRule(elementSelector2, (ch.qos.logback.core.joran.action.Action) contextNameAction);
        ch.qos.logback.core.joran.spi.ElementSelector elementSelector3 = new ch.qos.logback.core.joran.spi.ElementSelector("configuration/contextListener");
        ch.qos.logback.classic.joran.action.LoggerContextListenerAction loggerContextListenerAction = new ch.qos.logback.classic.joran.action.LoggerContextListenerAction();
        ruleStore.addRule(elementSelector3, (ch.qos.logback.core.joran.action.Action) loggerContextListenerAction);
        ch.qos.logback.core.joran.spi.ElementSelector elementSelector4 = new ch.qos.logback.core.joran.spi.ElementSelector("configuration/appender/sift");
        ch.qos.logback.classic.sift.SiftAction siftAction = new ch.qos.logback.classic.sift.SiftAction();
        ruleStore.addRule(elementSelector4, (ch.qos.logback.core.joran.action.Action) siftAction);
        ch.qos.logback.core.joran.spi.ElementSelector elementSelector5 = new ch.qos.logback.core.joran.spi.ElementSelector("configuration/appender/sift/*");
        ch.qos.logback.core.joran.action.NOPAction nOPAction = new ch.qos.logback.core.joran.action.NOPAction();
        ruleStore.addRule(elementSelector5, (ch.qos.logback.core.joran.action.Action) nOPAction);
        ch.qos.logback.core.joran.spi.ElementSelector elementSelector6 = new ch.qos.logback.core.joran.spi.ElementSelector("configuration/logger");
        ch.qos.logback.classic.joran.action.LoggerAction loggerAction = new ch.qos.logback.classic.joran.action.LoggerAction();
        ruleStore.addRule(elementSelector6, (ch.qos.logback.core.joran.action.Action) loggerAction);
        ch.qos.logback.core.joran.spi.ElementSelector elementSelector7 = new ch.qos.logback.core.joran.spi.ElementSelector("configuration/logger/level");
        ch.qos.logback.classic.joran.action.LevelAction levelAction = new ch.qos.logback.classic.joran.action.LevelAction();
        ruleStore.addRule(elementSelector7, (ch.qos.logback.core.joran.action.Action) levelAction);
        ch.qos.logback.core.joran.spi.ElementSelector elementSelector8 = new ch.qos.logback.core.joran.spi.ElementSelector("configuration/root");
        ch.qos.logback.classic.joran.action.RootLoggerAction rootLoggerAction = new ch.qos.logback.classic.joran.action.RootLoggerAction();
        ruleStore.addRule(elementSelector8, (ch.qos.logback.core.joran.action.Action) rootLoggerAction);
        ch.qos.logback.core.joran.spi.ElementSelector elementSelector9 = new ch.qos.logback.core.joran.spi.ElementSelector("configuration/root/level");
        ch.qos.logback.classic.joran.action.LevelAction levelAction2 = new ch.qos.logback.classic.joran.action.LevelAction();
        ruleStore.addRule(elementSelector9, (ch.qos.logback.core.joran.action.Action) levelAction2);
        ch.qos.logback.core.joran.spi.ElementSelector elementSelector10 = new ch.qos.logback.core.joran.spi.ElementSelector("configuration/logger/appender-ref");
        ch.qos.logback.core.joran.action.AppenderRefAction appenderRefAction = new ch.qos.logback.core.joran.action.AppenderRefAction();
        ruleStore.addRule(elementSelector10, (ch.qos.logback.core.joran.action.Action) appenderRefAction);
        ch.qos.logback.core.joran.spi.ElementSelector elementSelector11 = new ch.qos.logback.core.joran.spi.ElementSelector("configuration/root/appender-ref");
        ch.qos.logback.core.joran.action.AppenderRefAction appenderRefAction2 = new ch.qos.logback.core.joran.action.AppenderRefAction();
        ruleStore.addRule(elementSelector11, (ch.qos.logback.core.joran.action.Action) appenderRefAction2);
        ch.qos.logback.core.joran.spi.ElementSelector elementSelector12 = new ch.qos.logback.core.joran.spi.ElementSelector("configuration/include");
        ch.qos.logback.core.joran.action.IncludeAction includeAction = new ch.qos.logback.core.joran.action.IncludeAction();
        ruleStore.addRule(elementSelector12, (ch.qos.logback.core.joran.action.Action) includeAction);
        ch.qos.logback.core.joran.spi.ElementSelector elementSelector13 = new ch.qos.logback.core.joran.spi.ElementSelector("configuration/includes");
        ch.qos.logback.classic.joran.action.FindIncludeAction findIncludeAction = new ch.qos.logback.classic.joran.action.FindIncludeAction();
        ruleStore.addRule(elementSelector13, (ch.qos.logback.core.joran.action.Action) findIncludeAction);
        ch.qos.logback.core.joran.spi.ElementSelector elementSelector14 = new ch.qos.logback.core.joran.spi.ElementSelector("configuration/includes/include");
        ch.qos.logback.classic.joran.action.ConditionalIncludeAction conditionalIncludeAction = new ch.qos.logback.classic.joran.action.ConditionalIncludeAction();
        ruleStore.addRule(elementSelector14, (ch.qos.logback.core.joran.action.Action) conditionalIncludeAction);
        ch.qos.logback.core.joran.spi.ElementSelector elementSelector15 = new ch.qos.logback.core.joran.spi.ElementSelector("configuration/receiver");
        ch.qos.logback.classic.joran.action.ReceiverAction receiverAction = new ch.qos.logback.classic.joran.action.ReceiverAction();
        ruleStore.addRule(elementSelector15, (ch.qos.logback.core.joran.action.Action) receiverAction);
    }
}
