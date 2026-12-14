package ch.qos.logback.classic.android;

public interface SQLiteLogCleaner {
    void performLogCleanup(android.database.sqlite.SQLiteDatabase sQLiteDatabase, ch.qos.logback.core.util.Duration duration);
}
