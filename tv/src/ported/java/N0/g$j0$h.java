package N0;

/** ProtectionManager.kt */
public final class g$j0$h extends kotlin.jvm.internal.r implements B6.a {
    public final N0.a e;

    public g$j0$h(N0.a item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        N0.a item = this.e;
        S0.a$b item2 = item.q();
        com.adguard.android.storage.RoutingMode routingMode = item2.e();
        String text = String.valueOf((Object) routingMode);
        String[] array = new String[] {"Routing mode", text};
        return n6.q.p((Object[]) array);
    }
}
