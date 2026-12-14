package F;

/** FirewallStrategies.kt */
public final class v$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final F.v e;

    public v$b(F.v item) {
        super(1);
        this.e = item;
    }

    public final void a(f3.b view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        F.v item = this.e;
        com.adguard.mobile.multikit.common.management.connectivity.NetworkType networkType = item.b();
        String text = ((Enum) networkType).name();
        view.b("networkType", text);
    }

    public Object invoke(Object object) {
        f3.b item = (f3.b) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
