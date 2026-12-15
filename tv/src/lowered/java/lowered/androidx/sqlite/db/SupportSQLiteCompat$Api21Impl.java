package lowered.androidx.sqlite.db;

/** SupportSQLiteCompat.kt (androidx.sqlite.db.SupportSQLiteCompat$Api21Impl) */
public final class SupportSQLiteCompat$Api21Impl {
    /** Landroidx/sqlite/db/SupportSQLiteCompat$Api21Impl; */
    public static Object INSTANCE;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.sqlite.db.SupportSQLiteCompat$Api21Impl.$allocate();
        ((api.androidx.sqlite.db.SupportSQLiteCompat$Api21Impl) o0).$init();
        api.androidx.sqlite.db.SupportSQLiteCompat$Api21Impl.INSTANCE = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** getNoBackupFilesDir(Landroid/content/Context;)Ljava/io/File; */
    public static Object getNoBackupFilesDir(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = ((api.android.content.Context) arg1).getNoBackupFilesDir();
        o0 = "context.noBackupFilesDir";
        api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
        return arg1;
    }
}
