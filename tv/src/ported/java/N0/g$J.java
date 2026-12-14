package N0;

/** ProtectionManager.kt */
public final class g$J extends kotlin.jvm.internal.r implements B6.a {
    public final w.b$d e;

    public g$J(w.b$d item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        w.b$d item = this.e;
        boolean flag = item.C();
        String text = String.valueOf(flag);
        String[] array = new String[] {"Try HTTP3 for DNS-over-HTTPS", text};
        return n6.q.p((Object[]) array);
    }
}
