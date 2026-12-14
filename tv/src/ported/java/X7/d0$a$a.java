package X7;

/** Executors.kt */
public final class d0$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final X7.d0$a$a e;

    static {
        X7.d0$a$a item = new X7.d0$a$a();
        e = item;
    }

    public d0$a$a() {
        super(1);
    }

    public final X7.d0 a(r6.g$b item) {
        boolean flag = item instanceof X7.d0;
        if (!flag) {
            return null;
        }
        X7.d0 item2 = (X7.d0) item;
        return item2;
    }

    public Object invoke(Object object) {
        r6.g$b item = (r6.g$b) object;
        X7.d0 item2 = this.a(item);
        return item2;
    }
}
