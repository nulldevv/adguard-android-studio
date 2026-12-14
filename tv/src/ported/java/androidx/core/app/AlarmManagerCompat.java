package androidx.core.app;

/** AlarmManagerCompat.java */
public final class AlarmManagerCompat {
    private AlarmManagerCompat() {}

    public static boolean canScheduleExactAlarms(android.app.AlarmManager alarmManager) {
        int value = android.os.Build.VERSION.SDK_INT;
        if (value < 31) {
            return true;
        }
        return androidx.core.app.AlarmManagerCompat$Api31Impl.canScheduleExactAlarms(alarmManager);
    }

    public static void setAlarmClock(android.app.AlarmManager alarmManager, long value, android.app.PendingIntent pendingIntent, android.app.PendingIntent pendingIntent2) {
        android.app.AlarmManager.AlarmClockInfo alarmClockInfo = androidx.core.app.AlarmManagerCompat$Api21Impl.createAlarmClockInfo(value, pendingIntent);
        androidx.core.app.AlarmManagerCompat$Api21Impl.setAlarmClock(alarmManager, (Object) alarmClockInfo, pendingIntent2);
    }

    public static void setAndAllowWhileIdle(android.app.AlarmManager alarmManager, int value, long value2, android.app.PendingIntent pendingIntent) {
        androidx.core.app.AlarmManagerCompat$Api23Impl.setAndAllowWhileIdle(alarmManager, value, value2, pendingIntent);
    }

    public static void setExact(android.app.AlarmManager alarmManager, int value, long value2, android.app.PendingIntent pendingIntent) {
        alarmManager.setExact(value, value2, pendingIntent);
    }

    public static void setExactAndAllowWhileIdle(android.app.AlarmManager alarmManager, int value, long value2, android.app.PendingIntent pendingIntent) {
        androidx.core.app.AlarmManagerCompat$Api23Impl.setExactAndAllowWhileIdle(alarmManager, value, value2, pendingIntent);
    }
}
