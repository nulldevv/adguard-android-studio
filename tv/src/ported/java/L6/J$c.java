package L6;

/** ReflectionObjectRenderer.kt */
public final class J$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final L6.J$c e;

    static {
        L6.J$c item = new L6.J$c();
        e = item;
    }

    public J$c() {
        super(1);
    }

    public final CharSequence a(R6.k0 item) {
        L6.J item2 = L6.J.a;
        I7.G item3 = ((R6.j0) item).getType();
        kotlin.jvm.internal.p.e((Object) item3, "getType(...)");
        String text = item2.h(item3);
        return text;
    }

    public Object invoke(Object object) {
        R6.k0 item = (R6.k0) object;
        CharSequence charSequence = this.a(item);
        return charSequence;
    }
}
