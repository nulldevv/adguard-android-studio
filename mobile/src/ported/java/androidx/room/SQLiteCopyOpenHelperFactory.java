package androidx.room;

/** SQLiteCopyOpenHelperFactory.kt */
public final class SQLiteCopyOpenHelperFactory implements androidx.sqlite.db.SupportSQLiteOpenHelper$Factory {
    private final String mCopyFromAssetPath;
    private final java.io.File mCopyFromFile;
    private final java.util.concurrent.Callable mCopyFromInputStream;
    private final androidx.sqlite.db.SupportSQLiteOpenHelper$Factory mDelegate;

    public SQLiteCopyOpenHelperFactory(String text, java.io.File file, java.util.concurrent.Callable callable, androidx.sqlite.db.SupportSQLiteOpenHelper$Factory mDelegate) {
        kotlin.jvm.internal.p.g((Object) mDelegate, "mDelegate");
        this.mCopyFromAssetPath = text;
        this.mCopyFromFile = file;
        this.mCopyFromInputStream = callable;
        this.mDelegate = mDelegate;
    }

    public androidx.sqlite.db.SupportSQLiteOpenHelper create(androidx.sqlite.db.SupportSQLiteOpenHelper$Configuration configuration) {
        kotlin.jvm.internal.p.g((Object) configuration, "configuration");
        android.content.Context context = configuration.context;
        String text = this.mCopyFromAssetPath;
        java.io.File file = this.mCopyFromFile;
        java.util.concurrent.Callable callable = this.mCopyFromInputStream;
        androidx.sqlite.db.SupportSQLiteOpenHelper$Callback callback = configuration.callback;
        int value = callback.version;
        androidx.sqlite.db.SupportSQLiteOpenHelper$Factory factory = this.mDelegate;
        androidx.sqlite.db.SupportSQLiteOpenHelper supportSQLiteOpenHelper = factory.create(configuration);
        androidx.room.SQLiteCopyOpenHelper sQLiteCopyOpenHelper = new androidx.room.SQLiteCopyOpenHelper(context, text, file, callable, value, supportSQLiteOpenHelper);
        return sQLiteCopyOpenHelper;
    }
}
