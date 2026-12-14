package kotlinx.datetime.internal.format.parser;

/** Parser.kt */
final class Parser$ParserState {
    private final int inputPosition;
    private final Object output;
    private final kotlinx.datetime.internal.format.parser.ParserStructure parserStructure;

    public Parser$ParserState(Object object, kotlinx.datetime.internal.format.parser.ParserStructure parserStructure, int value) {
        kotlin.jvm.internal.p.g((Object) parserStructure, "parserStructure");
        this.output = object;
        this.parserStructure = parserStructure;
        this.inputPosition = value;
    }

    public final int getInputPosition() {
        return this.inputPosition;
    }

    public final Object getOutput() {
        return this.output;
    }

    public final kotlinx.datetime.internal.format.parser.ParserStructure getParserStructure() {
        return this.parserStructure;
    }
}
