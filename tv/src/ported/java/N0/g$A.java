package N0;

/** ProtectionManager.kt */
public final class g$A extends kotlin.jvm.internal.r implements B6.a {
    public final w.b$d e;

    public g$A(w.b$d item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        w.b$d item = this.e;
        long value = item.E();
        String text = String.valueOf(value);
        String[] array = new String[] {"Wait time for DNS64", text};
        return n6.q.p((Object[]) array);
    }
}
