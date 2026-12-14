package N0;

/** ProtectionManager.kt */
public final class g$y extends kotlin.jvm.internal.r implements B6.a {
    public final w.b$d e;

    public g$y(w.b$d item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        w.b$d item = this.e;
        boolean flag = item.b();
        String text = String.valueOf(flag);
        String[] array = new String[] {"Automatic DNS", text};
        return n6.q.p((Object[]) array);
    }
}
