package androidx.work.impl.utils;

/** NetworkApi21.kt */
public final class NetworkApi21 {
    private NetworkApi21() {}

    public static final android.net.NetworkCapabilities getNetworkCapabilitiesCompat(android.net.ConnectivityManager connectivityManager, android.net.Network network) {
        kotlin.jvm.internal.p.g((Object) connectivityManager, "<this>");
        return connectivityManager.getNetworkCapabilities(network);
    }

    public static final boolean hasCapabilityCompat(android.net.NetworkCapabilities networkCapabilities, int value) {
        kotlin.jvm.internal.p.g((Object) networkCapabilities, "<this>");
        return networkCapabilities.hasCapability(value);
    }

    public static final void unregisterNetworkCallbackCompat(android.net.ConnectivityManager connectivityManager, android.net.ConnectivityManager.NetworkCallback networkCallback) {
        kotlin.jvm.internal.p.g((Object) connectivityManager, "<this>");
        kotlin.jvm.internal.p.g((Object) networkCallback, "networkCallback");
        connectivityManager.unregisterNetworkCallback(networkCallback);
    }
}
