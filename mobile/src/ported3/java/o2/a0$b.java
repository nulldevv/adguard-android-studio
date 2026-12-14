package o2;

/** LowLevelSettingsCatalog.kt */
public final class a0$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final o2.a0 e;

    public a0$b(o2.a0 item) {
        super(1);
        this.e = item;
    }

    public final X4.a a(boolean flag) {
        o2.a0 item = this.e;
        Y0.c item2 = o2.a0.n(item);
        com.adguard.android.storage.RoutingMode routingMode = item2.w3();
        com.adguard.android.storage.RoutingMode routingMode2 = com.adguard.android.storage.RoutingMode.AutoProxy;
        if (routingMode != routingMode2) {
            return X4.b.j(false);
        }
        return X4.b.j(true);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        X4.a item2 = this.a(flag);
        return item2;
    }
}
