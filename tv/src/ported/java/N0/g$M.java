package N0;

/** ProtectionManager.kt */
public final class g$M extends kotlin.jvm.internal.r implements B6.a {
    public final w.b$d e;

    public g$M(w.b$d item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        w.b$d item = this.e;
        boolean flag = item.n();
        String text = String.valueOf(flag);
        String[] array = new String[] {"Enable parallel upstream queries", text};
        return n6.q.p((Object[]) array);
    }
}
