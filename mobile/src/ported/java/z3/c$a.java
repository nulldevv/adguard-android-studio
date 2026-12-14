package z3;

/** File.android.kt */
public final class c$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final z3.c$a e;

    static {
        z3.c$a item = new z3.c$a();
        e = item;
    }

    public c$a() {
        super(1);
    }

    public final Long a(z3.c item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$getNotNullValueSafe");
        java.io.File file = z3.c.a(item);
        long value = file.length();
        return Long.valueOf(value);
    }

    public Object invoke(Object object) {
        z3.c item = (z3.c) object;
        Long item2 = this.a(item);
        return item2;
    }
}
