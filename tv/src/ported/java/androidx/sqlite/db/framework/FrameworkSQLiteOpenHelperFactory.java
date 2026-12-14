package androidx.sqlite.db.framework;

/** FrameworkSQLiteOpenHelperFactory.kt */
public final class FrameworkSQLiteOpenHelperFactory implements androidx.sqlite.db.SupportSQLiteOpenHelper$Factory {
    public FrameworkSQLiteOpenHelperFactory() {}

    public androidx.sqlite.db.SupportSQLiteOpenHelper create(androidx.sqlite.db.SupportSQLiteOpenHelper$Configuration configuration) {
        kotlin.jvm.internal.p.f((Object) configuration, "configuration");
        android.content.Context context = configuration.context;
        String text = configuration.name;
        androidx.sqlite.db.SupportSQLiteOpenHelper$Callback callback = configuration.callback;
        boolean flag = configuration.useNoBackupDirectory;
        boolean flag2 = configuration.allowDataLossOnRecovery;
        androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper frameworkSQLiteOpenHelper = new androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper(context, text, callback, flag, flag2);
        return io.sentry.android.sqlite.d.m((androidx.sqlite.db.SupportSQLiteOpenHelper) frameworkSQLiteOpenHelper);
    }
}
