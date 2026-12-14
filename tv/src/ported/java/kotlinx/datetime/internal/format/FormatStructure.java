package kotlinx.datetime.internal.format;

/** FormatStructure.kt */
public interface FormatStructure {
    kotlinx.datetime.internal.format.formatter.FormatterStructure formatter();

    kotlinx.datetime.internal.format.parser.ParserStructure parser();
}
