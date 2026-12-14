package T0;

/** ProtectionManager.kt */
public final class g$j0$k extends kotlin.jvm.internal.r implements t7.a {
    public final T0.a e;

    public g$j0$k(T0.a item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        T0.a item = this.e;
        Y0.c$b item2 = item.q();
        int value = item2.f();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(value);
        stringBuilder.append("s");
        String text = stringBuilder.toString();
        String[] array = new String[] {"TCP Keepalive IDLE time", text};
        return f7.q.p((Object[]) array);
    }
}
