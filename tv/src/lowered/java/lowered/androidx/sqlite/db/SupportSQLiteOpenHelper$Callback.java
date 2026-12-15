package lowered.androidx.sqlite.db;

/** SupportSQLiteOpenHelper.kt (androidx.sqlite.db.SupportSQLiteOpenHelper$Callback) */
public abstract class SupportSQLiteOpenHelper$Callback {
    /** Landroidx/sqlite/db/SupportSQLiteOpenHelper$Callback$Companion; */
    public static Object Companion;
    public static final String TAG = "SupportSQLite";
    public int version;

    /** onCreate(Landroidx/sqlite/db/SupportSQLiteDatabase;)V */
    public abstract void onCreate(Object db);

    /** onUpgrade(Landroidx/sqlite/db/SupportSQLiteDatabase;II)V */
    public abstract void onUpgrade(Object db, int oldVersion, int newVersion);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.sqlite.db.SupportSQLiteOpenHelper$Callback$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.sqlite.db.SupportSQLiteOpenHelper$Callback$Companion) o0).$init(o1);
        api.androidx.sqlite.db.SupportSQLiteOpenHelper$Callback.Companion = o0;
        return;
    }

    /** <init>(I)V */
    public static void initialize(Object self, int version) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.sqlite.db.SupportSQLiteOpenHelper$Callback) self).version = version;
        return;
    }

    /** deleteDatabaseFile(Ljava/lang/String;)V */
    public static void deleteDatabaseFile(Object self, Object fileName) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ":memory:";
                    i1 = 1;
                    i0 = api.V7.o.x(fileName, o0, i1);
                    if (i0 != 0) { block = 22; continue; }
                case 1:
                    i0 = ((api.java.lang.CharSequence) fileName).length();
                    i0 = i0 - i1;
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                    i4 = i3;
                case 2:
                    if (i3 > i0) { block = 16; continue; }
                case 3:
                    if (i4 != 0) { block = 5; continue; }
                case 4:
                    i5 = i3;
                    block = 6; continue;
                case 5:
                    i5 = i0;
                case 6:
                    i5 = ((api.java.lang.CharSequence) fileName).charAt(i5);
                    i6 = 32;
                    i5 = api.kotlin.jvm.internal.Intrinsics.h(i5, i6);
                    if (i5 > 0) { block = 8; continue; }
                case 7:
                    i5 = i1;
                    block = 9; continue;
                case 8:
                    i5 = i2;
                case 9:
                    if (i4 != 0) { block = 13; continue; }
                case 10:
                    if (i5 != 0) { block = 12; continue; }
                case 11:
                    i4 = i1;
                    block = 2; continue;
                case 12:
                    i3 = i3 + 1;
                    block = 2; continue;
                case 13:
                    if (i5 != 0) { block = 15; continue; }
                case 14:
                    block = 16; continue;
                case 15:
                    i0 = i0 + -1;
                    block = 2; continue;
                case 16:
                    i0 = i0 + i1;
                    o0 = ((api.java.lang.CharSequence) fileName).subSequence(i3, i0);
                    o0 = ((api.java.lang.Object) o0).$toString();
                    i0 = ((api.java.lang.CharSequence) o0).length();
                    if (i0 != 0) { block = 18; continue; }
                case 17:
                    block = 22; continue;
                case 18:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "deleting the database file: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(fileName);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = "SupportSQLite";
                    api.io.sentry.android.core.SentryLogcatAdapter.f(o1, o0);
                case 19:
                    try {
                        o0 = api.java.io.File.$allocate();
                        ((api.java.io.File) o0).$init(fileName);
                        api.androidx.sqlite.db.SupportSQLiteCompat$Api16Impl.deleteDatabase(o0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 20:
                    block = 22; continue;
                case 21:
                    fileName = caughtError;
                    o0 = "delete failed: ";
                    api.io.sentry.android.core.SentryLogcatAdapter.g(o1, o0, fileName);
                case 22:
                    return;
            }
        }
    }

    /** onConfigure(Landroidx/sqlite/db/SupportSQLiteDatabase;)V */
    public static void onConfigure(Object self, Object db) throws Throwable {
        Object o0 = null;
        o0 = "db";
        api.kotlin.jvm.internal.Intrinsics.f(db, o0);
        return;
    }

    /** onCorruption(Landroidx/sqlite/db/SupportSQLiteDatabase;)V */
    public static void onCorruption(Object self, Object db) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "p.second";
                    o1 = "db";
                    api.kotlin.jvm.internal.Intrinsics.f(db, o1);
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Corruption reported by sqlite on database: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(db);
                    o2 = ".path";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    o2 = "SupportSQLite";
                    api.io.sentry.android.core.SentryLogcatAdapter.d(o2, o1);
                    i1 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) db).isOpen();
                    if (i1 != 0) { block = 4; continue; }
                case 1:
                    db = ((api.androidx.sqlite.db.SupportSQLiteDatabase) db).getPath();
                    if (db == null) { block = 3; continue; }
                case 2:
                    ((api.androidx.sqlite.db.SupportSQLiteOpenHelper$Callback) self).deleteDatabaseFile(db);
                case 3:
                    return;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    try {
                        o1 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) db).getAttachedDbs();
                    } catch (caught.api.android.database.sqlite.SQLiteException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    block = 8; continue;
                case 7:
                    o2 = caughtError;
                    block = 10; continue;
                case 8:
                    try {
                        ((api.java.io.Closeable) db).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 17; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    block = 17; continue;
                case 10:
                    if (o1 == null) { block = 14; continue; }
                case 11:
                    db = ((api.java.lang.Iterable) o1).iterator();
                case 12:
                    i1 = ((api.java.util.Iterator) db).hasNext();
                    if (i1 == 0) { block = 16; continue; }
                case 13:
                    o1 = ((api.java.util.Iterator) db).next();
                    o1 = bridge.Runtime.cast(o1, api.android.util.Pair.class);
                    o1 = ((api.android.util.Pair) o1).second;
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o0);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    ((api.androidx.sqlite.db.SupportSQLiteOpenHelper$Callback) self).deleteDatabaseFile(o1);
                    block = 12; continue;
                case 14:
                    db = ((api.androidx.sqlite.db.SupportSQLiteDatabase) db).getPath();
                    if (db == null) { block = 16; continue; }
                case 15:
                    ((api.androidx.sqlite.db.SupportSQLiteOpenHelper$Callback) self).deleteDatabaseFile(db);
                case 16:
                    throw (Throwable) o2;
                case 17:
                    if (o1 == null) { block = 21; continue; }
                case 18:
                    db = ((api.java.lang.Iterable) o1).iterator();
                case 19:
                    i1 = ((api.java.util.Iterator) db).hasNext();
                    if (i1 == 0) { block = 23; continue; }
                case 20:
                    o1 = ((api.java.util.Iterator) db).next();
                    o1 = bridge.Runtime.cast(o1, api.android.util.Pair.class);
                    o1 = ((api.android.util.Pair) o1).second;
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o0);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    ((api.androidx.sqlite.db.SupportSQLiteOpenHelper$Callback) self).deleteDatabaseFile(o1);
                    block = 19; continue;
                case 21:
                    db = ((api.androidx.sqlite.db.SupportSQLiteDatabase) db).getPath();
                    if (db == null) { block = 23; continue; }
                case 22:
                    ((api.androidx.sqlite.db.SupportSQLiteOpenHelper$Callback) self).deleteDatabaseFile(db);
                case 23:
                    return;
            }
        }
    }

    /** onDowngrade(Landroidx/sqlite/db/SupportSQLiteDatabase;II)V */
    public static void onDowngrade(Object self, Object db, int oldVersion, int newVersion) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        o0 = "db";
        api.kotlin.jvm.internal.Intrinsics.f(db, o0);
        db = api.android.database.sqlite.SQLiteException.$allocate();
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Can\'t downgrade database from version ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(oldVersion);
        oA2 = " to ";
        ((api.java.lang.StringBuilder) o0).append(oA2);
        ((api.java.lang.StringBuilder) o0).append(newVersion);
        oA2 = ((api.java.lang.StringBuilder) o0).$toString();
        ((api.android.database.sqlite.SQLiteException) db).$init(oA2);
        throw (Throwable) db;
    }

    /** onOpen(Landroidx/sqlite/db/SupportSQLiteDatabase;)V */
    public static void onOpen(Object self, Object db) throws Throwable {
        Object o0 = null;
        o0 = "db";
        api.kotlin.jvm.internal.Intrinsics.f(db, o0);
        return;
    }
}
