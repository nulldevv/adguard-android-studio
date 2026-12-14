package N0;

/** ProtectionManager.kt */
public final class g$P extends kotlin.jvm.internal.r implements B6.a {
    public final H.g$c e;

    public g$P(H.g$c item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        H.g$c item = this.e;
        java.util.List list = item.f();
        int value = list.size();
        int value2 = list.hashCode();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("count=[");
        stringBuilder.append(value);
        stringBuilder.append(", hash=[");
        stringBuilder.append(value2);
        stringBuilder.append("]]");
        String text = stringBuilder.toString();
        String[] array = new String[] {"HTTPS filtering exceptions list", text};
        return n6.q.p((Object[]) array);
    }
}
