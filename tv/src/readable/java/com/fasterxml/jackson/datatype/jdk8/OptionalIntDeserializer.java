package com.fasterxml.jackson.datatype.jdk8;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.cfg.CoercionAction;
import com.fasterxml.jackson.databind.type.LogicalType;
import java.util.OptionalInt;

public class OptionalIntDeserializer extends BaseScalarOptionalDeserializer {
    static final OptionalIntDeserializer INSTANCE = new OptionalIntDeserializer();
    private static final long serialVersionUID = 1L;

    public OptionalIntDeserializer() {
        super(OptionalInt.class, OptionalInt.empty());
    }

    public OptionalInt deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) {
        if (jsonParser.hasToken(JsonToken.VALUE_NUMBER_INT)) {
            return OptionalInt.of(jsonParser.getIntValue());
        } else {
            int number = jsonParser.currentTokenId();
            if (number != 3) {
                if (number != 6) {
                    if (number != 8) {
                        return number != 11 ? (OptionalInt)deserializationContext.handleUnexpectedToken(this.getValueType(deserializationContext), jsonParser) : (OptionalInt)super._empty;
                    } else {
                        CoercionAction coercionAction = this._checkFloatToIntCoercion(jsonParser, deserializationContext, super._valueClass);
                        return coercionAction != CoercionAction.AsNull && coercionAction != CoercionAction.AsEmpty
                            ? OptionalInt.of(jsonParser.getValueAsInt())
                            : (OptionalInt)super._empty;
                    }
                } else {
                    String text = jsonParser.getText();
                    CoercionAction coercionAction2 = this._checkFromStringCoercion(deserializationContext, text);
                    return coercionAction2 != CoercionAction.AsNull && coercionAction2 != CoercionAction.AsEmpty
                        ? OptionalInt.of(this._parseIntPrimitive(deserializationContext, text.trim()))
                        : (OptionalInt)super._empty;
                }
            } else {
                return (OptionalInt)this._deserializeFromArray(jsonParser, deserializationContext);
            }
        }
    }

    public LogicalType logicalType() {
        return LogicalType.Integer;
    }
}
