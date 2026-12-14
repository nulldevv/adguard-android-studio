package c8;

/** ThreadContext.kt */
public final class J$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final c8.J$c e;

    static {
        c8.J$c item = new c8.J$c();
        e = item;
    }

    public J$c() {
        super(2);
    }

    public final c8.P a(c8.P item, r6.g$b item2) {
        boolean flag = item2 instanceof X7.G0;
        if (!flag) {
            return item;
        }
        X7.G0 item3 = (X7.G0) item2;
        r6.g item4 = item.a;
        Object object = item3.S(item4);
        item.a(item3, object);
        return item;
    }

    public Object invoke(Object object, Object object2) {
        c8.P item = (c8.P) object;
        r6.g$b item2 = (r6.g$b) object2;
        c8.P item3 = this.a(item, item2);
        return item3;
    }
}
