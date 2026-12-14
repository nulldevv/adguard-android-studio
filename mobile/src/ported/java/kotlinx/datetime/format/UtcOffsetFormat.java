package kotlinx.datetime.format;

/** UtcOffsetFormat.kt */
public final class UtcOffsetFormat extends kotlinx.datetime.format.AbstractDateTimeFormat {
    public static final kotlinx.datetime.format.UtcOffsetFormat$Companion Companion;
    private final kotlinx.datetime.internal.format.CachedFormatStructure actualFormat;

    static {
        kotlinx.datetime.format.UtcOffsetFormat$Companion companion = new kotlinx.datetime.format.UtcOffsetFormat$Companion((kotlin.jvm.internal.h) null);
        Companion = companion;
    }

    public UtcOffsetFormat(kotlinx.datetime.internal.format.CachedFormatStructure actualFormat) {
        super((kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) actualFormat, "actualFormat");
        this.actualFormat = actualFormat;
    }

    public kotlinx.datetime.internal.format.CachedFormatStructure getActualFormat() {
        return this.actualFormat;
    }

    public kotlinx.datetime.format.IncompleteUtcOffset getEmptyIntermediateTyped() {
        return kotlinx.datetime.format.UtcOffsetFormatKt.access$getEmptyIncompleteUtcOffset$p();
    }

    public kotlinx.datetime.internal.format.parser.Copyable getEmptyIntermediate() {
        kotlinx.datetime.format.IncompleteUtcOffset incompleteUtcOffset = this.getEmptyIntermediateTyped();
        return incompleteUtcOffset;
    }

    public kotlinx.datetime.format.IncompleteUtcOffset intermediateFromValue(kotlinx.datetime.UtcOffset value) {
        kotlin.jvm.internal.p.g((Object) value, "value");
        kotlinx.datetime.format.IncompleteUtcOffset incompleteUtcOffset = new kotlinx.datetime.format.IncompleteUtcOffset((Boolean) null, (Integer) null, (Integer) null, (Integer) null, 15, (kotlin.jvm.internal.h) null);
        incompleteUtcOffset.populateFrom(value);
        return incompleteUtcOffset;
    }

    public kotlinx.datetime.internal.format.parser.Copyable intermediateFromValue(Object object) {
        kotlinx.datetime.UtcOffset utcOffset = (kotlinx.datetime.UtcOffset) object;
        kotlinx.datetime.format.IncompleteUtcOffset incompleteUtcOffset = this.intermediateFromValue(utcOffset);
        return incompleteUtcOffset;
    }

    public Object valueFromIntermediate(kotlinx.datetime.internal.format.parser.Copyable copyable) {
        kotlinx.datetime.format.IncompleteUtcOffset incompleteUtcOffset = (kotlinx.datetime.format.IncompleteUtcOffset) copyable;
        kotlinx.datetime.UtcOffset utcOffset = this.valueFromIntermediate(incompleteUtcOffset);
        return utcOffset;
    }

    public kotlinx.datetime.UtcOffset valueFromIntermediate(kotlinx.datetime.format.IncompleteUtcOffset intermediate) {
        kotlin.jvm.internal.p.g((Object) intermediate, "intermediate");
        return intermediate.toUtcOffset();
    }
}
