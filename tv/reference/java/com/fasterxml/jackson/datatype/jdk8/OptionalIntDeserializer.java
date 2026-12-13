package com.fasterxml.jackson.datatype.jdk8;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.cfg.CoercionAction;
import com.fasterxml.jackson.databind.type.LogicalType;
import java.util.OptionalInt;

/* JADX INFO: loaded from: classes2.dex */
public class OptionalIntDeserializer extends BaseScalarOptionalDeserializer<OptionalInt> {
    static final OptionalIntDeserializer INSTANCE = new OptionalIntDeserializer();
    private static final long serialVersionUID = 1;

    public OptionalIntDeserializer() {
        super(OptionalInt.class, OptionalInt.empty());
    }

    @Override // com.fasterxml.jackson.databind.deser.std.StdScalarDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
    public LogicalType logicalType() {
        return LogicalType.Integer;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public OptionalInt deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) {
        if (jsonParser.hasToken(JsonToken.VALUE_NUMBER_INT)) {
            return OptionalInt.of(jsonParser.getIntValue());
        }
        int iCurrentTokenId = jsonParser.currentTokenId();
        if (iCurrentTokenId == 3) {
            return _deserializeFromArray(jsonParser, deserializationContext);
        }
        if (iCurrentTokenId == 6) {
            String text = jsonParser.getText();
            CoercionAction coercionAction_checkFromStringCoercion = _checkFromStringCoercion(deserializationContext, text);
            return (coercionAction_checkFromStringCoercion == CoercionAction.AsNull || coercionAction_checkFromStringCoercion == CoercionAction.AsEmpty) ? (OptionalInt) this._empty : OptionalInt.of(_parseIntPrimitive(deserializationContext, text.trim()));
        }
        if (iCurrentTokenId != 8) {
            return iCurrentTokenId != 11 ? (OptionalInt) deserializationContext.handleUnexpectedToken(getValueType(deserializationContext), jsonParser) : (OptionalInt) this._empty;
        }
        CoercionAction coercionAction_checkFloatToIntCoercion = _checkFloatToIntCoercion(jsonParser, deserializationContext, this._valueClass);
        return (coercionAction_checkFloatToIntCoercion == CoercionAction.AsNull || coercionAction_checkFloatToIntCoercion == CoercionAction.AsEmpty) ? (OptionalInt) this._empty : OptionalInt.of(jsonParser.getValueAsInt());
    }
}
