package ch.qos.logback.core.joran.action;

public class NestedBasicPropertyIA extends ch.qos.logback.core.joran.action.ImplicitAction {
    java.util.Stack actionDataStack;

    public NestedBasicPropertyIA() {
        super();
        java.util.Stack stack = new java.util.Stack();
        this.actionDataStack = stack;
    }

    public void begin(ch.qos.logback.core.joran.spi.InterpretationContext interpretationContext, String text, org.xml.sax.Attributes attributes) {

    }

    public void body(ch.qos.logback.core.joran.spi.InterpretationContext interpretationContext, String text) {
        String text2 = interpretationContext.subst(text);
        java.util.Stack stack = this.actionDataStack;
        Object object = stack.peek();
        ch.qos.logback.core.joran.action.IADataForBasicProperty iADataForBasicProperty = (ch.qos.logback.core.joran.action.IADataForBasicProperty) object;
        int[] array = ch.qos.logback.core.joran.action.NestedBasicPropertyIA$1.$SwitchMap$ch$qos$logback$core$util$AggregationType;
        ch.qos.logback.core.util.AggregationType aggregationType = iADataForBasicProperty.aggregationType;
        int value = ((Enum) aggregationType).ordinal();
        int value2 = array[value];
        if (value2 == 4) {
            ch.qos.logback.core.joran.util.PropertySetter propertySetter = iADataForBasicProperty.parentBean;
            String text3 = iADataForBasicProperty.propertyName;
            propertySetter.setProperty(text3, text2);
            return;
        }
        if (value2 == 5) {
            ch.qos.logback.core.joran.util.PropertySetter propertySetter2 = iADataForBasicProperty.parentBean;
            String text4 = iADataForBasicProperty.propertyName;
            propertySetter2.addBasicProperty(text4, text2);
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Unexpected aggregationType ");
        ch.qos.logback.core.util.AggregationType aggregationType2 = iADataForBasicProperty.aggregationType;
        stringBuilder.append((Object) aggregationType2);
        String text5 = stringBuilder.toString();
        this.addError(text5);
    }

    public void end(ch.qos.logback.core.joran.spi.InterpretationContext interpretationContext, String text) {
        java.util.Stack stack = this.actionDataStack;
        stack.pop();
    }

    public boolean isApplicable(ch.qos.logback.core.joran.spi.ElementPath elementPath, org.xml.sax.Attributes attributes, ch.qos.logback.core.joran.spi.InterpretationContext interpretationContext) {
        String text = elementPath.peekLast();
        boolean flag = interpretationContext.isEmpty();
        if (!flag) {
            Object object = interpretationContext.peekObject();
            ch.qos.logback.core.joran.util.PropertySetter propertySetter = new ch.qos.logback.core.joran.util.PropertySetter(object);
            ch.qos.logback.core.Context context2 = this.context;
            ((ch.qos.logback.core.spi.ContextAwareBase) propertySetter).setContext(context2);
            ch.qos.logback.core.util.AggregationType aggregationType = propertySetter.computeAggregationType(text);
            int[] array = ch.qos.logback.core.joran.action.NestedBasicPropertyIA$1.$SwitchMap$ch$qos$logback$core$util$AggregationType;
            int value = ((Enum) aggregationType).ordinal();
            int value2 = array[value];
            if (value2 == 1) {
                return false;
            }
            if (value2 == 2) {
                return false;
            }
            if (value2 == 3) {
                return false;
            }
            if (value2 == 4) {
                ch.qos.logback.core.joran.action.IADataForBasicProperty iADataForBasicProperty = new ch.qos.logback.core.joran.action.IADataForBasicProperty(propertySetter, aggregationType, text);
                java.util.Stack stack = this.actionDataStack;
                stack.push((Object) iADataForBasicProperty);
                return true;
            }
            if (value2 == 5) {
                ch.qos.logback.core.joran.action.IADataForBasicProperty iADataForBasicProperty2 = new ch.qos.logback.core.joran.action.IADataForBasicProperty(propertySetter, aggregationType, text);
                java.util.Stack stack2 = this.actionDataStack;
                stack2.push((Object) iADataForBasicProperty2);
                return true;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("PropertySetter.canContainComponent returned ");
            stringBuilder.append((Object) aggregationType);
            String text2 = stringBuilder.toString();
            this.addError(text2);
            return false;
        }
        return false;
    }
}
