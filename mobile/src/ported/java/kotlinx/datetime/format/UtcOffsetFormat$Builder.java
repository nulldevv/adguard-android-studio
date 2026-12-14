package kotlinx.datetime.format;

/** UtcOffsetFormat.kt */
final class UtcOffsetFormat$Builder implements kotlinx.datetime.format.AbstractDateTimeFormatBuilder, kotlinx.datetime.format.AbstractWithOffsetBuilder {
    private final kotlinx.datetime.internal.format.AppendableFormatStructure actualBuilder;

    public UtcOffsetFormat$Builder(kotlinx.datetime.internal.format.AppendableFormatStructure actualBuilder) {
        kotlin.jvm.internal.p.g((Object) actualBuilder, "actualBuilder");
        this.actualBuilder = actualBuilder;
    }

    public void addFormatStructureForOffset(kotlinx.datetime.internal.format.FormatStructure structure) {
        kotlin.jvm.internal.p.g((Object) structure, "structure");
        kotlinx.datetime.internal.format.AppendableFormatStructure appendableFormatStructure = this.getActualBuilder();
        appendableFormatStructure.add(structure);
    }

    public void appendAlternativeParsingImpl(kotlin.jvm.functions.Function1[] array, kotlin.jvm.functions.Function1 function1) {
        kotlinx.datetime.format.AbstractDateTimeFormatBuilder$DefaultImpls.appendAlternativeParsingImpl((kotlinx.datetime.format.AbstractDateTimeFormatBuilder) this, array, function1);
    }

    public void appendOptionalImpl(String text, kotlin.jvm.functions.Function1 function1) {
        kotlinx.datetime.format.AbstractDateTimeFormatBuilder$DefaultImpls.appendOptionalImpl((kotlinx.datetime.format.AbstractDateTimeFormatBuilder) this, text, function1);
    }

    public kotlinx.datetime.internal.format.CachedFormatStructure build() {
        return kotlinx.datetime.format.AbstractDateTimeFormatBuilder$DefaultImpls.build((kotlinx.datetime.format.AbstractDateTimeFormatBuilder) this);
    }

    public void chars(String text) {
        kotlinx.datetime.format.AbstractDateTimeFormatBuilder$DefaultImpls.chars((kotlinx.datetime.format.AbstractDateTimeFormatBuilder) this, text);
    }

    public kotlinx.datetime.format.AbstractDateTimeFormatBuilder createEmpty() {
        kotlinx.datetime.format.UtcOffsetFormat$Builder builder = this.createEmptyTyped();
        return builder;
    }

    public kotlinx.datetime.format.UtcOffsetFormat$Builder createEmptyTyped() {
        kotlinx.datetime.internal.format.AppendableFormatStructure appendableFormatStructure = new kotlinx.datetime.internal.format.AppendableFormatStructure();
        return new kotlinx.datetime.format.UtcOffsetFormat$Builder(appendableFormatStructure);
    }

    public kotlinx.datetime.internal.format.AppendableFormatStructure getActualBuilder() {
        return this.actualBuilder;
    }

    public void offset(kotlinx.datetime.format.DateTimeFormat dateTimeFormat) {
        kotlinx.datetime.format.AbstractWithOffsetBuilder$DefaultImpls.offset((kotlinx.datetime.format.AbstractWithOffsetBuilder) this, dateTimeFormat);
    }

    public void offsetHours(kotlinx.datetime.format.Padding padding) {
        kotlinx.datetime.format.AbstractWithOffsetBuilder$DefaultImpls.offsetHours((kotlinx.datetime.format.AbstractWithOffsetBuilder) this, padding);
    }

    public void offsetMinutesOfHour(kotlinx.datetime.format.Padding padding) {
        kotlinx.datetime.format.AbstractWithOffsetBuilder$DefaultImpls.offsetMinutesOfHour((kotlinx.datetime.format.AbstractWithOffsetBuilder) this, padding);
    }

    public void offsetSecondsOfMinute(kotlinx.datetime.format.Padding padding) {
        kotlinx.datetime.format.AbstractWithOffsetBuilder$DefaultImpls.offsetSecondsOfMinute((kotlinx.datetime.format.AbstractWithOffsetBuilder) this, padding);
    }
}
