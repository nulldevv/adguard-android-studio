package com.fasterxml.jackson.databind.ser;

/** AnyGetterWriter.java */
public class AnyGetterWriter {
    protected final com.fasterxml.jackson.databind.introspect.AnnotatedMember _accessor;
    protected com.fasterxml.jackson.databind.ser.std.MapSerializer _mapSerializer;
    protected final com.fasterxml.jackson.databind.BeanProperty _property;
    protected com.fasterxml.jackson.databind.JsonSerializer _serializer;

    public AnyGetterWriter(com.fasterxml.jackson.databind.BeanProperty beanProperty, com.fasterxml.jackson.databind.introspect.AnnotatedMember annotatedMember, com.fasterxml.jackson.databind.JsonSerializer jsonSerializer) {
        this._accessor = annotatedMember;
        this._property = beanProperty;
        this._serializer = jsonSerializer;
        boolean flag = jsonSerializer instanceof com.fasterxml.jackson.databind.ser.std.MapSerializer;
        if (!flag) {
            return;
        }
        com.fasterxml.jackson.databind.ser.std.MapSerializer mapSerializer = (com.fasterxml.jackson.databind.ser.std.MapSerializer) jsonSerializer;
        this._mapSerializer = mapSerializer;
    }

    public void fixAccess(com.fasterxml.jackson.databind.SerializationConfig serializationConfig) {
        com.fasterxml.jackson.databind.introspect.AnnotatedMember annotatedMember = this._accessor;
        com.fasterxml.jackson.databind.MapperFeature mapperFeature = com.fasterxml.jackson.databind.MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS;
        boolean flag = ((com.fasterxml.jackson.databind.cfg.MapperConfig) serializationConfig).isEnabled(mapperFeature);
        annotatedMember.fixAccess(flag);
    }

    public void getAndFilter(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider, com.fasterxml.jackson.databind.ser.PropertyFilter propertyFilter) {
        com.fasterxml.jackson.databind.introspect.AnnotatedMember annotatedMember = this._accessor;
        Object object2 = annotatedMember.getValue(object);
        if (object2 != null) {
            boolean flag = object2 instanceof java.util.Map;
            if (flag) {
                com.fasterxml.jackson.databind.ser.std.MapSerializer mapSerializer = this._mapSerializer;
                if (mapSerializer == null) {
                    com.fasterxml.jackson.databind.JsonSerializer jsonSerializer = this._serializer;
                    jsonSerializer.serialize(object2, jsonGenerator, serializerProvider);
                    return;
                }
                java.util.Map map = (java.util.Map) object2;
                mapSerializer.serializeFilteredAnyProperties(serializerProvider, jsonGenerator, object, map, propertyFilter, (Object) null);
                return;
            }
            com.fasterxml.jackson.databind.BeanProperty beanProperty = this._property;
            com.fasterxml.jackson.databind.JavaType javaType = beanProperty.getType();
            com.fasterxml.jackson.databind.introspect.AnnotatedMember annotatedMember2 = this._accessor;
            String text = ((com.fasterxml.jackson.databind.introspect.Annotated) annotatedMember2).getName();
            Class type = object2.getClass();
            String text2 = type.getName();
            Object[] array = new Object[] {text, text2};
            String text3 = String.format("Value returned by \'any-getter\' (%s()) not java.util.Map but %s", array);
            serializerProvider.reportBadDefinition(javaType, text3);
            com.fasterxml.jackson.databind.ser.std.MapSerializer mapSerializer2 = this._mapSerializer;
            if (mapSerializer2 == null) {
                com.fasterxml.jackson.databind.JsonSerializer jsonSerializer2 = this._serializer;
                jsonSerializer2.serialize(object2, jsonGenerator, serializerProvider);
                return;
            }
            java.util.Map map2 = (java.util.Map) object2;
            mapSerializer2.serializeFilteredAnyProperties(serializerProvider, jsonGenerator, object, map2, propertyFilter, (Object) null);
            return;
        }
    }

    public void getAndSerialize(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        com.fasterxml.jackson.databind.introspect.AnnotatedMember annotatedMember = this._accessor;
        Object object2 = annotatedMember.getValue(object);
        if (object2 != null) {
            boolean flag = object2 instanceof java.util.Map;
            if (flag) {
                com.fasterxml.jackson.databind.ser.std.MapSerializer mapSerializer = this._mapSerializer;
                if (mapSerializer == null) {
                    com.fasterxml.jackson.databind.JsonSerializer jsonSerializer = this._serializer;
                    jsonSerializer.serialize(object2, jsonGenerator, serializerProvider);
                    return;
                }
                java.util.Map map = (java.util.Map) object2;
                mapSerializer.serializeWithoutTypeInfo(map, jsonGenerator, serializerProvider);
                return;
            }
            com.fasterxml.jackson.databind.BeanProperty beanProperty = this._property;
            com.fasterxml.jackson.databind.JavaType javaType = beanProperty.getType();
            com.fasterxml.jackson.databind.introspect.AnnotatedMember annotatedMember2 = this._accessor;
            String text = ((com.fasterxml.jackson.databind.introspect.Annotated) annotatedMember2).getName();
            Class type = object2.getClass();
            String text2 = type.getName();
            Object[] array = new Object[] {text, text2};
            String text3 = String.format("Value returned by \'any-getter\' %s() not java.util.Map but %s", array);
            serializerProvider.reportBadDefinition(javaType, text3);
            com.fasterxml.jackson.databind.ser.std.MapSerializer mapSerializer2 = this._mapSerializer;
            if (mapSerializer2 == null) {
                com.fasterxml.jackson.databind.JsonSerializer jsonSerializer2 = this._serializer;
                jsonSerializer2.serialize(object2, jsonGenerator, serializerProvider);
                return;
            }
            java.util.Map map2 = (java.util.Map) object2;
            mapSerializer2.serializeWithoutTypeInfo(map2, jsonGenerator, serializerProvider);
            return;
        }
    }

    public void resolve(com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        com.fasterxml.jackson.databind.JsonSerializer jsonSerializer = this._serializer;
        boolean flag = jsonSerializer instanceof com.fasterxml.jackson.databind.ser.ContextualSerializer;
        if (!flag) {
            return;
        }
        com.fasterxml.jackson.databind.BeanProperty beanProperty = this._property;
        com.fasterxml.jackson.databind.JsonSerializer jsonSerializer2 = serializerProvider.handlePrimaryContextualization(jsonSerializer, beanProperty);
        this._serializer = jsonSerializer2;
        boolean flag2 = jsonSerializer2 instanceof com.fasterxml.jackson.databind.ser.std.MapSerializer;
        if (!flag2) {
            return;
        }
        com.fasterxml.jackson.databind.ser.std.MapSerializer mapSerializer = (com.fasterxml.jackson.databind.ser.std.MapSerializer) jsonSerializer2;
        this._mapSerializer = mapSerializer;
    }
}
