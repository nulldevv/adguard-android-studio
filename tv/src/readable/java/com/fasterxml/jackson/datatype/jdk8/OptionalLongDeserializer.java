package com.fasterxml.jackson.datatype.jdk8;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.cfg.CoercionAction;
import com.fasterxml.jackson.databind.type.LogicalType;
import java.util.OptionalLong;

public class OptionalLongDeserializer extends BaseScalarOptionalDeserializer {
    static final OptionalLongDeserializer INSTANCE = new OptionalLongDeserializer();
    private static final long serialVersionUID = 1L;

    public OptionalLongDeserializer() {
        super(OptionalLong.class, OptionalLong.empty());
    }

    public OptionalLong deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) {
        if (jsonParser.hasToken(JsonToken.VALUE_NUMBER_INT)) {
            return OptionalLong.of(jsonParser.getLongValue());
        } else {
            int number = jsonParser.currentTokenId();
            if (number != 3) {
                if (number != 6) {
                    if (number != 8) {
                        return number != 11 ? (OptionalLong)deserializationContext.handleUnexpectedToken(this.getValueType(deserializationContext), jsonParser) : (OptionalLong)super._empty;
                    } else {
                        CoercionAction coercionAction = this._checkFloatToIntCoercion(jsonParser, deserializationContext, super._valueClass);
                        return coercionAction != CoercionAction.AsNull && coercionAction != CoercionAction.AsEmpty
                            ? OptionalLong.of(jsonParser.getValueAsLong())
                            : (OptionalLong)super._empty;
                    }
                } else {
                    String text = jsonParser.getText();
                    CoercionAction coercionAction2 = this._checkFromStringCoercion(deserializationContext, text);
                    return coercionAction2 != CoercionAction.AsNull && coercionAction2 != CoercionAction.AsEmpty
                        ? OptionalLong.of(this._parseLongPrimitive(deserializationContext, text.trim()))
                        : (OptionalLong)super._empty;
                }
            } else {
                return (OptionalLong)this._deserializeFromArray(jsonParser, deserializationContext);
            }
        }
    }

    public LogicalType logicalType() {
        return LogicalType.Integer;
    }
}
