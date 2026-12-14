package A8;

/** AbstractTypeConstructor.kt */
public final class g$c extends kotlin.jvm.internal.r implements t7.a {
    public final A8.g e;

    public g$c(A8.g item) {
        super(0);
        this.e = item;
    }

    public final A8.g$b a() {
        A8.g item = this.e;
        java.util.Collection collection = item.h();
        return new A8.g$b(collection);
    }

    public Object invoke() {
        A8.g$b item = this.a();
        return item;
    }
}
