package m1;

/** WidgetManager.kt */
public final class b$h extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final m1.b$h e;

    static {
        m1.b$h item = new m1.b$h();
        e = item;
    }

    public b$h() {
        super(1);
    }

    public final Long a(g1.a$a item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$getCountMessage");
        long value = item.b();
        return Long.valueOf(value);
    }

    public Object invoke(Object object) {
        g1.a$a item = (g1.a$a) object;
        Long item2 = this.a(item);
        return item2;
    }
}
