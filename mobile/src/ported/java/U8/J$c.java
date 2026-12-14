package U8;

/** ThreadContext.kt */
public final class J$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final U8.J$c e;

    static {
        U8.J$c item = new U8.J$c();
        e = item;
    }

    public J$c() {
        super(2);
    }

    public final U8.P a(U8.P item, j7.g$b item2) {
        boolean flag = item2 instanceof P8.G0;
        if (!flag) {
            return item;
        }
        P8.G0 item3 = (P8.G0) item2;
        j7.g item4 = item.a;
        Object object = item3.p(item4);
        item.a(item3, object);
        return item;
    }

    public Object invoke(Object object, Object object2) {
        U8.P item = (U8.P) object;
        j7.g$b item2 = (j7.g$b) object2;
        U8.P item3 = this.a(item, item2);
        return item3;
    }
}
