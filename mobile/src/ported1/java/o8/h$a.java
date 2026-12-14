package o8;

/** ConstantValueFactory.kt */
public final class h$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final G7.i e;

    public h$a(G7.i item) {
        super(1);
        this.e = item;
    }

    public final A8.G a(J7.H it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        G7.h item = it.o();
        G7.i item2 = this.e;
        A8.O item3 = item.O(item2);
        kotlin.jvm.internal.p.f((Object) item3, "getPrimitiveArrayKotlinType(...)");
        return item3;
    }

    public Object invoke(Object object) {
        J7.H item = (J7.H) object;
        A8.G item2 = this.a(item);
        return item2;
    }
}
