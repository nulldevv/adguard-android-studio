package lowered.androidx.work.impl;

/** WorkDatabase.kt (androidx.work.impl.WorkDatabase$Companion) */
public final class WorkDatabase$Companion {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.work.impl.WorkDatabase$Companion) self).$init();
        return;
    }

    /** a(Landroid/content/Context;Landroidx/sqlite/db/SupportSQLiteOpenHelper$Configuration;)Landroidx/sqlite/db/SupportSQLiteOpenHelper; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        arg1 = api.androidx.work.impl.WorkDatabase$Companion.create$lambda$0(arg1, arg2);
        return arg1;
    }

    /** create$lambda$0(Landroid/content/Context;Landroidx/sqlite/db/SupportSQLiteOpenHelper$Configuration;)Landroidx/sqlite/db/SupportSQLiteOpenHelper; */
    public static Object create$lambda$0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "$context";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "configuration";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = api.androidx.sqlite.db.SupportSQLiteOpenHelper$Configuration.Companion;
        arg1 = ((api.androidx.sqlite.db.SupportSQLiteOpenHelper$Configuration$Companion) o0).builder(arg1);
        o0 = ((api.androidx.sqlite.db.SupportSQLiteOpenHelper$Configuration) arg2).name;
        o0 = ((api.androidx.sqlite.db.SupportSQLiteOpenHelper$Configuration$Builder) arg1).name(o0);
        arg2 = ((api.androidx.sqlite.db.SupportSQLiteOpenHelper$Configuration) arg2).callback;
        arg2 = ((api.androidx.sqlite.db.SupportSQLiteOpenHelper$Configuration$Builder) o0).callback(arg2);
        i0 = 1;
        arg2 = ((api.androidx.sqlite.db.SupportSQLiteOpenHelper$Configuration$Builder) arg2).noBackupDirectory(i0);
        ((api.androidx.sqlite.db.SupportSQLiteOpenHelper$Configuration$Builder) arg2).allowDataLossOnRecovery(i0);
        arg2 = api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelperFactory.$allocate();
        ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelperFactory) arg2).$init();
        arg1 = ((api.androidx.sqlite.db.SupportSQLiteOpenHelper$Configuration$Builder) arg1).build();
        arg1 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelperFactory) arg2).create(arg1);
        return arg1;
    }

    /** create(Landroid/content/Context;Ljava/util/concurrent/Executor;Landroidx/work/Clock;Z)Landroidx/work/impl/WorkDatabase; */
    public static Object create(Object self, Object context, Object queryExecutor, Object clock, int useTestDatabase) throws Throwable {
        Object o0 = null, o2 = null, oA4 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    o2 = "context";
                    api.kotlin.jvm.internal.Intrinsics.f(context, o2);
                    o2 = "queryExecutor";
                    api.kotlin.jvm.internal.Intrinsics.f(queryExecutor, o2);
                    o2 = "clock";
                    api.kotlin.jvm.internal.Intrinsics.f(clock, o2);
                    o2 = api.androidx.work.impl.WorkDatabase.class;
                    if (useTestDatabase == 0) { block = 2; continue; }
                case 1:
                    oA4 = api.androidx.room.Room.inMemoryDatabaseBuilder(context, o2);
                    oA4 = ((api.androidx.room.RoomDatabase$Builder) oA4).allowMainThreadQueries();
                    block = 3; continue;
                case 2:
                    oA4 = "androidx.work.workdb";
                    oA4 = api.androidx.room.Room.databaseBuilder(context, o2, oA4);
                    o2 = api.androidx.work.impl.f.$allocate();
                    ((api.androidx.work.impl.f) o2).$init(context);
                    oA4 = ((api.androidx.room.RoomDatabase$Builder) oA4).openHelperFactory(o2);
                case 3:
                    queryExecutor = ((api.androidx.room.RoomDatabase$Builder) oA4).setQueryExecutor(queryExecutor);
                    oA4 = api.androidx.work.impl.CleanupCallback.$allocate();
                    ((api.androidx.work.impl.CleanupCallback) oA4).$init(clock);
                    queryExecutor = ((api.androidx.room.RoomDatabase$Builder) queryExecutor).addCallback(oA4);
                    clock = new api.androidx.room.migration.Migration[i1];
                    oA4 = api.androidx.work.impl.Migration_1_2.INSTANCE;
                    ((Object[]) clock)[i0] = oA4;
                    queryExecutor = ((api.androidx.room.RoomDatabase$Builder) queryExecutor).addMigrations(clock);
                    clock = api.androidx.work.impl.RescheduleMigration.$allocate();
                    useTestDatabase = 2;
                    i2 = 3;
                    ((api.androidx.work.impl.RescheduleMigration) clock).$init(context, useTestDatabase, i2);
                    oA4 = new api.androidx.room.migration.Migration[i1];
                    ((Object[]) oA4)[i0] = clock;
                    queryExecutor = ((api.androidx.room.RoomDatabase$Builder) queryExecutor).addMigrations(oA4);
                    clock = new api.androidx.room.migration.Migration[i1];
                    oA4 = api.androidx.work.impl.Migration_3_4.INSTANCE;
                    ((Object[]) clock)[i0] = oA4;
                    queryExecutor = ((api.androidx.room.RoomDatabase$Builder) queryExecutor).addMigrations(clock);
                    clock = new api.androidx.room.migration.Migration[i1];
                    oA4 = api.androidx.work.impl.Migration_4_5.INSTANCE;
                    ((Object[]) clock)[i0] = oA4;
                    queryExecutor = ((api.androidx.room.RoomDatabase$Builder) queryExecutor).addMigrations(clock);
                    clock = api.androidx.work.impl.RescheduleMigration.$allocate();
                    useTestDatabase = 5;
                    i2 = 6;
                    ((api.androidx.work.impl.RescheduleMigration) clock).$init(context, useTestDatabase, i2);
                    oA4 = new api.androidx.room.migration.Migration[i1];
                    ((Object[]) oA4)[i0] = clock;
                    queryExecutor = ((api.androidx.room.RoomDatabase$Builder) queryExecutor).addMigrations(oA4);
                    clock = new api.androidx.room.migration.Migration[i1];
                    oA4 = api.androidx.work.impl.Migration_6_7.INSTANCE;
                    ((Object[]) clock)[i0] = oA4;
                    queryExecutor = ((api.androidx.room.RoomDatabase$Builder) queryExecutor).addMigrations(clock);
                    clock = new api.androidx.room.migration.Migration[i1];
                    oA4 = api.androidx.work.impl.Migration_7_8.INSTANCE;
                    ((Object[]) clock)[i0] = oA4;
                    queryExecutor = ((api.androidx.room.RoomDatabase$Builder) queryExecutor).addMigrations(clock);
                    clock = new api.androidx.room.migration.Migration[i1];
                    oA4 = api.androidx.work.impl.Migration_8_9.INSTANCE;
                    ((Object[]) clock)[i0] = oA4;
                    queryExecutor = ((api.androidx.room.RoomDatabase$Builder) queryExecutor).addMigrations(clock);
                    clock = api.androidx.work.impl.WorkMigration9To10.$allocate();
                    ((api.androidx.work.impl.WorkMigration9To10) clock).$init(context);
                    oA4 = new api.androidx.room.migration.Migration[i1];
                    ((Object[]) oA4)[i0] = clock;
                    queryExecutor = ((api.androidx.room.RoomDatabase$Builder) queryExecutor).addMigrations(oA4);
                    clock = api.androidx.work.impl.RescheduleMigration.$allocate();
                    useTestDatabase = 10;
                    i2 = 11;
                    ((api.androidx.work.impl.RescheduleMigration) clock).$init(context, useTestDatabase, i2);
                    context = new api.androidx.room.migration.Migration[i1];
                    ((Object[]) context)[i0] = clock;
                    context = ((api.androidx.room.RoomDatabase$Builder) queryExecutor).addMigrations(context);
                    queryExecutor = new api.androidx.room.migration.Migration[i1];
                    clock = api.androidx.work.impl.Migration_11_12.INSTANCE;
                    ((Object[]) queryExecutor)[i0] = clock;
                    context = ((api.androidx.room.RoomDatabase$Builder) context).addMigrations(queryExecutor);
                    queryExecutor = new api.androidx.room.migration.Migration[i1];
                    clock = api.androidx.work.impl.Migration_12_13.INSTANCE;
                    ((Object[]) queryExecutor)[i0] = clock;
                    context = ((api.androidx.room.RoomDatabase$Builder) context).addMigrations(queryExecutor);
                    queryExecutor = new api.androidx.room.migration.Migration[i1];
                    clock = api.androidx.work.impl.Migration_15_16.INSTANCE;
                    ((Object[]) queryExecutor)[i0] = clock;
                    context = ((api.androidx.room.RoomDatabase$Builder) context).addMigrations(queryExecutor);
                    queryExecutor = new api.androidx.room.migration.Migration[i1];
                    clock = api.androidx.work.impl.Migration_16_17.INSTANCE;
                    ((Object[]) queryExecutor)[i0] = clock;
                    context = ((api.androidx.room.RoomDatabase$Builder) context).addMigrations(queryExecutor);
                    context = ((api.androidx.room.RoomDatabase$Builder) context).fallbackToDestructiveMigration();
                    context = ((api.androidx.room.RoomDatabase$Builder) context).build();
                    context = bridge.Runtime.cast(context, api.androidx.work.impl.WorkDatabase.class);
                    return context;
            }
        }
    }
}
