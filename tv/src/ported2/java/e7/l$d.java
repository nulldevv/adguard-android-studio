package e7;

/** LazyJavaStaticClassScope.kt */
public final class l$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final e7.l$d e;

    static {
        e7.l$d item = new e7.l$d();
        e = item;
    }

    public l$d() {
        super(1);
    }

    public final R6.e a(I7.G item) {
        I7.h0 item2 = item.J0();
        R6.h item3 = item2.q();
        boolean flag = item3 instanceof R6.e;
        if (!flag) {
            return null;
        }
        R6.e item4 = (R6.e) item3;
        return item4;
    }

    public Object invoke(Object object) {
        I7.G item = (I7.G) object;
        R6.e item2 = this.a(item);
        return item2;
    }
}
