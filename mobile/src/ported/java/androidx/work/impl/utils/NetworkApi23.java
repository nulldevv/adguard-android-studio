package androidx.work.impl.utils;

/** NetworkApi23.kt */
public final class NetworkApi23 {
    private NetworkApi23() {}

    public static final android.net.Network getActiveNetworkCompat(android.net.ConnectivityManager connectivityManager) {
        kotlin.jvm.internal.p.g((Object) connectivityManager, "<this>");
        return connectivityManager.getActiveNetwork();
    }
}
