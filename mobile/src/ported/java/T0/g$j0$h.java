package T0;

/** ProtectionManager.kt */
public final class g$j0$h extends kotlin.jvm.internal.r implements t7.a {
    public final T0.a e;

    public g$j0$h(T0.a item) {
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
        com.adguard.android.storage.RoutingMode routingMode = item2.e();
        String text = String.valueOf((Object) routingMode);
        String[] array = new String[] {"Routing mode", text};
        return f7.q.p((Object[]) array);
    }
}
