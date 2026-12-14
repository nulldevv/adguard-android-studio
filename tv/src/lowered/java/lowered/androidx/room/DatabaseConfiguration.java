package lowered.androidx.room;

/** androidx.room.DatabaseConfiguration */
public final class DatabaseConfiguration {
    public boolean allowDestructiveMigrationOnDowngrade;
    public boolean allowMainThreadQueries;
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
    /** Landroidx/room/RoomDatabase$JournalMode; */
    public Object journalMode;
    /** Landroidx/room/RoomDatabase$MigrationContainer; */
    public Object migrationContainer;
    /** Ljava/util/Set; */
    public Object migrationNotRequiredFrom;
    public boolean multiInstanceInvalidation;
    /** Landroid/content/Intent; */
    public Object multiInstanceInvalidationServiceIntent;
    public String name;
    /** Landroidx/room/RoomDatabase$PrepackagedDatabaseCallback; */
    public Object prepackagedDatabaseCallback;
    /** Ljava/util/concurrent/Executor; */
    public Object queryExecutor;
    public boolean requireMigration;
    /** Landroidx/sqlite/db/SupportSQLiteOpenHelper$Factory; */
    public Object sqliteOpenHelperFactory;
    /** Ljava/util/concurrent/Executor; */
    public Object transactionExecutor;
    /** Ljava/util/List; */
    public Object typeConverters;

    /** <init>(Landroid/content/Context;Ljava/lang/String;Landroidx/sqlite/db/SupportSQLiteOpenHelper$Factory;Landroidx/room/RoomDatabase$MigrationContainer;Ljava/util/List;ZLandroidx/room/RoomDatabase$JournalMode;Ljava/util/concurrent/Executor;Ljava/util/concurrent/Executor;Landroid/content/Intent;ZZLjava/util/Set;Ljava/lang/String;Ljava/io/File;Ljava/util/concurrent/Callable;Landroidx/room/RoomDatabase$PrepackagedDatabaseCallback;Ljava/util/List;Ljava/util/List;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, Object arg7, Object arg8, Object arg9, Object arg10, int arg11, int arg12, Object arg13, Object arg14, Object arg15, Object arg16, Object arg17, Object arg18, Object arg19) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o2 = arg3;
                    o3 = arg4;
                    o4 = arg7;
                    o5 = arg8;
                    o6 = arg9;
                    o7 = arg10;
                    o8 = arg18;
                    o9 = arg19;
                    o10 = "context";
                    api.kotlin.jvm.internal.p.f(arg1, o10);
                    o10 = "sqliteOpenHelperFactory";
                    api.kotlin.jvm.internal.p.f(arg3, o10);
                    o10 = "migrationContainer";
                    api.kotlin.jvm.internal.p.f(arg4, o10);
                    o10 = "journalMode";
                    api.kotlin.jvm.internal.p.f(o4, o10);
                    o10 = "queryExecutor";
                    api.kotlin.jvm.internal.p.f(o5, o10);
                    o10 = "transactionExecutor";
                    api.kotlin.jvm.internal.p.f(o6, o10);
                    o10 = "typeConverters";
                    api.kotlin.jvm.internal.p.f(o8, o10);
                    o10 = "autoMigrationSpecs";
                    api.kotlin.jvm.internal.p.f(o9, o10);
                    ((api.java.lang.Object) self).$init();
                    ((api.androidx.room.DatabaseConfiguration) o0).context = o1;
                    o1 = arg2;
                    ((api.androidx.room.DatabaseConfiguration) o0).name = o1;
                    ((api.androidx.room.DatabaseConfiguration) o0).sqliteOpenHelperFactory = o2;
                    ((api.androidx.room.DatabaseConfiguration) o0).migrationContainer = o3;
                    o1 = arg5;
                    ((api.androidx.room.DatabaseConfiguration) o0).callbacks = o1;
                    i1 = arg6;
                    ((api.androidx.room.DatabaseConfiguration) o0).allowMainThreadQueries = i1;
                    ((api.androidx.room.DatabaseConfiguration) o0).journalMode = o4;
                    ((api.androidx.room.DatabaseConfiguration) o0).queryExecutor = o5;
                    ((api.androidx.room.DatabaseConfiguration) o0).transactionExecutor = o6;
                    ((api.androidx.room.DatabaseConfiguration) o0).multiInstanceInvalidationServiceIntent = o7;
                    i1 = arg11;
                    ((api.androidx.room.DatabaseConfiguration) o0).requireMigration = i1;
                    i1 = arg12;
                    ((api.androidx.room.DatabaseConfiguration) o0).allowDestructiveMigrationOnDowngrade = i1;
                    o1 = arg13;
                    ((api.androidx.room.DatabaseConfiguration) o0).migrationNotRequiredFrom = o1;
                    o1 = arg14;
                    ((api.androidx.room.DatabaseConfiguration) o0).copyFromAssetPath = o1;
                    o1 = arg15;
                    ((api.androidx.room.DatabaseConfiguration) o0).copyFromFile = o1;
                    o1 = arg16;
                    ((api.androidx.room.DatabaseConfiguration) o0).copyFromInputStream = o1;
                    o1 = arg17;
                    ((api.androidx.room.DatabaseConfiguration) o0).prepackagedDatabaseCallback = o1;
                    ((api.androidx.room.DatabaseConfiguration) o0).typeConverters = o8;
                    ((api.androidx.room.DatabaseConfiguration) o0).autoMigrationSpecs = o9;
                    if (o7 == null) { block = 2; continue; }
                case 1:
                    i1 = 1;
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    ((api.androidx.room.DatabaseConfiguration) o0).multiInstanceInvalidation = i1;
                    return;
            }
        }
    }

    /** <init>(Landroid/content/Context;Ljava/lang/String;Landroidx/sqlite/db/SupportSQLiteOpenHelper$Factory;Landroidx/room/RoomDatabase$MigrationContainer;Ljava/util/List;ZLandroidx/room/RoomDatabase$JournalMode;Ljava/util/concurrent/Executor;Ljava/util/concurrent/Executor;ZZZLjava/util/Set;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, Object arg7, Object arg8, Object arg9, int arg10, int arg11, int arg12, Object arg13) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o9 = null, o10 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null;
        int i0 = 0, i6 = 0, i11 = 0, i12 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = arg1;
                    o0 = "context";
                    api.kotlin.jvm.internal.p.f(o1, o0);
                    o0 = "sqliteOpenHelperFactory";
                    o3 = arg3;
                    api.kotlin.jvm.internal.p.f(o3, o0);
                    o0 = "migrationContainer";
                    o4 = arg4;
                    api.kotlin.jvm.internal.p.f(o4, o0);
                    o0 = "journalMode";
                    o7 = arg7;
                    api.kotlin.jvm.internal.p.f(o7, o0);
                    o0 = "queryExecutor";
                    o8 = arg8;
                    api.kotlin.jvm.internal.p.f(o8, o0);
                    o0 = "transactionExecutor";
                    o9 = arg9;
                    api.kotlin.jvm.internal.p.f(o9, o0);
                    if (arg10 == 0) { block = 3; continue; }
                case 1:
                    o0 = api.android.content.Intent.$allocate();
                    o2 = api.androidx.room.MultiInstanceInvalidationService.class;
                    ((api.android.content.Intent) o0).$init(o1, o2);
                case 2:
                    o10 = o0;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 2; continue;
                case 4:
                    o18 = api.n6.q.m();
                    o19 = api.n6.q.m();
                    i16 = 0;
                    o16 = null;
                    i17 = 0;
                    o17 = null;
                    i14 = 0;
                    o14 = null;
                    i15 = 0;
                    o15 = null;
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    o3 = arg3;
                    o4 = arg4;
                    o5 = arg5;
                    i6 = arg6;
                    o7 = arg7;
                    o8 = arg8;
                    o9 = arg9;
                    i11 = arg11;
                    i12 = arg12;
                    o13 = arg13;
                    ((api.androidx.room.DatabaseConfiguration) o0).$init(o1, o2, o3, o4, o5, i6, o7, o8, o9, o10, i11, i12, o13, o14, o15, o16, o17, o18, o19);
                    return;
            }
        }
    }

    /** <init>(Landroid/content/Context;Ljava/lang/String;Landroidx/sqlite/db/SupportSQLiteOpenHelper$Factory;Landroidx/room/RoomDatabase$MigrationContainer;Ljava/util/List;ZLandroidx/room/RoomDatabase$JournalMode;Ljava/util/concurrent/Executor;Ljava/util/concurrent/Executor;ZZZLjava/util/Set;Ljava/lang/String;Ljava/io/File;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, Object arg7, Object arg8, Object arg9, int arg10, int arg11, int arg12, Object arg13, Object arg14, Object arg15) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o9 = null, o10 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null;
        int i0 = 0, i6 = 0, i11 = 0, i12 = 0, i16 = 0, i17 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = arg1;
                    o0 = "context";
                    api.kotlin.jvm.internal.p.f(o1, o0);
                    o0 = "sqliteOpenHelperFactory";
                    o3 = arg3;
                    api.kotlin.jvm.internal.p.f(o3, o0);
                    o0 = "migrationContainer";
                    o4 = arg4;
                    api.kotlin.jvm.internal.p.f(o4, o0);
                    o0 = "journalMode";
                    o7 = arg7;
                    api.kotlin.jvm.internal.p.f(o7, o0);
                    o0 = "queryExecutor";
                    o8 = arg8;
                    api.kotlin.jvm.internal.p.f(o8, o0);
                    o0 = "transactionExecutor";
                    o9 = arg9;
                    api.kotlin.jvm.internal.p.f(o9, o0);
                    if (arg10 == 0) { block = 3; continue; }
                case 1:
                    o0 = api.android.content.Intent.$allocate();
                    o2 = api.androidx.room.MultiInstanceInvalidationService.class;
                    ((api.android.content.Intent) o0).$init(o1, o2);
                case 2:
                    o10 = o0;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 2; continue;
                case 4:
                    o18 = api.n6.q.m();
                    o19 = api.n6.q.m();
                    i16 = 0;
                    o16 = null;
                    i17 = 0;
                    o17 = null;
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    o3 = arg3;
                    o4 = arg4;
                    o5 = arg5;
                    i6 = arg6;
                    o7 = arg7;
                    o8 = arg8;
                    o9 = arg9;
                    i11 = arg11;
                    i12 = arg12;
                    o13 = arg13;
                    o14 = arg14;
                    o15 = arg15;
                    ((api.androidx.room.DatabaseConfiguration) o0).$init(o1, o2, o3, o4, o5, i6, o7, o8, o9, o10, i11, i12, o13, o14, o15, o16, o17, o18, o19);
                    return;
            }
        }
    }

    /** <init>(Landroid/content/Context;Ljava/lang/String;Landroidx/sqlite/db/SupportSQLiteOpenHelper$Factory;Landroidx/room/RoomDatabase$MigrationContainer;Ljava/util/List;ZLandroidx/room/RoomDatabase$JournalMode;Ljava/util/concurrent/Executor;Ljava/util/concurrent/Executor;ZZZLjava/util/Set;Ljava/lang/String;Ljava/io/File;Ljava/util/concurrent/Callable;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, Object arg7, Object arg8, Object arg9, int arg10, int arg11, int arg12, Object arg13, Object arg14, Object arg15, Object arg16) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o9 = null, o10 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null;
        int i0 = 0, i6 = 0, i11 = 0, i12 = 0, i17 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = arg1;
                    o0 = "context";
                    api.kotlin.jvm.internal.p.f(o1, o0);
                    o0 = "sqliteOpenHelperFactory";
                    o3 = arg3;
                    api.kotlin.jvm.internal.p.f(o3, o0);
                    o0 = "migrationContainer";
                    o4 = arg4;
                    api.kotlin.jvm.internal.p.f(o4, o0);
                    o0 = "journalMode";
                    o7 = arg7;
                    api.kotlin.jvm.internal.p.f(o7, o0);
                    o0 = "queryExecutor";
                    o8 = arg8;
                    api.kotlin.jvm.internal.p.f(o8, o0);
                    o0 = "transactionExecutor";
                    o9 = arg9;
                    api.kotlin.jvm.internal.p.f(o9, o0);
                    if (arg10 == 0) { block = 3; continue; }
                case 1:
                    o0 = api.android.content.Intent.$allocate();
                    o2 = api.androidx.room.MultiInstanceInvalidationService.class;
                    ((api.android.content.Intent) o0).$init(o1, o2);
                case 2:
                    o10 = o0;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 2; continue;
                case 4:
                    o18 = api.n6.q.m();
                    o19 = api.n6.q.m();
                    i17 = 0;
                    o17 = null;
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    o3 = arg3;
                    o4 = arg4;
                    o5 = arg5;
                    i6 = arg6;
                    o7 = arg7;
                    o8 = arg8;
                    o9 = arg9;
                    i11 = arg11;
                    i12 = arg12;
                    o13 = arg13;
                    o14 = arg14;
                    o15 = arg15;
                    o16 = arg16;
                    ((api.androidx.room.DatabaseConfiguration) o0).$init(o1, o2, o3, o4, o5, i6, o7, o8, o9, o10, i11, i12, o13, o14, o15, o16, o17, o18, o19);
                    return;
            }
        }
    }

    /** <init>(Landroid/content/Context;Ljava/lang/String;Landroidx/sqlite/db/SupportSQLiteOpenHelper$Factory;Landroidx/room/RoomDatabase$MigrationContainer;Ljava/util/List;ZLandroidx/room/RoomDatabase$JournalMode;Ljava/util/concurrent/Executor;Ljava/util/concurrent/Executor;ZZZLjava/util/Set;Ljava/lang/String;Ljava/io/File;Ljava/util/concurrent/Callable;Landroidx/room/RoomDatabase$PrepackagedDatabaseCallback;)V */
    public static void initialize$5(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, Object arg7, Object arg8, Object arg9, int arg10, int arg11, int arg12, Object arg13, Object arg14, Object arg15, Object arg16, Object arg17) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o9 = null, o10 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null;
        int i0 = 0, i6 = 0, i11 = 0, i12 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = arg1;
                    o0 = "context";
                    api.kotlin.jvm.internal.p.f(o1, o0);
                    o0 = "sqliteOpenHelperFactory";
                    o3 = arg3;
                    api.kotlin.jvm.internal.p.f(o3, o0);
                    o0 = "migrationContainer";
                    o4 = arg4;
                    api.kotlin.jvm.internal.p.f(o4, o0);
                    o0 = "journalMode";
                    o7 = arg7;
                    api.kotlin.jvm.internal.p.f(o7, o0);
                    o0 = "queryExecutor";
                    o8 = arg8;
                    api.kotlin.jvm.internal.p.f(o8, o0);
                    o0 = "transactionExecutor";
                    o9 = arg9;
                    api.kotlin.jvm.internal.p.f(o9, o0);
                    if (arg10 == 0) { block = 3; continue; }
                case 1:
                    o0 = api.android.content.Intent.$allocate();
                    o2 = api.androidx.room.MultiInstanceInvalidationService.class;
                    ((api.android.content.Intent) o0).$init(o1, o2);
                case 2:
                    o10 = o0;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 2; continue;
                case 4:
                    o18 = api.n6.q.m();
                    o19 = api.n6.q.m();
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    o3 = arg3;
                    o4 = arg4;
                    o5 = arg5;
                    i6 = arg6;
                    o7 = arg7;
                    o8 = arg8;
                    o9 = arg9;
                    i11 = arg11;
                    i12 = arg12;
                    o13 = arg13;
                    o14 = arg14;
                    o15 = arg15;
                    o16 = arg16;
                    o17 = arg17;
                    ((api.androidx.room.DatabaseConfiguration) o0).$init(o1, o2, o3, o4, o5, i6, o7, o8, o9, o10, i11, i12, o13, o14, o15, o16, o17, o18, o19);
                    return;
            }
        }
    }

    /** <init>(Landroid/content/Context;Ljava/lang/String;Landroidx/sqlite/db/SupportSQLiteOpenHelper$Factory;Landroidx/room/RoomDatabase$MigrationContainer;Ljava/util/List;ZLandroidx/room/RoomDatabase$JournalMode;Ljava/util/concurrent/Executor;Ljava/util/concurrent/Executor;ZZZLjava/util/Set;Ljava/lang/String;Ljava/io/File;Ljava/util/concurrent/Callable;Landroidx/room/RoomDatabase$PrepackagedDatabaseCallback;Ljava/util/List;)V */
    public static void initialize$6(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, Object arg7, Object arg8, Object arg9, int arg10, int arg11, int arg12, Object arg13, Object arg14, Object arg15, Object arg16, Object arg17, Object arg18) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o9 = null, o10 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null;
        int i0 = 0, i6 = 0, i11 = 0, i12 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = arg1;
                    o0 = "context";
                    api.kotlin.jvm.internal.p.f(o1, o0);
                    o0 = "sqliteOpenHelperFactory";
                    o3 = arg3;
                    api.kotlin.jvm.internal.p.f(o3, o0);
                    o0 = "migrationContainer";
                    o4 = arg4;
                    api.kotlin.jvm.internal.p.f(o4, o0);
                    o0 = "journalMode";
                    o7 = arg7;
                    api.kotlin.jvm.internal.p.f(o7, o0);
                    o0 = "queryExecutor";
                    o8 = arg8;
                    api.kotlin.jvm.internal.p.f(o8, o0);
                    o0 = "transactionExecutor";
                    o9 = arg9;
                    api.kotlin.jvm.internal.p.f(o9, o0);
                    o0 = "typeConverters";
                    o15 = arg18;
                    api.kotlin.jvm.internal.p.f(o15, o0);
                    if (arg10 == 0) { block = 3; continue; }
                case 1:
                    o0 = api.android.content.Intent.$allocate();
                    o2 = api.androidx.room.MultiInstanceInvalidationService.class;
                    ((api.android.content.Intent) o0).$init(o1, o2);
                case 2:
                    o10 = o0;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 2; continue;
                case 4:
                    o19 = api.n6.q.m();
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    o3 = arg3;
                    o4 = arg4;
                    o5 = arg5;
                    i6 = arg6;
                    o7 = arg7;
                    o8 = arg8;
                    o9 = arg9;
                    i11 = arg11;
                    i12 = arg12;
                    o13 = arg13;
                    o14 = arg14;
                    o15 = arg15;
                    o16 = arg16;
                    o17 = arg17;
                    o18 = arg18;
                    ((api.androidx.room.DatabaseConfiguration) o0).$init(o1, o2, o3, o4, o5, i6, o7, o8, o9, o10, i11, i12, o13, o14, o15, o16, o17, o18, o19);
                    return;
            }
        }
    }

    /** <init>(Landroid/content/Context;Ljava/lang/String;Landroidx/sqlite/db/SupportSQLiteOpenHelper$Factory;Landroidx/room/RoomDatabase$MigrationContainer;Ljava/util/List;ZLandroidx/room/RoomDatabase$JournalMode;Ljava/util/concurrent/Executor;Ljava/util/concurrent/Executor;ZZZLjava/util/Set;Ljava/lang/String;Ljava/io/File;Ljava/util/concurrent/Callable;Landroidx/room/RoomDatabase$PrepackagedDatabaseCallback;Ljava/util/List;Ljava/util/List;)V */
    public static void initialize$7(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, Object arg7, Object arg8, Object arg9, int arg10, int arg11, int arg12, Object arg13, Object arg14, Object arg15, Object arg16, Object arg17, Object arg18, Object arg19) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o9 = null, o10 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null;
        int i0 = 0, i6 = 0, i11 = 0, i12 = 0, i17 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = arg1;
                    o0 = "context";
                    api.kotlin.jvm.internal.p.f(o1, o0);
                    o0 = "sqliteOpenHelperFactory";
                    o3 = arg3;
                    api.kotlin.jvm.internal.p.f(o3, o0);
                    o0 = "migrationContainer";
                    o4 = arg4;
                    api.kotlin.jvm.internal.p.f(o4, o0);
                    o0 = "journalMode";
                    o7 = arg7;
                    api.kotlin.jvm.internal.p.f(o7, o0);
                    o0 = "queryExecutor";
                    o8 = arg8;
                    api.kotlin.jvm.internal.p.f(o8, o0);
                    o0 = "transactionExecutor";
                    o9 = arg9;
                    api.kotlin.jvm.internal.p.f(o9, o0);
                    o0 = "typeConverters";
                    o15 = arg18;
                    api.kotlin.jvm.internal.p.f(o15, o0);
                    o0 = "autoMigrationSpecs";
                    o14 = arg19;
                    api.kotlin.jvm.internal.p.f(o14, o0);
                    if (arg10 == 0) { block = 3; continue; }
                case 1:
                    o0 = api.android.content.Intent.$allocate();
                    o2 = api.androidx.room.MultiInstanceInvalidationService.class;
                    ((api.android.content.Intent) o0).$init(o1, o2);
                case 2:
                    o10 = o0;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 2; continue;
                case 4:
                    i17 = 0;
                    o17 = null;
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    o3 = arg3;
                    o4 = arg4;
                    o5 = arg5;
                    i6 = arg6;
                    o7 = arg7;
                    o8 = arg8;
                    o9 = arg9;
                    i11 = arg11;
                    i12 = arg12;
                    o13 = arg13;
                    o14 = arg14;
                    o15 = arg15;
                    o16 = arg16;
                    o18 = arg18;
                    o19 = arg19;
                    ((api.androidx.room.DatabaseConfiguration) o0).$init(o1, o2, o3, o4, o5, i6, o7, o8, o9, o10, i11, i12, o13, o14, o15, o16, o17, o18, o19);
                    return;
            }
        }
    }

    /** <init>(Landroid/content/Context;Ljava/lang/String;Landroidx/sqlite/db/SupportSQLiteOpenHelper$Factory;Landroidx/room/RoomDatabase$MigrationContainer;Ljava/util/List;ZLandroidx/room/RoomDatabase$JournalMode;Ljava/util/concurrent/Executor;ZLjava/util/Set;)V */
    public static void initialize$8(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, Object arg7, Object arg8, int arg9, Object arg10) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o9 = null, o10 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null;
        int i6 = 0, i10 = 0, i11 = 0, i12 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        o4 = arg4;
        o5 = arg5;
        i6 = arg6;
        o7 = arg7;
        o8 = arg8;
        o9 = arg8;
        i11 = arg9;
        o13 = arg10;
        o10 = "context";
        o12 = arg1;
        api.kotlin.jvm.internal.p.f(o12, o10);
        o10 = "sqliteOpenHelperFactory";
        o12 = arg3;
        api.kotlin.jvm.internal.p.f(o12, o10);
        o10 = "migrationContainer";
        o12 = arg4;
        api.kotlin.jvm.internal.p.f(o12, o10);
        o10 = "journalMode";
        o12 = arg7;
        api.kotlin.jvm.internal.p.f(o12, o10);
        o10 = "queryExecutor";
        o12 = arg8;
        api.kotlin.jvm.internal.p.f(o12, o10);
        o18 = api.n6.q.m();
        o19 = api.n6.q.m();
        i16 = 0;
        o16 = null;
        i17 = 0;
        o17 = null;
        i10 = 0;
        o10 = null;
        i12 = 0;
        o12 = null;
        i14 = 0;
        o14 = null;
        i15 = 0;
        o15 = null;
        ((api.androidx.room.DatabaseConfiguration) o0).$init(o1, o2, o3, o4, o5, i6, o7, o8, o9, o10, i11, i12, o13, o14, o15, o16, o17, o18, o19);
        return;
    }

    /** isMigrationRequired(II)Z */
    public static int isMigrationRequired(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 <= arg2) { block = 3; continue; }
                case 1:
                    arg2 = ((api.androidx.room.DatabaseConfiguration) self).allowDestructiveMigrationOnDowngrade;
                    if (arg2 == 0) { block = 3; continue; }
                case 2:
                    return i0;
                case 3:
                    arg2 = ((api.androidx.room.DatabaseConfiguration) self).requireMigration;
                    if (arg2 == 0) { block = 7; continue; }
                case 4:
                    oA2 = ((api.androidx.room.DatabaseConfiguration) self).migrationNotRequiredFrom;
                    if (oA2 == null) { block = 6; continue; }
                case 5:
                    oA1 = api.java.lang.Integer.valueOf(arg1);
                    arg1 = ((api.java.util.Set) oA2).contains(oA1);
                    if (arg1 != 0) { block = 7; continue; }
                case 6:
                    i0 = 1;
                case 7:
                    return i0;
            }
        }
    }

    /** isMigrationRequiredFrom(I)Z */
    public static int isMigrationRequiredFrom(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = arg1 + 1;
        arg1 = ((api.androidx.room.DatabaseConfiguration) self).isMigrationRequired(arg1, i0);
        return arg1;
    }
}
