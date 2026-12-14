package H;

/** FirewallManagerImpl.kt */
public final class y$o extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final H.y$o e;

    static {
        H.y$o item = new H.y$o();
        e = item;
    }

    public y$o() {
        super(1);
    }

    public final Boolean a(H.u item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$getCustomFirewallRuleProperty");
        return ((z1.l) item).c();
    }

    public Object invoke(Object object) {
        H.u item = (H.u) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
