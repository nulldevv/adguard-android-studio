package com.fasterxml.jackson.datatype.jsr310.deser;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonMappingException;
import java.time.DateTimeException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import kotlinx.datetime.internal.dateCalculations;

/* JADX INFO: loaded from: classes3.dex */
public class LocalDateTimeDeserializer extends JSR310DateTimeDeserializerBase<LocalDateTime> {
    private static final DateTimeFormatter DEFAULT_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
    public static final LocalDateTimeDeserializer INSTANCE = new LocalDateTimeDeserializer();
    private static final long serialVersionUID = 1;

    private LocalDateTimeDeserializer() {
        this(DEFAULT_FORMATTER);
    }

    public LocalDateTime _fromString(JsonParser jsonParser, DeserializationContext deserializationContext, String str) {
        String strTrim = str.trim();
        if (strTrim.length() == 0) {
            return _fromEmptyString(jsonParser, deserializationContext, strTrim);
        }
        try {
            if (this._formatter == DEFAULT_FORMATTER && strTrim.length() > 10 && strTrim.charAt(10) == 'T' && strTrim.endsWith("Z")) {
                return isLenient() ? LocalDateTime.parse(strTrim.substring(0, strTrim.length() - 1), this._formatter) : (LocalDateTime) deserializationContext.handleWeirdStringValue(getValueType(deserializationContext).getRawClass(), strTrim, "Should not contain offset when 'strict' mode set for property or type (enable 'lenient' handling to allow)", new Object[0]);
            }
            return LocalDateTime.parse(strTrim, this._formatter);
        } catch (DateTimeException e10) {
            return (LocalDateTime) _handleDateTimeException(deserializationContext, e10, strTrim);
        }
    }

    @Override // com.fasterxml.jackson.datatype.jsr310.deser.JSR310DateTimeDeserializerBase
    public JSR310DateTimeDeserializerBase<LocalDateTime> withShape(JsonFormat.Shape shape) {
        return this;
    }

    public LocalDateTimeDeserializer(DateTimeFormatter dateTimeFormatter) {
        super(LocalDateTime.class, dateTimeFormatter);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public LocalDateTime deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws JsonMappingException {
        if (jsonParser.hasTokenId(6)) {
            return _fromString(jsonParser, deserializationContext, jsonParser.getText());
        }
        if (jsonParser.isExpectedStartObjectToken()) {
            return _fromString(jsonParser, deserializationContext, deserializationContext.extractScalarFromObject(jsonParser, this, handledType()));
        }
        if (jsonParser.isExpectedStartArrayToken()) {
            JsonToken jsonTokenNextToken = jsonParser.nextToken();
            JsonToken jsonToken = JsonToken.END_ARRAY;
            if (jsonTokenNextToken == jsonToken) {
                return null;
            }
            if ((jsonTokenNextToken == JsonToken.VALUE_STRING || jsonTokenNextToken == JsonToken.VALUE_EMBEDDED_OBJECT) && deserializationContext.isEnabled(DeserializationFeature.UNWRAP_SINGLE_VALUE_ARRAYS)) {
                LocalDateTime localDateTimeDeserialize = deserialize(jsonParser, deserializationContext);
                if (jsonParser.nextToken() != jsonToken) {
                    handleMissingEndArrayForSingle(jsonParser, deserializationContext);
                }
                return localDateTimeDeserialize;
            }
            if (jsonTokenNextToken == JsonToken.VALUE_NUMBER_INT) {
                int intValue = jsonParser.getIntValue();
                int iNextIntValue = jsonParser.nextIntValue(-1);
                int iNextIntValue2 = jsonParser.nextIntValue(-1);
                int iNextIntValue3 = jsonParser.nextIntValue(-1);
                int iNextIntValue4 = jsonParser.nextIntValue(-1);
                if (jsonParser.nextToken() == jsonToken) {
                    return LocalDateTime.of(intValue, iNextIntValue, iNextIntValue2, iNextIntValue3, iNextIntValue4);
                }
                int intValue2 = jsonParser.getIntValue();
                if (jsonParser.nextToken() == jsonToken) {
                    return LocalDateTime.of(intValue, iNextIntValue, iNextIntValue2, iNextIntValue3, iNextIntValue4, intValue2);
                }
                int intValue3 = jsonParser.getIntValue();
                if (intValue3 < 1000 && !deserializationContext.isEnabled(DeserializationFeature.READ_DATE_TIMESTAMPS_AS_NANOSECONDS)) {
                    intValue3 *= dateCalculations.NANOS_PER_MILLI;
                }
                int i10 = intValue3;
                if (jsonParser.nextToken() == jsonToken) {
                    return LocalDateTime.of(intValue, iNextIntValue, iNextIntValue2, iNextIntValue3, iNextIntValue4, intValue2, i10);
                }
                throw deserializationContext.wrongTokenException(jsonParser, handledType(), jsonToken, "Expected array to end");
            }
            deserializationContext.reportInputMismatch(handledType(), "Unexpected token (%s) within Array, expected VALUE_NUMBER_INT", jsonTokenNextToken);
        }
        if (jsonParser.hasToken(JsonToken.VALUE_EMBEDDED_OBJECT)) {
            return (LocalDateTime) jsonParser.getEmbeddedObject();
        }
        if (jsonParser.hasToken(JsonToken.VALUE_NUMBER_INT)) {
            _throwNoNumericTimestampNeedTimeZone(jsonParser, deserializationContext);
        }
        return (LocalDateTime) _handleUnexpectedToken(deserializationContext, jsonParser, "Expected array or string.", new Object[0]);
    }

    @Override // com.fasterxml.jackson.datatype.jsr310.deser.JSR310DateTimeDeserializerBase
    public JSR310DateTimeDeserializerBase<LocalDateTime> withDateFormat(DateTimeFormatter dateTimeFormatter) {
        return new LocalDateTimeDeserializer(dateTimeFormatter);
    }

    public LocalDateTimeDeserializer(LocalDateTimeDeserializer localDateTimeDeserializer, Boolean bool) {
        super(localDateTimeDeserializer, bool);
    }

    @Override // com.fasterxml.jackson.datatype.jsr310.deser.JSR310DateTimeDeserializerBase, com.fasterxml.jackson.datatype.jsr310.deser.JSR310DeserializerBase
    public LocalDateTimeDeserializer withLeniency(Boolean bool) {
        return new LocalDateTimeDeserializer(this, bool);
    }
}
