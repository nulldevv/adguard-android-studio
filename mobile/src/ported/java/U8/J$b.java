package U8;

/** ThreadContext.kt */
public final class J$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final U8.J$b e;

    static {
        U8.J$b item = new U8.J$b();
        e = item;
    }

    public J$b() {
        super(2);
    }

    public final P8.G0 a(P8.G0 item, j7.g$b item2) {
        if (item == null) {
            boolean flag = item2 instanceof P8.G0;
            if (!flag) {
                return null;
            }
            P8.G0 item3 = (P8.G0) item2;
            return item3;
        }
        return item;
    }

    public Object invoke(Object object, Object object2) {
        P8.G0 item = (P8.G0) object;
        j7.g$b item2 = (j7.g$b) object2;
        P8.G0 item3 = this.a(item, item2);
        return item3;
    }
}
