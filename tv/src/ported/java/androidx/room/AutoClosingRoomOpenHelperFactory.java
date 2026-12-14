package androidx.room;

/** AutoClosingRoomOpenHelperFactory.kt */
public final class AutoClosingRoomOpenHelperFactory implements androidx.sqlite.db.SupportSQLiteOpenHelper$Factory {
    private final androidx.room.AutoCloser autoCloser;
    private final androidx.sqlite.db.SupportSQLiteOpenHelper$Factory delegate;

    public AutoClosingRoomOpenHelperFactory(androidx.sqlite.db.SupportSQLiteOpenHelper$Factory delegate, androidx.room.AutoCloser autoCloser) {
        kotlin.jvm.internal.p.f((Object) delegate, "delegate");
        kotlin.jvm.internal.p.f((Object) autoCloser, "autoCloser");
        this.delegate = delegate;
        this.autoCloser = autoCloser;
    }

    public androidx.room.AutoClosingRoomOpenHelper createTyped(androidx.sqlite.db.SupportSQLiteOpenHelper$Configuration configuration) {
        kotlin.jvm.internal.p.f((Object) configuration, "configuration");
        androidx.sqlite.db.SupportSQLiteOpenHelper$Factory factory = this.delegate;
        androidx.sqlite.db.SupportSQLiteOpenHelper supportSQLiteOpenHelper = factory.create(configuration);
        androidx.room.AutoCloser autoCloser2 = this.autoCloser;
        return new androidx.room.AutoClosingRoomOpenHelper(supportSQLiteOpenHelper, autoCloser2);
    }

    public androidx.sqlite.db.SupportSQLiteOpenHelper create(androidx.sqlite.db.SupportSQLiteOpenHelper$Configuration configuration) {
        androidx.room.AutoClosingRoomOpenHelper autoClosingRoomOpenHelper = this.createTyped(configuration);
        return io.sentry.android.sqlite.d.m((androidx.sqlite.db.SupportSQLiteOpenHelper) autoClosingRoomOpenHelper);
    }
}
