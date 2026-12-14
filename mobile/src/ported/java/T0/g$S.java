package T0;

/** ProtectionManager.kt */
public final class g$S extends kotlin.jvm.internal.r implements t7.a {
    public final J.i$e e;

    public g$S(J.i$e item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        J.i$e item = this.e;
        boolean flag = item.i();
        String text = String.valueOf(flag);
        String[] array = new String[] {"Enable OCSP check", text};
        return f7.q.p((Object[]) array);
    }
}
