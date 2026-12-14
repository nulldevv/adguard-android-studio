package S0;

/** ProtectionSettingsManager.kt */
public final class a$a {
    private a$a() {}

    public static boolean a(S0.a item) {
        com.adguard.android.storage.RoutingMode routingMode = item.q0();
        com.adguard.android.storage.RoutingMode routingMode2 = com.adguard.android.storage.RoutingMode.LocalVpn;
        if (routingMode != routingMode2) {
            return false;
        }
        return true;
    }
}
