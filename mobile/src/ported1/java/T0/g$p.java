package T0;

/** ProtectionManager.kt */
public final class g$p extends kotlin.jvm.internal.r implements t7.a {
    public final l1.a$a e;

    public g$p(l1.a$a item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        l1.a$a item = this.e;
        int value = item.f();
        String text = String.valueOf(value);
        String[] array = new String[] {"VPN MTU", text};
        return f7.q.p((Object[]) array);
    }
}
