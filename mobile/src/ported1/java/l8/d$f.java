package l8;

/** DescriptorRendererImpl.kt */
public final class d$f extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final l8.d e;

    public d$f(l8.d item) {
        super(1);
        this.e = item;
    }

    public final CharSequence a(A8.G item) {
        l8.d item2 = this.e;
        kotlin.jvm.internal.p.d((Object) item);
        String text = item2.w(item);
        return text;
    }

    public Object invoke(Object object) {
        A8.G item = (A8.G) object;
        CharSequence charSequence = this.a(item);
        return charSequence;
    }
}
