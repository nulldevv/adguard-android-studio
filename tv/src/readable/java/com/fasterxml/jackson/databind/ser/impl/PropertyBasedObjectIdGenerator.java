package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.annotation.ObjectIdGenerator;
import com.fasterxml.jackson.annotation.ObjectIdGenerator$IdKey;
import com.fasterxml.jackson.annotation.ObjectIdGenerators$PropertyGenerator;
import com.fasterxml.jackson.databind.introspect.ObjectIdInfo;
import com.fasterxml.jackson.databind.ser.BeanPropertyWriter;

public class PropertyBasedObjectIdGenerator extends ObjectIdGenerators$PropertyGenerator {
    private static final long serialVersionUID = 1L;
    protected final BeanPropertyWriter _property;

    public PropertyBasedObjectIdGenerator(ObjectIdInfo objectIdInfo, BeanPropertyWriter beanPropertyWriter) {
        this(objectIdInfo.getScope(), beanPropertyWriter);
    }

    public PropertyBasedObjectIdGenerator(Class type, BeanPropertyWriter beanPropertyWriter) {
        super(type);
        this._property = beanPropertyWriter;
    }

    public boolean canUseFor(ObjectIdGenerator objectIdGenerator) {
        Class type = objectIdGenerator.getClass();
        Class type2 = this.getClass();
        boolean flag = false;
        boolean flag2 = flag;
        if (type == type2) {
            PropertyBasedObjectIdGenerator propertyBasedObjectIdGenerator = (PropertyBasedObjectIdGenerator)objectIdGenerator;
            flag2 = flag;
            if (propertyBasedObjectIdGenerator.getScope() == this._scope) {
                flag2 = flag;
                if (propertyBasedObjectIdGenerator._property == this._property) {
                    flag2 = true;
                }
            }
        }

        return flag2;
    }

    public ObjectIdGenerator forScope(Class type) {
        PropertyBasedObjectIdGenerator propertyBasedObjectIdGenerator;
        if (type == this._scope) {
            propertyBasedObjectIdGenerator = this;
        } else {
            propertyBasedObjectIdGenerator = new PropertyBasedObjectIdGenerator(type, this._property);
        }

        return propertyBasedObjectIdGenerator;
    }

    public Object generateId(Object value) {
        try {
            return this._property.get(value);
        } catch (RuntimeException runtimeException) {
            throw runtimeException;
        } catch (Exception error) {
            StringBuilder builder = new StringBuilder();
            builder.append("Problem accessing property '");
            builder.append(this._property.getName());
            builder.append("': ");
            builder.append(error.getMessage());
            throw new IllegalStateException(builder.toString(), error);
        }
    }

    public ObjectIdGenerator$IdKey key(Object value) {
        return value == null ? null : new ObjectIdGenerator$IdKey(this.getClass(), this._scope, value);
    }

    public ObjectIdGenerator newForSerialization(Object value) {
        return this;
    }
}
