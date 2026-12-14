package A8;

/** AbstractTypeConstructor.kt */
public final class g$e$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final A8.g e;

    public g$e$c(A8.g item) {
        super(1);
        this.e = item;
    }

    public final Iterable a(A8.h0 it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        A8.g item = this.e;
        java.util.Collection collection = A8.g.f(item, it, false);
        return collection;
    }

    public Object invoke(Object object) {
        A8.h0 item = (A8.h0) object;
        Iterable iterable = this.a(item);
        return iterable;
    }
}
