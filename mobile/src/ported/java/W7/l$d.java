package W7;

/** LazyJavaStaticClassScope.kt */
public final class l$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final W7.l$d e;

    static {
        W7.l$d item = new W7.l$d();
        e = item;
    }

    public l$d() {
        super(1);
    }

    public final J7.e a(A8.G item) {
        A8.h0 item2 = item.J0();
        J7.h item3 = item2.r();
        boolean flag = item3 instanceof J7.e;
        if (!flag) {
            return null;
        }
        J7.e item4 = (J7.e) item3;
        return item4;
    }

    public Object invoke(Object object) {
        A8.G item = (A8.G) object;
        J7.e item2 = this.a(item);
        return item2;
    }
}
