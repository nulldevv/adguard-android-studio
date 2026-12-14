package androidx.core.content;

/** ContextCompat.java */
class ContextCompat$Api33Impl {
    private ContextCompat$Api33Impl() {}

    public static android.content.Intent registerReceiver(android.content.Context context, android.content.BroadcastReceiver broadcastReceiver, android.content.IntentFilter intentFilter, String text, android.os.Handler handler, int value) {
        return context.registerReceiver(broadcastReceiver, intentFilter, text, handler, value);
    }
}
