package N0;

/** ProtectionManager.kt */
public final class g$E extends kotlin.jvm.internal.r implements B6.a {
    public final N0.g e;
    public final H.g$c i;

    public g$E(N0.g item, H.g$c item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        N0.g item = this.e;
        H.g$c item2 = this.i;
        if (item2 == null) {
            String text = N0.g.c0(item, (H.i) null);
            String[] array = new String[] {"HTTPS filtering state", text};
            return n6.q.p((Object[]) array);
        }
        H.i item3 = item2.h();
        String text2 = N0.g.c0(item, item3);
        String[] array2 = new String[] {"HTTPS filtering state", text2};
        return n6.q.p((Object[]) array2);
    }
}
