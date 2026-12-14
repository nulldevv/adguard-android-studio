package N0;

/** ProtectionManager.kt */
public final class g$G extends kotlin.jvm.internal.r implements B6.a {
    public final w.b$d e;

    public g$G(w.b$d item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        w.b$d item = this.e;
        boolean flag = item.e();
        String text = String.valueOf(flag);
        String[] array = new String[] {"Block IPv6", text};
        return n6.q.p((Object[]) array);
    }
}
