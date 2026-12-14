package kotlinx.datetime.internal.format;

/** FieldFormatDirective.kt */
public interface FieldFormatDirective {
    kotlinx.datetime.internal.format.formatter.FormatterStructure formatter();

    String getBuilderRepresentation();

    kotlinx.datetime.internal.format.FieldSpec getField();

    kotlinx.datetime.internal.format.parser.ParserStructure parser();
}
