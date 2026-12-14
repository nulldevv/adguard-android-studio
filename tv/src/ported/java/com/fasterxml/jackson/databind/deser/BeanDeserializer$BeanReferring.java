package com.fasterxml.jackson.databind.deser;

/** BeanDeserializer.java */
class BeanDeserializer$BeanReferring extends com.fasterxml.jackson.databind.deser.impl.ReadableObjectId$Referring {
    private Object _bean;
    private final com.fasterxml.jackson.databind.DeserializationContext _context;
    private final com.fasterxml.jackson.databind.deser.SettableBeanProperty _prop;

    public BeanDeserializer$BeanReferring(com.fasterxml.jackson.databind.DeserializationContext deserializationContext, com.fasterxml.jackson.databind.deser.UnresolvedForwardReference unresolvedForwardReference, com.fasterxml.jackson.databind.JavaType javaType, com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer propertyValueBuffer, com.fasterxml.jackson.databind.deser.SettableBeanProperty settableBeanProperty) {
        super(unresolvedForwardReference, javaType);
        this._context = deserializationContext;
        this._prop = settableBeanProperty;
    }

    public void handleResolvedForwardReference(Object object, Object object2) {
        Object object3 = this._bean;
        if (object3 != null) {
            com.fasterxml.jackson.databind.deser.SettableBeanProperty settableBeanProperty = this._prop;
            Object object4 = this._bean;
            settableBeanProperty.set(object4, object2);
            return;
        }
        com.fasterxml.jackson.databind.DeserializationContext deserializationContext = this._context;
        com.fasterxml.jackson.databind.deser.SettableBeanProperty settableBeanProperty2 = this._prop;
        String text = settableBeanProperty2.getName();
        com.fasterxml.jackson.databind.deser.SettableBeanProperty settableBeanProperty3 = this._prop;
        Class type = settableBeanProperty3.getDeclaringClass();
        String text2 = type.getName();
        Object[] array = new Object[] {text, text2};
        deserializationContext.reportInputMismatch((com.fasterxml.jackson.databind.BeanProperty) settableBeanProperty2, "Cannot resolve ObjectId forward reference using property \'%s\' (of type %s): Bean not yet resolved", array);
        com.fasterxml.jackson.databind.deser.SettableBeanProperty settableBeanProperty4 = this._prop;
        Object object5 = this._bean;
        settableBeanProperty4.set(object5, object2);
    }

    public void setBean(Object object) {
        this._bean = object;
    }
}
