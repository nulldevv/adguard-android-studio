package N0;

/** ProtectionManager.kt */
public final class g$p extends kotlin.jvm.internal.r implements B6.a {
    public final f1.a$a e;

    public g$p(f1.a$a item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        f1.a$a item = this.e;
        int value = item.f();
        String text = String.valueOf(value);
        String[] array = new String[] {"VPN MTU", text};
        return n6.q.p((Object[]) array);
    }
}
