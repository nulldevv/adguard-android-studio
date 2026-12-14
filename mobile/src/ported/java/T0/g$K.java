package T0;

/** ProtectionManager.kt */
public final class g$K extends kotlin.jvm.internal.r implements t7.a {
    public final y.c$e e;

    public g$K(y.c$e item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        y.c$e item = this.e;
        boolean flag = item.p();
        String text = String.valueOf(flag);
        String[] array = new String[] {"Enable SERVFAIL response on failure", text};
        return f7.q.p((Object[]) array);
    }
}
