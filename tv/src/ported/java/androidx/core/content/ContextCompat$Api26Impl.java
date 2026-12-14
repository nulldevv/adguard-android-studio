package androidx.core.content;

/** ContextCompat.java */
class ContextCompat$Api26Impl {
    private ContextCompat$Api26Impl() {}

    public static android.content.Intent registerReceiver(android.content.Context context, android.content.BroadcastReceiver broadcastReceiver, android.content.IntentFilter intentFilter, String text, android.os.Handler handler, int value) {
        int value2 = (value & 4);
        if (value2 == 0) {
            int value3 = (value & 1);
            return context.registerReceiver(broadcastReceiver, intentFilter, text, handler, value3);
        }
        if (text != null) {
            int value4 = (value & 1);
            return context.registerReceiver(broadcastReceiver, intentFilter, text, handler, value4);
        }
        String text2 = androidx.core.content.ContextCompat.obtainAndCheckReceiverPermission(context);
        return context.registerReceiver(broadcastReceiver, intentFilter, text2, handler);
    }

    public static android.content.ComponentName startForegroundService(android.content.Context context, android.content.Intent intent) {
        return context.startForegroundService(intent);
    }
}
