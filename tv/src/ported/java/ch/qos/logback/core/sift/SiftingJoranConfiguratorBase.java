package ch.qos.logback.core.sift;

public abstract class SiftingJoranConfiguratorBase extends ch.qos.logback.core.joran.GenericConfigurator {
    static final String ONE_AND_ONLY_ONE_URL = "http://logback.qos.ch/codes.html#1andOnly1";
    int errorEmmissionCount;
    protected final String key;
    protected final java.util.Map parentPropertyMap;
    protected final String value;

    public SiftingJoranConfiguratorBase(String text, String text2, java.util.Map map) {
        super();
        this.errorEmmissionCount = 0;
        this.key = text;
        this.value = text2;
        this.parentPropertyMap = map;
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
        ch.qos.logback.core.joran.spi.ElementSelector elementSelector2 = new ch.qos.logback.core.joran.spi.ElementSelector("configuration/timestamp");
        ch.qos.logback.core.joran.action.TimestampAction timestampAction = new ch.qos.logback.core.joran.action.TimestampAction();
        ruleStore.addRule(elementSelector2, (ch.qos.logback.core.joran.action.Action) timestampAction);
        ch.qos.logback.core.joran.spi.ElementSelector elementSelector3 = new ch.qos.logback.core.joran.spi.ElementSelector("configuration/define");
        ch.qos.logback.core.joran.action.DefinePropertyAction definePropertyAction = new ch.qos.logback.core.joran.action.DefinePropertyAction();
        ruleStore.addRule(elementSelector3, (ch.qos.logback.core.joran.action.Action) definePropertyAction);
    }

    public void doConfigure(java.util.List list) {
        super.doConfigure(list);
    }

    public abstract ch.qos.logback.core.Appender getAppender();

    public void oneAndOnlyOneCheck(java.util.Map map) {
        int value = map.size();
        if (value != 0) {
            int value2 = map.size();
            if (value2 <= 1) {
                if (0 == 0) {
                    return;
                }
                int value3 = this.errorEmmissionCount;
                if (value3 >= 4) {
                    return;
                }
                this.addError((String) null);
                return;
            }
            int value4 = this.errorEmmissionCount;
            int value5 = (value4 + 1);
            this.errorEmmissionCount = value5;
            if ("Only and only one appender can be nested the <sift> element in SiftingAppender. See also http://logback.qos.ch/codes.html#1andOnly1" == null) {
                return;
            }
            int value6 = this.errorEmmissionCount;
            if (value6 >= 4) {
                return;
            }
            this.addError("Only and only one appender can be nested the <sift> element in SiftingAppender. See also http://logback.qos.ch/codes.html#1andOnly1");
            return;
        }
        int value7 = this.errorEmmissionCount;
        int value8 = (value7 + 1);
        this.errorEmmissionCount = value8;
        if ("No nested appenders found within the <sift> element in SiftingAppender." == null) {
            return;
        }
        int value9 = this.errorEmmissionCount;
        if (value9 >= 4) {
            return;
        }
        this.addError("No nested appenders found within the <sift> element in SiftingAppender.");
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        Class type = this.getClass();
        String text = type.getName();
        stringBuilder.append(text);
        stringBuilder.append("{");
        String text2 = this.key;
        stringBuilder.append(text2);
        stringBuilder.append("=");
        String text3 = this.value;
        stringBuilder.append(text3);
        stringBuilder.append((char) 125);
        return stringBuilder.toString();
    }
}
