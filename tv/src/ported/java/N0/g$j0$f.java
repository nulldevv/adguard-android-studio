package N0;

/** ProtectionManager.kt */
public final class g$j0$f extends kotlin.jvm.internal.r implements B6.a {
    public final N0.a e;

    public g$j0$f(N0.a item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        N0.a item = this.e;
        java.util.List list = item.j();
        int value = list.hashCode();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("hash=[");
        stringBuilder.append(value);
        stringBuilder.append("]");
        String text = stringBuilder.toString();
        String[] array = new String[] {"Network rules", text};
        return n6.q.p((Object[]) array);
    }
}
