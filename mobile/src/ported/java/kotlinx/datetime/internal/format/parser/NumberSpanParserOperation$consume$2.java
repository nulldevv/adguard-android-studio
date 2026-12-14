package kotlinx.datetime.internal.format.parser;

/** ParserOperation.kt */
final class NumberSpanParserOperation$consume$2 extends kotlin.jvm.internal.r implements t7.a {
    final kotlin.jvm.internal.E $digitsInRow;
    final kotlinx.datetime.internal.format.parser.NumberSpanParserOperation this$0;

    public NumberSpanParserOperation$consume$2(kotlin.jvm.internal.E item, kotlinx.datetime.internal.format.parser.NumberSpanParserOperation numberSpanParserOperation) {
        super(0);
        this.$digitsInRow = item;
        this.this$0 = numberSpanParserOperation;
    }

    public Object invoke() {
        String text = this.invokeTyped();
        return text;
    }

    public final String invokeTyped() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Only found ");
        kotlin.jvm.internal.E item = this.$digitsInRow;
        int value = item.e;
        stringBuilder.append(value);
        stringBuilder.append(" digits in a row, but need to parse ");
        kotlinx.datetime.internal.format.parser.NumberSpanParserOperation numberSpanParserOperation = this.this$0;
        String text = kotlinx.datetime.internal.format.parser.NumberSpanParserOperation.access$getWhatThisExpects(numberSpanParserOperation);
        stringBuilder.append(text);
        return stringBuilder.toString();
    }
}
