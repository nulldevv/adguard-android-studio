package H1;

/** PersistedFirewallNotificationRule_N86_4509e61d.kt */
public final class q$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final H1.q$b e;

    static {
        H1.q$b item = new H1.q$b();
        e = item;
    }

    public q$b() {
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
