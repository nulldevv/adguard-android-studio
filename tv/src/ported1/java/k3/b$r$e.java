package k3;

/** DatabaseAdapterImpl.kt */
public final class b$r$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final k3.b$r$e e;

    static {
        k3.b$r$e item = new k3.b$r$e();
        e = item;
    }

    public b$r$e() {
        super(1);
    }

    public final CharSequence a(String it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(it);
        stringBuilder.append(" = excluded.");
        stringBuilder.append(it);
        String text = stringBuilder.toString();
        return text;
    }

    public Object invoke(Object object) {
        String text = (String) object;
        CharSequence charSequence = this.a(text);
        return charSequence;
    }
}
