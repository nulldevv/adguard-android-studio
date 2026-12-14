package ch.qos.logback.classic.sift;

public class SiftingJoranConfigurator extends ch.qos.logback.core.sift.SiftingJoranConfiguratorBase {
    public SiftingJoranConfigurator(String text, String text2, java.util.Map map) {
        super(text, text2, map);
    }

    public void addDefaultNestedComponentRegistryRules(ch.qos.logback.core.joran.spi.DefaultNestedComponentRegistry defaultNestedComponentRegistry) {
        ch.qos.logback.classic.util.DefaultNestedComponentRules.addDefaultNestedComponentRegistryRules(defaultNestedComponentRegistry);
    }

    public void addInstanceRules(ch.qos.logback.core.joran.spi.RuleStore ruleStore) {
        super.addInstanceRules(ruleStore);
        ch.qos.logback.core.joran.spi.ElementSelector elementSelector = new ch.qos.logback.core.joran.spi.ElementSelector("configuration/appender");
        ch.qos.logback.core.joran.action.AppenderAction appenderAction = new ch.qos.logback.core.joran.action.AppenderAction();
        ruleStore.addRule(elementSelector, (ch.qos.logback.core.joran.action.Action) appenderAction);
    }

    public void buildInterpreter() {
        super.buildInterpreter();
        ch.qos.logback.core.joran.spi.Interpreter interpreter2 = this.interpreter;
        ch.qos.logback.core.joran.spi.InterpretationContext interpretationContext = interpreter2.getInterpretationContext();
        java.util.Map map = interpretationContext.getObjectMap();
        java.util.HashMap hashMap = new java.util.HashMap();
        map.put((Object) "APPENDER_BAG", (Object) hashMap);
        java.util.HashMap hashMap2 = new java.util.HashMap();
        java.util.Map map2 = this.parentPropertyMap;
        ((java.util.Map) hashMap2).putAll(map2);
        String text = this.key;
        String text2 = this.value;
        ((java.util.Map) hashMap2).put((Object) text, (Object) text2);
        ch.qos.logback.core.joran.spi.Interpreter interpreter3 = this.interpreter;
        interpreter3.setInterpretationContextPropertiesMap((java.util.Map) hashMap2);
    }

    public ch.qos.logback.core.Appender getAppender() {
        ch.qos.logback.core.joran.spi.Interpreter interpreter2 = this.interpreter;
        ch.qos.logback.core.joran.spi.InterpretationContext interpretationContext = interpreter2.getInterpretationContext();
        java.util.Map map = interpretationContext.getObjectMap();
        Object object = map.get((Object) "APPENDER_BAG");
        java.util.HashMap hashMap = (java.util.HashMap) object;
        this.oneAndOnlyOneCheck((java.util.Map) hashMap);
        java.util.Collection collection = hashMap.values();
        int value = collection.size();
        if (value != 0) {
            java.util.Iterator iterator = collection.iterator();
            Object object2 = iterator.next();
            return (ch.qos.logback.core.Appender) object2;
        }
        return null;
    }

    public ch.qos.logback.core.joran.spi.ElementPath initialElementPath() {
        return new ch.qos.logback.core.joran.spi.ElementPath("configuration");
    }
}
