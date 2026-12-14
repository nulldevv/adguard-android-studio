package N0;

/** ProtectionManager.kt */
public final class g$j0$c extends kotlin.jvm.internal.r implements B6.a {
    public final N0.a e;

    public g$j0$c(N0.a item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        N0.a item = this.e;
        c1.h$b item2 = item.r();
        c1.g item3 = item2.a();
        String text = item3.getExplanation();
        String[] array = new String[] {"IPv6 routing strategy", text};
        return n6.q.p((Object[]) array);
    }
}
