package lowered.androidx.room;

/** SQLiteCopyOpenHelper.kt (androidx.room.SQLiteCopyOpenHelper) */
public final class SQLiteCopyOpenHelper {
    /** Landroid/content/Context; */
    public Object context;
    public String copyFromAssetPath;
    /** Ljava/io/File; */
    public Object copyFromFile;
    /** Ljava/util/concurrent/Callable; */
    public Object copyFromInputStream;
    /** Landroidx/room/DatabaseConfiguration; */
    public Object databaseConfiguration;
    public int databaseVersion;
    /** Landroidx/sqlite/db/SupportSQLiteOpenHelper; */
    public Object delegate;
    public boolean verified;

    /** <init>(Landroid/content/Context;Ljava/lang/String;Ljava/io/File;Ljava/util/concurrent/Callable;ILandroidx/sqlite/db/SupportSQLiteOpenHelper;)V */
    public static void initialize(Object self, Object context, Object copyFromAssetPath, Object copyFromFile, Object copyFromInputStream, int databaseVersion, Object delegate) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        o0 = "delegate";
        api.kotlin.jvm.internal.Intrinsics.f(delegate, o0);
        ((api.java.lang.Object) self).$init();
        ((api.androidx.room.SQLiteCopyOpenHelper) self).context = context;
        ((api.androidx.room.SQLiteCopyOpenHelper) self).copyFromAssetPath = copyFromAssetPath;
        ((api.androidx.room.SQLiteCopyOpenHelper) self).copyFromFile = copyFromFile;
        ((api.androidx.room.SQLiteCopyOpenHelper) self).copyFromInputStream = copyFromInputStream;
        ((api.androidx.room.SQLiteCopyOpenHelper) self).databaseVersion = databaseVersion;
        ((api.androidx.room.SQLiteCopyOpenHelper) self).delegate = delegate;
        return;
    }

    /** copyDatabaseFile(Ljava/io/File;Z)V */
    public static void copyDatabaseFile(Object self, Object destinationFile, int writable) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA2 = null;
        int i0 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.room.SQLiteCopyOpenHelper) self).copyFromAssetPath;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.room.SQLiteCopyOpenHelper) self).context;
                    o0 = ((api.android.content.Context) o0).getAssets();
                    o1 = ((api.androidx.room.SQLiteCopyOpenHelper) self).copyFromAssetPath;
                    o0 = ((api.android.content.res.AssetManager) o0).open(o1);
                    o0 = api.java.nio.channels.Channels.newChannel(o0);
                    o1 = "newChannel(context.assets.open(copyFromAssetPath))";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    block = 7; continue;
                case 2:
                    o0 = ((api.androidx.room.SQLiteCopyOpenHelper) self).copyFromFile;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = api.java.io.FileInputStream.$allocate();
                    o1 = ((api.androidx.room.SQLiteCopyOpenHelper) self).copyFromFile;
                    ((api.java.io.FileInputStream) o0).$init(o1);
                    o0 = api.io.sentry.instrumentation.file.SentryFileInputStream$b.a(o0, o1);
                    o0 = ((api.java.io.FileInputStream) o0).getChannel();
                    o1 = "FileInputStream(copyFromFile).channel";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    block = 7; continue;
                case 4:
                    o0 = ((api.androidx.room.SQLiteCopyOpenHelper) self).copyFromInputStream;
                    if (o0 == null) { block = 16; continue; }
                case 5:
                    try {
                        o0 = ((api.java.util.concurrent.Callable) o0).call();
                        o0 = bridge.Runtime.cast(o0, api.java.io.InputStream.class);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 6:
                    o0 = api.java.nio.channels.Channels.newChannel(o0);
                    o1 = "newChannel(inputStream)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                case 7:
                    o1 = ((api.androidx.room.SQLiteCopyOpenHelper) self).context;
                    o1 = ((api.android.content.Context) o1).getCacheDir();
                    o2 = "room-copy-helper";
                    o3 = ".tmp";
                    o1 = api.java.io.File.createTempFile(o2, o3, o1);
                    ((api.java.io.File) o1).deleteOnExit();
                    o2 = api.java.io.FileOutputStream.$allocate();
                    ((api.java.io.FileOutputStream) o2).$init(o1);
                    o2 = api.io.sentry.instrumentation.file.SentryFileOutputStream$b.a(o2, o1);
                    o2 = ((api.java.io.FileOutputStream) o2).getChannel();
                    o3 = "output";
                    api.kotlin.jvm.internal.Intrinsics.e(o2, o3);
                    api.androidx.room.util.FileUtil.copy(o0, o2);
                    o0 = ((api.java.io.File) destinationFile).getParentFile();
                    if (o0 == null) { block = 12; continue; }
                case 8:
                    i2 = ((api.java.io.File) o0).exists();
                    if (i2 != 0) { block = 12; continue; }
                case 9:
                    i0 = ((api.java.io.File) o0).mkdirs();
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    oA2 = api.java.io.IOException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Failed to create directories for ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    destinationFile = ((api.java.io.File) destinationFile).getAbsolutePath();
                    ((api.java.lang.StringBuilder) o0).append(destinationFile);
                    destinationFile = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.io.IOException) oA2).$init(destinationFile);
                    throw (Throwable) oA2;
                case 12:
                    o0 = "intermediateFile";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o0);
                    ((api.androidx.room.SQLiteCopyOpenHelper) self).dispatchOnOpenPrepackagedDatabase(o1, writable);
                    writable = ((api.java.io.File) o1).renameTo(destinationFile);
                    if (writable == 0) { block = 14; continue; }
                case 13:
                    return;
                case 14:
                    oA2 = api.java.io.IOException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "Failed to move intermediate file (";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o1 = ((api.java.io.File) o1).getAbsolutePath();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ") to destination (";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    destinationFile = ((api.java.io.File) destinationFile).getAbsolutePath();
                    ((api.java.lang.StringBuilder) o0).append(destinationFile);
                    destinationFile = ").";
                    ((api.java.lang.StringBuilder) o0).append(destinationFile);
                    destinationFile = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.io.IOException) oA2).$init(destinationFile);
                    throw (Throwable) oA2;
                case 15:
                    destinationFile = caughtError;
                    oA2 = api.java.io.IOException.$allocate();
                    o0 = "inputStreamCallable exception on call";
                    ((api.java.io.IOException) oA2).$init(o0, destinationFile);
                    throw (Throwable) oA2;
                case 16:
                    destinationFile = api.java.lang.IllegalStateException.$allocate();
                    oA2 = "copyFromAssetPath, copyFromFile and copyFromInputStream are all null!";
                    ((api.java.lang.IllegalStateException) destinationFile).$init(oA2);
                    throw (Throwable) destinationFile;
            }
        }
    }

    /** createFrameworkOpenHelper(Ljava/io/File;)Landroidx/sqlite/db/SupportSQLiteOpenHelper; */
    public static Object createFrameworkOpenHelper(Object self, Object databaseFile) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        i0 = api.androidx.room.util.DBUtil.readVersion(databaseFile);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    o1 = api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelperFactory.$allocate();
                    ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelperFactory) o1).$init();
                    o2 = api.androidx.sqlite.db.SupportSQLiteOpenHelper$Configuration.Companion;
                    o3 = ((api.androidx.room.SQLiteCopyOpenHelper) self).context;
                    o2 = ((api.androidx.sqlite.db.SupportSQLiteOpenHelper$Configuration$Companion) o2).builder(o3);
                    databaseFile = ((api.java.io.File) databaseFile).getAbsolutePath();
                    databaseFile = ((api.androidx.sqlite.db.SupportSQLiteOpenHelper$Configuration$Builder) o2).name(databaseFile);
                    i2 = 1;
                    i2 = api.H6.l.c(i0, i2);
                    o3 = api.androidx.room.SQLiteCopyOpenHelper$createFrameworkOpenHelper$configuration$1.$allocate();
                    ((api.androidx.room.SQLiteCopyOpenHelper$createFrameworkOpenHelper$configuration$1) o3).$init(i0, i2);
                    databaseFile = ((api.androidx.sqlite.db.SupportSQLiteOpenHelper$Configuration$Builder) databaseFile).callback(o3);
                    databaseFile = ((api.androidx.sqlite.db.SupportSQLiteOpenHelper$Configuration$Builder) databaseFile).build();
                    databaseFile = ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelperFactory) o1).create(databaseFile);
                    return databaseFile;
                case 2:
                    databaseFile = caughtError;
                    o0 = api.java.lang.RuntimeException.$allocate();
                    o1 = "Malformed database file, unable to read version.";
                    ((api.java.lang.RuntimeException) o0).$init(o1, databaseFile);
                    throw (Throwable) o0;
            }
        }
    }

    /** dispatchOnOpenPrepackagedDatabase(Ljava/io/File;Z)V */
    public static void dispatchOnOpenPrepackagedDatabase(Object self, Object databaseFile, int writable) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.room.SQLiteCopyOpenHelper) self).databaseConfiguration;
                    o1 = "databaseConfiguration";
                    i2 = 0;
                    o2 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    api.kotlin.jvm.internal.Intrinsics.w(o1);
                    o0 = o2;
                case 2:
                    o0 = ((api.androidx.room.DatabaseConfiguration) o0).prepackagedDatabaseCallback;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    databaseFile = ((api.androidx.room.SQLiteCopyOpenHelper) self).createFrameworkOpenHelper(databaseFile);
                    if (writable == 0) { block = 7; continue; }
                case 5:
                    try {
                        oA2 = ((api.androidx.sqlite.db.SupportSQLiteOpenHelper) databaseFile).getWritableDatabase();
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        oA2 = caughtError;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        oA2 = ((api.androidx.sqlite.db.SupportSQLiteOpenHelper) databaseFile).getReadableDatabase();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        o0 = ((api.androidx.room.SQLiteCopyOpenHelper) self).databaseConfiguration;
                        if (o0 != null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    try {
                        api.kotlin.jvm.internal.Intrinsics.w(o1);
                        o0 = o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    try {
                        o0 = ((api.androidx.room.DatabaseConfiguration) o0).prepackagedDatabaseCallback;
                        api.kotlin.jvm.internal.Intrinsics.c(o0);
                        ((api.androidx.room.RoomDatabase$PrepackagedDatabaseCallback) o0).onOpenPrepackagedDatabase(oA2);
                        oA2 = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 11:
                    api.y6.Closeable.a(databaseFile, o2);
                    return;
                case 12:
                    try {
                        throw (Throwable) oA2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 13:
                    o0 = caughtError;
                    api.y6.Closeable.a(databaseFile, oA2);
                    throw (Throwable) o0;
            }
        }
    }

    /** verifyDatabaseFile(Z)V */
    public static void verifyDatabaseFile(Object self, int writable) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, oA1 = null;
        int i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "ROOM";
                    o1 = ((api.androidx.room.SQLiteCopyOpenHelper) self).getDatabaseName();
                    if (o1 == null) { block = 33; continue; }
                case 1:
                    o2 = ((api.androidx.room.SQLiteCopyOpenHelper) self).context;
                    o2 = ((api.android.content.Context) o2).getDatabasePath(o1);
                    o3 = ((api.androidx.room.SQLiteCopyOpenHelper) self).databaseConfiguration;
                    o4 = "databaseConfiguration";
                    i5 = 0;
                    o5 = null;
                    if (o3 != null) { block = 3; continue; }
                case 2:
                    api.kotlin.jvm.internal.Intrinsics.w(o4);
                    o3 = o5;
                case 3:
                    i3 = ((api.androidx.room.DatabaseConfiguration) o3).multiInstanceInvalidation;
                    o6 = api.androidx.sqlite.util.ProcessLock.$allocate();
                    o7 = ((api.androidx.room.SQLiteCopyOpenHelper) self).context;
                    o7 = ((api.android.content.Context) o7).getFilesDir();
                    o8 = "context.filesDir";
                    api.kotlin.jvm.internal.Intrinsics.e(o7, o8);
                    ((api.androidx.sqlite.util.ProcessLock) o6).$init(o1, o7, i3);
                    i3 = 0;
                    o3 = null;
                    i7 = 1;
                case 4:
                    try {
                        api.androidx.sqlite.util.ProcessLock.lock$default(o6, i3, i7, o5);
                        i3 = ((api.java.io.File) o2).exists();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    o7 = "Unable to copy database file.";
                    o8 = "databaseFile";
                    if (i3 != 0) { block = 11; continue; }
                case 6:
                    try {
                        api.kotlin.jvm.internal.Intrinsics.e(o2, o8);
                        ((api.androidx.room.SQLiteCopyOpenHelper) self).copyDatabaseFile(o2, writable);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    ((api.androidx.sqlite.util.ProcessLock) o6).unlock();
                    return;
                case 8:
                    oA1 = caughtError;
                    block = 32; continue;
                case 9:
                    oA1 = caughtError;
                case 10:
                    try {
                        o0 = api.java.lang.RuntimeException.$allocate();
                        ((api.java.lang.RuntimeException) o0).$init(o7, oA1);
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 11:
                    try {
                        api.kotlin.jvm.internal.Intrinsics.e(o2, o8);
                        i3 = api.androidx.room.util.DBUtil.readVersion(o2);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 29; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 12:
                    try {
                        i8 = ((api.androidx.room.SQLiteCopyOpenHelper) self).databaseVersion;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 13:
                    if (i3 != i8) { block = 15; continue; }
                case 14:
                    ((api.androidx.sqlite.util.ProcessLock) o6).unlock();
                    return;
                case 15:
                    try {
                        o8 = ((api.androidx.room.SQLiteCopyOpenHelper) self).databaseConfiguration;
                        if (o8 != null) { block = 17; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 16:
                    try {
                        api.kotlin.jvm.internal.Intrinsics.w(o4);
                        block = 18; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 17:
                    try {
                        o5 = o8;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 18:
                    try {
                        i4 = ((api.androidx.room.SQLiteCopyOpenHelper) self).databaseVersion;
                        i3 = ((api.androidx.room.DatabaseConfiguration) o5).isMigrationRequired(i3, i4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 19:
                    if (i3 == 0) { block = 21; continue; }
                case 20:
                    ((api.androidx.sqlite.util.ProcessLock) o6).unlock();
                    return;
                case 21:
                    try {
                        o3 = ((api.androidx.room.SQLiteCopyOpenHelper) self).context;
                        i3 = ((api.android.content.Context) o3).deleteDatabase(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 22:
                    if (i3 == 0) { block = 27; continue; }
                case 23:
                    try {
                        ((api.androidx.room.SQLiteCopyOpenHelper) self).copyDatabaseFile(o2, writable);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 25; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 24:
                    block = 28; continue;
                case 25:
                    oA1 = caughtError;
                case 26:
                    try {
                        api.io.sentry.android.core.SentryLogcatAdapter.g(o0, o7, oA1);
                        block = 28; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 27:
                    try {
                        oA1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) oA1).$init();
                        o2 = "Failed to delete database file (";
                        ((api.java.lang.StringBuilder) oA1).append(o2);
                        ((api.java.lang.StringBuilder) oA1).append(o1);
                        o1 = ") for a copy destructive migration.";
                        ((api.java.lang.StringBuilder) oA1).append(o1);
                        oA1 = ((api.java.lang.StringBuilder) oA1).$toString();
                        api.io.sentry.android.core.SentryLogcatAdapter.f(o0, oA1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 28:
                    ((api.androidx.sqlite.util.ProcessLock) o6).unlock();
                    return;
                case 29:
                    oA1 = caughtError;
                case 30:
                    try {
                        o1 = "Unable to read database version.";
                        api.io.sentry.android.core.SentryLogcatAdapter.g(o0, o1, oA1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 31:
                    ((api.androidx.sqlite.util.ProcessLock) o6).unlock();
                    return;
                case 32:
                    ((api.androidx.sqlite.util.ProcessLock) o6).unlock();
                    throw (Throwable) oA1;
                case 33:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "Required value was null.";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalStateException) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.androidx.room.SQLiteCopyOpenHelper) self).getDelegate();
                        ((api.androidx.sqlite.db.SupportSQLiteOpenHelper) o0).close();
                        i0 = 0;
                        o0 = null;
                        ((api.androidx.room.SQLiteCopyOpenHelper) self).verified = i0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return;
                case 3:
                    o0 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** getDatabaseName()Ljava/lang/String; */
    public static Object getDatabaseName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.room.SQLiteCopyOpenHelper) self).getDelegate();
        o0 = ((api.androidx.sqlite.db.SupportSQLiteOpenHelper) o0).getDatabaseName();
        return o0;
    }

    /** getDelegate()Landroidx/sqlite/db/SupportSQLiteOpenHelper; */
    public static Object getDelegate(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.room.SQLiteCopyOpenHelper) self).delegate;
        return o0;
    }

    /** getReadableDatabase()Landroidx/sqlite/db/SupportSQLiteDatabase; */
    public static Object getReadableDatabase(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.room.SQLiteCopyOpenHelper) self).verified;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.room.SQLiteCopyOpenHelper) self).verifyDatabaseFile(i0);
                    i0 = 1;
                    ((api.androidx.room.SQLiteCopyOpenHelper) self).verified = i0;
                case 2:
                    o0 = ((api.androidx.room.SQLiteCopyOpenHelper) self).getDelegate();
                    o0 = ((api.androidx.sqlite.db.SupportSQLiteOpenHelper) o0).getReadableDatabase();
                    return o0;
            }
        }
    }

    /** getWritableDatabase()Landroidx/sqlite/db/SupportSQLiteDatabase; */
    public static Object getWritableDatabase(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.room.SQLiteCopyOpenHelper) self).verified;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    ((api.androidx.room.SQLiteCopyOpenHelper) self).verifyDatabaseFile(i0);
                    ((api.androidx.room.SQLiteCopyOpenHelper) self).verified = i0;
                case 2:
                    o0 = ((api.androidx.room.SQLiteCopyOpenHelper) self).getDelegate();
                    o0 = ((api.androidx.sqlite.db.SupportSQLiteOpenHelper) o0).getWritableDatabase();
                    return o0;
            }
        }
    }

    /** setDatabaseConfiguration(Landroidx/room/DatabaseConfiguration;)V */
    public static void setDatabaseConfiguration(Object self, Object databaseConfiguration) throws Throwable {
        Object o0 = null;
        o0 = "databaseConfiguration";
        api.kotlin.jvm.internal.Intrinsics.f(databaseConfiguration, o0);
        ((api.androidx.room.SQLiteCopyOpenHelper) self).databaseConfiguration = databaseConfiguration;
        return;
    }

    /** setWriteAheadLoggingEnabled(Z)V */
    public static void setWriteAheadLoggingEnabled(Object self, int enabled) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.room.SQLiteCopyOpenHelper) self).getDelegate();
        ((api.androidx.sqlite.db.SupportSQLiteOpenHelper) o0).setWriteAheadLoggingEnabled(enabled);
        return;
    }
}
