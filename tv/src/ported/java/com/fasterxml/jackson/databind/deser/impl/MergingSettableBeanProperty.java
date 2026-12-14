package com.fasterxml.jackson.databind.deser.impl;

/** MergingSettableBeanProperty.java */
public class MergingSettableBeanProperty extends com.fasterxml.jackson.databind.deser.SettableBeanProperty$Delegating {
    private static final long serialVersionUID = 1L;
    protected final com.fasterxml.jackson.databind.introspect.AnnotatedMember _accessor;

    public MergingSettableBeanProperty(com.fasterxml.jackson.databind.deser.SettableBeanProperty settableBeanProperty, com.fasterxml.jackson.databind.introspect.AnnotatedMember annotatedMember) {
        super(settableBeanProperty);
        this._accessor = annotatedMember;
    }

    public MergingSettableBeanProperty(com.fasterxml.jackson.databind.deser.impl.MergingSettableBeanProperty mergingSettableBeanProperty, com.fasterxml.jackson.databind.deser.SettableBeanProperty settableBeanProperty) {
        super(settableBeanProperty);
        com.fasterxml.jackson.databind.introspect.AnnotatedMember annotatedMember = mergingSettableBeanProperty._accessor;
        this._accessor = annotatedMember;
    }

    public static com.fasterxml.jackson.databind.deser.impl.MergingSettableBeanProperty construct(com.fasterxml.jackson.databind.deser.SettableBeanProperty settableBeanProperty, com.fasterxml.jackson.databind.introspect.AnnotatedMember annotatedMember) {
        return new com.fasterxml.jackson.databind.deser.impl.MergingSettableBeanProperty(settableBeanProperty, annotatedMember);
    }

    public void deserializeAndSet(com.fasterxml.jackson.core.JsonParser jsonParser, com.fasterxml.jackson.databind.DeserializationContext deserializationContext, Object object) {
        com.fasterxml.jackson.databind.introspect.AnnotatedMember annotatedMember = this._accessor;
        Object object2 = annotatedMember.getValue(object);
        if (object2 != null) {
            com.fasterxml.jackson.databind.deser.SettableBeanProperty settableBeanProperty = this.delegate;
            Object object3 = settableBeanProperty.deserializeWith(jsonParser, deserializationContext, object2);
            if (object3 == object2) {
                return;
            }
            com.fasterxml.jackson.databind.deser.SettableBeanProperty settableBeanProperty2 = this.delegate;
            settableBeanProperty2.set(object, object3);
            return;
        }
        com.fasterxml.jackson.databind.deser.SettableBeanProperty settableBeanProperty3 = this.delegate;
        Object object4 = settableBeanProperty3.deserialize(jsonParser, deserializationContext);
        if (object4 == object2) {
            return;
        }
        com.fasterxml.jackson.databind.deser.SettableBeanProperty settableBeanProperty4 = this.delegate;
        settableBeanProperty4.set(object, object4);
    }

    public Object deserializeSetAndReturn(com.fasterxml.jackson.core.JsonParser jsonParser, com.fasterxml.jackson.databind.DeserializationContext deserializationContext, Object object) {
        com.fasterxml.jackson.databind.introspect.AnnotatedMember annotatedMember = this._accessor;
        Object object2 = annotatedMember.getValue(object);
        if (object2 != null) {
            com.fasterxml.jackson.databind.deser.SettableBeanProperty settableBeanProperty = this.delegate;
            Object object3 = settableBeanProperty.deserializeWith(jsonParser, deserializationContext, object2);
            if (object3 == object2) {
                return object;
            }
            if (object3 == null) {
                return object;
            }
            com.fasterxml.jackson.databind.deser.SettableBeanProperty settableBeanProperty2 = this.delegate;
            return settableBeanProperty2.setAndReturn(object, object3);
        }
        com.fasterxml.jackson.databind.deser.SettableBeanProperty settableBeanProperty3 = this.delegate;
        Object object4 = settableBeanProperty3.deserialize(jsonParser, deserializationContext);
        if (object4 == object2) {
            return object;
        }
        if (object4 == null) {
            return object;
        }
        com.fasterxml.jackson.databind.deser.SettableBeanProperty settableBeanProperty4 = this.delegate;
        return settableBeanProperty4.setAndReturn(object, object4);
    }

    public void set(Object object, Object object2) {
        if (object2 == null) {
            return;
        }
        com.fasterxml.jackson.databind.deser.SettableBeanProperty settableBeanProperty = this.delegate;
        settableBeanProperty.set(object, object2);
    }

    public Object setAndReturn(Object object, Object object2) {
        if (object2 == null) {
            return object;
        }
        com.fasterxml.jackson.databind.deser.SettableBeanProperty settableBeanProperty = this.delegate;
        return settableBeanProperty.setAndReturn(object, object2);
    }

    public com.fasterxml.jackson.databind.deser.SettableBeanProperty withDelegate(com.fasterxml.jackson.databind.deser.SettableBeanProperty settableBeanProperty) {
        com.fasterxml.jackson.databind.introspect.AnnotatedMember annotatedMember = this._accessor;
        com.fasterxml.jackson.databind.deser.impl.MergingSettableBeanProperty mergingSettableBeanProperty = new com.fasterxml.jackson.databind.deser.impl.MergingSettableBeanProperty(settableBeanProperty, annotatedMember);
        return mergingSettableBeanProperty;
    }
}
