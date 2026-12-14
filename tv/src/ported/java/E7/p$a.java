package E7;

/** DeserializedPackageFragmentImpl.kt */
public final class p$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final E7.p e;

    public p$a(E7.p item) {
        super(1);
        this.e = item;
    }

    public final R6.b0 a(q7.b it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        E7.p item = this.e;
        G7.f item2 = E7.p.J0(item);
        if (item2 == null) {
            R6.b0 item3 = R6.b0.a;
            kotlin.jvm.internal.p.e((Object) item3, "NO_SOURCE");
            return item3;
        }
        return item2;
    }

    public Object invoke(Object object) {
        q7.b item = (q7.b) object;
        R6.b0 item2 = this.a(item);
        return item2;
    }
}
