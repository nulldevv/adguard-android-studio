package lowered.androidx.sqlite.db;

/** SupportSQLiteCompat.kt (androidx.sqlite.db.SupportSQLiteCompat$Api19Impl) */
public final class SupportSQLiteCompat$Api19Impl {
    /** Landroidx/sqlite/db/SupportSQLiteCompat$Api19Impl; */
    public static Object INSTANCE;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.sqlite.db.SupportSQLiteCompat$Api19Impl.$allocate();
        ((api.androidx.sqlite.db.SupportSQLiteCompat$Api19Impl) o0).$init();
        api.androidx.sqlite.db.SupportSQLiteCompat$Api19Impl.INSTANCE = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** getNotificationUri(Landroid/database/Cursor;)Landroid/net/Uri; */
    public static Object getNotificationUri(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "cursor";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = ((api.android.database.Cursor) arg1).getNotificationUri();
        o0 = "cursor.notificationUri";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        return arg1;
    }

    /** isLowRamDevice(Landroid/app/ActivityManager;)Z */
    public static int isLowRamDevice(Object activityManager) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = "activityManager";
        api.kotlin.jvm.internal.Intrinsics.g(activityManager, o0);
        iA0 = ((api.android.app.ActivityManager) activityManager).isLowRamDevice();
        return iA0;
    }
}
