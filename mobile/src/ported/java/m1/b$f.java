package m1;

/** WidgetManager.kt */
public final class b$f extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final m1.b$f e;

    static {
        m1.b$f item = new m1.b$f();
        e = item;
    }

    public b$f() {
        super(1);
    }

    public final Long a(g1.a$a item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$getCountMessage");
        long value = item.a();
        long value2 = item.c();
        long value3 = (value + value2);
        return Long.valueOf(value3);
    }

    public Object invoke(Object object) {
        g1.a$a item = (g1.a$a) object;
        Long item2 = this.a(item);
        return item2;
    }
}
