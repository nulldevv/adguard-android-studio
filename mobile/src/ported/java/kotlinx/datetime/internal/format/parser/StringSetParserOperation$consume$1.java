package kotlinx.datetime.internal.format.parser;

/** ParserOperation.kt */
final class StringSetParserOperation$consume$1 extends kotlin.jvm.internal.r implements t7.a {
    final kotlin.jvm.internal.E $index;
    final CharSequence $input;
    final int $startIndex;
    final kotlinx.datetime.internal.format.parser.StringSetParserOperation this$0;

    public StringSetParserOperation$consume$1(kotlinx.datetime.internal.format.parser.StringSetParserOperation stringSetParserOperation, CharSequence charSequence, int value, kotlin.jvm.internal.E item) {
        super(0);
        this.this$0 = stringSetParserOperation;
        this.$input = charSequence;
        this.$startIndex = value;
        this.$index = item;
    }

    public Object invoke() {
        String text = this.invokeTyped();
        return text;
    }

    public final String invokeTyped() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Expected ");
        kotlinx.datetime.internal.format.parser.StringSetParserOperation stringSetParserOperation = this.this$0;
        String text = kotlinx.datetime.internal.format.parser.StringSetParserOperation.access$getWhatThisExpects$p(stringSetParserOperation);
        stringBuilder.append(text);
        stringBuilder.append(" but got ");
        CharSequence charSequence = this.$input;
        int value = this.$startIndex;
        kotlin.jvm.internal.E item = this.$index;
        int value2 = item.e;
        CharSequence charSequence2 = charSequence.subSequence(value, value2);
        String text2 = charSequence2.toString();
        stringBuilder.append(text2);
        return stringBuilder.toString();
    }
}
