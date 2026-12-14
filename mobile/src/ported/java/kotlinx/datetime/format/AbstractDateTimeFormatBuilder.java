package kotlinx.datetime.format;

/** DateTimeFormatBuilder.kt */
public interface AbstractDateTimeFormatBuilder extends kotlinx.datetime.format.DateTimeFormatBuilder {
    void appendAlternativeParsingImpl(kotlin.jvm.functions.Function1[] array, kotlin.jvm.functions.Function1 function1);

    void appendOptionalImpl(String text, kotlin.jvm.functions.Function1 function1);

    kotlinx.datetime.internal.format.CachedFormatStructure build();

    void chars(String text);

    kotlinx.datetime.format.AbstractDateTimeFormatBuilder createEmpty();

    kotlinx.datetime.internal.format.AppendableFormatStructure getActualBuilder();
}
