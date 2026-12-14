package D7;

/** ReflectionObjectRenderer.kt */
public final class J$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final D7.J$b e;

    static {
        D7.J$b item = new D7.J$b();
        e = item;
    }

    public J$b() {
        super(1);
    }

    public final CharSequence a(J7.k0 item) {
        D7.J item2 = D7.J.a;
        A8.G item3 = ((J7.j0) item).getType();
        kotlin.jvm.internal.p.f((Object) item3, "getType(...)");
        String text = item2.h(item3);
        return text;
    }

    public Object invoke(Object object) {
        J7.k0 item = (J7.k0) object;
        CharSequence charSequence = this.a(item);
        return charSequence;
    }
}
