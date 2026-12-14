package G8;

/** CapturedTypeApproximation.kt */
public final class b$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final G8.b$b e;

    static {
        G8.b$b item = new G8.b$b();
        e = item;
    }

    public b$b() {
        super(1);
    }

    public final Boolean a(A8.w0 item) {
        kotlin.jvm.internal.p.d((Object) item);
        boolean flag = n8.d.d((A8.G) item);
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        A8.w0 item = (A8.w0) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
