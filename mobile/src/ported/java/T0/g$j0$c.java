package T0;

/** ProtectionManager.kt */
public final class g$j0$c extends kotlin.jvm.internal.r implements t7.a {
    public final T0.a e;

    public g$j0$c(T0.a item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        T0.a item = this.e;
        i1.h$b item2 = item.r();
        i1.g item3 = item2.a();
        String text = item3.getExplanation();
        String[] array = new String[] {"IPv6 routing strategy", text};
        return f7.q.p((Object[]) array);
    }
}
