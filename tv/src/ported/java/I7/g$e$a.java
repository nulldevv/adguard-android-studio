package I7;

/** AbstractTypeConstructor.kt */
public final class g$e$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final I7.g e;

    public g$e$a(I7.g item) {
        super(1);
        this.e = item;
    }

    public final Iterable a(I7.h0 it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        I7.g item = this.e;
        java.util.Collection collection = I7.g.f(item, it, true);
        return collection;
    }

    public Object invoke(Object object) {
        I7.h0 item = (I7.h0) object;
        Iterable iterable = this.a(item);
        return iterable;
    }
}
