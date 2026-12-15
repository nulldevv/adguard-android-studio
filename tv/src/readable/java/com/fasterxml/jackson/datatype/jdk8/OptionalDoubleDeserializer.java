package com.fasterxml.jackson.datatype.jdk8;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.cfg.CoercionAction;
import com.fasterxml.jackson.databind.type.LogicalType;
import java.util.OptionalDouble;

class OptionalDoubleDeserializer extends BaseScalarOptionalDeserializer {
    static final OptionalDoubleDeserializer INSTANCE = new OptionalDoubleDeserializer();
    private static final long serialVersionUID = 1L;

    public OptionalDoubleDeserializer() {
        super(OptionalDouble.class, OptionalDouble.empty());
    }

    public OptionalDouble deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) {
        if (jsonParser.hasToken(JsonToken.VALUE_NUMBER_FLOAT)) {
            return OptionalDouble.of(jsonParser.getDoubleValue());
        } else {
            int number = jsonParser.currentTokenId();
            if (number != 3) {
                if (number != 11) {
                    if (number != 6) {
                        return number != 7 ? (OptionalDouble)deserializationContext.handleUnexpectedToken(this.getValueType(deserializationContext), jsonParser) : OptionalDouble.of(jsonParser.getDoubleValue());
                    } else {
                        String text = jsonParser.getText();
                        Double value = this._checkDoubleSpecialValue(text);
                        if (value != null) {
                            return OptionalDouble.of(value);
                        } else {
                            CoercionAction coercionAction = this._checkFromStringCoercion(deserializationContext, text);
                            return coercionAction != CoercionAction.AsNull && coercionAction != CoercionAction.AsEmpty
                                ? OptionalDouble.of(this._parseDoublePrimitive(deserializationContext, text.trim()))
                                : (OptionalDouble)super._empty;
                        }
                    }
                } else {
                    return (OptionalDouble)this.getNullValue(deserializationContext);
                }
            } else {
                return (OptionalDouble)this._deserializeFromArray(jsonParser, deserializationContext);
            }
        }
    }

    public LogicalType logicalType() {
        return LogicalType.Float;
    }
}
