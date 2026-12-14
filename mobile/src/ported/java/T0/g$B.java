package T0;

/** ProtectionManager.kt */
public final class g$B extends kotlin.jvm.internal.r implements t7.a {
    public final y.c$e e;

    public g$B(y.c$e item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        y.c$e item = this.e;
        long value = item.x();
        String text = String.valueOf(value);
        String[] array = new String[] {"Max tries for DNS64", text};
        return f7.q.p((Object[]) array);
    }
}
