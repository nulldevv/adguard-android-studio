package com.fasterxml.jackson.datatype.jsr310.deser;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.StreamReadCapability;
import com.fasterxml.jackson.core.p303io.NumberInput;
import com.fasterxml.jackson.databind.DeserializationContext;
import java.time.DateTimeException;
import java.time.Year;
import java.time.format.DateTimeFormatter;

/* JADX INFO: loaded from: classes3.dex */
public class YearDeserializer extends JSR310DateTimeDeserializerBase<Year> {
    public static final YearDeserializer INSTANCE = new YearDeserializer();
    private static final long serialVersionUID = 1;

    private YearDeserializer() {
        this(null);
    }

    public Year _fromNumber(DeserializationContext deserializationContext, int i10) {
        return Year.of(i10);
    }

    public Year _fromString(JsonParser jsonParser, DeserializationContext deserializationContext, String str) {
        String strTrim = str.trim();
        if (strTrim.length() == 0) {
            return _fromEmptyString(jsonParser, deserializationContext, strTrim);
        }
        if (deserializationContext.isEnabled(StreamReadCapability.UNTYPED_SCALARS) && _isValidTimestampString(strTrim)) {
            return _fromNumber(deserializationContext, NumberInput.parseInt(strTrim));
        }
        try {
            DateTimeFormatter dateTimeFormatter = this._formatter;
            return dateTimeFormatter == null ? Year.parse(strTrim) : Year.parse(strTrim, dateTimeFormatter);
        } catch (DateTimeException e10) {
            return (Year) _handleDateTimeException(deserializationContext, e10, strTrim);
        }
    }

    @Override // com.fasterxml.jackson.datatype.jsr310.deser.JSR310DateTimeDeserializerBase
    public JSR310DateTimeDeserializerBase<Year> withShape(JsonFormat.Shape shape) {
        return this;
    }

    public YearDeserializer(DateTimeFormatter dateTimeFormatter) {
        super(Year.class, dateTimeFormatter);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Year deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) {
        JsonToken jsonTokenCurrentToken = jsonParser.currentToken();
        JsonToken jsonToken = JsonToken.VALUE_STRING;
        if (jsonTokenCurrentToken == jsonToken) {
            return _fromString(jsonParser, deserializationContext, jsonParser.getText());
        }
        if (jsonTokenCurrentToken == JsonToken.START_OBJECT) {
            return _fromString(jsonParser, deserializationContext, deserializationContext.extractScalarFromObject(jsonParser, this, handledType()));
        }
        JsonToken jsonToken2 = JsonToken.VALUE_NUMBER_INT;
        if (jsonTokenCurrentToken == jsonToken2) {
            return _fromNumber(deserializationContext, jsonParser.getIntValue());
        }
        if (jsonTokenCurrentToken == JsonToken.VALUE_EMBEDDED_OBJECT) {
            return (Year) jsonParser.getEmbeddedObject();
        }
        return jsonParser.hasToken(JsonToken.START_ARRAY) ? _deserializeFromArray(jsonParser, deserializationContext) : (Year) _handleUnexpectedToken(deserializationContext, jsonParser, jsonToken, jsonToken2);
    }

    @Override // com.fasterxml.jackson.datatype.jsr310.deser.JSR310DateTimeDeserializerBase
    public JSR310DateTimeDeserializerBase<Year> withDateFormat(DateTimeFormatter dateTimeFormatter) {
        return new YearDeserializer(dateTimeFormatter);
    }

    public YearDeserializer(YearDeserializer yearDeserializer, Boolean bool) {
        super(yearDeserializer, bool);
    }

    @Override // com.fasterxml.jackson.datatype.jsr310.deser.JSR310DateTimeDeserializerBase, com.fasterxml.jackson.datatype.jsr310.deser.JSR310DeserializerBase
    public YearDeserializer withLeniency(Boolean bool) {
        return new YearDeserializer(this, bool);
    }
}
