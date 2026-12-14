package v2;

/** CoreWebViewClient.kt */
public final class g$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final java.util.function.BiConsumer e;

    public g$b(java.util.function.BiConsumer biConsumer) {
        super(1);
        this.e = biConsumer;
    }

    public final void a(v2.p$g it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        java.util.function.BiConsumer biConsumer = this.e;
        if (biConsumer == null) {
            return;
        }
        String text = it.b();
        String text2 = it.c();
        biConsumer.accept((Object) text, (Object) text2);
    }

    public Object invoke(Object object) {
        v2.p$g item = (v2.p$g) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
