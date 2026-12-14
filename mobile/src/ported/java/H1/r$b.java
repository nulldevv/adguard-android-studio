package H1;

/** PersistentCustomFirewallRuleBundle_N86_4509e61d.kt */
public final class r$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final H1.r$b e;

    static {
        H1.r$b item = new H1.r$b();
        e = item;
    }

    public r$b() {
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
