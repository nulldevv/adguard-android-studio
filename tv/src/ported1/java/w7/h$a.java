package w7;

/** ConstantValueFactory.kt */
public final class h$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final O6.i e;

    public h$a(O6.i item) {
        super(1);
        this.e = item;
    }

    public final I7.G a(R6.H it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        O6.h item = it.n();
        O6.i item2 = this.e;
        I7.O item3 = item.O(item2);
        kotlin.jvm.internal.p.e((Object) item3, "getPrimitiveArrayKotlinType(...)");
        return item3;
    }

    public Object invoke(Object object) {
        R6.H item = (R6.H) object;
        I7.G item2 = this.a(item);
        return item2;
    }
}
