package X7;

/** CoroutineDispatcher.kt */
public final class D$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final X7.D$a$a e;

    static {
        X7.D$a$a item = new X7.D$a$a();
        e = item;
    }

    public D$a$a() {
        super(1);
    }

    public final X7.D a(r6.g$b item) {
        boolean flag = item instanceof X7.D;
        if (!flag) {
            return null;
        }
        X7.D item2 = (X7.D) item;
        return item2;
    }

    public Object invoke(Object object) {
        r6.g$b item = (r6.g$b) object;
        X7.D item2 = this.a(item);
        return item2;
    }
}
