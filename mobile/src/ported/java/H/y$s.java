package H;

/** FirewallManagerImpl.kt */
public final class y$s extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final H.y$s e;

    static {
        H.y$s item = new H.y$s();
        e = item;
    }

    public y$s() {
        super(1);
    }

    public final Boolean a(H.u item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$getCustomFirewallRuleProperty");
        return ((z1.l) item).e();
    }

    public Object invoke(Object object) {
        H.u item = (H.u) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
