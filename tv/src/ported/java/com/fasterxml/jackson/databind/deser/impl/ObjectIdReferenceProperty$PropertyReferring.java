package com.fasterxml.jackson.databind.deser.impl;

/** ObjectIdReferenceProperty.java */
public final class ObjectIdReferenceProperty$PropertyReferring extends com.fasterxml.jackson.databind.deser.impl.ReadableObjectId$Referring {
    private final com.fasterxml.jackson.databind.deser.impl.ObjectIdReferenceProperty _parent;
    public final Object _pojo;

    public ObjectIdReferenceProperty$PropertyReferring(com.fasterxml.jackson.databind.deser.impl.ObjectIdReferenceProperty objectIdReferenceProperty, com.fasterxml.jackson.databind.deser.UnresolvedForwardReference unresolvedForwardReference, Class type, Object object) {
        super(unresolvedForwardReference, type);
        this._parent = objectIdReferenceProperty;
        this._pojo = object;
    }

    public void handleResolvedForwardReference(Object object, Object object2) {
        boolean flag = this.hasId(object);
        if (!flag) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Trying to resolve a forward reference with id [");
            stringBuilder.append(object);
            stringBuilder.append("] that wasn\'t previously seen as unresolved.");
            String text = stringBuilder.toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
            throw illegalArgumentException;
        }
        com.fasterxml.jackson.databind.deser.impl.ObjectIdReferenceProperty objectIdReferenceProperty = this._parent;
        Object object3 = this._pojo;
        objectIdReferenceProperty.set(object3, object2);
    }
}
