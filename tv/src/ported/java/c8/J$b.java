package c8;

/** ThreadContext.kt */
public final class J$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final c8.J$b e;

    static {
        c8.J$b item = new c8.J$b();
        e = item;
    }

    public J$b() {
        super(2);
    }

    public final X7.G0 a(X7.G0 item, r6.g$b item2) {
        if (item == null) {
            boolean flag = item2 instanceof X7.G0;
            if (!flag) {
                return null;
            }
            X7.G0 item3 = (X7.G0) item2;
            return item3;
        }
        return item;
    }

    public Object invoke(Object object, Object object2) {
        X7.G0 item = (X7.G0) object;
        r6.g$b item2 = (r6.g$b) object2;
        X7.G0 item3 = this.a(item, item2);
        return item3;
    }
}
