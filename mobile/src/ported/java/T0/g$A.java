package T0;

/** ProtectionManager.kt */
public final class g$A extends kotlin.jvm.internal.r implements t7.a {
    public final y.c$e e;

    public g$A(y.c$e item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        y.c$e item = this.e;
        long value = item.E();
        String text = String.valueOf(value);
        String[] array = new String[] {"Wait time for DNS64", text};
        return f7.q.p((Object[]) array);
    }
}
