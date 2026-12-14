package z1;

/** PersistentOutboundProxyPermissionBundle.kt */
public final class n$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final z1.n$b e;

    static {
        z1.n$b item = new z1.n$b();
        e = item;
    }

    public n$b() {
        super(2);
    }

    public final void a(c4.b serializedJsonView, String item) {
        kotlin.jvm.internal.p.g((Object) serializedJsonView, "serializedJsonView");
        kotlin.jvm.internal.p.g((Object) item, "item");
        serializedJsonView.g(item);
    }

    public Object invoke(Object object, Object object2) {
        c4.b item = (c4.b) object;
        String text = (String) object2;
        this.a(item, text);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
