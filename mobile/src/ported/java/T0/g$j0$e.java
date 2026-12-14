package T0;

/** ProtectionManager.kt */
public final class g$j0$e extends kotlin.jvm.internal.r implements t7.a {
    public final T0.a e;

    public g$j0$e(T0.a item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        T0.a item = this.e;
        T0.f item2 = item.t();
        int value = item2.hashCode();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("hash=[");
        stringBuilder.append(value);
        stringBuilder.append("]");
        String text = stringBuilder.toString();
        String[] array = new String[] {"Permissions checker", text};
        return f7.q.p((Object[]) array);
    }
}
