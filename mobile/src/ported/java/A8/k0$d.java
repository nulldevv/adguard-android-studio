package A8;

/** TypeParameterUpperBoundEraser.kt */
public final class k0$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final A8.k0 e;

    public k0$d(A8.k0 item) {
        super(1);
        this.e = item;
    }

    public final A8.G a(A8.k0$b item) {
        A8.k0 item2 = this.e;
        J7.g0 item3 = item.b();
        A8.y item4 = item.a();
        return A8.k0.a(item2, item3, item4);
    }

    public Object invoke(Object object) {
        A8.k0$b item = (A8.k0$b) object;
        A8.G item2 = this.a(item);
        return item2;
    }
}
