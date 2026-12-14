package com.fasterxml.jackson.databind.deser;

/** SettableBeanProperty.java */
public abstract class SettableBeanProperty$Delegating extends com.fasterxml.jackson.databind.deser.SettableBeanProperty {
    protected final com.fasterxml.jackson.databind.deser.SettableBeanProperty delegate;

    public SettableBeanProperty$Delegating(com.fasterxml.jackson.databind.deser.SettableBeanProperty settableBeanProperty) {
        super(settableBeanProperty);
        this.delegate = settableBeanProperty;
    }

    public com.fasterxml.jackson.databind.deser.SettableBeanProperty _with(com.fasterxml.jackson.databind.deser.SettableBeanProperty settableBeanProperty) {
        com.fasterxml.jackson.databind.deser.SettableBeanProperty settableBeanProperty2 = this.delegate;
        if (settableBeanProperty != settableBeanProperty2) {
            return this.withDelegate(settableBeanProperty);
        }
        return this;
    }

    public void assignIndex(int value) {
        com.fasterxml.jackson.databind.deser.SettableBeanProperty settableBeanProperty = this.delegate;
        settableBeanProperty.assignIndex(value);
    }

    public void deserializeAndSet(com.fasterxml.jackson.core.JsonParser jsonParser, com.fasterxml.jackson.databind.DeserializationContext deserializationContext, Object object) {
        com.fasterxml.jackson.databind.deser.SettableBeanProperty settableBeanProperty = this.delegate;
        settableBeanProperty.deserializeAndSet(jsonParser, deserializationContext, object);
    }

    public Object deserializeSetAndReturn(com.fasterxml.jackson.core.JsonParser jsonParser, com.fasterxml.jackson.databind.DeserializationContext deserializationContext, Object object) {
        com.fasterxml.jackson.databind.deser.SettableBeanProperty settableBeanProperty = this.delegate;
        return settableBeanProperty.deserializeSetAndReturn(jsonParser, deserializationContext, object);
    }

    public void fixAccess(com.fasterxml.jackson.databind.DeserializationConfig deserializationConfig) {
        com.fasterxml.jackson.databind.deser.SettableBeanProperty settableBeanProperty = this.delegate;
        settableBeanProperty.fixAccess(deserializationConfig);
    }

    public java.lang.annotation.Annotation getAnnotation(Class type) {
        com.fasterxml.jackson.databind.deser.SettableBeanProperty settableBeanProperty = this.delegate;
        return settableBeanProperty.getAnnotation(type);
    }

    public int getCreatorIndex() {
        com.fasterxml.jackson.databind.deser.SettableBeanProperty settableBeanProperty = this.delegate;
        return settableBeanProperty.getCreatorIndex();
    }

    public Class getDeclaringClass() {
        com.fasterxml.jackson.databind.deser.SettableBeanProperty settableBeanProperty = this.delegate;
        return settableBeanProperty.getDeclaringClass();
    }

    public com.fasterxml.jackson.databind.deser.SettableBeanProperty getDelegate() {
        return this.delegate;
    }

    public Object getInjectableValueId() {
        com.fasterxml.jackson.databind.deser.SettableBeanProperty settableBeanProperty = this.delegate;
        return settableBeanProperty.getInjectableValueId();
    }

    public String getManagedReferenceName() {
        com.fasterxml.jackson.databind.deser.SettableBeanProperty settableBeanProperty = this.delegate;
        return settableBeanProperty.getManagedReferenceName();
    }

    public com.fasterxml.jackson.databind.introspect.AnnotatedMember getMember() {
        com.fasterxml.jackson.databind.deser.SettableBeanProperty settableBeanProperty = this.delegate;
        return settableBeanProperty.getMember();
    }

    public com.fasterxml.jackson.databind.introspect.ObjectIdInfo getObjectIdInfo() {
        com.fasterxml.jackson.databind.deser.SettableBeanProperty settableBeanProperty = this.delegate;
        return settableBeanProperty.getObjectIdInfo();
    }

    public int getPropertyIndex() {
        com.fasterxml.jackson.databind.deser.SettableBeanProperty settableBeanProperty = this.delegate;
        return settableBeanProperty.getPropertyIndex();
    }

    public com.fasterxml.jackson.databind.JsonDeserializer getValueDeserializer() {
        com.fasterxml.jackson.databind.deser.SettableBeanProperty settableBeanProperty = this.delegate;
        return settableBeanProperty.getValueDeserializer();
    }

    public com.fasterxml.jackson.databind.jsontype.TypeDeserializer getValueTypeDeserializer() {
        com.fasterxml.jackson.databind.deser.SettableBeanProperty settableBeanProperty = this.delegate;
        return settableBeanProperty.getValueTypeDeserializer();
    }

    public boolean hasValueDeserializer() {
        com.fasterxml.jackson.databind.deser.SettableBeanProperty settableBeanProperty = this.delegate;
        return settableBeanProperty.hasValueDeserializer();
    }

    public boolean hasValueTypeDeserializer() {
        com.fasterxml.jackson.databind.deser.SettableBeanProperty settableBeanProperty = this.delegate;
        return settableBeanProperty.hasValueTypeDeserializer();
    }

    public boolean hasViews() {
        com.fasterxml.jackson.databind.deser.SettableBeanProperty settableBeanProperty = this.delegate;
        return settableBeanProperty.hasViews();
    }

    public boolean isInjectionOnly() {
        com.fasterxml.jackson.databind.deser.SettableBeanProperty settableBeanProperty = this.delegate;
        return settableBeanProperty.isInjectionOnly();
    }

    public void set(Object object, Object object2) {
        com.fasterxml.jackson.databind.deser.SettableBeanProperty settableBeanProperty = this.delegate;
        settableBeanProperty.set(object, object2);
    }

    public Object setAndReturn(Object object, Object object2) {
        com.fasterxml.jackson.databind.deser.SettableBeanProperty settableBeanProperty = this.delegate;
        return settableBeanProperty.setAndReturn(object, object2);
    }

    public boolean visibleInView(Class type) {
        com.fasterxml.jackson.databind.deser.SettableBeanProperty settableBeanProperty = this.delegate;
        return settableBeanProperty.visibleInView(type);
    }

    public abstract com.fasterxml.jackson.databind.deser.SettableBeanProperty withDelegate(com.fasterxml.jackson.databind.deser.SettableBeanProperty settableBeanProperty);

    public com.fasterxml.jackson.databind.deser.SettableBeanProperty withName(com.fasterxml.jackson.databind.PropertyName propertyName) {
        com.fasterxml.jackson.databind.deser.SettableBeanProperty settableBeanProperty = this.delegate;
        com.fasterxml.jackson.databind.deser.SettableBeanProperty settableBeanProperty2 = settableBeanProperty.withName(propertyName);
        return this._with(settableBeanProperty2);
    }

    public com.fasterxml.jackson.databind.deser.SettableBeanProperty withNullProvider(com.fasterxml.jackson.databind.deser.NullValueProvider nullValueProvider) {
        com.fasterxml.jackson.databind.deser.SettableBeanProperty settableBeanProperty = this.delegate;
        com.fasterxml.jackson.databind.deser.SettableBeanProperty settableBeanProperty2 = settableBeanProperty.withNullProvider(nullValueProvider);
        return this._with(settableBeanProperty2);
    }

    public com.fasterxml.jackson.databind.deser.SettableBeanProperty withValueDeserializer(com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer) {
        com.fasterxml.jackson.databind.deser.SettableBeanProperty settableBeanProperty = this.delegate;
        com.fasterxml.jackson.databind.deser.SettableBeanProperty settableBeanProperty2 = settableBeanProperty.withValueDeserializer(jsonDeserializer);
        return this._with(settableBeanProperty2);
    }
}
