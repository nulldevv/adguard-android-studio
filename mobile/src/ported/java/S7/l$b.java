package S7;

/** ErasedOverridabilityCondition.kt */
public final class l$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final S7.l$b e;

    static {
        S7.l$b item = new S7.l$b();
        e = item;
    }

    public l$b() {
        super(1);
    }

    public final A8.G a(J7.k0 item) {
        return ((J7.j0) item).getType();
    }

    public Object invoke(Object object) {
        J7.k0 item = (J7.k0) object;
        A8.G item2 = this.a(item);
        return item2;
    }
}
