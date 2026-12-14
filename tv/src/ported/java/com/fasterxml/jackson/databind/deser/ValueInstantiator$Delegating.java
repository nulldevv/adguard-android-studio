package com.fasterxml.jackson.databind.deser;

/** ValueInstantiator.java */
public class ValueInstantiator$Delegating extends com.fasterxml.jackson.databind.deser.ValueInstantiator implements java.io.Serializable {
    private static final long serialVersionUID = 1L;
    protected final com.fasterxml.jackson.databind.deser.ValueInstantiator _delegate;

    public ValueInstantiator$Delegating(com.fasterxml.jackson.databind.deser.ValueInstantiator valueInstantiator) {
        super();
        this._delegate = valueInstantiator;
    }

    public boolean canCreateFromBoolean() {
        com.fasterxml.jackson.databind.deser.ValueInstantiator valueInstantiator = this.delegate();
        return valueInstantiator.canCreateFromBoolean();
    }

    public boolean canCreateFromDouble() {
        com.fasterxml.jackson.databind.deser.ValueInstantiator valueInstantiator = this.delegate();
        return valueInstantiator.canCreateFromDouble();
    }

    public boolean canCreateFromInt() {
        com.fasterxml.jackson.databind.deser.ValueInstantiator valueInstantiator = this.delegate();
        return valueInstantiator.canCreateFromInt();
    }

    public boolean canCreateFromLong() {
        com.fasterxml.jackson.databind.deser.ValueInstantiator valueInstantiator = this.delegate();
        return valueInstantiator.canCreateFromLong();
    }

    public boolean canCreateFromObjectWith() {
        com.fasterxml.jackson.databind.deser.ValueInstantiator valueInstantiator = this.delegate();
        return valueInstantiator.canCreateFromObjectWith();
    }

    public boolean canCreateFromString() {
        com.fasterxml.jackson.databind.deser.ValueInstantiator valueInstantiator = this.delegate();
        return valueInstantiator.canCreateFromString();
    }

    public boolean canCreateUsingArrayDelegate() {
        com.fasterxml.jackson.databind.deser.ValueInstantiator valueInstantiator = this.delegate();
        return valueInstantiator.canCreateUsingArrayDelegate();
    }

    public boolean canCreateUsingDefault() {
        com.fasterxml.jackson.databind.deser.ValueInstantiator valueInstantiator = this.delegate();
        return valueInstantiator.canCreateUsingDefault();
    }

    public boolean canCreateUsingDelegate() {
        com.fasterxml.jackson.databind.deser.ValueInstantiator valueInstantiator = this.delegate();
        return valueInstantiator.canCreateUsingDelegate();
    }

    public boolean canInstantiate() {
        com.fasterxml.jackson.databind.deser.ValueInstantiator valueInstantiator = this.delegate();
        return valueInstantiator.canInstantiate();
    }

    public com.fasterxml.jackson.databind.deser.ValueInstantiator createContextual(com.fasterxml.jackson.databind.DeserializationContext deserializationContext, com.fasterxml.jackson.databind.BeanDescription beanDescription) {
        com.fasterxml.jackson.databind.deser.ValueInstantiator valueInstantiator = this._delegate;
        com.fasterxml.jackson.databind.deser.ValueInstantiator valueInstantiator2 = valueInstantiator.createContextual(deserializationContext, beanDescription);
        com.fasterxml.jackson.databind.deser.ValueInstantiator valueInstantiator3 = this._delegate;
        if (valueInstantiator2 != valueInstantiator3) {
            com.fasterxml.jackson.databind.deser.ValueInstantiator$Delegating delegating = new com.fasterxml.jackson.databind.deser.ValueInstantiator$Delegating(valueInstantiator2);
            return delegating;
        }
        return this;
    }

    public Object createFromBigDecimal(com.fasterxml.jackson.databind.DeserializationContext deserializationContext, java.math.BigDecimal bigDecimal) {
        com.fasterxml.jackson.databind.deser.ValueInstantiator valueInstantiator = this.delegate();
        return valueInstantiator.createFromBigDecimal(deserializationContext, bigDecimal);
    }

    public Object createFromBigInteger(com.fasterxml.jackson.databind.DeserializationContext deserializationContext, java.math.BigInteger bigInteger) {
        com.fasterxml.jackson.databind.deser.ValueInstantiator valueInstantiator = this.delegate();
        return valueInstantiator.createFromBigInteger(deserializationContext, bigInteger);
    }

    public Object createFromBoolean(com.fasterxml.jackson.databind.DeserializationContext deserializationContext, boolean flag) {
        com.fasterxml.jackson.databind.deser.ValueInstantiator valueInstantiator = this.delegate();
        return valueInstantiator.createFromBoolean(deserializationContext, flag);
    }

    public Object createFromDouble(com.fasterxml.jackson.databind.DeserializationContext deserializationContext, double value) {
        com.fasterxml.jackson.databind.deser.ValueInstantiator valueInstantiator = this.delegate();
        return valueInstantiator.createFromDouble(deserializationContext, value);
    }

    public Object createFromInt(com.fasterxml.jackson.databind.DeserializationContext deserializationContext, int value) {
        com.fasterxml.jackson.databind.deser.ValueInstantiator valueInstantiator = this.delegate();
        return valueInstantiator.createFromInt(deserializationContext, value);
    }

    public Object createFromLong(com.fasterxml.jackson.databind.DeserializationContext deserializationContext, long value) {
        com.fasterxml.jackson.databind.deser.ValueInstantiator valueInstantiator = this.delegate();
        return valueInstantiator.createFromLong(deserializationContext, value);
    }

    public Object createFromObjectWith(com.fasterxml.jackson.databind.DeserializationContext deserializationContext, com.fasterxml.jackson.databind.deser.SettableBeanProperty[] array, com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer propertyValueBuffer) {
        com.fasterxml.jackson.databind.deser.ValueInstantiator valueInstantiator = this.delegate();
        return valueInstantiator.createFromObjectWith(deserializationContext, array, propertyValueBuffer);
    }

    public Object createFromObjectWith(com.fasterxml.jackson.databind.DeserializationContext deserializationContext, Object[] array) {
        com.fasterxml.jackson.databind.deser.ValueInstantiator valueInstantiator = this.delegate();
        return valueInstantiator.createFromObjectWith(deserializationContext, array);
    }

    public Object createFromString(com.fasterxml.jackson.databind.DeserializationContext deserializationContext, String text) {
        com.fasterxml.jackson.databind.deser.ValueInstantiator valueInstantiator = this.delegate();
        return valueInstantiator.createFromString(deserializationContext, text);
    }

    public Object createUsingArrayDelegate(com.fasterxml.jackson.databind.DeserializationContext deserializationContext, Object object) {
        com.fasterxml.jackson.databind.deser.ValueInstantiator valueInstantiator = this.delegate();
        return valueInstantiator.createUsingArrayDelegate(deserializationContext, object);
    }

    public Object createUsingDefault(com.fasterxml.jackson.databind.DeserializationContext deserializationContext) {
        com.fasterxml.jackson.databind.deser.ValueInstantiator valueInstantiator = this.delegate();
        return valueInstantiator.createUsingDefault(deserializationContext);
    }

    public Object createUsingDelegate(com.fasterxml.jackson.databind.DeserializationContext deserializationContext, Object object) {
        com.fasterxml.jackson.databind.deser.ValueInstantiator valueInstantiator = this.delegate();
        return valueInstantiator.createUsingDelegate(deserializationContext, object);
    }

    public com.fasterxml.jackson.databind.deser.ValueInstantiator delegate() {
        return this._delegate;
    }

    public com.fasterxml.jackson.databind.introspect.AnnotatedWithParams getArrayDelegateCreator() {
        com.fasterxml.jackson.databind.deser.ValueInstantiator valueInstantiator = this.delegate();
        return valueInstantiator.getArrayDelegateCreator();
    }

    public com.fasterxml.jackson.databind.JavaType getArrayDelegateType(com.fasterxml.jackson.databind.DeserializationConfig deserializationConfig) {
        com.fasterxml.jackson.databind.deser.ValueInstantiator valueInstantiator = this.delegate();
        return valueInstantiator.getArrayDelegateType(deserializationConfig);
    }

    public com.fasterxml.jackson.databind.introspect.AnnotatedWithParams getDefaultCreator() {
        com.fasterxml.jackson.databind.deser.ValueInstantiator valueInstantiator = this.delegate();
        return valueInstantiator.getDefaultCreator();
    }

    public com.fasterxml.jackson.databind.introspect.AnnotatedWithParams getDelegateCreator() {
        com.fasterxml.jackson.databind.deser.ValueInstantiator valueInstantiator = this.delegate();
        return valueInstantiator.getDelegateCreator();
    }

    public com.fasterxml.jackson.databind.JavaType getDelegateType(com.fasterxml.jackson.databind.DeserializationConfig deserializationConfig) {
        com.fasterxml.jackson.databind.deser.ValueInstantiator valueInstantiator = this.delegate();
        return valueInstantiator.getDelegateType(deserializationConfig);
    }

    public com.fasterxml.jackson.databind.deser.SettableBeanProperty[] getFromObjectArguments(com.fasterxml.jackson.databind.DeserializationConfig deserializationConfig) {
        com.fasterxml.jackson.databind.deser.ValueInstantiator valueInstantiator = this.delegate();
        return valueInstantiator.getFromObjectArguments(deserializationConfig);
    }

    public Class getValueClass() {
        com.fasterxml.jackson.databind.deser.ValueInstantiator valueInstantiator = this.delegate();
        return valueInstantiator.getValueClass();
    }

    public String getValueTypeDesc() {
        com.fasterxml.jackson.databind.deser.ValueInstantiator valueInstantiator = this.delegate();
        return valueInstantiator.getValueTypeDesc();
    }

    public com.fasterxml.jackson.databind.introspect.AnnotatedWithParams getWithArgsCreator() {
        com.fasterxml.jackson.databind.deser.ValueInstantiator valueInstantiator = this.delegate();
        return valueInstantiator.getWithArgsCreator();
    }
}
