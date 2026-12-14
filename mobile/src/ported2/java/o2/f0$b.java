package o2;

/** ProxySettingActions.kt */
public final class f0$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$d e;

    public f0$b(com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$d item) {
        super(1);
        this.e = item;
    }

    public final void a(android.os.Bundle bundle) {
        kotlin.jvm.internal.p.g((Object) bundle, "$this$$receiver");
        com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$d item = this.e;
        bundle.putSerializable("tor_config", (java.io.Serializable) item);
    }

    public Object invoke(Object object) {
        android.os.Bundle bundle = (android.os.Bundle) object;
        this.a(bundle);
        e7.E item = e7.E.a;
        return item;
    }
}
