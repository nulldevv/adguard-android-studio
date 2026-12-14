package N8;

/** Indent.kt */
public final class q$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;

    public q$b(String text) {
        super(1);
        this.e = text;
    }

    public final String a(String line) {
        kotlin.jvm.internal.p.g((Object) line, "line");
        StringBuilder stringBuilder = new StringBuilder();
        String text = this.e;
        stringBuilder.append(text);
        stringBuilder.append(line);
        return stringBuilder.toString();
    }

    public Object invoke(Object object) {
        String text = (String) object;
        String text2 = this.a(text);
        return text2;
    }
}
