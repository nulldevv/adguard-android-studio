package H;

/** FirewallManagerImpl.kt */
public final class y$t extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final H.y$t e;

    static {
        H.y$t item = new H.y$t();
        e = item;
    }

    public y$t() {
        super(1);
    }

    public final Boolean a(H.u item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$getCustomFirewallRuleProperty");
        return ((z1.l) item).f();
    }

    public Object invoke(Object object) {
        H.u item = (H.u) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
