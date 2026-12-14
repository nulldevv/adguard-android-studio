package androidx.core.app;

/** AlarmManagerCompat.java */
class AlarmManagerCompat$Api21Impl {
    private AlarmManagerCompat$Api21Impl() {}

    public static android.app.AlarmManager.AlarmClockInfo createAlarmClockInfo(long value, android.app.PendingIntent pendingIntent) {
        return new android.app.AlarmManager.AlarmClockInfo(value, pendingIntent);
    }

    public static void setAlarmClock(android.app.AlarmManager alarmManager, Object object, android.app.PendingIntent pendingIntent) {
        android.app.AlarmManager.AlarmClockInfo alarmClockInfo = (android.app.AlarmManager.AlarmClockInfo) object;
        alarmManager.setAlarmClock(alarmClockInfo, pendingIntent);
    }
}
