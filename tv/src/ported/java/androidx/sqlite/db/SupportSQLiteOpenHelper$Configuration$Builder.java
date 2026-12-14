package androidx.sqlite.db;

/** SupportSQLiteOpenHelper.kt */
public class SupportSQLiteOpenHelper$Configuration$Builder {
    private boolean allowDataLossOnRecovery;
    private androidx.sqlite.db.SupportSQLiteOpenHelper$Callback callback;
    private final android.content.Context context;
    private String name;
    private boolean useNoBackupDirectory;

    public SupportSQLiteOpenHelper$Configuration$Builder(android.content.Context context) {
        kotlin.jvm.internal.p.f((Object) context, "context");
        this.context = context;
    }

    public androidx.sqlite.db.SupportSQLiteOpenHelper$Configuration$Builder allowDataLossOnRecovery(boolean flag) {
        this.allowDataLossOnRecovery = flag;
        return this;
    }

    public androidx.sqlite.db.SupportSQLiteOpenHelper$Configuration build() {
        androidx.sqlite.db.SupportSQLiteOpenHelper$Callback callback2 = this.callback;
        if (callback2 == null) {
            String text = "Must set a callback to create the configuration.".toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
            throw illegalArgumentException;
        }
        boolean flag = this.useNoBackupDirectory;
        if (!flag) {
            android.content.Context context2 = this.context;
            String text2 = this.name;
            boolean flag2 = this.useNoBackupDirectory;
            boolean flag3 = this.allowDataLossOnRecovery;
            androidx.sqlite.db.SupportSQLiteOpenHelper$Configuration configuration = new androidx.sqlite.db.SupportSQLiteOpenHelper$Configuration(context2, text2, callback2, flag2, flag3);
            return configuration;
        }
        String text3 = this.name;
        if (text3 == null) {
            String text4 = "Must set a non-null database name to a configuration that uses the no backup directory.".toString();
            IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException(text4);
            throw illegalArgumentException2;
        }
        int value = ((CharSequence) text3).length();
        if (value == 0) {
            String text5 = "Must set a non-null database name to a configuration that uses the no backup directory.".toString();
            IllegalArgumentException illegalArgumentException3 = new IllegalArgumentException(text5);
            throw illegalArgumentException3;
        }
        android.content.Context context3 = this.context;
        String text6 = this.name;
        boolean flag4 = this.useNoBackupDirectory;
        boolean flag5 = this.allowDataLossOnRecovery;
        androidx.sqlite.db.SupportSQLiteOpenHelper$Configuration configuration2 = new androidx.sqlite.db.SupportSQLiteOpenHelper$Configuration(context3, text6, callback2, flag4, flag5);
        return configuration2;
    }

    public androidx.sqlite.db.SupportSQLiteOpenHelper$Configuration$Builder callback(androidx.sqlite.db.SupportSQLiteOpenHelper$Callback callback) {
        kotlin.jvm.internal.p.f((Object) callback, "callback");
        this.callback = callback;
        return this;
    }

    public androidx.sqlite.db.SupportSQLiteOpenHelper$Configuration$Builder name(String text) {
        this.name = text;
        return this;
    }

    public androidx.sqlite.db.SupportSQLiteOpenHelper$Configuration$Builder noBackupDirectory(boolean flag) {
        this.useNoBackupDirectory = flag;
        return this;
    }
}
