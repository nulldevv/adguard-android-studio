package a7;

/** ErasedOverridabilityCondition.kt */
public final class l$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final a7.l$b e;

    static {
        a7.l$b item = new a7.l$b();
        e = item;
    }

    public l$b() {
        super(1);
    }

    public final I7.G a(R6.k0 item) {
        return ((R6.j0) item).getType();
    }

    public Object invoke(Object object) {
        R6.k0 item = (R6.k0) object;
        I7.G item2 = this.a(item);
        return item2;
    }
}
