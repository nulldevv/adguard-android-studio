package kotlinx.datetime.format;

/** LocalTimeFormat.kt */
public final class LocalTimeFormat extends kotlinx.datetime.format.AbstractDateTimeFormat {
    public static final kotlinx.datetime.format.LocalTimeFormat$Companion Companion;
    private final kotlinx.datetime.internal.format.CachedFormatStructure actualFormat;

    static {
        kotlinx.datetime.format.LocalTimeFormat$Companion companion = new kotlinx.datetime.format.LocalTimeFormat$Companion((kotlin.jvm.internal.h) null);
        Companion = companion;
    }

    public LocalTimeFormat(kotlinx.datetime.internal.format.CachedFormatStructure actualFormat) {
        super((kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) actualFormat, "actualFormat");
        this.actualFormat = actualFormat;
    }

    public kotlinx.datetime.internal.format.CachedFormatStructure getActualFormat() {
        return this.actualFormat;
    }

    public kotlinx.datetime.format.IncompleteLocalTime getEmptyIntermediateTyped() {
        return kotlinx.datetime.format.LocalTimeFormatKt.access$getEmptyIncompleteLocalTime$p();
    }

    public kotlinx.datetime.internal.format.parser.Copyable getEmptyIntermediate() {
        kotlinx.datetime.format.IncompleteLocalTime incompleteLocalTime = this.getEmptyIntermediateTyped();
        return incompleteLocalTime;
    }

    public kotlinx.datetime.format.IncompleteLocalTime intermediateFromValue(kotlinx.datetime.LocalTime value) {
        kotlin.jvm.internal.p.g((Object) value, "value");
        kotlinx.datetime.format.IncompleteLocalTime incompleteLocalTime = new kotlinx.datetime.format.IncompleteLocalTime((Integer) null, (Integer) null, (kotlinx.datetime.format.AmPmMarker) null, (Integer) null, (Integer) null, (Integer) null, 63, (kotlin.jvm.internal.h) null);
        incompleteLocalTime.populateFrom(value);
        return incompleteLocalTime;
    }

    public kotlinx.datetime.internal.format.parser.Copyable intermediateFromValue(Object object) {
        kotlinx.datetime.LocalTime localTime = (kotlinx.datetime.LocalTime) object;
        kotlinx.datetime.format.IncompleteLocalTime incompleteLocalTime = this.intermediateFromValue(localTime);
        return incompleteLocalTime;
    }

    public Object valueFromIntermediate(kotlinx.datetime.internal.format.parser.Copyable copyable) {
        kotlinx.datetime.format.IncompleteLocalTime incompleteLocalTime = (kotlinx.datetime.format.IncompleteLocalTime) copyable;
        kotlinx.datetime.LocalTime localTime = this.valueFromIntermediate(incompleteLocalTime);
        return localTime;
    }

    public kotlinx.datetime.LocalTime valueFromIntermediate(kotlinx.datetime.format.IncompleteLocalTime intermediate) {
        kotlin.jvm.internal.p.g((Object) intermediate, "intermediate");
        return intermediate.toLocalTime();
    }
}
