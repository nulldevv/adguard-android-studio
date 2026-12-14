package androidx.core.net;

/** ConnectivityManagerCompat.java */
public final class ConnectivityManagerCompat {
    public static final int RESTRICT_BACKGROUND_STATUS_DISABLED = 1;
    public static final int RESTRICT_BACKGROUND_STATUS_ENABLED = 3;
    public static final int RESTRICT_BACKGROUND_STATUS_WHITELISTED = 2;

    private ConnectivityManagerCompat() {}

    public static android.net.NetworkInfo getNetworkInfoFromBroadcast(android.net.ConnectivityManager connectivityManager, android.content.Intent intent) {
        android.os.Parcelable parcelable = intent.getParcelableExtra("networkInfo");
        android.net.NetworkInfo networkInfo = (android.net.NetworkInfo) parcelable;
        if (networkInfo == null) {
            return null;
        }
        int value = networkInfo.getType();
        return connectivityManager.getNetworkInfo(value);
    }

    public static int getRestrictBackgroundStatus(android.net.ConnectivityManager connectivityManager) {
        return androidx.core.net.ConnectivityManagerCompat$Api24Impl.getRestrictBackgroundStatus(connectivityManager);
    }

    public static boolean isActiveNetworkMetered(android.net.ConnectivityManager connectivityManager) {
        return connectivityManager.isActiveNetworkMetered();
    }
}
