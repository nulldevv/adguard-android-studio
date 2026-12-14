package I7;

/** AbstractTypeConstructor.kt */
public final class g$a$a extends kotlin.jvm.internal.r implements B6.a {
    public final I7.g$a e;
    public final I7.g i;

    public g$a$a(I7.g$a item, I7.g item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        I7.g$a item = this.e;
        J7.g item2 = I7.g$a.c(item);
        I7.g item3 = this.i;
        java.util.List list = item3.m();
        return J7.h.b(item2, (Iterable) list);
    }
}
