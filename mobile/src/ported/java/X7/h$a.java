package X7;

/** RawType.kt */
public final class h$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final X7.h$a e;

    static {
        X7.h$a item = new X7.h$a();
        e = item;
    }

    public h$a() {
        super(1);
    }

    public final CharSequence a(String it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("(raw) ");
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
