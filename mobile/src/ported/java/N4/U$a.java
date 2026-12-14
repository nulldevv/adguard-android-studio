package N4;

/** SearchHandlers.kt */
public final class U$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final N4.U$a e;

    static {
        N4.U$a item = new N4.U$a();
        e = item;
    }

    public U$a() {
        super(2);
    }

    public final Boolean a(N4.S item, String it) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        kotlin.jvm.internal.p.g((Object) it, "it");
        return Boolean.TRUE;
    }

    public Object invoke(Object object, Object object2) {
        N4.S item = (N4.S) object;
        String text = (String) object2;
        Boolean item2 = this.a(item, text);
        return item2;
    }
}
