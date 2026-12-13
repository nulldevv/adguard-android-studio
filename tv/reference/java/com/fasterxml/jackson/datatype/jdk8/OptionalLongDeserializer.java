package com.fasterxml.jackson.datatype.jdk8;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.cfg.CoercionAction;
import com.fasterxml.jackson.databind.type.LogicalType;
import java.util.OptionalLong;

/* JADX INFO: loaded from: classes2.dex */
public class OptionalLongDeserializer extends BaseScalarOptionalDeserializer<OptionalLong> {
    static final OptionalLongDeserializer INSTANCE = new OptionalLongDeserializer();
    private static final long serialVersionUID = 1;

    public OptionalLongDeserializer() {
        super(OptionalLong.class, OptionalLong.empty());
    }

    @Override // com.fasterxml.jackson.databind.deser.std.StdScalarDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
    public LogicalType logicalType() {
        return LogicalType.Integer;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public OptionalLong deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) {
        if (jsonParser.hasToken(JsonToken.VALUE_NUMBER_INT)) {
            return OptionalLong.of(jsonParser.getLongValue());
        }
        int iCurrentTokenId = jsonParser.currentTokenId();
        if (iCurrentTokenId == 3) {
            return _deserializeFromArray(jsonParser, deserializationContext);
        }
        if (iCurrentTokenId == 6) {
            String text = jsonParser.getText();
            CoercionAction coercionAction_checkFromStringCoercion = _checkFromStringCoercion(deserializationContext, text);
            return (coercionAction_checkFromStringCoercion == CoercionAction.AsNull || coercionAction_checkFromStringCoercion == CoercionAction.AsEmpty) ? (OptionalLong) this._empty : OptionalLong.of(_parseLongPrimitive(deserializationContext, text.trim()));
        }
        if (iCurrentTokenId != 8) {
            return iCurrentTokenId != 11 ? (OptionalLong) deserializationContext.handleUnexpectedToken(getValueType(deserializationContext), jsonParser) : (OptionalLong) this._empty;
        }
        CoercionAction coercionAction_checkFloatToIntCoercion = _checkFloatToIntCoercion(jsonParser, deserializationContext, this._valueClass);
        return (coercionAction_checkFloatToIntCoercion == CoercionAction.AsNull || coercionAction_checkFloatToIntCoercion == CoercionAction.AsEmpty) ? (OptionalLong) this._empty : OptionalLong.of(jsonParser.getValueAsLong());
    }
}
