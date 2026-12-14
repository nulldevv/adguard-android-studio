package kotlinx.datetime.internal.format.parser;

/** ParserOperation.kt */
final class NumberSpanParserOperation$consume$3 extends kotlin.jvm.internal.r implements t7.a {
    final kotlinx.datetime.internal.format.parser.NumberConsumptionError $error;
    final int $i;
    final String $numberString;
    final kotlinx.datetime.internal.format.parser.NumberSpanParserOperation this$0;

    public NumberSpanParserOperation$consume$3(String text, kotlinx.datetime.internal.format.parser.NumberSpanParserOperation numberSpanParserOperation, int value, kotlinx.datetime.internal.format.parser.NumberConsumptionError numberConsumptionError) {
        super(0);
        this.$numberString = text;
        this.this$0 = numberSpanParserOperation;
        this.$i = value;
        this.$error = numberConsumptionError;
    }

    public Object invoke() {
        String text = this.invokeTyped();
        return text;
    }

    public final String invokeTyped() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Can not interpret the string \'");
        String text = this.$numberString;
        stringBuilder.append(text);
        stringBuilder.append("\' as ");
        kotlinx.datetime.internal.format.parser.NumberSpanParserOperation numberSpanParserOperation = this.this$0;
        java.util.List list = numberSpanParserOperation.getConsumers();
        int value = this.$i;
        Object object = list.get(value);
        kotlinx.datetime.internal.format.parser.NumberConsumer numberConsumer = (kotlinx.datetime.internal.format.parser.NumberConsumer) object;
        String text2 = numberConsumer.getWhatThisExpects();
        stringBuilder.append(text2);
        stringBuilder.append(": ");
        kotlinx.datetime.internal.format.parser.NumberConsumptionError numberConsumptionError = this.$error;
        String text3 = numberConsumptionError.errorMessage();
        stringBuilder.append(text3);
        return stringBuilder.toString();
    }
}
