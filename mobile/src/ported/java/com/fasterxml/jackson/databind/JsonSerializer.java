package com.fasterxml.jackson.databind;

/** JsonSerializer.java */
public abstract class JsonSerializer implements com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitable {
    public JsonSerializer() {}

    public void acceptJsonFormatVisitor(com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper jsonFormatVisitorWrapper, com.fasterxml.jackson.databind.JavaType javaType) {
        jsonFormatVisitorWrapper.expectAnyFormat(javaType);
    }

    public com.fasterxml.jackson.databind.JsonSerializer getDelegatee() {
        return null;
    }

    public Class handledType() {
        return null;
    }

    public boolean isEmpty(com.fasterxml.jackson.databind.SerializerProvider serializerProvider, Object object) {
        if (object != null) {
            return false;
        }
        return true;
    }

    public boolean isEmpty(Object object) {
        return this.isEmpty((com.fasterxml.jackson.databind.SerializerProvider) null, object);
    }

    public boolean isUnwrappingSerializer() {
        return false;
    }

    public java.util.Iterator properties() {
        return com.fasterxml.jackson.databind.util.ClassUtil.emptyIterator();
    }

    public com.fasterxml.jackson.databind.JsonSerializer replaceDelegatee(com.fasterxml.jackson.databind.JsonSerializer jsonSerializer) {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException();
        throw unsupportedOperationException;
    }

    public abstract void serialize(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider);

    public void serializeWithType(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider, com.fasterxml.jackson.databind.jsontype.TypeSerializer typeSerializer) {
        Class type = this.handledType();
        if (type != null) {
            String text = type.getName();
            Class type2 = this.getClass();
            String text2 = type2.getName();
            Object[] array = new Object[] {text, text2};
            String text3 = String.format("Type id handling not implemented for type %s (by serializer of type %s)", array);
            ((com.fasterxml.jackson.databind.DatabindContext) serializerProvider).reportBadDefinition(type, text3);
            return;
        }
        Class type3 = object.getClass();
        String text4 = type3.getName();
        Class type4 = this.getClass();
        String text5 = type4.getName();
        Object[] array2 = new Object[] {text4, text5};
        String text6 = String.format("Type id handling not implemented for type %s (by serializer of type %s)", array2);
        ((com.fasterxml.jackson.databind.DatabindContext) serializerProvider).reportBadDefinition(type3, text6);
    }

    public com.fasterxml.jackson.databind.JsonSerializer unwrappingSerializer(com.fasterxml.jackson.databind.util.NameTransformer nameTransformer) {
        return this;
    }

    public boolean usesObjectId() {
        return false;
    }

    public com.fasterxml.jackson.databind.JsonSerializer withFilterId(Object object) {
        return this;
    }
}
