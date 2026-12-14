package androidx.room;

/** RoomDatabase.kt */
public enum RoomDatabase$JournalMode {
    AUTOMATIC,
    TRUNCATE,
    WRITE_AHEAD_LOGGING;

    private final boolean isLowRamDevice(android.app.ActivityManager activityManager) {
        return androidx.sqlite.db.SupportSQLiteCompat$Api19Impl.isLowRamDevice(activityManager);
    }

    public final androidx.room.RoomDatabase$JournalMode resolve$room_runtime_release(android.content.Context context) {
        kotlin.jvm.internal.p.g((Object) context, "context");
        androidx.room.RoomDatabase$JournalMode journalMode = androidx.room.RoomDatabase$JournalMode.AUTOMATIC;
        if (this == journalMode) {
            Object object = context.getSystemService("activity");
            kotlin.jvm.internal.p.e(object, "null cannot be cast to non-null type android.app.ActivityManager");
            android.app.ActivityManager activityManager = (android.app.ActivityManager) object;
            boolean flag = this.isLowRamDevice(activityManager);
            if (flag) {
                return androidx.room.RoomDatabase$JournalMode.TRUNCATE;
            }
            return androidx.room.RoomDatabase$JournalMode.WRITE_AHEAD_LOGGING;
        }
        return this;
    }
}
