package kotlinx.datetime.internal.format.parser;

/** ParserOperation.kt */
final class PlainStringParserOperation$consume$2 extends kotlin.jvm.internal.r implements B6.a {
    final int $i;
    final CharSequence $input;
    final int $startIndex;
    final kotlinx.datetime.internal.format.parser.PlainStringParserOperation this$0;

    public PlainStringParserOperation$consume$2(kotlinx.datetime.internal.format.parser.PlainStringParserOperation plainStringParserOperation, CharSequence charSequence, int value, int value2) {
        super(0);
        this.this$0 = plainStringParserOperation;
        this.$input = charSequence;
        this.$startIndex = value;
        this.$i = value2;
    }

    public Object invoke() {
        String text = this.invokeTyped();
        return text;
    }

    public final String invokeTyped() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Expected ");
        kotlinx.datetime.internal.format.parser.PlainStringParserOperation plainStringParserOperation = this.this$0;
        String text = plainStringParserOperation.getString();
        stringBuilder.append(text);
        stringBuilder.append(" but got ");
        CharSequence charSequence = this.$input;
        int value = this.$startIndex;
        int value2 = this.$i;
        int value3 = (value2 + value);
        int value4 = (value3 + 1);
        CharSequence charSequence2 = charSequence.subSequence(value, value4);
        String text2 = charSequence2.toString();
        stringBuilder.append(text2);
        return stringBuilder.toString();
    }
}
