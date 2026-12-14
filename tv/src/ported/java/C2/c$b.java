package C2;

/** File.android.kt */
public final class c$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final C2.c$b e;

    static {
        C2.c$b item = new C2.c$b();
        e = item;
    }

    public c$b() {
        super(1);
    }

    public final Boolean a(C2.c item) {
        kotlin.jvm.internal.p.f((Object) item, "$this$getNotNullValueSafe");
        java.io.File file = C2.c.a(item);
        boolean flag = file.isFile();
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        C2.c item = (C2.c) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
