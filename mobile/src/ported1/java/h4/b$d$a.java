package h4;

/** DatabaseAdapterImpl.kt */
public final class b$d$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final h4.b e;

    public b$d$a(h4.b item) {
        super(1);
        this.e = item;
    }

    public final CharSequence a(i4.a it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        h4.b item = this.e;
        String text = h4.b.f0(item, it);
        return text;
    }

    public Object invoke(Object object) {
        i4.a item = (i4.a) object;
        CharSequence charSequence = this.a(item);
        return charSequence;
    }
}
