package lowered.androidx.sqlite.db;

/** androidx.sqlite.db.SupportSQLiteCompat$Api16Impl */
public final class SupportSQLiteCompat$Api16Impl {
    /** Landroidx/sqlite/db/SupportSQLiteCompat$Api16Impl; */
    public static Object INSTANCE;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.sqlite.db.SupportSQLiteCompat$Api16Impl.$allocate();
        ((api.androidx.sqlite.db.SupportSQLiteCompat$Api16Impl) o0).$init();
        api.androidx.sqlite.db.SupportSQLiteCompat$Api16Impl.INSTANCE = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** cancel(Landroid/os/CancellationSignal;)V */
    public static void cancel(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "cancellationSignal";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.android.os.CancellationSignal) arg1).cancel();
        return;
    }

    /** createCancellationSignal()Landroid/os/CancellationSignal; */
    public static Object createCancellationSignal() throws Throwable {
        Object o0 = null;
        o0 = api.android.os.CancellationSignal.$allocate();
        ((api.android.os.CancellationSignal) o0).$init();
        return o0;
    }

    /** deleteDatabase(Ljava/io/File;)Z */
    public static int deleteDatabase(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = "file";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        iA0 = api.android.database.sqlite.SQLiteDatabase.deleteDatabase(arg1);
        return iA0;
    }

    /** disableWriteAheadLogging(Landroid/database/sqlite/SQLiteDatabase;)V */
    public static void disableWriteAheadLogging(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "sQLiteDatabase";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.android.database.sqlite.SQLiteDatabase) arg1).disableWriteAheadLogging();
        return;
    }

    /** isWriteAheadLoggingEnabled(Landroid/database/sqlite/SQLiteDatabase;)Z */
    public static int isWriteAheadLoggingEnabled(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = "sQLiteDatabase";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        iA0 = ((api.android.database.sqlite.SQLiteDatabase) arg1).isWriteAheadLoggingEnabled();
        return iA0;
    }

    /** rawQueryWithFactory(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Landroid/os/CancellationSignal;Landroid/database/sqlite/SQLiteDatabase$CursorFactory;)Landroid/database/Cursor; */
    public static Object rawQueryWithFactory(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        o0 = "sQLiteDatabase";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "sql";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "selectionArgs";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = "cancellationSignal";
        api.kotlin.jvm.internal.p.f(arg5, o0);
        o0 = "cursorFactory";
        api.kotlin.jvm.internal.p.f(arg6, o0);
        o0 = arg1;
        o1 = arg6;
        o2 = arg2;
        o3 = arg3;
        o4 = arg4;
        o5 = arg5;
        arg1 = ((api.android.database.sqlite.SQLiteDatabase) o0).rawQueryWithFactory(o1, o2, o3, o4, o5);
        arg2 = "sQLiteDatabase.rawQueryW\u2026ationSignal\n            )";
        api.kotlin.jvm.internal.p.e(arg1, arg2);
        return arg1;
    }

    /** setForeignKeyConstraintsEnabled(Landroid/database/sqlite/SQLiteDatabase;Z)V */
    public static void setForeignKeyConstraintsEnabled(Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = "sQLiteDatabase";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.android.database.sqlite.SQLiteDatabase) arg1).setForeignKeyConstraintsEnabled(arg2);
        return;
    }

    /** setWriteAheadLoggingEnabled(Landroid/database/sqlite/SQLiteOpenHelper;Z)V */
    public static void setWriteAheadLoggingEnabled(Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = "sQLiteOpenHelper";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.android.database.sqlite.SQLiteOpenHelper) arg1).setWriteAheadLoggingEnabled(arg2);
        return;
    }
}
