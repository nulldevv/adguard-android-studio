package N0;

/** ProtectionManager.kt */
public final class g$B extends kotlin.jvm.internal.r implements B6.a {
    public final w.b$d e;

    public g$B(w.b$d item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        w.b$d item = this.e;
        long value = item.x();
        String text = String.valueOf(value);
        String[] array = new String[] {"Max tries for DNS64", text};
        return n6.q.p((Object[]) array);
    }
}
