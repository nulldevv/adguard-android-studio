package o2;

/** LowLevelSettingsCatalog.kt */
public final class a0$x extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final o2.a0$x e;

    static {
        o2.a0$x item = new o2.a0$x();
        e = item;
    }

    public a0$x() {
        super(1);
    }

    public final void a(android.os.Bundle bundle) {
        kotlin.jvm.internal.p.g((Object) bundle, "$this$$receiver");
        com.adguard.android.ui.preferences.catalog.BlockingModeType blockingModeType = com.adguard.android.ui.preferences.catalog.BlockingModeType.HostsRules;
        int value = blockingModeType.getCode();
        ((android.os.BaseBundle) bundle).putInt("blocking_mode_type", value);
    }

    public Object invoke(Object object) {
        android.os.Bundle bundle = (android.os.Bundle) object;
        this.a(bundle);
        e7.E item = e7.E.a;
        return item;
    }
}
