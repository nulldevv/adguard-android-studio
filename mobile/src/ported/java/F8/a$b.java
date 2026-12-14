package F8;

/** TypeUtils.kt */
public final class a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final F8.a$b e;

    static {
        F8.a$b item = new F8.a$b();
        e = item;
    }

    public a$b() {
        super(1);
    }

    public final Boolean a(A8.w0 item) {
        boolean flag = A8.t0.m((A8.G) item);
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        A8.w0 item = (A8.w0) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
