package com.fasterxml.jackson.datatype.jdk8;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.cfg.CoercionAction;
import com.fasterxml.jackson.databind.type.LogicalType;
import java.util.OptionalDouble;

/* JADX INFO: loaded from: classes2.dex */
class OptionalDoubleDeserializer extends BaseScalarOptionalDeserializer<OptionalDouble> {
    static final OptionalDoubleDeserializer INSTANCE = new OptionalDoubleDeserializer();
    private static final long serialVersionUID = 1;

    public OptionalDoubleDeserializer() {
        super(OptionalDouble.class, OptionalDouble.empty());
    }

    @Override // com.fasterxml.jackson.databind.deser.std.StdScalarDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
    public LogicalType logicalType() {
        return LogicalType.Float;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public OptionalDouble deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) {
        if (jsonParser.hasToken(JsonToken.VALUE_NUMBER_FLOAT)) {
            return OptionalDouble.of(jsonParser.getDoubleValue());
        }
        int iCurrentTokenId = jsonParser.currentTokenId();
        if (iCurrentTokenId == 3) {
            return _deserializeFromArray(jsonParser, deserializationContext);
        }
        if (iCurrentTokenId == 11) {
            return getNullValue(deserializationContext);
        }
        if (iCurrentTokenId != 6) {
            return iCurrentTokenId != 7 ? (OptionalDouble) deserializationContext.handleUnexpectedToken(getValueType(deserializationContext), jsonParser) : OptionalDouble.of(jsonParser.getDoubleValue());
        }
        String text = jsonParser.getText();
        Double d_checkDoubleSpecialValue = _checkDoubleSpecialValue(text);
        if (d_checkDoubleSpecialValue != null) {
            return OptionalDouble.of(d_checkDoubleSpecialValue.doubleValue());
        }
        CoercionAction coercionAction_checkFromStringCoercion = _checkFromStringCoercion(deserializationContext, text);
        return (coercionAction_checkFromStringCoercion == CoercionAction.AsNull || coercionAction_checkFromStringCoercion == CoercionAction.AsEmpty) ? (OptionalDouble) this._empty : OptionalDouble.of(_parseDoublePrimitive(deserializationContext, text.trim()));
    }
}
