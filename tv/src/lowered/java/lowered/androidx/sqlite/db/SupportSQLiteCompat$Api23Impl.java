package lowered.androidx.sqlite.db;

/** SupportSQLiteCompat.kt (androidx.sqlite.db.SupportSQLiteCompat$Api23Impl) */
public final class SupportSQLiteCompat$Api23Impl {
    /** Landroidx/sqlite/db/SupportSQLiteCompat$Api23Impl; */
    public static Object INSTANCE;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.sqlite.db.SupportSQLiteCompat$Api23Impl.$allocate();
        ((api.androidx.sqlite.db.SupportSQLiteCompat$Api23Impl) o0).$init();
        api.androidx.sqlite.db.SupportSQLiteCompat$Api23Impl.INSTANCE = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** setExtras(Landroid/database/Cursor;Landroid/os/Bundle;)V */
    public static void setExtras(Object cursor, Object extras) throws Throwable {
        Object o0 = null;
        o0 = "cursor";
        api.kotlin.jvm.internal.Intrinsics.f(cursor, o0);
        o0 = "extras";
        api.kotlin.jvm.internal.Intrinsics.f(extras, o0);
        ((api.android.database.Cursor) cursor).setExtras(extras);
        return;
    }
}
