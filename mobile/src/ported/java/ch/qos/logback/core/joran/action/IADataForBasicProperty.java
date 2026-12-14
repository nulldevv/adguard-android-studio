package ch.qos.logback.core.joran.action;

class IADataForBasicProperty {
    final ch.qos.logback.core.util.AggregationType aggregationType;
    boolean inError;
    final ch.qos.logback.core.joran.util.PropertySetter parentBean;
    final String propertyName;

    public IADataForBasicProperty(ch.qos.logback.core.joran.util.PropertySetter propertySetter, ch.qos.logback.core.util.AggregationType aggregationType, String text) {
        this.parentBean = propertySetter;
        this.aggregationType = aggregationType;
        this.propertyName = text;
    }
}
