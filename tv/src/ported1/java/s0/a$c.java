package s0;

/** Adaptation_N89.kt */
public final class a$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final s0.a$c e;

    static {
        s0.a$c item = new s0.a$c();
        e = item;
    }

    public a$c() {
        super(1);
    }

    public final CharSequence a(String it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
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
