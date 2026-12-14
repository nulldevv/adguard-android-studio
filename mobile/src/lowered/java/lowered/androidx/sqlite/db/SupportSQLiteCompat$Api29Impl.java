package lowered.androidx.sqlite.db;

/** androidx.sqlite.db.SupportSQLiteCompat$Api29Impl */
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
    public static Object getNotificationUris(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "cursor";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        arg1 = ((api.android.database.Cursor) arg1).getNotificationUris();
        api.kotlin.jvm.internal.p.d(arg1);
        return arg1;
    }

    /** setNotificationUris(Landroid/database/Cursor;Landroid/content/ContentResolver;Ljava/util/List;)V */
    public static void setNotificationUris(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "cursor";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "cr";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "uris";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        ((api.android.database.Cursor) arg1).setNotificationUris(arg2, arg3);
        return;
    }
}
