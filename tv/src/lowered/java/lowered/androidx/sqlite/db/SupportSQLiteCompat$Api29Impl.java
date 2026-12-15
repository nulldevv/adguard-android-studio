package lowered.androidx.sqlite.db;

/** SupportSQLiteCompat.kt (androidx.sqlite.db.SupportSQLiteCompat$Api29Impl) */
public final class SupportSQLiteCompat$Api29Impl {
    /** Landroidx/sqlite/db/SupportSQLiteCompat$Api29Impl; */
    public static Object INSTANCE;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.sqlite.db.SupportSQLiteCompat$Api29Impl.$allocate();
        ((api.androidx.sqlite.db.SupportSQLiteCompat$Api29Impl) o0).$init();
        api.androidx.sqlite.db.SupportSQLiteCompat$Api29Impl.INSTANCE = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** getNotificationUris(Landroid/database/Cursor;)Ljava/util/List; */
    public static Object getNotificationUris(Object cursor) throws Throwable {
        Object o0 = null;
        o0 = "cursor";
        api.kotlin.jvm.internal.Intrinsics.f(cursor, o0);
        cursor = ((api.android.database.Cursor) cursor).getNotificationUris();
        api.kotlin.jvm.internal.Intrinsics.c(cursor);
        return cursor;
    }

    /** setNotificationUris(Landroid/database/Cursor;Landroid/content/ContentResolver;Ljava/util/List;)V */
    public static void setNotificationUris(Object cursor, Object cr, Object uris) throws Throwable {
        Object o0 = null;
        o0 = "cursor";
        api.kotlin.jvm.internal.Intrinsics.f(cursor, o0);
        o0 = "cr";
        api.kotlin.jvm.internal.Intrinsics.f(cr, o0);
        o0 = "uris";
        api.kotlin.jvm.internal.Intrinsics.f(uris, o0);
        ((api.android.database.Cursor) cursor).setNotificationUris(cr, uris);
        return;
    }
}
