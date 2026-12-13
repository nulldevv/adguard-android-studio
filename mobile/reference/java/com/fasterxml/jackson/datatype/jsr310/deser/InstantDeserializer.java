package com.fasterxml.jackson.datatype.jsr310.deser;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.datatype.jsr310.DecimalUtils;
import java.math.BigDecimal;
import java.time.DateTimeException;
import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.Temporal;
import java.time.temporal.TemporalAccessor;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public class InstantDeserializer<T extends Temporal> extends JSR310DateTimeDeserializerBase<T> {
    private static final long serialVersionUID = 1;
    protected final Boolean _adjustToContextTZOverride;
    protected final BiFunction<T, ZoneId, T> adjust;
    protected final Function<FromIntegerArguments, T> fromMilliseconds;
    protected final Function<FromDecimalArguments, T> fromNanoseconds;
    protected final Function<TemporalAccessor, T> parsedToValue;
    protected final boolean replaceZeroOffsetAsZ;
    private static final Pattern ISO8601_UTC_ZERO_OFFSET_SUFFIX_REGEX = Pattern.compile("\\+00:?(00)?$");
    public static final InstantDeserializer<Instant> INSTANT = new InstantDeserializer<>(Instant.class, DateTimeFormatter.ISO_INSTANT, new Function() { // from class: com.fasterxml.jackson.datatype.jsr310.deser.g
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return Instant.from((TemporalAccessor) obj);
        }
    }, new Function() { // from class: com.fasterxml.jackson.datatype.jsr310.deser.i
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return InstantDeserializer.lambda$static$0((InstantDeserializer.FromIntegerArguments) obj);
        }
    }, new Function() { // from class: com.fasterxml.jackson.datatype.jsr310.deser.j
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return InstantDeserializer.lambda$static$1((InstantDeserializer.FromDecimalArguments) obj);
        }
    }, null, true);
    public static final InstantDeserializer<OffsetDateTime> OFFSET_DATE_TIME = new InstantDeserializer<>(OffsetDateTime.class, DateTimeFormatter.ISO_OFFSET_DATE_TIME, new Function() { // from class: com.fasterxml.jackson.datatype.jsr310.deser.k
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return OffsetDateTime.from((TemporalAccessor) obj);
        }
    }, new Function() { // from class: com.fasterxml.jackson.datatype.jsr310.deser.l
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return InstantDeserializer.lambda$static$2((InstantDeserializer.FromIntegerArguments) obj);
        }
    }, new Function() { // from class: com.fasterxml.jackson.datatype.jsr310.deser.m
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return InstantDeserializer.lambda$static$3((InstantDeserializer.FromDecimalArguments) obj);
        }
    }, new BiFunction() { // from class: com.fasterxml.jackson.datatype.jsr310.deser.n
        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            return InstantDeserializer.lambda$static$4((OffsetDateTime) obj, (ZoneId) obj2);
        }
    }, true);
    public static final InstantDeserializer<ZonedDateTime> ZONED_DATE_TIME = new InstantDeserializer<>(ZonedDateTime.class, DateTimeFormatter.ISO_ZONED_DATE_TIME, new Function() { // from class: com.fasterxml.jackson.datatype.jsr310.deser.c
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ZonedDateTime.from((TemporalAccessor) obj);
        }
    }, new Function() { // from class: com.fasterxml.jackson.datatype.jsr310.deser.d
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return InstantDeserializer.lambda$static$5((InstantDeserializer.FromIntegerArguments) obj);
        }
    }, new Function() { // from class: com.fasterxml.jackson.datatype.jsr310.deser.e
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return InstantDeserializer.lambda$static$6((InstantDeserializer.FromDecimalArguments) obj);
        }
    }, new BiFunction() { // from class: com.fasterxml.jackson.datatype.jsr310.deser.h
        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            return ((ZonedDateTime) obj).withZoneSameInstant((ZoneId) obj2);
        }
    }, false);

    public static class FromDecimalArguments {
        public final int fraction;
        public final long integer;
        public final ZoneId zoneId;

        public FromDecimalArguments(long j10, int i10, ZoneId zoneId) {
            this.integer = j10;
            this.fraction = i10;
            this.zoneId = zoneId;
        }
    }

    public static class FromIntegerArguments {
        public final long value;
        public final ZoneId zoneId;

        public FromIntegerArguments(long j10, ZoneId zoneId) {
            this.value = j10;
            this.zoneId = zoneId;
        }
    }

    public InstantDeserializer(Class<T> cls, DateTimeFormatter dateTimeFormatter, Function<TemporalAccessor, T> function, Function<FromIntegerArguments, T> function2, Function<FromDecimalArguments, T> function3, BiFunction<T, ZoneId, T> biFunction, boolean z9) {
        super(cls, dateTimeFormatter);
        this.parsedToValue = function;
        this.fromMilliseconds = function2;
        this.fromNanoseconds = function3;
        this.adjust = biFunction == null ? new BiFunction() { // from class: com.fasterxml.jackson.datatype.jsr310.deser.b
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return InstantDeserializer.lambda$new$7((Temporal) obj, (ZoneId) obj2);
            }
        } : biFunction;
        this.replaceZeroOffsetAsZ = z9;
        this._adjustToContextTZOverride = null;
    }

    private ZoneId getZone(DeserializationContext deserializationContext) {
        if (this._valueClass == Instant.class) {
            return null;
        }
        return deserializationContext.getTimeZone().toZoneId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ FromDecimalArguments lambda$_fromDecimal$8(DeserializationContext deserializationContext, Long l10, Integer num) {
        return new FromDecimalArguments(l10.longValue(), num.intValue(), getZone(deserializationContext));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Instant lambda$static$0(FromIntegerArguments fromIntegerArguments) {
        return Instant.ofEpochMilli(fromIntegerArguments.value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Instant lambda$static$1(FromDecimalArguments fromDecimalArguments) {
        return Instant.ofEpochSecond(fromDecimalArguments.integer, fromDecimalArguments.fraction);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ OffsetDateTime lambda$static$2(FromIntegerArguments fromIntegerArguments) {
        return OffsetDateTime.ofInstant(Instant.ofEpochMilli(fromIntegerArguments.value), fromIntegerArguments.zoneId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ OffsetDateTime lambda$static$3(FromDecimalArguments fromDecimalArguments) {
        return OffsetDateTime.ofInstant(Instant.ofEpochSecond(fromDecimalArguments.integer, fromDecimalArguments.fraction), fromDecimalArguments.zoneId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ OffsetDateTime lambda$static$4(OffsetDateTime offsetDateTime, ZoneId zoneId) {
        return (offsetDateTime.isEqual(OffsetDateTime.MIN) || offsetDateTime.isEqual(OffsetDateTime.MAX)) ? offsetDateTime : offsetDateTime.withOffsetSameInstant(zoneId.getRules().getOffset(offsetDateTime.toLocalDateTime()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ZonedDateTime lambda$static$5(FromIntegerArguments fromIntegerArguments) {
        return ZonedDateTime.ofInstant(Instant.ofEpochMilli(fromIntegerArguments.value), fromIntegerArguments.zoneId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ZonedDateTime lambda$static$6(FromDecimalArguments fromDecimalArguments) {
        return ZonedDateTime.ofInstant(Instant.ofEpochSecond(fromDecimalArguments.integer, fromDecimalArguments.fraction), fromDecimalArguments.zoneId);
    }

    private String replaceZeroOffsetAsZIfNecessary(String str) {
        return this.replaceZeroOffsetAsZ ? ISO8601_UTC_ZERO_OFFSET_SUFFIX_REGEX.matcher(str).replaceFirst("Z") : str;
    }

    public int _countPeriods(String str) {
        int length = str.length();
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = str.charAt(i11);
            if (cCharAt < '0' || cCharAt > '9') {
                if (cCharAt != '.') {
                    return -1;
                }
                i10++;
            }
        }
        return i10;
    }

    public T _fromDecimal(final DeserializationContext deserializationContext, BigDecimal bigDecimal) {
        return this.fromNanoseconds.apply((FromDecimalArguments) DecimalUtils.extractSecondsAndNanos(bigDecimal, new BiFunction() { // from class: com.fasterxml.jackson.datatype.jsr310.deser.f
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return this.f25946a.lambda$_fromDecimal$8(deserializationContext, (Long) obj, (Integer) obj2);
            }
        }));
    }

    public T _fromLong(DeserializationContext deserializationContext, long j10) {
        return deserializationContext.isEnabled(DeserializationFeature.READ_DATE_TIMESTAMPS_AS_NANOSECONDS) ? this.fromNanoseconds.apply(new FromDecimalArguments(j10, 0, getZone(deserializationContext))) : this.fromMilliseconds.apply(new FromIntegerArguments(j10, getZone(deserializationContext)));
    }

    public T _fromString(JsonParser jsonParser, DeserializationContext deserializationContext, String str) {
        String strTrim = str.trim();
        if (strTrim.length() == 0) {
            return _fromEmptyString(jsonParser, deserializationContext, strTrim);
        }
        DateTimeFormatter dateTimeFormatter = this._formatter;
        if (dateTimeFormatter == DateTimeFormatter.ISO_INSTANT || dateTimeFormatter == DateTimeFormatter.ISO_OFFSET_DATE_TIME || dateTimeFormatter == DateTimeFormatter.ISO_ZONED_DATE_TIME) {
            int i_countPeriods = _countPeriods(strTrim);
            if (i_countPeriods >= 0) {
                try {
                    if (i_countPeriods == 0) {
                        return (T) _fromLong(deserializationContext, Long.parseLong(strTrim));
                    }
                    if (i_countPeriods == 1) {
                        return (T) _fromDecimal(deserializationContext, new BigDecimal(strTrim));
                    }
                } catch (NumberFormatException unused) {
                }
            }
            strTrim = replaceZeroOffsetAsZIfNecessary(strTrim);
        }
        try {
            T tApply = this.parsedToValue.apply(this._formatter.parse(strTrim));
            return shouldAdjustToContextTimezone(deserializationContext) ? this.adjust.apply(tApply, getZone(deserializationContext)) : tApply;
        } catch (DateTimeException e10) {
            return (T) _handleDateTimeException(deserializationContext, e10, strTrim);
        }
    }

    @Override // com.fasterxml.jackson.datatype.jsr310.deser.JSR310DateTimeDeserializerBase, com.fasterxml.jackson.databind.deser.ContextualDeserializer
    public JsonDeserializer<T> createContextual(DeserializationContext deserializationContext, BeanProperty beanProperty) {
        JsonFormat.Value valueFindFormatOverrides;
        Boolean lenient;
        InstantDeserializer<T> instantDeserializer = (InstantDeserializer) super.createContextual(deserializationContext, beanProperty);
        if (instantDeserializer == this || (valueFindFormatOverrides = findFormatOverrides(deserializationContext, beanProperty, handledType())) == null) {
            return instantDeserializer;
        }
        InstantDeserializer instantDeserializer2 = new InstantDeserializer(instantDeserializer, valueFindFormatOverrides.getFeature(JsonFormat.Feature.ADJUST_DATES_TO_CONTEXT_TIME_ZONE));
        return (!valueFindFormatOverrides.hasLenient() || (lenient = valueFindFormatOverrides.getLenient()) == null) ? instantDeserializer2 : instantDeserializer2.withLeniency(lenient);
    }

    public boolean shouldAdjustToContextTimezone(DeserializationContext deserializationContext) {
        Boolean bool = this._adjustToContextTZOverride;
        return bool != null ? bool.booleanValue() : deserializationContext.isEnabled(DeserializationFeature.ADJUST_DATES_TO_CONTEXT_TIME_ZONE);
    }

    @Override // com.fasterxml.jackson.datatype.jsr310.deser.JSR310DateTimeDeserializerBase
    public InstantDeserializer<T> withShape(JsonFormat.Shape shape) {
        return this;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public T deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) {
        int iCurrentTokenId = jsonParser.currentTokenId();
        if (iCurrentTokenId == 1) {
            return (T) _fromString(jsonParser, deserializationContext, deserializationContext.extractScalarFromObject(jsonParser, this, handledType()));
        }
        if (iCurrentTokenId == 3) {
            return _deserializeFromArray(jsonParser, deserializationContext);
        }
        if (iCurrentTokenId == 12) {
            return (T) jsonParser.getEmbeddedObject();
        }
        if (iCurrentTokenId == 6) {
            return (T) _fromString(jsonParser, deserializationContext, jsonParser.getText());
        }
        if (iCurrentTokenId != 7) {
            return iCurrentTokenId != 8 ? (T) _handleUnexpectedToken(deserializationContext, jsonParser, JsonToken.VALUE_STRING, JsonToken.VALUE_NUMBER_INT, JsonToken.VALUE_NUMBER_FLOAT) : (T) _fromDecimal(deserializationContext, jsonParser.getDecimalValue());
        }
        return (T) _fromLong(deserializationContext, jsonParser.getLongValue());
    }

    @Override // com.fasterxml.jackson.datatype.jsr310.deser.JSR310DateTimeDeserializerBase
    public InstantDeserializer<T> withDateFormat(DateTimeFormatter dateTimeFormatter) {
        return dateTimeFormatter == this._formatter ? this : new InstantDeserializer<>(this, dateTimeFormatter);
    }

    @Override // com.fasterxml.jackson.datatype.jsr310.deser.JSR310DateTimeDeserializerBase, com.fasterxml.jackson.datatype.jsr310.deser.JSR310DeserializerBase
    public InstantDeserializer<T> withLeniency(Boolean bool) {
        return new InstantDeserializer<>(this, this._formatter, bool);
    }

    public InstantDeserializer(InstantDeserializer<T> instantDeserializer, DateTimeFormatter dateTimeFormatter) {
        super(instantDeserializer.handledType(), dateTimeFormatter);
        this.parsedToValue = instantDeserializer.parsedToValue;
        this.fromMilliseconds = instantDeserializer.fromMilliseconds;
        this.fromNanoseconds = instantDeserializer.fromNanoseconds;
        this.adjust = instantDeserializer.adjust;
        this.replaceZeroOffsetAsZ = this._formatter == DateTimeFormatter.ISO_INSTANT;
        this._adjustToContextTZOverride = instantDeserializer._adjustToContextTZOverride;
    }

    public InstantDeserializer(InstantDeserializer<T> instantDeserializer, Boolean bool) {
        super(instantDeserializer.handledType(), instantDeserializer._formatter);
        this.parsedToValue = instantDeserializer.parsedToValue;
        this.fromMilliseconds = instantDeserializer.fromMilliseconds;
        this.fromNanoseconds = instantDeserializer.fromNanoseconds;
        this.adjust = instantDeserializer.adjust;
        this.replaceZeroOffsetAsZ = instantDeserializer.replaceZeroOffsetAsZ;
        this._adjustToContextTZOverride = bool;
    }

    public InstantDeserializer(InstantDeserializer<T> instantDeserializer, DateTimeFormatter dateTimeFormatter, Boolean bool) {
        super(instantDeserializer.handledType(), dateTimeFormatter, bool);
        this.parsedToValue = instantDeserializer.parsedToValue;
        this.fromMilliseconds = instantDeserializer.fromMilliseconds;
        this.fromNanoseconds = instantDeserializer.fromNanoseconds;
        this.adjust = instantDeserializer.adjust;
        this.replaceZeroOffsetAsZ = this._formatter == DateTimeFormatter.ISO_INSTANT;
        this._adjustToContextTZOverride = instantDeserializer._adjustToContextTZOverride;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Temporal lambda$new$7(Temporal temporal, ZoneId zoneId) {
        return temporal;
    }
}
