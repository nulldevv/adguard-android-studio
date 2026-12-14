package o2;

/** LowLevelSettingsCatalog.kt */
public final class a0$v extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final o2.a0$v e;

    static {
        o2.a0$v item = new o2.a0$v();
        e = item;
    }

    public a0$v() {
        super(1);
    }

    public final void a(android.os.Bundle bundle) {
        kotlin.jvm.internal.p.g((Object) bundle, "$this$$receiver");
        com.adguard.android.ui.preferences.catalog.BlockingModeType blockingModeType = com.adguard.android.ui.preferences.catalog.BlockingModeType.AdBlockRules;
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
