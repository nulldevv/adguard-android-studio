package C2;

/** File.android.kt */
public final class c$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final C2.c$a e;

    static {
        C2.c$a item = new C2.c$a();
        e = item;
    }

    public c$a() {
        super(1);
    }

    public final Long a(C2.c item) {
        kotlin.jvm.internal.p.f((Object) item, "$this$getNotNullValueSafe");
        java.io.File file = C2.c.a(item);
        long value = file.length();
        return Long.valueOf(value);
    }

    public Object invoke(Object object) {
        C2.c item = (C2.c) object;
        Long item2 = this.a(item);
        return item2;
    }
}
