package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.PropertyMetadata;
import com.fasterxml.jackson.databind.PropertyName;
import com.fasterxml.jackson.databind.BeanProperty$Std;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.util.Annotations;

public class ValueInjector extends BeanProperty$Std {
    private static final long serialVersionUID = 1L;
    protected final Object _valueId;

    public ValueInjector(PropertyName propertyName, JavaType javaType, AnnotatedMember annotatedMember, Object value) {
        super(propertyName, javaType, null, annotatedMember, PropertyMetadata.STD_OPTIONAL);
        this._valueId = value;
    }

    public ValueInjector(PropertyName propertyName, JavaType javaType, Annotations annotations, AnnotatedMember annotatedMember, Object value) {
        this(propertyName, javaType, annotatedMember, value);
    }

    public Object findValue(DeserializationContext deserializationContext, Object value) {
        return deserializationContext.findInjectableValue(this._valueId, this, value);
    }

    public void inject(DeserializationContext deserializationContext, Object value) {
        super._member.setValue(value, this.findValue(deserializationContext, value));
    }
}
