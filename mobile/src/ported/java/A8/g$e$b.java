package A8;

/** AbstractTypeConstructor.kt */
public final class g$e$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final A8.g e;

    public g$e$b(A8.g item) {
        super(1);
        this.e = item;
    }

    public final void a(A8.G it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        A8.g item = this.e;
        item.t(it);
    }

    public Object invoke(Object object) {
        A8.G item = (A8.G) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
