package kotlinx.datetime.format;

/** LocalDateFormat.kt */
public final class LocalDateFormat extends kotlinx.datetime.format.AbstractDateTimeFormat {
    public static final kotlinx.datetime.format.LocalDateFormat$Companion Companion;
    private final kotlinx.datetime.internal.format.CachedFormatStructure actualFormat;

    static {
        kotlinx.datetime.format.LocalDateFormat$Companion companion = new kotlinx.datetime.format.LocalDateFormat$Companion((kotlin.jvm.internal.h) null);
        Companion = companion;
    }

    public LocalDateFormat(kotlinx.datetime.internal.format.CachedFormatStructure actualFormat) {
        super((kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.f((Object) actualFormat, "actualFormat");
        this.actualFormat = actualFormat;
    }

    public kotlinx.datetime.internal.format.CachedFormatStructure getActualFormat() {
        return this.actualFormat;
    }

    public kotlinx.datetime.format.IncompleteLocalDate getEmptyIntermediateTyped() {
        return kotlinx.datetime.format.LocalDateFormatKt.access$getEmptyIncompleteLocalDate$p();
    }

    public kotlinx.datetime.internal.format.parser.Copyable getEmptyIntermediate() {
        kotlinx.datetime.format.IncompleteLocalDate incompleteLocalDate = this.getEmptyIntermediateTyped();
        return incompleteLocalDate;
    }

    public kotlinx.datetime.format.IncompleteLocalDate intermediateFromValue(kotlinx.datetime.LocalDate value) {
        kotlin.jvm.internal.p.f((Object) value, "value");
        kotlinx.datetime.format.IncompleteLocalDate incompleteLocalDate = new kotlinx.datetime.format.IncompleteLocalDate((Integer) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, 31, (kotlin.jvm.internal.h) null);
        incompleteLocalDate.populateFrom(value);
        return incompleteLocalDate;
    }

    public kotlinx.datetime.internal.format.parser.Copyable intermediateFromValue(Object object) {
        kotlinx.datetime.LocalDate localDate = (kotlinx.datetime.LocalDate) object;
        kotlinx.datetime.format.IncompleteLocalDate incompleteLocalDate = this.intermediateFromValue(localDate);
        return incompleteLocalDate;
    }

    public Object valueFromIntermediate(kotlinx.datetime.internal.format.parser.Copyable copyable) {
        kotlinx.datetime.format.IncompleteLocalDate incompleteLocalDate = (kotlinx.datetime.format.IncompleteLocalDate) copyable;
        kotlinx.datetime.LocalDate localDate = this.valueFromIntermediate(incompleteLocalDate);
        return localDate;
    }

    public kotlinx.datetime.LocalDate valueFromIntermediate(kotlinx.datetime.format.IncompleteLocalDate intermediate) {
        kotlin.jvm.internal.p.f((Object) intermediate, "intermediate");
        return intermediate.toLocalDate();
    }
}
