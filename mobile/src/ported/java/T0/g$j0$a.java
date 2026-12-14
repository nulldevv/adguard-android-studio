package T0;

/** ProtectionManager.kt */
public final class g$j0$a extends kotlin.jvm.internal.r implements t7.a {
    public final T0.a e;

    public g$j0$a(T0.a item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        T0.a item = this.e;
        Y0.c$b item2 = item.q();
        boolean flag = item2.c();
        String text = String.valueOf(flag);
        String[] array = new String[] {"IPv6 filtering enabled ", text};
        return f7.q.p((Object[]) array);
    }
}
