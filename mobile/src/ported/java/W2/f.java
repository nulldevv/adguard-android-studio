package W2;

/** NetworkTypeForUI.kt */
public final class f {
    private f() {}

    public static final com.adguard.mobile.multikit.common.management.connectivity.NetworkType a(com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI networkTypeForUI) {
        kotlin.jvm.internal.p.g((Object) networkTypeForUI, "<this>");
        int[] array = W2.f$a.a;
        int value = ((Enum) networkTypeForUI).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            return null;
        }
        if (value2 == 2) {
            com.adguard.mobile.multikit.common.management.connectivity.NetworkType networkType = com.adguard.mobile.multikit.common.management.connectivity.NetworkType.Cellular;
            return networkType;
        }
        if (value2 != 3) {
            e7.l item = new e7.l();
            throw item;
        }
        com.adguard.mobile.multikit.common.management.connectivity.NetworkType networkType2 = com.adguard.mobile.multikit.common.management.connectivity.NetworkType.WiFi;
        return networkType2;
    }
}
