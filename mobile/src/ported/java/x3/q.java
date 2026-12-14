package x3;

/** NetworkCapabilitiesExtensions.kt */
public final class q {
    private q() {}

    public static final boolean a(android.net.NetworkCapabilities networkCapabilities) {
        kotlin.jvm.internal.p.g((Object) networkCapabilities, "<this>");
        boolean flag = networkCapabilities.hasCapability(12);
        if (!flag) {
            return false;
        }
        boolean flag2 = networkCapabilities.hasCapability(16);
        if (!flag2) {
            return false;
        }
        boolean flag3 = networkCapabilities.hasCapability(13);
        if (!flag3) {
            return false;
        }
        return true;
    }
}
