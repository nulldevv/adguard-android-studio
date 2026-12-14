package u7;

/** overridingUtils.kt */
public final class n$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final S7.g e;

    public n$a(S7.g item) {
        super(1);
        this.e = item;
    }

    public Object invoke(Object object) {
        this.invokeTyped(object);
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped(Object object) {
        S7.g item = this.e;
        kotlin.jvm.internal.p.c(object);
        item.add(object);
    }
}
