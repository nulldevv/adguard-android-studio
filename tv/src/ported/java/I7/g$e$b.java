package I7;

/** AbstractTypeConstructor.kt */
public final class g$e$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final I7.g e;

    public g$e$b(I7.g item) {
        super(1);
        this.e = item;
    }

    public final void a(I7.G it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        I7.g item = this.e;
        item.t(it);
    }

    public Object invoke(Object object) {
        I7.G item = (I7.G) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
