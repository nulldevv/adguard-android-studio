package o8;

/** IntegerLiteralTypeConstructor.kt */
public final class n$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final o8.n$c e;

    static {
        o8.n$c item = new o8.n$c();
        e = item;
    }

    public n$c() {
        super(1);
    }

    public final CharSequence a(A8.G it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        String text = it.toString();
        return text;
    }

    public Object invoke(Object object) {
        A8.G item = (A8.G) object;
        CharSequence charSequence = this.a(item);
        return charSequence;
    }
}
