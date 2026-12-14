package z3;

/** File.android.kt */
public final class c$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final z3.c$b e;

    static {
        z3.c$b item = new z3.c$b();
        e = item;
    }

    public c$b() {
        super(1);
    }

    public final Boolean a(z3.c item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$getNotNullValueSafe");
        java.io.File file = z3.c.a(item);
        boolean flag = file.isFile();
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        z3.c item = (z3.c) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
