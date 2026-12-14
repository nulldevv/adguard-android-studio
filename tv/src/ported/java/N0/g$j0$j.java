package N0;

/** ProtectionManager.kt */
public final class g$j0$j extends kotlin.jvm.internal.r implements B6.a {
    public final N0.a e;

    public g$j0$j(N0.a item) {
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
        boolean flag = item2.g();
        String text = String.valueOf(flag);
        String[] array = new String[] {"TCP Keepalive probes", text};
        return n6.q.p((Object[]) array);
    }
}
