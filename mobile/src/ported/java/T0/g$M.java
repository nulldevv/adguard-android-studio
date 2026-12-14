package T0;

/** ProtectionManager.kt */
public final class g$M extends kotlin.jvm.internal.r implements t7.a {
    public final y.c$e e;

    public g$M(y.c$e item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        y.c$e item = this.e;
        boolean flag = item.n();
        String text = String.valueOf(flag);
        String[] array = new String[] {"Enable parallel upstream queries", text};
        return f7.q.p((Object[]) array);
    }
}
