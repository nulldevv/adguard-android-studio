package o1;

/** PersistedFirewallNotificationRule.kt */
public final class k$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final o1.k$b e;

    static {
        o1.k$b item = new o1.k$b();
        e = item;
    }

    public k$b() {
        super(2);
    }

    public final void a(f3.b arrayView, String packageName) {
        kotlin.jvm.internal.p.f((Object) arrayView, "arrayView");
        kotlin.jvm.internal.p.f((Object) packageName, "packageName");
        arrayView.d(packageName);
    }

    public Object invoke(Object object, Object object2) {
        f3.b item = (f3.b) object;
        String text = (String) object2;
        this.a(item, text);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
