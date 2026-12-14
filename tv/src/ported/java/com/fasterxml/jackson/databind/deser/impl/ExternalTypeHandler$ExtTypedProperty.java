package com.fasterxml.jackson.databind.deser.impl;

/** ExternalTypeHandler.java */
final class ExternalTypeHandler$ExtTypedProperty {
    private final com.fasterxml.jackson.databind.deser.SettableBeanProperty _property;
    private final com.fasterxml.jackson.databind.jsontype.TypeDeserializer _typeDeserializer;
    private com.fasterxml.jackson.databind.deser.SettableBeanProperty _typeProperty;
    private final String _typePropertyName;

    public ExternalTypeHandler$ExtTypedProperty(com.fasterxml.jackson.databind.deser.SettableBeanProperty settableBeanProperty, com.fasterxml.jackson.databind.jsontype.TypeDeserializer typeDeserializer) {
        this._property = settableBeanProperty;
        this._typeDeserializer = typeDeserializer;
        String text = typeDeserializer.getPropertyName();
        this._typePropertyName = text;
    }

    public String getDefaultTypeId() {
        com.fasterxml.jackson.databind.jsontype.TypeDeserializer typeDeserializer = this._typeDeserializer;
        Class type = typeDeserializer.getDefaultImpl();
        if (type != null) {
            com.fasterxml.jackson.databind.jsontype.TypeDeserializer typeDeserializer2 = this._typeDeserializer;
            com.fasterxml.jackson.databind.jsontype.TypeIdResolver typeIdResolver = typeDeserializer2.getTypeIdResolver();
            return typeIdResolver.idFromValueAndType((Object) null, type);
        }
        return null;
    }

    public com.fasterxml.jackson.databind.deser.SettableBeanProperty getProperty() {
        return this._property;
    }

    public com.fasterxml.jackson.databind.deser.SettableBeanProperty getTypeProperty() {
        return this._typeProperty;
    }

    public String getTypePropertyName() {
        return this._typePropertyName;
    }

    public boolean hasDefaultType() {
        com.fasterxml.jackson.databind.jsontype.TypeDeserializer typeDeserializer = this._typeDeserializer;
        return typeDeserializer.hasDefaultImpl();
    }

    public boolean hasTypePropertyName(String text) {
        String text2 = this._typePropertyName;
        return text.equals((Object) text2);
    }

    public void linkTypeProperty(com.fasterxml.jackson.databind.deser.SettableBeanProperty settableBeanProperty) {
        this._typeProperty = settableBeanProperty;
    }
}
