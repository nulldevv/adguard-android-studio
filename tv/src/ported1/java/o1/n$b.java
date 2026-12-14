package o1;

/** PersistentOutboundProxyPermissionBundle.kt */
public final class n$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final o1.n$b e;

    static {
        o1.n$b item = new o1.n$b();
        e = item;
    }

    public n$b() {
        super(2);
    }

    public final void a(f3.b serializedJsonView, String item) {
        kotlin.jvm.internal.p.f((Object) serializedJsonView, "serializedJsonView");
        kotlin.jvm.internal.p.f((Object) item, "item");
        serializedJsonView.d(item);
    }

    public Object invoke(Object object, Object object2) {
        f3.b item = (f3.b) object;
        String text = (String) object2;
        this.a(item, text);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
