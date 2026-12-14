package H;

/** FirewallStrategies.kt */
public final class w$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final H.w e;

    public w$b(H.w item) {
        super(1);
        this.e = item;
    }

    public final void a(c4.b view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        H.w item = this.e;
        com.adguard.mobile.multikit.common.management.connectivity.NetworkType networkType = item.c();
        String text = ((Enum) networkType).name();
        view.e("networkType", text);
    }

    public Object invoke(Object object) {
        c4.b item = (c4.b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
