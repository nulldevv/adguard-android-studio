package kotlinx.datetime.format;

/** LocalDateTimeFormat.kt */
public final class LocalDateTimeFormat extends kotlinx.datetime.format.AbstractDateTimeFormat {
    public static final kotlinx.datetime.format.LocalDateTimeFormat$Companion Companion;
    private final kotlinx.datetime.internal.format.CachedFormatStructure actualFormat;

    static {
        kotlinx.datetime.format.LocalDateTimeFormat$Companion companion = new kotlinx.datetime.format.LocalDateTimeFormat$Companion((kotlin.jvm.internal.h) null);
        Companion = companion;
    }

    public LocalDateTimeFormat(kotlinx.datetime.internal.format.CachedFormatStructure actualFormat) {
        super((kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.f((Object) actualFormat, "actualFormat");
        this.actualFormat = actualFormat;
    }

    public kotlinx.datetime.internal.format.CachedFormatStructure getActualFormat() {
        return this.actualFormat;
    }

    public kotlinx.datetime.format.IncompleteLocalDateTime getEmptyIntermediateTyped() {
        return kotlinx.datetime.format.LocalDateTimeFormatKt.access$getEmptyIncompleteLocalDateTime$p();
    }

    public kotlinx.datetime.internal.format.parser.Copyable getEmptyIntermediate() {
        kotlinx.datetime.format.IncompleteLocalDateTime incompleteLocalDateTime = this.getEmptyIntermediateTyped();
        return incompleteLocalDateTime;
    }

    public kotlinx.datetime.format.IncompleteLocalDateTime intermediateFromValue(kotlinx.datetime.LocalDateTime value) {
        kotlin.jvm.internal.p.f((Object) value, "value");
        kotlinx.datetime.format.IncompleteLocalDateTime incompleteLocalDateTime = new kotlinx.datetime.format.IncompleteLocalDateTime((kotlinx.datetime.format.IncompleteLocalDate) null, (kotlinx.datetime.format.IncompleteLocalTime) null, 3, (kotlin.jvm.internal.h) null);
        incompleteLocalDateTime.populateFrom(value);
        return incompleteLocalDateTime;
    }

    public kotlinx.datetime.internal.format.parser.Copyable intermediateFromValue(Object object) {
        kotlinx.datetime.LocalDateTime localDateTime = (kotlinx.datetime.LocalDateTime) object;
        kotlinx.datetime.format.IncompleteLocalDateTime incompleteLocalDateTime = this.intermediateFromValue(localDateTime);
        return incompleteLocalDateTime;
    }

    public Object valueFromIntermediate(kotlinx.datetime.internal.format.parser.Copyable copyable) {
        kotlinx.datetime.format.IncompleteLocalDateTime incompleteLocalDateTime = (kotlinx.datetime.format.IncompleteLocalDateTime) copyable;
        kotlinx.datetime.LocalDateTime localDateTime = this.valueFromIntermediate(incompleteLocalDateTime);
        return localDateTime;
    }

    public kotlinx.datetime.LocalDateTime valueFromIntermediate(kotlinx.datetime.format.IncompleteLocalDateTime intermediate) {
        kotlin.jvm.internal.p.f((Object) intermediate, "intermediate");
        return intermediate.toLocalDateTime();
    }
}
