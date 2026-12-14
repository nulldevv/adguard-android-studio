package T0;

/** ProtectionManager.kt */
public final class g$s extends kotlin.jvm.internal.r implements t7.a {
    public final l1.a$a e;

    public g$s(l1.a$a item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        l1.a$a item = this.e;
        boolean flag = item.b();
        String text = String.valueOf(flag);
        String[] array = new String[] {"Force IPv4 default route", text};
        return f7.q.p((Object[]) array);
    }
}
