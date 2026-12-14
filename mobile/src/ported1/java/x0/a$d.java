package x0;

/** Adaptation_N89.kt */
public final class a$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final x0.a$d e;

    static {
        x0.a$d item = new x0.a$d();
        e = item;
    }

    public a$d() {
        super(1);
    }

    public final CharSequence a(String it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(it);
        stringBuilder.append(" < 0");
        String text = stringBuilder.toString();
        return text;
    }

    public Object invoke(Object object) {
        String text = (String) object;
        CharSequence charSequence = this.a(text);
        return charSequence;
    }
}
