package androidx.work.impl.utils;

/** NetworkApi24.kt */
public final class NetworkApi24 {
    private NetworkApi24() {}

    public static final void registerDefaultNetworkCallbackCompat(android.net.ConnectivityManager connectivityManager, android.net.ConnectivityManager.NetworkCallback networkCallback) {
        kotlin.jvm.internal.p.g((Object) connectivityManager, "<this>");
        kotlin.jvm.internal.p.g((Object) networkCallback, "networkCallback");
        connectivityManager.registerDefaultNetworkCallback(networkCallback);
    }
}
