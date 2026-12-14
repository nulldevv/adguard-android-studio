package com.fasterxml.jackson.databind.deser.std;

/** StdDelegatingDeserializer.java */
public class StdDelegatingDeserializer extends com.fasterxml.jackson.databind.deser.std.StdDeserializer implements com.fasterxml.jackson.databind.deser.ContextualDeserializer, com.fasterxml.jackson.databind.deser.ResolvableDeserializer {
    private static final long serialVersionUID = 1L;
    protected final com.fasterxml.jackson.databind.util.Converter _converter;
    protected final com.fasterxml.jackson.databind.JsonDeserializer _delegateDeserializer;
    protected final com.fasterxml.jackson.databind.JavaType _delegateType;

    public StdDelegatingDeserializer(com.fasterxml.jackson.databind.deser.std.StdDelegatingDeserializer stdDelegatingDeserializer) {
        super((com.fasterxml.jackson.databind.deser.std.StdDeserializer) stdDelegatingDeserializer);
        com.fasterxml.jackson.databind.util.Converter converter = stdDelegatingDeserializer._converter;
        this._converter = converter;
        com.fasterxml.jackson.databind.JavaType javaType = stdDelegatingDeserializer._delegateType;
        this._delegateType = javaType;
        com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer = stdDelegatingDeserializer._delegateDeserializer;
        this._delegateDeserializer = jsonDeserializer;
    }

    public StdDelegatingDeserializer(com.fasterxml.jackson.databind.util.Converter converter) {
        super(Object.class);
        this._converter = converter;
        this._delegateType = null;
        this._delegateDeserializer = null;
    }

    public StdDelegatingDeserializer(com.fasterxml.jackson.databind.util.Converter converter, com.fasterxml.jackson.databind.JavaType javaType, com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer) {
        super(javaType);
        this._converter = converter;
        this._delegateType = javaType;
        this._delegateDeserializer = jsonDeserializer;
    }

    public Object _handleIncompatibleUpdateValue(com.fasterxml.jackson.core.JsonParser jsonParser, com.fasterxml.jackson.databind.DeserializationContext deserializationContext, Object object) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Cannot update object of type %s (using deserializer for type %s)");
        Class type = object.getClass();
        String text = type.getName();
        stringBuilder.append(text);
        String text2 = stringBuilder.toString();
        com.fasterxml.jackson.databind.JavaType javaType = this._delegateType;
        Object[] array = new Object[] {javaType};
        String text3 = String.format(text2, array);
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException(text3);
        throw unsupportedOperationException;
    }

    public Object convertValue(Object object) {
        com.fasterxml.jackson.databind.util.Converter converter = this._converter;
        return converter.convert(object);
    }

    public com.fasterxml.jackson.databind.JsonDeserializer createContextual(com.fasterxml.jackson.databind.DeserializationContext deserializationContext, com.fasterxml.jackson.databind.BeanProperty beanProperty) {
        com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer = this._delegateDeserializer;
        if (jsonDeserializer == null) {
            com.fasterxml.jackson.databind.util.Converter converter = this._converter;
            com.fasterxml.jackson.databind.type.TypeFactory typeFactory = deserializationContext.getTypeFactory();
            com.fasterxml.jackson.databind.JavaType javaType = converter.getInputType(typeFactory);
            com.fasterxml.jackson.databind.util.Converter converter2 = this._converter;
            com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer2 = deserializationContext.findContextualValueDeserializer(javaType, beanProperty);
            com.fasterxml.jackson.databind.deser.std.StdDelegatingDeserializer stdDelegatingDeserializer = this.withDelegate(converter2, javaType, jsonDeserializer2);
            return stdDelegatingDeserializer;
        }
        com.fasterxml.jackson.databind.JavaType javaType2 = this._delegateType;
        com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer3 = deserializationContext.handleSecondaryContextualization(jsonDeserializer, beanProperty, javaType2);
        com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer4 = this._delegateDeserializer;
        if (jsonDeserializer3 == jsonDeserializer4) {
            return this;
        }
        com.fasterxml.jackson.databind.util.Converter converter3 = this._converter;
        com.fasterxml.jackson.databind.JavaType javaType3 = this._delegateType;
        com.fasterxml.jackson.databind.deser.std.StdDelegatingDeserializer stdDelegatingDeserializer2 = this.withDelegate(converter3, javaType3, jsonDeserializer3);
        return stdDelegatingDeserializer2;
    }

    public Object deserialize(com.fasterxml.jackson.core.JsonParser jsonParser, com.fasterxml.jackson.databind.DeserializationContext deserializationContext) {
        com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer = this._delegateDeserializer;
        Object object = jsonDeserializer.deserialize(jsonParser, deserializationContext);
        if (object != null) {
            return this.convertValue(object);
        }
        return null;
    }

    public Object deserialize(com.fasterxml.jackson.core.JsonParser jsonParser, com.fasterxml.jackson.databind.DeserializationContext deserializationContext, Object object) {
        com.fasterxml.jackson.databind.JavaType javaType = this._delegateType;
        Class type = javaType.getRawClass();
        Class type2 = object.getClass();
        boolean flag = type.isAssignableFrom(type2);
        if (!flag) {
            return this._handleIncompatibleUpdateValue(jsonParser, deserializationContext, object);
        }
        com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer = this._delegateDeserializer;
        return jsonDeserializer.deserialize(jsonParser, deserializationContext, object);
    }

    public Object deserializeWithType(com.fasterxml.jackson.core.JsonParser jsonParser, com.fasterxml.jackson.databind.DeserializationContext deserializationContext, com.fasterxml.jackson.databind.jsontype.TypeDeserializer typeDeserializer) {
        com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer = this._delegateDeserializer;
        Object object = jsonDeserializer.deserialize(jsonParser, deserializationContext);
        if (object != null) {
            return this.convertValue(object);
        }
        return null;
    }

    public com.fasterxml.jackson.databind.JsonDeserializer getDelegatee() {
        return this._delegateDeserializer;
    }

    public Class handledType() {
        com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer = this._delegateDeserializer;
        return jsonDeserializer.handledType();
    }

    public com.fasterxml.jackson.databind.type.LogicalType logicalType() {
        com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer = this._delegateDeserializer;
        return jsonDeserializer.logicalType();
    }

    public void resolve(com.fasterxml.jackson.databind.DeserializationContext deserializationContext) {
        com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer = this._delegateDeserializer;
        if (jsonDeserializer == null) {
            return;
        }
        boolean flag = jsonDeserializer instanceof com.fasterxml.jackson.databind.deser.ResolvableDeserializer;
        if (!flag) {
            return;
        }
        com.fasterxml.jackson.databind.deser.ResolvableDeserializer resolvableDeserializer = (com.fasterxml.jackson.databind.deser.ResolvableDeserializer) jsonDeserializer;
        resolvableDeserializer.resolve(deserializationContext);
    }

    public Boolean supportsUpdate(com.fasterxml.jackson.databind.DeserializationConfig deserializationConfig) {
        com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer = this._delegateDeserializer;
        return jsonDeserializer.supportsUpdate(deserializationConfig);
    }

    public com.fasterxml.jackson.databind.deser.std.StdDelegatingDeserializer withDelegate(com.fasterxml.jackson.databind.util.Converter converter, com.fasterxml.jackson.databind.JavaType javaType, com.fasterxml.jackson.databind.JsonDeserializer jsonDeserializer) {
        Class type = com.fasterxml.jackson.databind.deser.std.StdDelegatingDeserializer.class;
        com.fasterxml.jackson.databind.util.ClassUtil.verifyMustOverride(type, (Object) this, "withDelegate");
        return new com.fasterxml.jackson.databind.deser.std.StdDelegatingDeserializer(converter, javaType, jsonDeserializer);
    }
}
