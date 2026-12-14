package P8;

/** CoroutineDispatcher.kt */
public final class D$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final P8.D$a$a e;

    static {
        P8.D$a$a item = new P8.D$a$a();
        e = item;
    }

    public D$a$a() {
        super(1);
    }

    public final P8.D a(j7.g$b item) {
        boolean flag = item instanceof P8.D;
        if (!flag) {
            return null;
        }
        P8.D item2 = (P8.D) item;
        return item2;
    }

    public Object invoke(Object object) {
        j7.g$b item = (j7.g$b) object;
        P8.D item2 = this.a(item);
        return item2;
    }
}
