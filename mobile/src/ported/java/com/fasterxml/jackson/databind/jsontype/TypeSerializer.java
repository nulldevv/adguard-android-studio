package com.fasterxml.jackson.databind.jsontype;

/** TypeSerializer.java */
public abstract class TypeSerializer {
    public TypeSerializer() {}

    public final void _writeLegacySuffix(com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.core.type.WritableTypeId writableTypeId) {
        boolean flag = jsonGenerator.canWriteTypeId();
        boolean flag2 = (flag ^ true);
        writableTypeId.wrapperWritten = flag2;
        this.writeTypeSuffix(jsonGenerator, writableTypeId);
    }

    public abstract com.fasterxml.jackson.databind.jsontype.TypeSerializer forProperty(com.fasterxml.jackson.databind.BeanProperty beanProperty);

    public abstract String getPropertyName();

    public abstract com.fasterxml.jackson.databind.jsontype.TypeIdResolver getTypeIdResolver();

    public abstract com.fasterxml.jackson.annotation.JsonTypeInfo$As getTypeInclusion();

    public com.fasterxml.jackson.core.type.WritableTypeId typeId(Object object, com.fasterxml.jackson.core.JsonToken jsonToken) {
        com.fasterxml.jackson.core.type.WritableTypeId writableTypeId = new com.fasterxml.jackson.core.type.WritableTypeId(object, jsonToken);
        int[] array = com.fasterxml.jackson.databind.jsontype.TypeSerializer$1.$SwitchMap$com$fasterxml$jackson$annotation$JsonTypeInfo$As;
        com.fasterxml.jackson.annotation.JsonTypeInfo$As item = this.getTypeInclusion();
        int value = ((Enum) item).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            com.fasterxml.jackson.core.type.WritableTypeId$Inclusion inclusion = com.fasterxml.jackson.core.type.WritableTypeId$Inclusion.PAYLOAD_PROPERTY;
            writableTypeId.include = inclusion;
            String text = this.getPropertyName();
            writableTypeId.asProperty = text;
            return writableTypeId;
        }
        if (value2 == 2) {
            com.fasterxml.jackson.core.type.WritableTypeId$Inclusion inclusion2 = com.fasterxml.jackson.core.type.WritableTypeId$Inclusion.PARENT_PROPERTY;
            writableTypeId.include = inclusion2;
            String text2 = this.getPropertyName();
            writableTypeId.asProperty = text2;
            return writableTypeId;
        }
        if (value2 == 3) {
            com.fasterxml.jackson.core.type.WritableTypeId$Inclusion inclusion3 = com.fasterxml.jackson.core.type.WritableTypeId$Inclusion.METADATA_PROPERTY;
            writableTypeId.include = inclusion3;
            String text3 = this.getPropertyName();
            writableTypeId.asProperty = text3;
            return writableTypeId;
        }
        if (value2 == 4) {
            com.fasterxml.jackson.core.type.WritableTypeId$Inclusion inclusion4 = com.fasterxml.jackson.core.type.WritableTypeId$Inclusion.WRAPPER_ARRAY;
            writableTypeId.include = inclusion4;
            return writableTypeId;
        }
        if (value2 == 5) {
            com.fasterxml.jackson.core.type.WritableTypeId$Inclusion inclusion5 = com.fasterxml.jackson.core.type.WritableTypeId$Inclusion.WRAPPER_OBJECT;
            writableTypeId.include = inclusion5;
            return writableTypeId;
        }
        com.fasterxml.jackson.core.util.VersionUtil.throwInternal();
        return writableTypeId;
    }

    public com.fasterxml.jackson.core.type.WritableTypeId typeId(Object object, com.fasterxml.jackson.core.JsonToken jsonToken, Object object2) {
        com.fasterxml.jackson.core.type.WritableTypeId writableTypeId = this.typeId(object, jsonToken);
        writableTypeId.id = object2;
        return writableTypeId;
    }

    public com.fasterxml.jackson.core.type.WritableTypeId typeId(Object object, Class type, com.fasterxml.jackson.core.JsonToken jsonToken) {
        com.fasterxml.jackson.core.type.WritableTypeId writableTypeId = this.typeId(object, jsonToken);
        writableTypeId.forValueType = type;
        return writableTypeId;
    }

    public void writeCustomTypePrefixForArray(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, String text) {
        com.fasterxml.jackson.core.JsonToken jsonToken = com.fasterxml.jackson.core.JsonToken.START_ARRAY;
        com.fasterxml.jackson.core.type.WritableTypeId writableTypeId = this.typeId(object, jsonToken, (Object) text);
        this.writeTypePrefix(jsonGenerator, writableTypeId);
    }

    public void writeCustomTypePrefixForObject(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, String text) {
        com.fasterxml.jackson.core.JsonToken jsonToken = com.fasterxml.jackson.core.JsonToken.START_OBJECT;
        com.fasterxml.jackson.core.type.WritableTypeId writableTypeId = this.typeId(object, jsonToken, (Object) text);
        this.writeTypePrefix(jsonGenerator, writableTypeId);
    }

    public void writeCustomTypePrefixForScalar(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, String text) {
        com.fasterxml.jackson.core.JsonToken jsonToken = com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
        com.fasterxml.jackson.core.type.WritableTypeId writableTypeId = this.typeId(object, jsonToken, (Object) text);
        this.writeTypePrefix(jsonGenerator, writableTypeId);
    }

    public void writeCustomTypeSuffixForArray(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, String text) {
        com.fasterxml.jackson.core.JsonToken jsonToken = com.fasterxml.jackson.core.JsonToken.START_ARRAY;
        com.fasterxml.jackson.core.type.WritableTypeId writableTypeId = this.typeId(object, jsonToken, (Object) text);
        this._writeLegacySuffix(jsonGenerator, writableTypeId);
    }

    public void writeCustomTypeSuffixForObject(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, String text) {
        com.fasterxml.jackson.core.JsonToken jsonToken = com.fasterxml.jackson.core.JsonToken.START_OBJECT;
        com.fasterxml.jackson.core.type.WritableTypeId writableTypeId = this.typeId(object, jsonToken, (Object) text);
        this._writeLegacySuffix(jsonGenerator, writableTypeId);
    }

    public void writeCustomTypeSuffixForScalar(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, String text) {
        com.fasterxml.jackson.core.JsonToken jsonToken = com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
        com.fasterxml.jackson.core.type.WritableTypeId writableTypeId = this.typeId(object, jsonToken, (Object) text);
        this._writeLegacySuffix(jsonGenerator, writableTypeId);
    }

    public abstract com.fasterxml.jackson.core.type.WritableTypeId writeTypePrefix(com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.core.type.WritableTypeId writableTypeId);

    public void writeTypePrefixForArray(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator) {
        com.fasterxml.jackson.core.JsonToken jsonToken = com.fasterxml.jackson.core.JsonToken.START_ARRAY;
        com.fasterxml.jackson.core.type.WritableTypeId writableTypeId = this.typeId(object, jsonToken);
        this.writeTypePrefix(jsonGenerator, writableTypeId);
    }

    public void writeTypePrefixForArray(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, Class type) {
        com.fasterxml.jackson.core.JsonToken jsonToken = com.fasterxml.jackson.core.JsonToken.START_ARRAY;
        com.fasterxml.jackson.core.type.WritableTypeId writableTypeId = this.typeId(object, type, jsonToken);
        this.writeTypePrefix(jsonGenerator, writableTypeId);
    }

    public void writeTypePrefixForObject(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator) {
        com.fasterxml.jackson.core.JsonToken jsonToken = com.fasterxml.jackson.core.JsonToken.START_OBJECT;
        com.fasterxml.jackson.core.type.WritableTypeId writableTypeId = this.typeId(object, jsonToken);
        this.writeTypePrefix(jsonGenerator, writableTypeId);
    }

    public void writeTypePrefixForObject(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, Class type) {
        com.fasterxml.jackson.core.JsonToken jsonToken = com.fasterxml.jackson.core.JsonToken.START_OBJECT;
        com.fasterxml.jackson.core.type.WritableTypeId writableTypeId = this.typeId(object, type, jsonToken);
        this.writeTypePrefix(jsonGenerator, writableTypeId);
    }

    public void writeTypePrefixForScalar(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator) {
        com.fasterxml.jackson.core.JsonToken jsonToken = com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
        com.fasterxml.jackson.core.type.WritableTypeId writableTypeId = this.typeId(object, jsonToken);
        this.writeTypePrefix(jsonGenerator, writableTypeId);
    }

    public void writeTypePrefixForScalar(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, Class type) {
        com.fasterxml.jackson.core.JsonToken jsonToken = com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
        com.fasterxml.jackson.core.type.WritableTypeId writableTypeId = this.typeId(object, type, jsonToken);
        this.writeTypePrefix(jsonGenerator, writableTypeId);
    }

    public abstract com.fasterxml.jackson.core.type.WritableTypeId writeTypeSuffix(com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.core.type.WritableTypeId writableTypeId);

    public void writeTypeSuffixForArray(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator) {
        com.fasterxml.jackson.core.JsonToken jsonToken = com.fasterxml.jackson.core.JsonToken.START_ARRAY;
        com.fasterxml.jackson.core.type.WritableTypeId writableTypeId = this.typeId(object, jsonToken);
        this._writeLegacySuffix(jsonGenerator, writableTypeId);
    }

    public void writeTypeSuffixForObject(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator) {
        com.fasterxml.jackson.core.JsonToken jsonToken = com.fasterxml.jackson.core.JsonToken.START_OBJECT;
        com.fasterxml.jackson.core.type.WritableTypeId writableTypeId = this.typeId(object, jsonToken);
        this._writeLegacySuffix(jsonGenerator, writableTypeId);
    }

    public void writeTypeSuffixForScalar(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator) {
        com.fasterxml.jackson.core.JsonToken jsonToken = com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
        com.fasterxml.jackson.core.type.WritableTypeId writableTypeId = this.typeId(object, jsonToken);
        this._writeLegacySuffix(jsonGenerator, writableTypeId);
    }
}
