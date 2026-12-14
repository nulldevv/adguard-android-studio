package Y0;

/** ProtectionSettingsManager.kt */
public final class c$a {
    private c$a() {}

    public static boolean a(Y0.c item) {
        com.adguard.android.storage.RoutingMode routingMode = item.w3();
        com.adguard.android.storage.RoutingMode routingMode2 = com.adguard.android.storage.RoutingMode.LocalVpn;
        if (routingMode != routingMode2) {
            return false;
        }
        return true;
    }
}
