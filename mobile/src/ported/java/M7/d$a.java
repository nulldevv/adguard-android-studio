package M7;

/** AbstractTypeAliasDescriptor.kt */
public final class d$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final M7.d e;

    public d$a(M7.d item) {
        super(1);
        this.e = item;
    }

    public final A8.O a(B8.g item) {
        M7.d item2 = this.e;
        J7.h item3 = item.f((J7.m) item2);
        if (item3 == null) {
            return null;
        }
        A8.O item4 = item3.r();
        return item4;
    }

    public Object invoke(Object object) {
        B8.g item = (B8.g) object;
        A8.O item2 = this.a(item);
        return item2;
    }
}
