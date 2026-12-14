package N7;

/** TypeUtils.kt */
public final class a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final N7.a$b e;

    static {
        N7.a$b item = new N7.a$b();
        e = item;
    }

    public a$b() {
        super(1);
    }

    public final Boolean a(I7.w0 item) {
        boolean flag = I7.t0.m((I7.G) item);
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        I7.w0 item = (I7.w0) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
