package ch.qos.logback.core.joran.action;

public class IADataForComplexProperty {
    final ch.qos.logback.core.util.AggregationType aggregationType;
    final String complexPropertyName;
    boolean inError;
    private Object nestedComplexProperty;
    final ch.qos.logback.core.joran.util.PropertySetter parentBean;

    public IADataForComplexProperty(ch.qos.logback.core.joran.util.PropertySetter propertySetter, ch.qos.logback.core.util.AggregationType aggregationType, String text) {
        this.parentBean = propertySetter;
        this.aggregationType = aggregationType;
        this.complexPropertyName = text;
    }

    public ch.qos.logback.core.util.AggregationType getAggregationType() {
        return this.aggregationType;
    }

    public String getComplexPropertyName() {
        return this.complexPropertyName;
    }

    public Object getNestedComplexProperty() {
        return this.nestedComplexProperty;
    }

    public void setNestedComplexProperty(Object object) {
        this.nestedComplexProperty = object;
    }
}
