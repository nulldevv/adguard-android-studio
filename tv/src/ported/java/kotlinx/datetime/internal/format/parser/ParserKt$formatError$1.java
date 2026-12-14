package kotlinx.datetime.internal.format.parser;

/** Parser.kt */
final class ParserKt$formatError$1 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final kotlinx.datetime.internal.format.parser.ParserKt$formatError$1 INSTANCE;

    static {
        kotlinx.datetime.internal.format.parser.ParserKt$formatError$1 item = new kotlinx.datetime.internal.format.parser.ParserKt$formatError$1();
        INSTANCE = item;
    }

    public ParserKt$formatError$1() {
        super(1);
    }

    public final CharSequence invoke(kotlinx.datetime.internal.format.parser.ParseError it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("position ");
        int value = it.getPosition();
        stringBuilder.append(value);
        stringBuilder.append(": \'");
        B6.a item = it.getMessage();
        Object object = item.invoke();
        String text = (String) object;
        stringBuilder.append(text);
        stringBuilder.append((char) 39);
        String text2 = stringBuilder.toString();
        return text2;
    }

    public Object invoke(Object object) {
        kotlinx.datetime.internal.format.parser.ParseError parseError = (kotlinx.datetime.internal.format.parser.ParseError) object;
        CharSequence charSequence = this.invoke(parseError);
        return charSequence;
    }
}
