package I7;

/** AbstractTypeConstructor.kt */
public final class g$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final I7.g$d e;

    static {
        I7.g$d item = new I7.g$d();
        e = item;
    }

    public g$d() {
        super(1);
    }

    public final I7.g$b a(boolean flag) {
        K7.k item = K7.k.a;
        I7.G item2 = item.l();
        java.util.List list = n6.q.e((Object) item2);
        return new I7.g$b((java.util.Collection) list);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        I7.g$b item2 = this.a(flag);
        return item2;
    }
}
