package kotlinx.datetime.internal.format.parser;

/** ParserOperation.kt */
final class SignParser$consume$1 extends kotlin.jvm.internal.r implements t7.a {
    final char $char;
    final kotlinx.datetime.internal.format.parser.SignParser this$0;

    public SignParser$consume$1(kotlinx.datetime.internal.format.parser.SignParser signParser, char value) {
        super(0);
        this.this$0 = signParser;
        this.$char = value;
    }

    public Object invoke() {
        String text = this.invokeTyped();
        return text;
    }

    public final String invokeTyped() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Expected ");
        kotlinx.datetime.internal.format.parser.SignParser signParser = this.this$0;
        String text = kotlinx.datetime.internal.format.parser.SignParser.access$getWhatThisExpects$p(signParser);
        stringBuilder.append(text);
        stringBuilder.append(" but got ");
        char value = this.$char;
        stringBuilder.append(value);
        return stringBuilder.toString();
    }
}
