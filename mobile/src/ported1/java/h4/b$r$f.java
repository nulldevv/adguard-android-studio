package h4;

/** DatabaseAdapterImpl.kt */
public final class b$r$f extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final h4.b$r$f e;

    static {
        h4.b$r$f item = new h4.b$r$f();
        e = item;
    }

    public b$r$f() {
        super(1);
    }

    public final CharSequence a(String it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        return "?";
    }

    public Object invoke(Object object) {
        String text = (String) object;
        CharSequence charSequence = this.a(text);
        return charSequence;
    }
}
