package w7;

/** IntegerLiteralTypeConstructor.kt */
public final class n$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final w7.n$c e;

    static {
        w7.n$c item = new w7.n$c();
        e = item;
    }

    public n$c() {
        super(1);
    }

    public final CharSequence a(I7.G it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        String text = it.toString();
        return text;
    }

    public Object invoke(Object object) {
        I7.G item = (I7.G) object;
        CharSequence charSequence = this.a(item);
        return charSequence;
    }
}
