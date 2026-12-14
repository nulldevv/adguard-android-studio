package androidx.work.impl.background.systemalarm;

/** Alarms.java */
class Alarms$Api19Impl {
    private Alarms$Api19Impl() {}

    public static void setExact(android.app.AlarmManager alarmManager, int value, long value2, android.app.PendingIntent pendingIntent) {
        alarmManager.setExact(value, value2, pendingIntent);
    }
}
