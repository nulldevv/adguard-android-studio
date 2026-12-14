package kotlinx.datetime.format;

/** LocalTimeFormat.kt */
final class LocalTimeFormat$Builder implements kotlinx.datetime.format.AbstractDateTimeFormatBuilder, kotlinx.datetime.format.AbstractWithTimeBuilder {
    private final kotlinx.datetime.internal.format.AppendableFormatStructure actualBuilder;

    public LocalTimeFormat$Builder(kotlinx.datetime.internal.format.AppendableFormatStructure actualBuilder) {
        kotlin.jvm.internal.p.g((Object) actualBuilder, "actualBuilder");
        this.actualBuilder = actualBuilder;
    }

    public void addFormatStructureForTime(kotlinx.datetime.internal.format.FormatStructure structure) {
        kotlin.jvm.internal.p.g((Object) structure, "structure");
        kotlinx.datetime.internal.format.AppendableFormatStructure appendableFormatStructure = this.getActualBuilder();
        appendableFormatStructure.add(structure);
    }

    public void amPmHour(kotlinx.datetime.format.Padding padding) {
        kotlinx.datetime.format.AbstractWithTimeBuilder$DefaultImpls.amPmHour((kotlinx.datetime.format.AbstractWithTimeBuilder) this, padding);
    }

    public void amPmMarker(String text, String text2) {
        kotlinx.datetime.format.AbstractWithTimeBuilder$DefaultImpls.amPmMarker((kotlinx.datetime.format.AbstractWithTimeBuilder) this, text, text2);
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
        kotlinx.datetime.format.LocalTimeFormat$Builder builder = this.createEmptyTyped();
        return builder;
    }

    public kotlinx.datetime.format.LocalTimeFormat$Builder createEmptyTyped() {
        kotlinx.datetime.internal.format.AppendableFormatStructure appendableFormatStructure = new kotlinx.datetime.internal.format.AppendableFormatStructure();
        return new kotlinx.datetime.format.LocalTimeFormat$Builder(appendableFormatStructure);
    }

    public kotlinx.datetime.internal.format.AppendableFormatStructure getActualBuilder() {
        return this.actualBuilder;
    }

    public void hour(kotlinx.datetime.format.Padding padding) {
        kotlinx.datetime.format.AbstractWithTimeBuilder$DefaultImpls.hour((kotlinx.datetime.format.AbstractWithTimeBuilder) this, padding);
    }

    public void minute(kotlinx.datetime.format.Padding padding) {
        kotlinx.datetime.format.AbstractWithTimeBuilder$DefaultImpls.minute((kotlinx.datetime.format.AbstractWithTimeBuilder) this, padding);
    }

    public void second(kotlinx.datetime.format.Padding padding) {
        kotlinx.datetime.format.AbstractWithTimeBuilder$DefaultImpls.second((kotlinx.datetime.format.AbstractWithTimeBuilder) this, padding);
    }

    public void secondFraction(int value) {
        kotlinx.datetime.format.AbstractWithTimeBuilder$DefaultImpls.secondFraction((kotlinx.datetime.format.AbstractWithTimeBuilder) this, value);
    }

    public void secondFraction(int value, int value2) {
        kotlinx.datetime.format.AbstractWithTimeBuilder$DefaultImpls.secondFraction((kotlinx.datetime.format.AbstractWithTimeBuilder) this, value, value2);
    }

    public void time(kotlinx.datetime.format.DateTimeFormat dateTimeFormat) {
        kotlinx.datetime.format.AbstractWithTimeBuilder$DefaultImpls.time((kotlinx.datetime.format.AbstractWithTimeBuilder) this, dateTimeFormat);
    }
}
