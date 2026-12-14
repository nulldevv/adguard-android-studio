package T0;

/** ProtectionManager.kt */
public final class g$j0$i extends kotlin.jvm.internal.r implements t7.a {
    public final T0.a e;

    public g$j0$i(T0.a item) {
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
        int value = item2.d();
        String text = String.valueOf(value);
        String[] array = new String[] {"Manual Proxy port", text};
        return f7.q.p((Object[]) array);
    }
}
