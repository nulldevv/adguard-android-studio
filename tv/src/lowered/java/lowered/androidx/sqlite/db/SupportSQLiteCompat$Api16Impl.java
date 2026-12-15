package lowered.androidx.sqlite.db;

/** SupportSQLiteCompat.kt (androidx.sqlite.db.SupportSQLiteCompat$Api16Impl) */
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
    public static void cancel(Object cancellationSignal) throws Throwable {
        Object o0 = null;
        o0 = "cancellationSignal";
        api.kotlin.jvm.internal.Intrinsics.f(cancellationSignal, o0);
        ((api.android.os.CancellationSignal) cancellationSignal).cancel();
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
    public static int deleteDatabase(Object file) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = "file";
        api.kotlin.jvm.internal.Intrinsics.f(file, o0);
        iA0 = api.android.database.sqlite.SQLiteDatabase.deleteDatabase(file);
        return iA0;
    }

    /** disableWriteAheadLogging(Landroid/database/sqlite/SQLiteDatabase;)V */
    public static void disableWriteAheadLogging(Object sQLiteDatabase) throws Throwable {
        Object o0 = null;
        o0 = "sQLiteDatabase";
        api.kotlin.jvm.internal.Intrinsics.f(sQLiteDatabase, o0);
        ((api.android.database.sqlite.SQLiteDatabase) sQLiteDatabase).disableWriteAheadLogging();
        return;
    }

    /** isWriteAheadLoggingEnabled(Landroid/database/sqlite/SQLiteDatabase;)Z */
    public static int isWriteAheadLoggingEnabled(Object sQLiteDatabase) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = "sQLiteDatabase";
        api.kotlin.jvm.internal.Intrinsics.f(sQLiteDatabase, o0);
        iA0 = ((api.android.database.sqlite.SQLiteDatabase) sQLiteDatabase).isWriteAheadLoggingEnabled();
        return iA0;
    }

    /** rawQueryWithFactory(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Landroid/os/CancellationSignal;Landroid/database/sqlite/SQLiteDatabase$CursorFactory;)Landroid/database/Cursor; */
    public static Object rawQueryWithFactory(Object arg1, Object sql, Object selectionArgs, Object editTable, Object cancellationSignal, Object cursorFactory) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        o0 = "sQLiteDatabase";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "sql";
        api.kotlin.jvm.internal.Intrinsics.f(sql, o0);
        o0 = "selectionArgs";
        api.kotlin.jvm.internal.Intrinsics.f(selectionArgs, o0);
        o0 = "cancellationSignal";
        api.kotlin.jvm.internal.Intrinsics.f(cancellationSignal, o0);
        o0 = "cursorFactory";
        api.kotlin.jvm.internal.Intrinsics.f(cursorFactory, o0);
        o0 = arg1;
        o1 = cursorFactory;
        o2 = sql;
        o3 = selectionArgs;
        o4 = editTable;
        o5 = cancellationSignal;
        arg1 = ((api.android.database.sqlite.SQLiteDatabase) o0).rawQueryWithFactory(o1, o2, o3, o4, o5);
        sql = "sQLiteDatabase.rawQueryW\u2026ationSignal\n            )";
        api.kotlin.jvm.internal.Intrinsics.e(arg1, sql);
        return arg1;
    }

    /** setForeignKeyConstraintsEnabled(Landroid/database/sqlite/SQLiteDatabase;Z)V */
    public static void setForeignKeyConstraintsEnabled(Object sQLiteDatabase, int enable) throws Throwable {
        Object o0 = null;
        o0 = "sQLiteDatabase";
        api.kotlin.jvm.internal.Intrinsics.f(sQLiteDatabase, o0);
        ((api.android.database.sqlite.SQLiteDatabase) sQLiteDatabase).setForeignKeyConstraintsEnabled(enable);
        return;
    }

    /** setWriteAheadLoggingEnabled(Landroid/database/sqlite/SQLiteOpenHelper;Z)V */
    public static void setWriteAheadLoggingEnabled(Object sQLiteOpenHelper, int enabled) throws Throwable {
        Object o0 = null;
        o0 = "sQLiteOpenHelper";
        api.kotlin.jvm.internal.Intrinsics.f(sQLiteOpenHelper, o0);
        ((api.android.database.sqlite.SQLiteOpenHelper) sQLiteOpenHelper).setWriteAheadLoggingEnabled(enabled);
        return;
    }
}
