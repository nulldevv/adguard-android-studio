package com.fasterxml.jackson.databind.deser;

/** SettableAnyProperty.java */
class SettableAnyProperty$AnySetterReferring extends com.fasterxml.jackson.databind.deser.impl.ReadableObjectId$Referring {
    private final com.fasterxml.jackson.databind.deser.SettableAnyProperty _parent;
    private final Object _pojo;
    private final String _propName;

    public SettableAnyProperty$AnySetterReferring(com.fasterxml.jackson.databind.deser.SettableAnyProperty settableAnyProperty, com.fasterxml.jackson.databind.deser.UnresolvedForwardReference unresolvedForwardReference, Class type, Object object, String text) {
        super(unresolvedForwardReference, type);
        this._parent = settableAnyProperty;
        this._pojo = object;
        this._propName = text;
    }

    public void handleResolvedForwardReference(Object object, Object object2) {
        boolean flag = this.hasId(object);
        if (!flag) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Trying to resolve a forward reference with id [");
            String text = object.toString();
            stringBuilder.append(text);
            stringBuilder.append("] that wasn\'t previously registered.");
            String text2 = stringBuilder.toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text2);
            throw illegalArgumentException;
        }
        com.fasterxml.jackson.databind.deser.SettableAnyProperty settableAnyProperty = this._parent;
        Object object3 = this._pojo;
        String text3 = this._propName;
        settableAnyProperty.set(object3, (Object) text3, object2);
    }
}
