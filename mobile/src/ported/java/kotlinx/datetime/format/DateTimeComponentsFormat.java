package kotlinx.datetime.format;

/** DateTimeComponents.kt */
public final class DateTimeComponentsFormat extends kotlinx.datetime.format.AbstractDateTimeFormat {
    private final kotlinx.datetime.internal.format.CachedFormatStructure actualFormat;

    public DateTimeComponentsFormat(kotlinx.datetime.internal.format.CachedFormatStructure actualFormat) {
        super((kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) actualFormat, "actualFormat");
        this.actualFormat = actualFormat;
    }

    public kotlinx.datetime.internal.format.CachedFormatStructure getActualFormat() {
        return this.actualFormat;
    }

    public kotlinx.datetime.format.DateTimeComponentsContents getEmptyIntermediateTyped() {
        return kotlinx.datetime.format.DateTimeComponentsKt.access$getEmptyDateTimeComponentsContents$p();
    }

    public kotlinx.datetime.internal.format.parser.Copyable getEmptyIntermediate() {
        kotlinx.datetime.format.DateTimeComponentsContents dateTimeComponentsContents = this.getEmptyIntermediateTyped();
        return dateTimeComponentsContents;
    }

    public kotlinx.datetime.format.DateTimeComponentsContents intermediateFromValue(kotlinx.datetime.format.DateTimeComponents value) {
        kotlin.jvm.internal.p.g((Object) value, "value");
        return value.getContents$kotlinx_datetime();
    }

    public kotlinx.datetime.internal.format.parser.Copyable intermediateFromValue(Object object) {
        kotlinx.datetime.format.DateTimeComponents dateTimeComponents = (kotlinx.datetime.format.DateTimeComponents) object;
        kotlinx.datetime.format.DateTimeComponentsContents dateTimeComponentsContents = this.intermediateFromValue(dateTimeComponents);
        return dateTimeComponentsContents;
    }

    public Object valueFromIntermediate(kotlinx.datetime.internal.format.parser.Copyable copyable) {
        kotlinx.datetime.format.DateTimeComponentsContents dateTimeComponentsContents = (kotlinx.datetime.format.DateTimeComponentsContents) copyable;
        kotlinx.datetime.format.DateTimeComponents dateTimeComponents = this.valueFromIntermediate(dateTimeComponentsContents);
        return dateTimeComponents;
    }

    public kotlinx.datetime.format.DateTimeComponents valueFromIntermediate(kotlinx.datetime.format.DateTimeComponentsContents intermediate) {
        kotlin.jvm.internal.p.g((Object) intermediate, "intermediate");
        return new kotlinx.datetime.format.DateTimeComponents(intermediate);
    }
}
