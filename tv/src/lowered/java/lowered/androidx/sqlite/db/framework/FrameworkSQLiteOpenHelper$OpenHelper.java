package lowered.androidx.sqlite.db.framework;

/** FrameworkSQLiteOpenHelper.kt (androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper) */
public final class FrameworkSQLiteOpenHelper$OpenHelper {
    /** Landroidx/sqlite/db/framework/FrameworkSQLiteOpenHelper$OpenHelper$Companion; */
    public static Object Companion;
    public boolean allowDataLossOnRecovery;
    /** Landroidx/sqlite/db/SupportSQLiteOpenHelper$Callback; */
    public Object callback;
    /** Landroid/content/Context; */
    public Object context;
    /** Landroidx/sqlite/db/framework/FrameworkSQLiteOpenHelper$DBRefHolder; */
    public Object dbRef;
    /** Landroidx/sqlite/util/ProcessLock; */
    public Object lock;
    public boolean migrated;
    public boolean opened;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper$Companion) o0).$init(o1);
        api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper.Companion = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Ljava/lang/String;Landroidx/sqlite/db/framework/FrameworkSQLiteOpenHelper$DBRefHolder;Landroidx/sqlite/db/SupportSQLiteOpenHelper$Callback;Z)V */
    public static void initialize(Object self, Object arg1, Object name, Object dbRef, Object callback, int allowDataLossOnRecovery) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i4 = 0, i5 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "dbRef";
                    api.kotlin.jvm.internal.Intrinsics.f(dbRef, o0);
                    o0 = "callback";
                    api.kotlin.jvm.internal.Intrinsics.f(callback, o0);
                    i5 = ((api.androidx.sqlite.db.SupportSQLiteOpenHelper$Callback) callback).version;
                    o6 = api.androidx.sqlite.db.framework.c.$allocate();
                    ((api.androidx.sqlite.db.framework.c) o6).$init(callback, dbRef);
                    i4 = 0;
                    o4 = null;
                    o1 = self;
                    o2 = arg1;
                    o3 = name;
                    ((api.android.database.sqlite.SQLiteOpenHelper) o1).$init(o2, o3, o4, i5, o6);
                    ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper) self).context = arg1;
                    ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper) self).dbRef = dbRef;
                    ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper) self).callback = callback;
                    ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper) self).allowDataLossOnRecovery = allowDataLossOnRecovery;
                    dbRef = api.androidx.sqlite.util.ProcessLock.$allocate();
                    if (name != null) { block = 2; continue; }
                case 1:
                    name = api.java.util.UUID.randomUUID();
                    name = ((api.java.util.UUID) name).$toString();
                    callback = "randomUUID().toString()";
                    api.kotlin.jvm.internal.Intrinsics.e(name, callback);
                case 2:
                    arg1 = ((api.android.content.Context) arg1).getCacheDir();
                    callback = "context.cacheDir";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, callback);
                    iA4 = 0;
                    callback = null;
                    ((api.androidx.sqlite.util.ProcessLock) dbRef).$init(name, arg1, iA4);
                    ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper) self).lock = dbRef;
                    return;
            }
        }
    }

    /** _init_$lambda$0(Landroidx/sqlite/db/SupportSQLiteOpenHelper$Callback;Landroidx/sqlite/db/framework/FrameworkSQLiteOpenHelper$DBRefHolder;Landroid/database/sqlite/SQLiteDatabase;)V */
    public static void _init_$lambda$0(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "$callback";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "$dbRef";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper.Companion;
        o1 = "dbObj";
        api.kotlin.jvm.internal.Intrinsics.e(arg3, o1);
        arg2 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper$Companion) o0).getWrappedDb(arg2, arg3);
        ((api.androidx.sqlite.db.SupportSQLiteOpenHelper$Callback) arg1).onCorruption(arg2);
        return;
    }

    /** f(Landroidx/sqlite/db/SupportSQLiteOpenHelper$Callback;Landroidx/sqlite/db/framework/FrameworkSQLiteOpenHelper$DBRefHolder;Landroid/database/sqlite/SQLiteDatabase;)V */
    public static void f(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper._init_$lambda$0(arg1, arg2, arg3);
        return;
    }

    /** getWritableOrReadableDatabase(Z)Landroid/database/sqlite/SQLiteDatabase; */
    public static Object getWritableOrReadableDatabase(Object self, int writable) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "{\n                super.\u2026eDatabase()\n            }";
                    if (writable == 0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.android.database.sqlite.SQLiteOpenHelper) self).$parent$getWritableDatabase();
                    api.kotlin.jvm.internal.Intrinsics.e(oA1, o0);
                    block = 3; continue;
                case 2:
                    oA1 = ((api.android.database.sqlite.SQLiteOpenHelper) self).$parent$getReadableDatabase();
                    api.kotlin.jvm.internal.Intrinsics.e(oA1, o0);
                case 3:
                    return oA1;
            }
        }
    }

    /** innerGetDatabase(Z)Landroid/database/sqlite/SQLiteDatabase; */
    public static Object innerGetDatabase(Object self, int writable) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        long l1 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.database.sqlite.SQLiteOpenHelper) self).getDatabaseName();
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o1 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper) self).context;
                    o1 = ((api.android.content.Context) o1).getDatabasePath(o0);
                    o1 = ((api.java.io.File) o1).getParentFile();
                    if (o1 == null) { block = 4; continue; }
                case 2:
                    ((api.java.io.File) o1).mkdirs();
                    i2 = ((api.java.io.File) o1).isDirectory();
                    if (i2 != 0) { block = 4; continue; }
                case 3:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Invalid database parent file, not a directory: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    o2 = "SupportSQLite";
                    api.io.sentry.android.core.SentryLogcatAdapter.f(o2, o1);
                case 4:
                    try {
                        oA1 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper) self).getWritableOrReadableDatabase(writable);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    return oA1;
                case 6:
                    ((api.android.database.sqlite.SQLiteOpenHelper) self).$parent$close();
                    l1 = 500L;
                case 7:
                    try {
                        api.java.lang.Thread.sleep(l1);
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        oA1 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper) self).getWritableOrReadableDatabase(writable);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    return oA1;
                case 10:
                    o1 = caughtError;
                    ((api.android.database.sqlite.SQLiteOpenHelper) self).$parent$close();
                    i2 = (o1 instanceof api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper$CallbackException ? 1 : 0);
                    if (i2 == 0) { block = 19; continue; }
                case 11:
                    o1 = bridge.Runtime.cast(o1, api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper$CallbackException.class);
                    o2 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper$CallbackException) o1).getCause();
                    o1 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper$CallbackException) o1).getCallbackName();
                    o3 = api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper$WhenMappings.$EnumSwitchMapping$0;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i1 = ((int[]) o3)[i1];
                    i3 = 1;
                    if (i1 == i3) { block = 18; continue; }
                case 12:
                    i3 = 2;
                    if (i1 == i3) { block = 18; continue; }
                case 13:
                    i3 = 3;
                    if (i1 == i3) { block = 18; continue; }
                case 14:
                    i3 = 4;
                    if (i1 == i3) { block = 18; continue; }
                case 15:
                    i1 = (o2 instanceof api.android.database.sqlite.SQLiteException ? 1 : 0);
                    if (i1 == 0) { block = 17; continue; }
                case 16:
                    block = 22; continue;
                case 17:
                    throw (Throwable) o2;
                case 18:
                    throw (Throwable) o2;
                case 19:
                    i2 = (o1 instanceof api.android.database.sqlite.SQLiteException ? 1 : 0);
                    if (i2 == 0) { block = 27; continue; }
                case 20:
                    if (o0 == null) { block = 26; continue; }
                case 21:
                    i2 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper) self).allowDataLossOnRecovery;
                    if (i2 == 0) { block = 26; continue; }
                case 22:
                    o1 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper) self).context;
                    ((api.android.content.Context) o1).deleteDatabase(o0);
                case 23:
                    try {
                        oA1 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper) self).getWritableOrReadableDatabase(writable);
                    } catch (caught.api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper$CallbackException error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 24:
                    return oA1;
                case 25:
                    oA1 = caughtError;
                    oA1 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper$CallbackException) oA1).getCause();
                    throw (Throwable) oA1;
                case 26:
                    throw (Throwable) o1;
                case 27:
                    throw (Throwable) o1;
            }
        }
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper) self).lock;
                        i1 = 1;
                        i2 = 0;
                        o2 = null;
                        i3 = 0;
                        o3 = null;
                        api.androidx.sqlite.util.ProcessLock.lock$default(o0, i3, i1, o2);
                        ((api.android.database.sqlite.SQLiteOpenHelper) self).$parent$close();
                        o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper) self).dbRef;
                        ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$DBRefHolder) o0).setDb(o2);
                        ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper) self).opened = i3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper) self).lock;
                    ((api.androidx.sqlite.util.ProcessLock) o0).unlock();
                    return;
                case 2:
                    o0 = caughtError;
                    o1 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper) self).lock;
                    ((api.androidx.sqlite.util.ProcessLock) o1).unlock();
                    throw (Throwable) o0;
            }
        }
    }

    /** getAllowDataLossOnRecovery()Z */
    public static int getAllowDataLossOnRecovery(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper) self).allowDataLossOnRecovery;
        return i0;
    }

    /** getCallback()Landroidx/sqlite/db/SupportSQLiteOpenHelper$Callback; */
    public static Object getCallback(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper) self).callback;
        return o0;
    }

    /** getContext()Landroid/content/Context; */
    public static Object getContext(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper) self).context;
        return o0;
    }

    /** getDbRef()Landroidx/sqlite/db/framework/FrameworkSQLiteOpenHelper$DBRefHolder; */
    public static Object getDbRef(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper) self).dbRef;
        return o0;
    }

    /** getSupportDatabase(Z)Landroidx/sqlite/db/SupportSQLiteDatabase; */
    public static Object getSupportDatabase(Object self, int writable) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper) self).lock;
                        i1 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper) self).opened;
                        i2 = 0;
                        o2 = null;
                        if (i1 != 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 1:
                    try {
                        o1 = ((api.android.database.sqlite.SQLiteOpenHelper) self).getDatabaseName();
                        if (o1 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        i1 = 1;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        oA1 = caughtError;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        i1 = i2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        ((api.androidx.sqlite.util.ProcessLock) o0).lock(i1);
                        ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper) self).migrated = i2;
                        o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper) self).innerGetDatabase(writable);
                        i1 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper) self).migrated;
                        if (i1 == 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper) self).close();
                        oA1 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper) self).getSupportDatabase(writable);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper) self).lock;
                    ((api.androidx.sqlite.util.ProcessLock) o0).unlock();
                    return oA1;
                case 8:
                    try {
                        oA1 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper) self).getWrappedDb(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 9:
                    o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper) self).lock;
                    ((api.androidx.sqlite.util.ProcessLock) o0).unlock();
                    return oA1;
                case 10:
                    o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper) self).lock;
                    ((api.androidx.sqlite.util.ProcessLock) o0).unlock();
                    throw (Throwable) oA1;
            }
        }
    }

    /** getWrappedDb(Landroid/database/sqlite/SQLiteDatabase;)Landroidx/sqlite/db/framework/FrameworkSQLiteDatabase; */
    public static Object getWrappedDb(Object self, Object sqLiteDatabase) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "sqLiteDatabase";
        api.kotlin.jvm.internal.Intrinsics.f(sqLiteDatabase, o0);
        o0 = api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper.Companion;
        o1 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper) self).dbRef;
        sqLiteDatabase = ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper$Companion) o0).getWrappedDb(o1, sqLiteDatabase);
        return sqLiteDatabase;
    }

    /** onConfigure(Landroid/database/sqlite/SQLiteDatabase;)V */
    public static void onConfigure(Object self, Object db) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "db";
                    api.kotlin.jvm.internal.Intrinsics.f(db, o0);
                case 1:
                    try {
                        o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper) self).callback;
                        db = ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper) self).getWrappedDb(db);
                        ((api.androidx.sqlite.db.SupportSQLiteOpenHelper$Callback) o0).onConfigure(db);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return;
                case 3:
                    db = caughtError;
                    o0 = api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper$CallbackException.$allocate();
                    o1 = api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper$CallbackName.ON_CONFIGURE;
                    ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper$CallbackException) o0).$init(o1, db);
                    throw (Throwable) o0;
            }
        }
    }

    /** onCreate(Landroid/database/sqlite/SQLiteDatabase;)V */
    public static void onCreate(Object self, Object sqLiteDatabase) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "sqLiteDatabase";
                    api.kotlin.jvm.internal.Intrinsics.f(sqLiteDatabase, o0);
                case 1:
                    try {
                        o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper) self).callback;
                        sqLiteDatabase = ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper) self).getWrappedDb(sqLiteDatabase);
                        ((api.androidx.sqlite.db.SupportSQLiteOpenHelper$Callback) o0).onCreate(sqLiteDatabase);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return;
                case 3:
                    sqLiteDatabase = caughtError;
                    o0 = api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper$CallbackException.$allocate();
                    o1 = api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper$CallbackName.ON_CREATE;
                    ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper$CallbackException) o0).$init(o1, sqLiteDatabase);
                    throw (Throwable) o0;
            }
        }
    }

    /** onDowngrade(Landroid/database/sqlite/SQLiteDatabase;II)V */
    public static void onDowngrade(Object self, Object db, int oldVersion, int newVersion) throws Throwable {
        Object o0 = null, oA2 = null, oA3 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "db";
                    api.kotlin.jvm.internal.Intrinsics.f(db, o0);
                    i0 = 1;
                    ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper) self).migrated = i0;
                case 1:
                    try {
                        o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper) self).callback;
                        db = ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper) self).getWrappedDb(db);
                        ((api.androidx.sqlite.db.SupportSQLiteOpenHelper$Callback) o0).onDowngrade(db, oldVersion, newVersion);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return;
                case 3:
                    db = caughtError;
                    oA2 = api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper$CallbackException.$allocate();
                    oA3 = api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper$CallbackName.ON_DOWNGRADE;
                    ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper$CallbackException) oA2).$init(oA3, db);
                    throw (Throwable) oA2;
            }
        }
    }

    /** onOpen(Landroid/database/sqlite/SQLiteDatabase;)V */
    public static void onOpen(Object self, Object db) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "db";
                    api.kotlin.jvm.internal.Intrinsics.f(db, o0);
                    i0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper) self).migrated;
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    try {
                        o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper) self).callback;
                        db = ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper) self).getWrappedDb(db);
                        ((api.androidx.sqlite.db.SupportSQLiteOpenHelper$Callback) o0).onOpen(db);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    db = caughtError;
                    o0 = api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper$CallbackException.$allocate();
                    o1 = api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper$CallbackName.ON_OPEN;
                    ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper$CallbackException) o0).$init(o1, db);
                    throw (Throwable) o0;
                case 4:
                    iA1 = 1;
                    ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper) self).opened = iA1;
                    return;
            }
        }
    }

    /** onUpgrade(Landroid/database/sqlite/SQLiteDatabase;II)V */
    public static void onUpgrade(Object self, Object sqLiteDatabase, int oldVersion, int newVersion) throws Throwable {
        Object o0 = null, oA2 = null, oA3 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "sqLiteDatabase";
                    api.kotlin.jvm.internal.Intrinsics.f(sqLiteDatabase, o0);
                    i0 = 1;
                    ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper) self).migrated = i0;
                case 1:
                    try {
                        o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper) self).callback;
                        sqLiteDatabase = ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper) self).getWrappedDb(sqLiteDatabase);
                        ((api.androidx.sqlite.db.SupportSQLiteOpenHelper$Callback) o0).onUpgrade(sqLiteDatabase, oldVersion, newVersion);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return;
                case 3:
                    sqLiteDatabase = caughtError;
                    oA2 = api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper$CallbackException.$allocate();
                    oA3 = api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper$CallbackName.ON_UPGRADE;
                    ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper$CallbackException) oA2).$init(oA3, sqLiteDatabase);
                    throw (Throwable) oA2;
            }
        }
    }
}
