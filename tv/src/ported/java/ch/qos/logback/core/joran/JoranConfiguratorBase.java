package ch.qos.logback.core.joran;

public abstract class JoranConfiguratorBase extends ch.qos.logback.core.joran.GenericConfigurator {
    public JoranConfiguratorBase() {
        super();
    }

    public void addImplicitRules(ch.qos.logback.core.joran.spi.Interpreter interpreter) {
        ch.qos.logback.core.joran.action.NestedComplexPropertyIA nestedComplexPropertyIA = new ch.qos.logback.core.joran.action.NestedComplexPropertyIA();
        ch.qos.logback.core.Context context2 = this.context;
        ((ch.qos.logback.core.spi.ContextAwareBase) nestedComplexPropertyIA).setContext(context2);
        interpreter.addImplicitAction((ch.qos.logback.core.joran.action.ImplicitAction) nestedComplexPropertyIA);
        ch.qos.logback.core.joran.action.NestedBasicPropertyIA nestedBasicPropertyIA = new ch.qos.logback.core.joran.action.NestedBasicPropertyIA();
        ch.qos.logback.core.Context context3 = this.context;
        ((ch.qos.logback.core.spi.ContextAwareBase) nestedBasicPropertyIA).setContext(context3);
        interpreter.addImplicitAction((ch.qos.logback.core.joran.action.ImplicitAction) nestedBasicPropertyIA);
    }

    public void addInstanceRules(ch.qos.logback.core.joran.spi.RuleStore ruleStore) {
        ch.qos.logback.core.joran.spi.ElementSelector elementSelector = new ch.qos.logback.core.joran.spi.ElementSelector("configuration/property");
        ch.qos.logback.core.joran.action.PropertyAction propertyAction = new ch.qos.logback.core.joran.action.PropertyAction();
        ruleStore.addRule(elementSelector, (ch.qos.logback.core.joran.action.Action) propertyAction);
        ch.qos.logback.core.joran.spi.ElementSelector elementSelector2 = new ch.qos.logback.core.joran.spi.ElementSelector("configuration/substitutionProperty");
        ch.qos.logback.core.joran.action.PropertyAction propertyAction2 = new ch.qos.logback.core.joran.action.PropertyAction();
        ruleStore.addRule(elementSelector2, (ch.qos.logback.core.joran.action.Action) propertyAction2);
        ch.qos.logback.core.joran.spi.ElementSelector elementSelector3 = new ch.qos.logback.core.joran.spi.ElementSelector("configuration/timestamp");
        ch.qos.logback.core.joran.action.TimestampAction timestampAction = new ch.qos.logback.core.joran.action.TimestampAction();
        ruleStore.addRule(elementSelector3, (ch.qos.logback.core.joran.action.Action) timestampAction);
        ch.qos.logback.core.joran.spi.ElementSelector elementSelector4 = new ch.qos.logback.core.joran.spi.ElementSelector("configuration/shutdownHook");
        ch.qos.logback.core.joran.action.ShutdownHookAction shutdownHookAction = new ch.qos.logback.core.joran.action.ShutdownHookAction();
        ruleStore.addRule(elementSelector4, (ch.qos.logback.core.joran.action.Action) shutdownHookAction);
        ch.qos.logback.core.joran.spi.ElementSelector elementSelector5 = new ch.qos.logback.core.joran.spi.ElementSelector("configuration/define");
        ch.qos.logback.core.joran.action.DefinePropertyAction definePropertyAction = new ch.qos.logback.core.joran.action.DefinePropertyAction();
        ruleStore.addRule(elementSelector5, (ch.qos.logback.core.joran.action.Action) definePropertyAction);
        ch.qos.logback.core.joran.spi.ElementSelector elementSelector6 = new ch.qos.logback.core.joran.spi.ElementSelector("configuration/conversionRule");
        ch.qos.logback.core.joran.action.ConversionRuleAction conversionRuleAction = new ch.qos.logback.core.joran.action.ConversionRuleAction();
        ruleStore.addRule(elementSelector6, (ch.qos.logback.core.joran.action.Action) conversionRuleAction);
        ch.qos.logback.core.joran.spi.ElementSelector elementSelector7 = new ch.qos.logback.core.joran.spi.ElementSelector("configuration/statusListener");
        ch.qos.logback.core.joran.action.StatusListenerAction statusListenerAction = new ch.qos.logback.core.joran.action.StatusListenerAction();
        ruleStore.addRule(elementSelector7, (ch.qos.logback.core.joran.action.Action) statusListenerAction);
        ch.qos.logback.core.joran.spi.ElementSelector elementSelector8 = new ch.qos.logback.core.joran.spi.ElementSelector("configuration/appender");
        ch.qos.logback.core.joran.action.AppenderAction appenderAction = new ch.qos.logback.core.joran.action.AppenderAction();
        ruleStore.addRule(elementSelector8, (ch.qos.logback.core.joran.action.Action) appenderAction);
        ch.qos.logback.core.joran.spi.ElementSelector elementSelector9 = new ch.qos.logback.core.joran.spi.ElementSelector("configuration/appender/appender-ref");
        ch.qos.logback.core.joran.action.AppenderRefAction appenderRefAction = new ch.qos.logback.core.joran.action.AppenderRefAction();
        ruleStore.addRule(elementSelector9, (ch.qos.logback.core.joran.action.Action) appenderRefAction);
        ch.qos.logback.core.joran.spi.ElementSelector elementSelector10 = new ch.qos.logback.core.joran.spi.ElementSelector("configuration/newRule");
        ch.qos.logback.core.joran.action.NewRuleAction newRuleAction = new ch.qos.logback.core.joran.action.NewRuleAction();
        ruleStore.addRule(elementSelector10, (ch.qos.logback.core.joran.action.Action) newRuleAction);
        ch.qos.logback.core.joran.spi.ElementSelector elementSelector11 = new ch.qos.logback.core.joran.spi.ElementSelector("*/param");
        ch.qos.logback.core.joran.action.ParamAction paramAction = new ch.qos.logback.core.joran.action.ParamAction();
        ruleStore.addRule(elementSelector11, (ch.qos.logback.core.joran.action.Action) paramAction);
    }

    public void buildInterpreter() {
        super.buildInterpreter();
        ch.qos.logback.core.joran.spi.Interpreter interpreter2 = this.interpreter;
        ch.qos.logback.core.joran.spi.InterpretationContext interpretationContext = interpreter2.getInterpretationContext();
        java.util.Map map = interpretationContext.getObjectMap();
        java.util.HashMap hashMap = new java.util.HashMap();
        map.put((Object) "APPENDER_BAG", (Object) hashMap);
    }

    public java.util.List getErrorList() {
        return null;
    }

    public ch.qos.logback.core.joran.spi.InterpretationContext getInterpretationContext() {
        ch.qos.logback.core.joran.spi.Interpreter interpreter2 = this.interpreter;
        return interpreter2.getInterpretationContext();
    }
}
