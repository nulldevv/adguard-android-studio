package N0;

/** ProtectionManager.kt */
public final class g$x extends kotlin.jvm.internal.r implements B6.a {
    public final w.b$d e;

    public g$x(w.b$d item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        w.b$d item = this.e;
        if (item == null) {
            String text = String.valueOf(false);
            String[] array = new String[] {"DNS module enabled", text};
            return n6.q.p((Object[]) array);
        }
        String text2 = String.valueOf(true);
        String[] array2 = new String[] {"DNS module enabled", text2};
        return n6.q.p((Object[]) array2);
    }
}
