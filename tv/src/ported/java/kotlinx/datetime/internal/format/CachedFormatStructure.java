package kotlinx.datetime.internal.format;

/** FormatStructure.kt */
public final class CachedFormatStructure extends kotlinx.datetime.internal.format.ConcatenatedFormatStructure {
    private final kotlinx.datetime.internal.format.formatter.FormatterStructure cachedFormatter;
    private final kotlinx.datetime.internal.format.parser.ParserStructure cachedParser;

    public CachedFormatStructure(java.util.List formats) {
        super(formats);
        kotlin.jvm.internal.p.f((Object) formats, "formats");
        kotlinx.datetime.internal.format.formatter.FormatterStructure formatterStructure = super.formatter();
        this.cachedFormatter = formatterStructure;
        kotlinx.datetime.internal.format.parser.ParserStructure parserStructure = super.parser();
        this.cachedParser = parserStructure;
    }

    public kotlinx.datetime.internal.format.formatter.FormatterStructure formatter() {
        return this.cachedFormatter;
    }

    public kotlinx.datetime.internal.format.parser.ParserStructure parser() {
        return this.cachedParser;
    }
}
