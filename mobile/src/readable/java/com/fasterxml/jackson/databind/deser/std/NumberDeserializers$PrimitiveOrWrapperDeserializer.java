package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.type.LogicalType;
import com.fasterxml.jackson.databind.util.AccessPattern;

/** NumberDeserializers.java */
public abstract class NumberDeserializers$PrimitiveOrWrapperDeserializer extends StdScalarDeserializer {
    private static final long serialVersionUID = 1L;
    protected final Object _emptyValue;
    protected final LogicalType _logicalType;
    protected final Object _nullValue;
    protected final boolean _primitive;

    public NumberDeserializers$PrimitiveOrWrapperDeserializer(Class type, LogicalType logicalType, Object value, Object value2) {
        super(type);
        this._logicalType = logicalType;
        this._nullValue = value;
        this._emptyValue = value2;
        this._primitive = type.isPrimitive();
    }

    public NumberDeserializers$PrimitiveOrWrapperDeserializer(Class type, Object value, Object value2) {
        this(type, LogicalType.OtherScalar, value, value2);
    }

    public Object getEmptyValue(DeserializationContext deserializationContext) {
        return this._emptyValue;
    }

    public AccessPattern getNullAccessPattern() {
        if (this._primitive) {
            return AccessPattern.DYNAMIC;
        } else {
            return this._nullValue == null ? AccessPattern.ALWAYS_NULL : AccessPattern.CONSTANT;
        }
    }

    public final Object getNullValue(DeserializationContext deserializationContext) {
        if (this._primitive && deserializationContext.isEnabled(DeserializationFeature.FAIL_ON_NULL_FOR_PRIMITIVES)) {
            deserializationContext.reportInputMismatch(
                this,
                "Cannot map `null` into type %s (set DeserializationConfig.DeserializationFeature.FAIL_ON_NULL_FOR_PRIMITIVES to 'false' to allow)",
                new Object[]{this.handledType().toString()}
            );
        }

        return this._nullValue;
    }

    public final LogicalType logicalType() {
        return this._logicalType;
    }
}
