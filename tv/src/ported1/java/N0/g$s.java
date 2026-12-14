package N0;

/** ProtectionManager.kt */
public final class g$s extends kotlin.jvm.internal.r implements B6.a {
    public final f1.a$a e;

    public g$s(f1.a$a item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        f1.a$a item = this.e;
        boolean flag = item.b();
        String text = String.valueOf(flag);
        String[] array = new String[] {"Force IPv4 default route", text};
        return n6.q.p((Object[]) array);
    }
}
