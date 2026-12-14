package I7;

/** AbstractTypeConstructor.kt */
public final class g$c extends kotlin.jvm.internal.r implements B6.a {
    public final I7.g e;

    public g$c(I7.g item) {
        super(0);
        this.e = item;
    }

    public final I7.g$b a() {
        I7.g item = this.e;
        java.util.Collection collection = item.h();
        return new I7.g$b(collection);
    }

    public Object invoke() {
        I7.g$b item = this.a();
        return item;
    }
}
