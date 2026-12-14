package ch.qos.logback.classic.android;

class SQLiteAppender$1 implements ch.qos.logback.classic.android.SQLiteLogCleaner {
    final ch.qos.logback.classic.android.SQLiteAppender this$0;
    final ch.qos.logback.classic.android.Clock val$thisClock;

    public SQLiteAppender$1(ch.qos.logback.classic.android.SQLiteAppender sQLiteAppender, ch.qos.logback.classic.android.Clock clock) {
        this.this$0 = sQLiteAppender;
        this.val$thisClock = clock;
    }

    public void performLogCleanup(android.database.sqlite.SQLiteDatabase sQLiteDatabase, ch.qos.logback.core.util.Duration duration) {
        ch.qos.logback.classic.android.Clock clock = this.val$thisClock;
        long value = clock.currentTimeMillis();
        long value2 = duration.getMilliseconds();
        long value3 = (value - value2);
        ch.qos.logback.classic.android.SQLiteAppender sQLiteAppender = this.this$0;
        ch.qos.logback.classic.db.names.DBNameResolver dBNameResolver = ch.qos.logback.classic.android.SQLiteAppender.access$000(sQLiteAppender);
        String text = ch.qos.logback.classic.db.SQLBuilder.buildDeleteExpiredLogsSQL(dBNameResolver, value3);
        sQLiteDatabase.execSQL(text);
    }
}
