package t7;

/** DescriptorRendererImpl.kt */
public final class d$f extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final t7.d e;

    public d$f(t7.d item) {
        super(1);
        this.e = item;
    }

    public final CharSequence a(I7.G item) {
        t7.d item2 = this.e;
        kotlin.jvm.internal.p.c((Object) item);
        String text = item2.w(item);
        return text;
    }

    public Object invoke(Object object) {
        I7.G item = (I7.G) object;
        CharSequence charSequence = this.a(item);
        return charSequence;
    }
}
