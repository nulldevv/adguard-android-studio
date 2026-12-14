package kotlinx.datetime.internal.format.parser;

/** ParserOperation.kt */
final class NumberSpanParserOperation$consume$1 extends kotlin.jvm.internal.r implements B6.a {
    final kotlinx.datetime.internal.format.parser.NumberSpanParserOperation this$0;

    public NumberSpanParserOperation$consume$1(kotlinx.datetime.internal.format.parser.NumberSpanParserOperation numberSpanParserOperation) {
        super(0);
        this.this$0 = numberSpanParserOperation;
    }

    public Object invoke() {
        String text = this.invokeTyped();
        return text;
    }

    public final String invokeTyped() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Unexpected end of input: yet to parse ");
        kotlinx.datetime.internal.format.parser.NumberSpanParserOperation numberSpanParserOperation = this.this$0;
        String text = kotlinx.datetime.internal.format.parser.NumberSpanParserOperation.access$getWhatThisExpects(numberSpanParserOperation);
        stringBuilder.append(text);
        return stringBuilder.toString();
    }
}
