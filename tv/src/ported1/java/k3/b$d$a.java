package k3;

/** DatabaseAdapterImpl.kt */
public final class b$d$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final k3.b e;

    public b$d$a(k3.b item) {
        super(1);
        this.e = item;
    }

    public final CharSequence a(l3.a it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        k3.b item = this.e;
        String text = k3.b.W(item, it);
        return text;
    }

    public Object invoke(Object object) {
        l3.a item = (l3.a) object;
        CharSequence charSequence = this.a(item);
        return charSequence;
    }
}
