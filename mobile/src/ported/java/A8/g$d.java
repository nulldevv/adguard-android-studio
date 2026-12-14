package A8;

/** AbstractTypeConstructor.kt */
public final class g$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final A8.g$d e;

    static {
        A8.g$d item = new A8.g$d();
        e = item;
    }

    public g$d() {
        super(1);
    }

    public final A8.g$b a(boolean flag) {
        C8.k item = C8.k.a;
        A8.G item2 = item.l();
        java.util.List list = f7.q.e((Object) item2);
        return new A8.g$b((java.util.Collection) list);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        A8.g$b item2 = this.a(flag);
        return item2;
    }
}
