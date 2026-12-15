package lowered.androidx.room;

/** RoomDatabase.kt (androidx.room.RoomDatabase$Builder) */
public final class RoomDatabase$Builder {
    public boolean allowDestructiveMigrationOnDowngrade;
    public boolean allowMainThreadQueries;
    /** Ljava/util/concurrent/TimeUnit; */
    public Object autoCloseTimeUnit;
    public long autoCloseTimeout;
    /** Ljava/util/List; */
    public Object autoMigrationSpecs;
    /** Ljava/util/List; */
    public Object callbacks;
    /** Landroid/content/Context; */
    public Object context;
    public String copyFromAssetPath;
    /** Ljava/io/File; */
    public Object copyFromFile;
    /** Ljava/util/concurrent/Callable; */
    public Object copyFromInputStream;
    /** Landroidx/sqlite/db/SupportSQLiteOpenHelper$Factory; */
    public Object factory;
    /** Landroidx/room/RoomDatabase$JournalMode; */
    public Object journalMode;
    /** Ljava/lang/Class; */
    public Object klass;
    /** Landroidx/room/RoomDatabase$MigrationContainer; */
    public Object migrationContainer;
    /** Ljava/util/Set; */
    public Object migrationStartAndEndVersions;
    /** Ljava/util/Set; */
    public Object migrationsNotRequiredFrom;
    /** Landroid/content/Intent; */
    public Object multiInstanceInvalidationIntent;
    public String name;
    /** Landroidx/room/RoomDatabase$PrepackagedDatabaseCallback; */
    public Object prepackagedDatabaseCallback;
    /** Landroidx/room/RoomDatabase$QueryCallback; */
    public Object queryCallback;
    /** Ljava/util/concurrent/Executor; */
    public Object queryCallbackExecutor;
    /** Ljava/util/concurrent/Executor; */
    public Object queryExecutor;
    public boolean requireMigration;
    /** Ljava/util/concurrent/Executor; */
    public Object transactionExecutor;
    /** Ljava/util/List; */
    public Object typeConverters;

    /** <init>(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;)V */
    public static void initialize(Object self, Object context, Object klass, Object name) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        long lA1 = 0L;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        o0 = "klass";
        api.kotlin.jvm.internal.Intrinsics.f(klass, o0);
        ((api.java.lang.Object) self).$init();
        ((api.androidx.room.RoomDatabase$Builder) self).context = context;
        ((api.androidx.room.RoomDatabase$Builder) self).klass = klass;
        ((api.androidx.room.RoomDatabase$Builder) self).name = name;
        context = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) context).$init();
        ((api.androidx.room.RoomDatabase$Builder) self).callbacks = context;
        context = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) context).$init();
        ((api.androidx.room.RoomDatabase$Builder) self).typeConverters = context;
        context = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) context).$init();
        ((api.androidx.room.RoomDatabase$Builder) self).autoMigrationSpecs = context;
        context = api.androidx.room.RoomDatabase$JournalMode.AUTOMATIC;
        ((api.androidx.room.RoomDatabase$Builder) self).journalMode = context;
        iA1 = 1;
        ((api.androidx.room.RoomDatabase$Builder) self).requireMigration = iA1;
        lA1 = -1L;
        ((api.androidx.room.RoomDatabase$Builder) self).autoCloseTimeout = lA1;
        context = api.androidx.room.RoomDatabase$MigrationContainer.$allocate();
        ((api.androidx.room.RoomDatabase$MigrationContainer) context).$init();
        ((api.androidx.room.RoomDatabase$Builder) self).migrationContainer = context;
        context = api.java.util.LinkedHashSet.$allocate();
        ((api.java.util.LinkedHashSet) context).$init();
        ((api.androidx.room.RoomDatabase$Builder) self).migrationsNotRequiredFrom = context;
        return;
    }

    /** addAutoMigrationSpec(Landroidx/room/migration/AutoMigrationSpec;)Landroidx/room/RoomDatabase$Builder; */
    public static Object addAutoMigrationSpec(Object self, Object autoMigrationSpec) throws Throwable {
        Object o0 = null;
        o0 = "autoMigrationSpec";
        api.kotlin.jvm.internal.Intrinsics.f(autoMigrationSpec, o0);
        o0 = ((api.androidx.room.RoomDatabase$Builder) self).autoMigrationSpecs;
        ((api.java.util.List) o0).add(autoMigrationSpec);
        return self;
    }

    /** addCallback(Landroidx/room/RoomDatabase$Callback;)Landroidx/room/RoomDatabase$Builder; */
    public static Object addCallback(Object self, Object callback) throws Throwable {
        Object o0 = null;
        o0 = "callback";
        api.kotlin.jvm.internal.Intrinsics.f(callback, o0);
        o0 = ((api.androidx.room.RoomDatabase$Builder) self).callbacks;
        ((api.java.util.List) o0).add(callback);
        return self;
    }

    /** addMigrations([Landroidx/room/migration/Migration;)Landroidx/room/RoomDatabase$Builder; */
    public static Object addMigrations(Object self, Object migrations) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "migrations";
                    api.kotlin.jvm.internal.Intrinsics.f(migrations, o0);
                    o0 = ((api.androidx.room.RoomDatabase$Builder) self).migrationStartAndEndVersions;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o0).$init();
                    ((api.androidx.room.RoomDatabase$Builder) self).migrationStartAndEndVersions = o0;
                case 2:
                    i0 = java.lang.reflect.Array.getLength(migrations);
                    i1 = 0;
                    o1 = null;
                case 3:
                    if (i1 >= i0) { block = 5; continue; }
                case 4:
                    o2 = ((Object[]) migrations)[i1];
                    o3 = ((api.androidx.room.RoomDatabase$Builder) self).migrationStartAndEndVersions;
                    api.kotlin.jvm.internal.Intrinsics.c(o3);
                    i4 = ((api.androidx.room.migration.Migration) o2).startVersion;
                    o4 = api.java.lang.Integer.valueOf(i4);
                    ((api.java.util.Set) o3).add(o4);
                    o3 = ((api.androidx.room.RoomDatabase$Builder) self).migrationStartAndEndVersions;
                    api.kotlin.jvm.internal.Intrinsics.c(o3);
                    i2 = ((api.androidx.room.migration.Migration) o2).endVersion;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    ((api.java.util.Set) o3).add(o2);
                    i1 = i1 + 1;
                    block = 3; continue;
                case 5:
                    o0 = ((api.androidx.room.RoomDatabase$Builder) self).migrationContainer;
                    i1 = java.lang.reflect.Array.getLength(migrations);
                    migrations = api.java.util.Arrays.copyOf$2(migrations, i1);
                    migrations = bridge.Runtime.cast(migrations, api.androidx.room.migration.Migration[].class);
                    ((api.androidx.room.RoomDatabase$MigrationContainer) o0).addMigrations(migrations);
                    return self;
            }
        }
    }

    /** addTypeConverter(Ljava/lang/Object;)Landroidx/room/RoomDatabase$Builder; */
    public static Object addTypeConverter(Object self, Object typeConverter) throws Throwable {
        Object o0 = null;
        o0 = "typeConverter";
        api.kotlin.jvm.internal.Intrinsics.f(typeConverter, o0);
        o0 = ((api.androidx.room.RoomDatabase$Builder) self).typeConverters;
        ((api.java.util.List) o0).add(typeConverter);
        return self;
    }

    /** allowMainThreadQueries()Landroidx/room/RoomDatabase$Builder; */
    public static Object allowMainThreadQueries(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.androidx.room.RoomDatabase$Builder) self).allowMainThreadQueries = i0;
        return self;
    }

    /** build()Landroidx/room/RoomDatabase; */
    public static Object build(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0, i14 = 0, i15 = 0;
        long l4 = 0L, l5 = 0L, l6 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.androidx.room.RoomDatabase$Builder) o0).queryExecutor;
                    if (o1 != null) { block = 3; continue; }
                case 1:
                    o2 = ((api.androidx.room.RoomDatabase$Builder) o0).transactionExecutor;
                    if (o2 != null) { block = 3; continue; }
                case 2:
                    o1 = api.androidx.arch.core.executor.ArchTaskExecutor.getIOThreadExecutor();
                    ((api.androidx.room.RoomDatabase$Builder) o0).transactionExecutor = o1;
                    ((api.androidx.room.RoomDatabase$Builder) o0).queryExecutor = o1;
                    block = 8; continue;
                case 3:
                    if (o1 == null) { block = 6; continue; }
                case 4:
                    o2 = ((api.androidx.room.RoomDatabase$Builder) o0).transactionExecutor;
                    if (o2 != null) { block = 6; continue; }
                case 5:
                    ((api.androidx.room.RoomDatabase$Builder) o0).transactionExecutor = o1;
                    block = 8; continue;
                case 6:
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    o1 = ((api.androidx.room.RoomDatabase$Builder) o0).transactionExecutor;
                    ((api.androidx.room.RoomDatabase$Builder) o0).queryExecutor = o1;
                case 8:
                    o1 = ((api.androidx.room.RoomDatabase$Builder) o0).migrationStartAndEndVersions;
                    i2 = 1;
                    if (o1 == null) { block = 14; continue; }
                case 9:
                    api.kotlin.jvm.internal.Intrinsics.c(o1);
                    o1 = ((api.java.util.Set) o1).iterator();
                case 10:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 14; continue; }
                case 11:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Number.class);
                    i3 = ((api.java.lang.Number) o3).intValue();
                    o4 = ((api.androidx.room.RoomDatabase$Builder) o0).migrationsNotRequiredFrom;
                    o5 = api.java.lang.Integer.valueOf(i3);
                    i4 = ((api.java.util.Set) o4).contains(o5);
                    i4 = i4 ^ i2;
                    if (i4 == 0) { block = 13; continue; }
                case 12:
                    block = 10; continue;
                case 13:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Inconsistency detected. A Migration was supplied to addMigration(Migration... migrations) that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(int... startVersions). Start version: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(i3);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    o2 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = ((api.java.lang.Object) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o2).$init(o1);
                    throw (Throwable) o2;
                case 14:
                    o1 = ((api.androidx.room.RoomDatabase$Builder) o0).factory;
                    if (o1 != null) { block = 16; continue; }
                case 15:
                    o1 = api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelperFactory.$allocate();
                    ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelperFactory) o1).$init();
                case 16:
                    o3 = "Required value was null.";
                    if (o1 == null) { block = 42; continue; }
                case 17:
                    l4 = ((api.androidx.room.RoomDatabase$Builder) o0).autoCloseTimeout;
                    l6 = 0L;
                    i4 = Long.compare(l4, l6);
                    if (i4 <= 0) { block = 25; continue; }
                case 18:
                    o4 = ((api.androidx.room.RoomDatabase$Builder) o0).name;
                    if (o4 == null) { block = 24; continue; }
                case 19:
                    o4 = api.androidx.room.AutoCloser.$allocate();
                    l5 = ((api.androidx.room.RoomDatabase$Builder) o0).autoCloseTimeout;
                    o7 = ((api.androidx.room.RoomDatabase$Builder) o0).autoCloseTimeUnit;
                    if (o7 == null) { block = 23; continue; }
                case 20:
                    o8 = ((api.androidx.room.RoomDatabase$Builder) o0).queryExecutor;
                    if (o8 == null) { block = 22; continue; }
                case 21:
                    ((api.androidx.room.AutoCloser) o4).$init(l5, o7, o8);
                    o5 = api.androidx.room.AutoClosingRoomOpenHelperFactory.$allocate();
                    ((api.androidx.room.AutoClosingRoomOpenHelperFactory) o5).$init(o1, o4);
                    o1 = o5;
                    block = 25; continue;
                case 22:
                    o1 = api.java.lang.IllegalArgumentException.$allocate();
                    o2 = ((api.java.lang.Object) o3).$toString();
                    ((api.java.lang.IllegalArgumentException) o1).$init(o2);
                    throw (Throwable) o1;
                case 23:
                    o1 = api.java.lang.IllegalArgumentException.$allocate();
                    o2 = ((api.java.lang.Object) o3).$toString();
                    ((api.java.lang.IllegalArgumentException) o1).$init(o2);
                    throw (Throwable) o1;
                case 24:
                    o1 = api.java.lang.IllegalArgumentException.$allocate();
                    o2 = "Cannot create auto-closing database for an in-memory database.";
                    o2 = ((api.java.lang.Object) o2).$toString();
                    ((api.java.lang.IllegalArgumentException) o1).$init(o2);
                    throw (Throwable) o1;
                case 25:
                    o4 = ((api.androidx.room.RoomDatabase$Builder) o0).copyFromAssetPath;
                    if (o4 != null) { block = 28; continue; }
                case 26:
                    o5 = ((api.androidx.room.RoomDatabase$Builder) o0).copyFromFile;
                    if (o5 != null) { block = 28; continue; }
                case 27:
                    o5 = ((api.androidx.room.RoomDatabase$Builder) o0).copyFromInputStream;
                    if (o5 == null) { block = 43; continue; }
                case 28:
                    o5 = ((api.androidx.room.RoomDatabase$Builder) o0).name;
                    if (o5 == null) { block = 41; continue; }
                case 29:
                    i5 = 0;
                    o5 = null;
                    if (o4 != null) { block = 31; continue; }
                case 30:
                    i6 = i5;
                    block = 32; continue;
                case 31:
                    i6 = i2;
                case 32:
                    o7 = ((api.androidx.room.RoomDatabase$Builder) o0).copyFromFile;
                    if (o7 != null) { block = 34; continue; }
                case 33:
                    i8 = i5;
                    block = 35; continue;
                case 34:
                    i8 = i2;
                case 35:
                    o9 = ((api.androidx.room.RoomDatabase$Builder) o0).copyFromInputStream;
                    if (o9 != null) { block = 37; continue; }
                case 36:
                    block = 38; continue;
                case 37:
                    i5 = i2;
                case 38:
                    i6 = i6 + i8;
                    i6 = i6 + i5;
                    if (i6 != i2) { block = 40; continue; }
                case 39:
                    o2 = api.androidx.room.SQLiteCopyOpenHelperFactory.$allocate();
                    ((api.androidx.room.SQLiteCopyOpenHelperFactory) o2).$init(o4, o7, o9, o1);
                    o1 = o2;
                    block = 43; continue;
                case 40:
                    o1 = api.java.lang.IllegalArgumentException.$allocate();
                    o2 = "More than one of createFromAsset(), createFromInputStream(), and createFromFile() were called on this Builder, but the database can only be created using one of the three configurations.";
                    o2 = ((api.java.lang.Object) o2).$toString();
                    ((api.java.lang.IllegalArgumentException) o1).$init(o2);
                    throw (Throwable) o1;
                case 41:
                    o1 = api.java.lang.IllegalArgumentException.$allocate();
                    o2 = "Cannot create from asset or file for an in-memory database.";
                    o2 = ((api.java.lang.Object) o2).$toString();
                    ((api.java.lang.IllegalArgumentException) o1).$init(o2);
                    throw (Throwable) o1;
                case 42:
                    i1 = 0;
                    o1 = null;
                case 43:
                    if (o1 == null) { block = 56; continue; }
                case 44:
                    o2 = ((api.androidx.room.RoomDatabase$Builder) o0).queryCallback;
                    if (o2 == null) { block = 50; continue; }
                case 45:
                    o4 = api.androidx.room.QueryInterceptorOpenHelperFactory.$allocate();
                    o5 = ((api.androidx.room.RoomDatabase$Builder) o0).queryCallbackExecutor;
                    if (o5 == null) { block = 49; continue; }
                case 46:
                    if (o2 == null) { block = 48; continue; }
                case 47:
                    ((api.androidx.room.QueryInterceptorOpenHelperFactory) o4).$init(o1, o5, o2);
                    o6 = o4;
                    block = 51; continue;
                case 48:
                    o1 = api.java.lang.IllegalArgumentException.$allocate();
                    o2 = ((api.java.lang.Object) o3).$toString();
                    ((api.java.lang.IllegalArgumentException) o1).$init(o2);
                    throw (Throwable) o1;
                case 49:
                    o1 = api.java.lang.IllegalArgumentException.$allocate();
                    o2 = ((api.java.lang.Object) o3).$toString();
                    ((api.java.lang.IllegalArgumentException) o1).$init(o2);
                    throw (Throwable) o1;
                case 50:
                    o6 = o1;
                case 51:
                    o1 = api.androidx.room.DatabaseConfiguration.$allocate();
                    o4 = ((api.androidx.room.RoomDatabase$Builder) o0).context;
                    o5 = ((api.androidx.room.RoomDatabase$Builder) o0).name;
                    o7 = ((api.androidx.room.RoomDatabase$Builder) o0).migrationContainer;
                    o8 = ((api.androidx.room.RoomDatabase$Builder) o0).callbacks;
                    i9 = ((api.androidx.room.RoomDatabase$Builder) o0).allowMainThreadQueries;
                    o2 = ((api.androidx.room.RoomDatabase$Builder) o0).journalMode;
                    o10 = ((api.androidx.room.RoomDatabase$JournalMode) o2).resolve$room_runtime_release(o4);
                    o11 = ((api.androidx.room.RoomDatabase$Builder) o0).queryExecutor;
                    if (o11 == null) { block = 55; continue; }
                case 52:
                    o12 = ((api.androidx.room.RoomDatabase$Builder) o0).transactionExecutor;
                    if (o12 == null) { block = 54; continue; }
                case 53:
                    o13 = ((api.androidx.room.RoomDatabase$Builder) o0).multiInstanceInvalidationIntent;
                    i14 = ((api.androidx.room.RoomDatabase$Builder) o0).requireMigration;
                    i15 = ((api.androidx.room.RoomDatabase$Builder) o0).allowDestructiveMigrationOnDowngrade;
                    o2 = ((api.androidx.room.RoomDatabase$Builder) o0).migrationsNotRequiredFrom;
                    o16 = o2;
                    o2 = ((api.androidx.room.RoomDatabase$Builder) o0).copyFromAssetPath;
                    o17 = o2;
                    o2 = ((api.androidx.room.RoomDatabase$Builder) o0).copyFromFile;
                    o18 = o2;
                    o2 = ((api.androidx.room.RoomDatabase$Builder) o0).copyFromInputStream;
                    o19 = o2;
                    o2 = ((api.androidx.room.RoomDatabase$Builder) o0).prepackagedDatabaseCallback;
                    o20 = o2;
                    o2 = ((api.androidx.room.RoomDatabase$Builder) o0).typeConverters;
                    o21 = o2;
                    o2 = ((api.androidx.room.RoomDatabase$Builder) o0).autoMigrationSpecs;
                    o22 = o2;
                    o3 = o1;
                    ((api.androidx.room.DatabaseConfiguration) o3).$init(o4, o5, o6, o7, o8, i9, o10, o11, o12, o13, i14, i15, o16, o17, o18, o19, o20, o21, o22);
                    o2 = ((api.androidx.room.RoomDatabase$Builder) o0).klass;
                    o3 = "_Impl";
                    o2 = api.androidx.room.Room.getGeneratedImplementation(o2, o3);
                    o2 = bridge.Runtime.cast(o2, api.androidx.room.RoomDatabase.class);
                    ((api.androidx.room.RoomDatabase) o2).init(o1);
                    return o2;
                case 54:
                    o1 = api.java.lang.IllegalArgumentException.$allocate();
                    o2 = ((api.java.lang.Object) o3).$toString();
                    ((api.java.lang.IllegalArgumentException) o1).$init(o2);
                    throw (Throwable) o1;
                case 55:
                    o1 = api.java.lang.IllegalArgumentException.$allocate();
                    o2 = ((api.java.lang.Object) o3).$toString();
                    ((api.java.lang.IllegalArgumentException) o1).$init(o2);
                    throw (Throwable) o1;
                case 56:
                    o1 = api.java.lang.IllegalArgumentException.$allocate();
                    o2 = ((api.java.lang.Object) o3).$toString();
                    ((api.java.lang.IllegalArgumentException) o1).$init(o2);
                    throw (Throwable) o1;
            }
        }
    }

    /** createFromAsset(Ljava/lang/String;)Landroidx/room/RoomDatabase$Builder; */
    public static Object createFromAsset(Object self, Object databaseFilePath) throws Throwable {
        Object o0 = null;
        o0 = "databaseFilePath";
        api.kotlin.jvm.internal.Intrinsics.f(databaseFilePath, o0);
        ((api.androidx.room.RoomDatabase$Builder) self).copyFromAssetPath = databaseFilePath;
        return self;
    }

    /** createFromAsset(Ljava/lang/String;Landroidx/room/RoomDatabase$PrepackagedDatabaseCallback;)Landroidx/room/RoomDatabase$Builder; */
    public static Object createFromAsset2(Object self, Object databaseFilePath, Object callback) throws Throwable {
        Object o0 = null;
        o0 = "databaseFilePath";
        api.kotlin.jvm.internal.Intrinsics.f(databaseFilePath, o0);
        o0 = "callback";
        api.kotlin.jvm.internal.Intrinsics.f(callback, o0);
        ((api.androidx.room.RoomDatabase$Builder) self).prepackagedDatabaseCallback = callback;
        ((api.androidx.room.RoomDatabase$Builder) self).copyFromAssetPath = databaseFilePath;
        return self;
    }

    /** createFromFile(Ljava/io/File;)Landroidx/room/RoomDatabase$Builder; */
    public static Object createFromFile(Object self, Object databaseFile) throws Throwable {
        Object o0 = null;
        o0 = "databaseFile";
        api.kotlin.jvm.internal.Intrinsics.f(databaseFile, o0);
        ((api.androidx.room.RoomDatabase$Builder) self).copyFromFile = databaseFile;
        return self;
    }

    /** createFromFile(Ljava/io/File;Landroidx/room/RoomDatabase$PrepackagedDatabaseCallback;)Landroidx/room/RoomDatabase$Builder; */
    public static Object createFromFile2(Object self, Object databaseFile, Object callback) throws Throwable {
        Object o0 = null;
        o0 = "databaseFile";
        api.kotlin.jvm.internal.Intrinsics.f(databaseFile, o0);
        o0 = "callback";
        api.kotlin.jvm.internal.Intrinsics.f(callback, o0);
        ((api.androidx.room.RoomDatabase$Builder) self).prepackagedDatabaseCallback = callback;
        ((api.androidx.room.RoomDatabase$Builder) self).copyFromFile = databaseFile;
        return self;
    }

    /** createFromInputStream(Ljava/util/concurrent/Callable;)Landroidx/room/RoomDatabase$Builder; */
    public static Object createFromInputStream(Object self, Object inputStreamCallable) throws Throwable {
        Object o0 = null;
        o0 = "inputStreamCallable";
        api.kotlin.jvm.internal.Intrinsics.f(inputStreamCallable, o0);
        ((api.androidx.room.RoomDatabase$Builder) self).copyFromInputStream = inputStreamCallable;
        return self;
    }

    /** createFromInputStream(Ljava/util/concurrent/Callable;Landroidx/room/RoomDatabase$PrepackagedDatabaseCallback;)Landroidx/room/RoomDatabase$Builder; */
    public static Object createFromInputStream2(Object self, Object inputStreamCallable, Object callback) throws Throwable {
        Object o0 = null;
        o0 = "inputStreamCallable";
        api.kotlin.jvm.internal.Intrinsics.f(inputStreamCallable, o0);
        o0 = "callback";
        api.kotlin.jvm.internal.Intrinsics.f(callback, o0);
        ((api.androidx.room.RoomDatabase$Builder) self).prepackagedDatabaseCallback = callback;
        ((api.androidx.room.RoomDatabase$Builder) self).copyFromInputStream = inputStreamCallable;
        return self;
    }

    /** enableMultiInstanceInvalidation()Landroidx/room/RoomDatabase$Builder; */
    public static Object enableMultiInstanceInvalidation(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.room.RoomDatabase$Builder) self).name;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = api.android.content.Intent.$allocate();
                    o1 = ((api.androidx.room.RoomDatabase$Builder) self).context;
                    o2 = api.androidx.room.MultiInstanceInvalidationService.class;
                    ((api.android.content.Intent) o0).$init(o1, o2);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    ((api.androidx.room.RoomDatabase$Builder) self).multiInstanceInvalidationIntent = o0;
                    return self;
            }
        }
    }

    /** fallbackToDestructiveMigration()Landroidx/room/RoomDatabase$Builder; */
    public static Object fallbackToDestructiveMigration(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.room.RoomDatabase$Builder) self).requireMigration = i0;
        i0 = 1;
        ((api.androidx.room.RoomDatabase$Builder) self).allowDestructiveMigrationOnDowngrade = i0;
        return self;
    }

    /** fallbackToDestructiveMigrationFrom([I)Landroidx/room/RoomDatabase$Builder; */
    public static Object fallbackToDestructiveMigrationFrom(Object self, Object startVersions) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "startVersions";
                    api.kotlin.jvm.internal.Intrinsics.f(startVersions, o0);
                    i0 = java.lang.reflect.Array.getLength(startVersions);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    i2 = ((int[]) startVersions)[i1];
                    o3 = ((api.androidx.room.RoomDatabase$Builder) self).migrationsNotRequiredFrom;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    ((api.java.util.Set) o3).add(o2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return self;
            }
        }
    }

    /** fallbackToDestructiveMigrationOnDowngrade()Landroidx/room/RoomDatabase$Builder; */
    public static Object fallbackToDestructiveMigrationOnDowngrade(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.androidx.room.RoomDatabase$Builder) self).requireMigration = i0;
        ((api.androidx.room.RoomDatabase$Builder) self).allowDestructiveMigrationOnDowngrade = i0;
        return self;
    }

    /** openHelperFactory(Landroidx/sqlite/db/SupportSQLiteOpenHelper$Factory;)Landroidx/room/RoomDatabase$Builder; */
    public static Object openHelperFactory(Object self, Object factory) throws Throwable {
        ((api.androidx.room.RoomDatabase$Builder) self).factory = factory;
        return self;
    }

    /** setAutoCloseTimeout(JLjava/util/concurrent/TimeUnit;)Landroidx/room/RoomDatabase$Builder; */
    public static Object setAutoCloseTimeout(Object self, long arg1, Object autoCloseTimeUnit) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        int i0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "autoCloseTimeUnit";
                    api.kotlin.jvm.internal.Intrinsics.f(autoCloseTimeUnit, o0);
                    l0 = 0L;
                    i0 = Long.compare(arg1, l0);
                    if (i0 < 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.room.RoomDatabase$Builder) self).autoCloseTimeout = arg1;
                    ((api.androidx.room.RoomDatabase$Builder) self).autoCloseTimeUnit = autoCloseTimeUnit;
                    return self;
                case 2:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = "autoCloseTimeout must be >= 0";
                    oA2 = ((api.java.lang.Object) oA2).$toString();
                    ((api.java.lang.IllegalArgumentException) oA1).$init(oA2);
                    throw (Throwable) oA1;
            }
        }
    }

    /** setJournalMode(Landroidx/room/RoomDatabase$JournalMode;)Landroidx/room/RoomDatabase$Builder; */
    public static Object setJournalMode(Object self, Object journalMode) throws Throwable {
        Object o0 = null;
        o0 = "journalMode";
        api.kotlin.jvm.internal.Intrinsics.f(journalMode, o0);
        ((api.androidx.room.RoomDatabase$Builder) self).journalMode = journalMode;
        return self;
    }

    /** setMultiInstanceInvalidationServiceIntent(Landroid/content/Intent;)Landroidx/room/RoomDatabase$Builder; */
    public static Object setMultiInstanceInvalidationServiceIntent(Object self, Object invalidationServiceIntent) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "invalidationServiceIntent";
                    api.kotlin.jvm.internal.Intrinsics.f(invalidationServiceIntent, o0);
                    o0 = ((api.androidx.room.RoomDatabase$Builder) self).name;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    invalidationServiceIntent = null;
                case 3:
                    ((api.androidx.room.RoomDatabase$Builder) self).multiInstanceInvalidationIntent = invalidationServiceIntent;
                    return self;
            }
        }
    }

    /** setQueryCallback(Landroidx/room/RoomDatabase$QueryCallback;Ljava/util/concurrent/Executor;)Landroidx/room/RoomDatabase$Builder; */
    public static Object setQueryCallback(Object self, Object queryCallback, Object executor) throws Throwable {
        Object o0 = null;
        o0 = "queryCallback";
        api.kotlin.jvm.internal.Intrinsics.f(queryCallback, o0);
        o0 = "executor";
        api.kotlin.jvm.internal.Intrinsics.f(executor, o0);
        ((api.androidx.room.RoomDatabase$Builder) self).queryCallback = queryCallback;
        ((api.androidx.room.RoomDatabase$Builder) self).queryCallbackExecutor = executor;
        return self;
    }

    /** setQueryExecutor(Ljava/util/concurrent/Executor;)Landroidx/room/RoomDatabase$Builder; */
    public static Object setQueryExecutor(Object self, Object executor) throws Throwable {
        Object o0 = null;
        o0 = "executor";
        api.kotlin.jvm.internal.Intrinsics.f(executor, o0);
        ((api.androidx.room.RoomDatabase$Builder) self).queryExecutor = executor;
        return self;
    }

    /** setTransactionExecutor(Ljava/util/concurrent/Executor;)Landroidx/room/RoomDatabase$Builder; */
    public static Object setTransactionExecutor(Object self, Object executor) throws Throwable {
        Object o0 = null;
        o0 = "executor";
        api.kotlin.jvm.internal.Intrinsics.f(executor, o0);
        ((api.androidx.room.RoomDatabase$Builder) self).transactionExecutor = executor;
        return self;
    }
}
