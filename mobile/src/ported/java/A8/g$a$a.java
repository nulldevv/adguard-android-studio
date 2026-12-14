package A8;

/** AbstractTypeConstructor.kt */
public final class g$a$a extends kotlin.jvm.internal.r implements t7.a {
    public final A8.g$a e;
    public final A8.g i;

    public g$a$a(A8.g$a item, A8.g item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        A8.g$a item = this.e;
        B8.g item2 = A8.g$a.c(item);
        A8.g item3 = this.i;
        java.util.List list = item3.m();
        return B8.h.b(item2, (Iterable) list);
    }
}
