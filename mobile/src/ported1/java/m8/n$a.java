package m8;

/** overridingUtils.kt */
public final class n$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final K8.g e;

    public n$a(K8.g item) {
        super(1);
        this.e = item;
    }

    public Object invoke(Object object) {
        this.invokeTyped(object);
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped(Object object) {
        K8.g item = this.e;
        kotlin.jvm.internal.p.d(object);
        item.add(object);
    }
}
