package lowered.androidx.work.impl;

/** androidx.work.impl.WorkDatabase$Companion */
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
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "configuration";
        api.kotlin.jvm.internal.p.f(arg2, o0);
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
    public static Object create(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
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
                    api.kotlin.jvm.internal.p.f(arg1, o2);
                    o2 = "queryExecutor";
                    api.kotlin.jvm.internal.p.f(arg2, o2);
                    o2 = "clock";
                    api.kotlin.jvm.internal.p.f(arg3, o2);
                    o2 = api.androidx.work.impl.WorkDatabase.class;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    oA4 = api.androidx.room.Room.inMemoryDatabaseBuilder(arg1, o2);
                    oA4 = ((api.androidx.room.RoomDatabase$Builder) oA4).allowMainThreadQueries();
                    block = 3; continue;
                case 2:
                    oA4 = "androidx.work.workdb";
                    oA4 = api.androidx.room.Room.databaseBuilder(arg1, o2, oA4);
                    o2 = api.androidx.work.impl.f.$allocate();
                    ((api.androidx.work.impl.f) o2).$init(arg1);
                    oA4 = ((api.androidx.room.RoomDatabase$Builder) oA4).openHelperFactory(o2);
                case 3:
                    arg2 = ((api.androidx.room.RoomDatabase$Builder) oA4).setQueryExecutor(arg2);
                    oA4 = api.androidx.work.impl.CleanupCallback.$allocate();
                    ((api.androidx.work.impl.CleanupCallback) oA4).$init(arg3);
                    arg2 = ((api.androidx.room.RoomDatabase$Builder) arg2).addCallback(oA4);
                    arg3 = new api.androidx.room.migration.Migration[i1];
                    oA4 = api.androidx.work.impl.Migration_1_2.INSTANCE;
                    ((Object[]) arg3)[i0] = oA4;
                    arg2 = ((api.androidx.room.RoomDatabase$Builder) arg2).addMigrations(arg3);
                    arg3 = api.androidx.work.impl.RescheduleMigration.$allocate();
                    arg4 = 2;
                    i2 = 3;
                    ((api.androidx.work.impl.RescheduleMigration) arg3).$init(arg1, arg4, i2);
                    oA4 = new api.androidx.room.migration.Migration[i1];
                    ((Object[]) oA4)[i0] = arg3;
                    arg2 = ((api.androidx.room.RoomDatabase$Builder) arg2).addMigrations(oA4);
                    arg3 = new api.androidx.room.migration.Migration[i1];
                    oA4 = api.androidx.work.impl.Migration_3_4.INSTANCE;
                    ((Object[]) arg3)[i0] = oA4;
                    arg2 = ((api.androidx.room.RoomDatabase$Builder) arg2).addMigrations(arg3);
                    arg3 = new api.androidx.room.migration.Migration[i1];
                    oA4 = api.androidx.work.impl.Migration_4_5.INSTANCE;
                    ((Object[]) arg3)[i0] = oA4;
                    arg2 = ((api.androidx.room.RoomDatabase$Builder) arg2).addMigrations(arg3);
                    arg3 = api.androidx.work.impl.RescheduleMigration.$allocate();
                    arg4 = 5;
                    i2 = 6;
                    ((api.androidx.work.impl.RescheduleMigration) arg3).$init(arg1, arg4, i2);
                    oA4 = new api.androidx.room.migration.Migration[i1];
                    ((Object[]) oA4)[i0] = arg3;
                    arg2 = ((api.androidx.room.RoomDatabase$Builder) arg2).addMigrations(oA4);
                    arg3 = new api.androidx.room.migration.Migration[i1];
                    oA4 = api.androidx.work.impl.Migration_6_7.INSTANCE;
                    ((Object[]) arg3)[i0] = oA4;
                    arg2 = ((api.androidx.room.RoomDatabase$Builder) arg2).addMigrations(arg3);
                    arg3 = new api.androidx.room.migration.Migration[i1];
                    oA4 = api.androidx.work.impl.Migration_7_8.INSTANCE;
                    ((Object[]) arg3)[i0] = oA4;
                    arg2 = ((api.androidx.room.RoomDatabase$Builder) arg2).addMigrations(arg3);
                    arg3 = new api.androidx.room.migration.Migration[i1];
                    oA4 = api.androidx.work.impl.Migration_8_9.INSTANCE;
                    ((Object[]) arg3)[i0] = oA4;
                    arg2 = ((api.androidx.room.RoomDatabase$Builder) arg2).addMigrations(arg3);
                    arg3 = api.androidx.work.impl.WorkMigration9To10.$allocate();
                    ((api.androidx.work.impl.WorkMigration9To10) arg3).$init(arg1);
                    oA4 = new api.androidx.room.migration.Migration[i1];
                    ((Object[]) oA4)[i0] = arg3;
                    arg2 = ((api.androidx.room.RoomDatabase$Builder) arg2).addMigrations(oA4);
                    arg3 = api.androidx.work.impl.RescheduleMigration.$allocate();
                    arg4 = 10;
                    i2 = 11;
                    ((api.androidx.work.impl.RescheduleMigration) arg3).$init(arg1, arg4, i2);
                    arg1 = new api.androidx.room.migration.Migration[i1];
                    ((Object[]) arg1)[i0] = arg3;
                    arg1 = ((api.androidx.room.RoomDatabase$Builder) arg2).addMigrations(arg1);
                    arg2 = new api.androidx.room.migration.Migration[i1];
                    arg3 = api.androidx.work.impl.Migration_11_12.INSTANCE;
                    ((Object[]) arg2)[i0] = arg3;
                    arg1 = ((api.androidx.room.RoomDatabase$Builder) arg1).addMigrations(arg2);
                    arg2 = new api.androidx.room.migration.Migration[i1];
                    arg3 = api.androidx.work.impl.Migration_12_13.INSTANCE;
                    ((Object[]) arg2)[i0] = arg3;
                    arg1 = ((api.androidx.room.RoomDatabase$Builder) arg1).addMigrations(arg2);
                    arg2 = new api.androidx.room.migration.Migration[i1];
                    arg3 = api.androidx.work.impl.Migration_15_16.INSTANCE;
                    ((Object[]) arg2)[i0] = arg3;
                    arg1 = ((api.androidx.room.RoomDatabase$Builder) arg1).addMigrations(arg2);
                    arg2 = new api.androidx.room.migration.Migration[i1];
                    arg3 = api.androidx.work.impl.Migration_16_17.INSTANCE;
                    ((Object[]) arg2)[i0] = arg3;
                    arg1 = ((api.androidx.room.RoomDatabase$Builder) arg1).addMigrations(arg2);
                    arg1 = ((api.androidx.room.RoomDatabase$Builder) arg1).fallbackToDestructiveMigration();
                    arg1 = ((api.androidx.room.RoomDatabase$Builder) arg1).build();
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.work.impl.WorkDatabase.class);
                    return arg1;
            }
        }
    }
}
