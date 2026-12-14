package androidx.core.app;

/** AlarmManagerCompat.java */
class AlarmManagerCompat$Api23Impl {
    private AlarmManagerCompat$Api23Impl() {}

    public static void setAndAllowWhileIdle(android.app.AlarmManager alarmManager, int value, long value2, android.app.PendingIntent pendingIntent) {
        alarmManager.setAndAllowWhileIdle(value, value2, pendingIntent);
    }

    public static void setExactAndAllowWhileIdle(android.app.AlarmManager alarmManager, int value, long value2, android.app.PendingIntent pendingIntent) {
        alarmManager.setExactAndAllowWhileIdle(value, value2, pendingIntent);
    }
}
