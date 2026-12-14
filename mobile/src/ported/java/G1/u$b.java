package G1;

/** PersistentOutboundProxyPermissionBundle_N85_7efee084.kt */
public final class u$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final G1.u$b e;

    static {
        G1.u$b item = new G1.u$b();
        e = item;
    }

    public u$b() {
        super(2);
    }

    public final void a(c4.b arrayView, String packageName) {
        kotlin.jvm.internal.p.g((Object) arrayView, "arrayView");
        kotlin.jvm.internal.p.g((Object) packageName, "packageName");
        arrayView.g(packageName);
    }

    public Object invoke(Object object, Object object2) {
        c4.b item = (c4.b) object;
        String text = (String) object2;
        this.a(item, text);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
