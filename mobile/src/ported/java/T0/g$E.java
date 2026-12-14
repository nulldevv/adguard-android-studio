package T0;

/** ProtectionManager.kt */
public final class g$E extends kotlin.jvm.internal.r implements t7.a {
    public final T0.g e;
    public final J.i$e i;

    public g$E(T0.g item, J.i$e item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        T0.g item = this.e;
        J.i$e item2 = this.i;
        if (item2 == null) {
            String text = T0.g.c0(item, (J.l) null);
            String[] array = new String[] {"HTTPS filtering state", text};
            return f7.q.p((Object[]) array);
        }
        J.l item3 = item2.h();
        String text2 = T0.g.c0(item, item3);
        String[] array2 = new String[] {"HTTPS filtering state", text2};
        return f7.q.p((Object[]) array2);
    }
}
