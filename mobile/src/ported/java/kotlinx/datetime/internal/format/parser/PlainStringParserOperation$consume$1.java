package kotlinx.datetime.internal.format.parser;

/** ParserOperation.kt */
final class PlainStringParserOperation$consume$1 extends kotlin.jvm.internal.r implements t7.a {
    final kotlinx.datetime.internal.format.parser.PlainStringParserOperation this$0;

    public PlainStringParserOperation$consume$1(kotlinx.datetime.internal.format.parser.PlainStringParserOperation plainStringParserOperation) {
        super(0);
        this.this$0 = plainStringParserOperation;
    }

    public Object invoke() {
        String text = this.invokeTyped();
        return text;
    }

    public final String invokeTyped() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Unexpected end of input: yet to parse \'");
        kotlinx.datetime.internal.format.parser.PlainStringParserOperation plainStringParserOperation = this.this$0;
        String text = plainStringParserOperation.getString();
        stringBuilder.append(text);
        stringBuilder.append((char) 39);
        return stringBuilder.toString();
    }
}
