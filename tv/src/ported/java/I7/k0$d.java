package I7;

/** TypeParameterUpperBoundEraser.kt */
public final class k0$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final I7.k0 e;

    public k0$d(I7.k0 item) {
        super(1);
        this.e = item;
    }

    public final I7.G a(I7.k0$b item) {
        I7.k0 item2 = this.e;
        R6.g0 item3 = item.b();
        I7.y item4 = item.a();
        return I7.k0.a(item2, item3, item4);
    }

    public Object invoke(Object object) {
        I7.k0$b item = (I7.k0$b) object;
        I7.G item2 = this.a(item);
        return item2;
    }
}
