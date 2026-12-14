package N0;

/** ProtectionManager.kt */
public final class g$S extends kotlin.jvm.internal.r implements B6.a {
    public final H.g$c e;

    public g$S(H.g$c item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        H.g$c item = this.e;
        boolean flag = item.i();
        String text = String.valueOf(flag);
        String[] array = new String[] {"Enable OCSP check", text};
        return n6.q.p((Object[]) array);
    }
}
