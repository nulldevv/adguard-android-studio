package P8;

/** Executors.kt */
public final class d0$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final P8.d0$a$a e;

    static {
        P8.d0$a$a item = new P8.d0$a$a();
        e = item;
    }

    public d0$a$a() {
        super(1);
    }

    public final P8.d0 a(j7.g$b item) {
        boolean flag = item instanceof P8.d0;
        if (!flag) {
            return null;
        }
        P8.d0 item2 = (P8.d0) item;
        return item2;
    }

    public Object invoke(Object object) {
        j7.g$b item = (j7.g$b) object;
        P8.d0 item2 = this.a(item);
        return item2;
    }
}
