package U6;

/** AbstractTypeAliasDescriptor.kt */
public final class d$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final U6.d e;

    public d$a(U6.d item) {
        super(1);
        this.e = item;
    }

    public final I7.O a(J7.g item) {
        U6.d item2 = this.e;
        R6.h item3 = item.f((R6.m) item2);
        if (item3 == null) {
            return null;
        }
        I7.O item4 = item3.r();
        return item4;
    }

    public Object invoke(Object object) {
        J7.g item = (J7.g) object;
        I7.O item2 = this.a(item);
        return item2;
    }
}
