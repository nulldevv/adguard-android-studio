package T0;

/** ProtectionManager.kt */
public final class g$H extends kotlin.jvm.internal.r implements t7.a {
    public final y.c$e e;

    public g$H(y.c$e item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        y.c$e item = this.e;
        boolean flag = item.F();
        String text = String.valueOf(flag);
        String[] array = new String[] {"Is IPv6 available", text};
        return f7.q.p((Object[]) array);
    }
}
