package H;

/** FirewallManagerImpl.kt */
public final class y$p extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final H.y$p e;

    static {
        H.y$p item = new H.y$p();
        e = item;
    }

    public y$p() {
        super(1);
    }

    public final Boolean a(H.u item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$getCustomFirewallRuleProperty");
        return ((z1.l) item).d();
    }

    public Object invoke(Object object) {
        H.u item = (H.u) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
