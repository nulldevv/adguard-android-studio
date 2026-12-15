package lowered.androidx.work.impl;

/** WorkDatabase_Impl.java (androidx.work.impl.WorkDatabase_Impl) */
public final class WorkDatabase_Impl {
    /** Landroidx/work/impl/model/DependencyDao; */
    public volatile Object _dependencyDao;
    /** Landroidx/work/impl/model/PreferenceDao; */
    public volatile Object _preferenceDao;
    /** Landroidx/work/impl/model/RawWorkInfoDao; */
    public volatile Object _rawWorkInfoDao;
    /** Landroidx/work/impl/model/SystemIdInfoDao; */
    public volatile Object _systemIdInfoDao;
    /** Landroidx/work/impl/model/WorkNameDao; */
    public volatile Object _workNameDao;
    /** Landroidx/work/impl/model/WorkProgressDao; */
    public volatile Object _workProgressDao;
    /** Landroidx/work/impl/model/WorkSpecDao; */
    public volatile Object _workSpecDao;
    /** Landroidx/work/impl/model/WorkTagDao; */
    public volatile Object _workTagDao;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.androidx.work.impl.WorkDatabase) self).$init();
        return;
    }

    /** access$000(Landroidx/work/impl/WorkDatabase_Impl;)Ljava/util/List; */
    public static Object access$000(Object arg1) throws Throwable {
        arg1 = ((api.androidx.room.RoomDatabase) arg1).mCallbacks;
        return arg1;
    }

    /** access$100(Landroidx/work/impl/WorkDatabase_Impl;)Ljava/util/List; */
    public static Object access$100(Object arg1) throws Throwable {
        arg1 = ((api.androidx.room.RoomDatabase) arg1).mCallbacks;
        return arg1;
    }

    /** access$1000(Landroidx/work/impl/WorkDatabase_Impl;)Ljava/util/List; */
    public static Object access$1000(Object arg1) throws Throwable {
        arg1 = ((api.androidx.room.RoomDatabase) arg1).mCallbacks;
        return arg1;
    }

    /** access$200(Landroidx/work/impl/WorkDatabase_Impl;)Ljava/util/List; */
    public static Object access$200(Object arg1) throws Throwable {
        arg1 = ((api.androidx.room.RoomDatabase) arg1).mCallbacks;
        return arg1;
    }

    /** access$300(Landroidx/work/impl/WorkDatabase_Impl;)Ljava/util/List; */
    public static Object access$300(Object arg1) throws Throwable {
        arg1 = ((api.androidx.room.RoomDatabase) arg1).mCallbacks;
        return arg1;
    }

    /** access$400(Landroidx/work/impl/WorkDatabase_Impl;)Ljava/util/List; */
    public static Object access$400(Object arg1) throws Throwable {
        arg1 = ((api.androidx.room.RoomDatabase) arg1).mCallbacks;
        return arg1;
    }

    /** access$500(Landroidx/work/impl/WorkDatabase_Impl;)Ljava/util/List; */
    public static Object access$500(Object arg1) throws Throwable {
        arg1 = ((api.androidx.room.RoomDatabase) arg1).mCallbacks;
        return arg1;
    }

    /** access$602(Landroidx/work/impl/WorkDatabase_Impl;Landroidx/sqlite/db/SupportSQLiteDatabase;)Landroidx/sqlite/db/SupportSQLiteDatabase; */
    public static Object access$602(Object arg1, Object arg2) throws Throwable {
        ((api.androidx.room.RoomDatabase) arg1).mDatabase = arg2;
        return arg2;
    }

    /** access$700(Landroidx/work/impl/WorkDatabase_Impl;Landroidx/sqlite/db/SupportSQLiteDatabase;)V */
    public static void access$700(Object arg1, Object arg2) throws Throwable {
        ((api.androidx.room.RoomDatabase) arg1).internalInitInvalidationTracker(arg2);
        return;
    }

    /** access$800(Landroidx/work/impl/WorkDatabase_Impl;)Ljava/util/List; */
    public static Object access$800(Object arg1) throws Throwable {
        arg1 = ((api.androidx.room.RoomDatabase) arg1).mCallbacks;
        return arg1;
    }

    /** access$900(Landroidx/work/impl/WorkDatabase_Impl;)Ljava/util/List; */
    public static Object access$900(Object arg1) throws Throwable {
        arg1 = ((api.androidx.room.RoomDatabase) arg1).mCallbacks;
        return arg1;
    }

    /** clearAllTables()V */
    public static void clearAllTables(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "VACUUM";
                    o1 = "PRAGMA wal_checkpoint(FULL)";
                    ((api.androidx.room.RoomDatabase) self).assertNotMainThread2();
                    o2 = ((api.androidx.room.RoomDatabase) self).getOpenHelper2();
                    o2 = ((api.androidx.sqlite.db.SupportSQLiteOpenHelper) o2).getWritableDatabase();
                case 1:
                    try {
                        ((api.androidx.room.RoomDatabase) self).beginTransaction2();
                        o3 = "PRAGMA defer_foreign_keys = TRUE";
                        ((api.androidx.sqlite.db.SupportSQLiteDatabase) o2).execSQL(o3);
                        o3 = "DELETE FROM `Dependency`";
                        ((api.androidx.sqlite.db.SupportSQLiteDatabase) o2).execSQL(o3);
                        o3 = "DELETE FROM `WorkSpec`";
                        ((api.androidx.sqlite.db.SupportSQLiteDatabase) o2).execSQL(o3);
                        o3 = "DELETE FROM `WorkTag`";
                        ((api.androidx.sqlite.db.SupportSQLiteDatabase) o2).execSQL(o3);
                        o3 = "DELETE FROM `SystemIdInfo`";
                        ((api.androidx.sqlite.db.SupportSQLiteDatabase) o2).execSQL(o3);
                        o3 = "DELETE FROM `WorkName`";
                        ((api.androidx.sqlite.db.SupportSQLiteDatabase) o2).execSQL(o3);
                        o3 = "DELETE FROM `WorkProgress`";
                        ((api.androidx.sqlite.db.SupportSQLiteDatabase) o2).execSQL(o3);
                        o3 = "DELETE FROM `Preference`";
                        ((api.androidx.sqlite.db.SupportSQLiteDatabase) o2).execSQL(o3);
                        ((api.androidx.room.RoomDatabase) self).setTransactionSuccessful2();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    ((api.androidx.room.RoomDatabase) self).endTransaction2();
                    o1 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o2).query$2(o1);
                    ((api.android.database.Cursor) o1).close();
                    i1 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o2).inTransaction();
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    ((api.androidx.sqlite.db.SupportSQLiteDatabase) o2).execSQL(o0);
                case 4:
                    return;
                case 5:
                    o3 = caughtError;
                    ((api.androidx.room.RoomDatabase) self).endTransaction2();
                    o1 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o2).query$2(o1);
                    ((api.android.database.Cursor) o1).close();
                    i1 = ((api.androidx.sqlite.db.SupportSQLiteDatabase) o2).inTransaction();
                    if (i1 != 0) { block = 7; continue; }
                case 6:
                    ((api.androidx.sqlite.db.SupportSQLiteDatabase) o2).execSQL(o0);
                case 7:
                    throw (Throwable) o3;
            }
        }
    }

    /** createInvalidationTracker()Landroidx/room/InvalidationTracker; */
    public static Object createInvalidationTracker(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i1 = 0;
        o0 = api.java.util.HashMap.$allocate();
        i1 = 0;
        o1 = null;
        ((api.java.util.HashMap) o0).$init(i1);
        o2 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o2).$init(i1);
        o1 = api.androidx.room.InvalidationTracker.$allocate();
        o8 = "WorkProgress";
        o9 = "Preference";
        o3 = "Dependency";
        o4 = "WorkSpec";
        o5 = "WorkTag";
        o6 = "SystemIdInfo";
        o7 = "WorkName";
        o3 = new api.java.lang.String[] {(api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o5, (api.java.lang.String) o6, (api.java.lang.String) o7, (api.java.lang.String) o8, (api.java.lang.String) o9};
        ((api.androidx.room.InvalidationTracker) o1).$init(self, o0, o2, o3);
        return o1;
    }

    /** createOpenHelper(Landroidx/room/DatabaseConfiguration;)Landroidx/sqlite/db/SupportSQLiteOpenHelper; */
    public static Object createOpenHelper(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        o0 = api.androidx.room.RoomOpenHelper.$allocate();
        o1 = api.androidx.work.impl.WorkDatabase_Impl$1.$allocate();
        i2 = 20;
        ((api.androidx.work.impl.WorkDatabase_Impl$1) o1).$init(self, i2);
        o2 = "7d73d21f1bd82c9e5268b6dcf9fde2cb";
        o3 = "3071c8717539de5d5353f4c8cd59a032";
        ((api.androidx.room.RoomOpenHelper) o0).$init(arg1, o1, o2, o3);
        o1 = ((api.androidx.room.DatabaseConfiguration) arg1).context;
        o1 = api.androidx.sqlite.db.SupportSQLiteOpenHelper$Configuration.builder(o1);
        o2 = ((api.androidx.room.DatabaseConfiguration) arg1).name;
        o1 = ((api.androidx.sqlite.db.SupportSQLiteOpenHelper$Configuration$Builder) o1).name(o2);
        o0 = ((api.androidx.sqlite.db.SupportSQLiteOpenHelper$Configuration$Builder) o1).callback(o0);
        o0 = ((api.androidx.sqlite.db.SupportSQLiteOpenHelper$Configuration$Builder) o0).build();
        arg1 = ((api.androidx.room.DatabaseConfiguration) arg1).sqliteOpenHelperFactory;
        arg1 = ((api.androidx.sqlite.db.SupportSQLiteOpenHelper$Factory) arg1).create(o0);
        return arg1;
    }

    /** dependencyDao()Landroidx/work/impl/model/DependencyDao; */
    public static Object dependencyDao(Object self) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.WorkDatabase_Impl) self)._dependencyDao;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.work.impl.WorkDatabase_Impl) self)._dependencyDao;
                    return o0;
                case 2:
                    bridge.Runtime.lock(self);
                case 3:
                    try {
                        o0 = ((api.androidx.work.impl.WorkDatabase_Impl) self)._dependencyDao;
                        if (o0 != null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        o0 = api.androidx.work.impl.model.DependencyDao_Impl.$allocate();
                        ((api.androidx.work.impl.model.DependencyDao_Impl) o0).$init(self);
                        ((api.androidx.work.impl.WorkDatabase_Impl) self)._dependencyDao = o0;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        o0 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        o0 = ((api.androidx.work.impl.WorkDatabase_Impl) self)._dependencyDao;
                        bridge.Runtime.unlock(self);
                        return o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    throw (Throwable) o0;
            }
        }
    }

    /** getAutoMigrations(Ljava/util/Map;)Ljava/util/List; */
    public static Object getAutoMigrations(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i5 = 0, i6 = 0, iA1 = 0;
        arg1 = api.androidx.work.impl.WorkDatabase_AutoMigration_13_14_Impl.$allocate();
        ((api.androidx.work.impl.WorkDatabase_AutoMigration_13_14_Impl) arg1).$init();
        o0 = api.androidx.work.impl.WorkDatabase_AutoMigration_14_15_Impl.$allocate();
        ((api.androidx.work.impl.WorkDatabase_AutoMigration_14_15_Impl) o0).$init();
        o1 = api.androidx.work.impl.WorkDatabase_AutoMigration_16_17_Impl.$allocate();
        ((api.androidx.work.impl.WorkDatabase_AutoMigration_16_17_Impl) o1).$init();
        o2 = api.androidx.work.impl.WorkDatabase_AutoMigration_17_18_Impl.$allocate();
        ((api.androidx.work.impl.WorkDatabase_AutoMigration_17_18_Impl) o2).$init();
        o3 = api.androidx.work.impl.WorkDatabase_AutoMigration_18_19_Impl.$allocate();
        ((api.androidx.work.impl.WorkDatabase_AutoMigration_18_19_Impl) o3).$init();
        o4 = api.androidx.work.impl.WorkDatabase_AutoMigration_19_20_Impl.$allocate();
        ((api.androidx.work.impl.WorkDatabase_AutoMigration_19_20_Impl) o4).$init();
        i5 = 6;
        o5 = new api.androidx.room.migration.Migration[i5];
        i6 = 0;
        o6 = null;
        ((Object[]) o5)[i6] = arg1;
        iA1 = 1;
        ((Object[]) o5)[iA1] = o0;
        iA1 = 2;
        ((Object[]) o5)[iA1] = o1;
        iA1 = 3;
        ((Object[]) o5)[iA1] = o2;
        iA1 = 4;
        ((Object[]) o5)[iA1] = o3;
        iA1 = 5;
        ((Object[]) o5)[iA1] = o4;
        arg1 = api.java.util.Arrays.asList(o5);
        return arg1;
    }

    /** getRequiredAutoMigrationSpecs()Ljava/util/Set; */
    public static Object getRequiredAutoMigrationSpecs(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.java.util.HashSet.$allocate();
        ((api.java.util.HashSet) o0).$init();
        return o0;
    }

    /** getRequiredTypeConverters()Ljava/util/Map; */
    public static Object getRequiredTypeConverters(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        o1 = api.androidx.work.impl.model.WorkSpecDao.class;
        o2 = api.androidx.work.impl.model.WorkSpecDao_Impl.getRequiredConverters();
        ((api.java.util.HashMap) o0).put(o1, o2);
        o1 = api.androidx.work.impl.model.DependencyDao.class;
        o2 = api.androidx.work.impl.model.DependencyDao_Impl.getRequiredConverters();
        ((api.java.util.HashMap) o0).put(o1, o2);
        o1 = api.androidx.work.impl.model.WorkTagDao.class;
        o2 = api.androidx.work.impl.model.WorkTagDao_Impl.getRequiredConverters();
        ((api.java.util.HashMap) o0).put(o1, o2);
        o1 = api.androidx.work.impl.model.SystemIdInfoDao.class;
        o2 = api.androidx.work.impl.model.SystemIdInfoDao_Impl.getRequiredConverters();
        ((api.java.util.HashMap) o0).put(o1, o2);
        o1 = api.androidx.work.impl.model.WorkNameDao.class;
        o2 = api.androidx.work.impl.model.WorkNameDao_Impl.getRequiredConverters();
        ((api.java.util.HashMap) o0).put(o1, o2);
        o1 = api.androidx.work.impl.model.WorkProgressDao.class;
        o2 = api.androidx.work.impl.model.WorkProgressDao_Impl.getRequiredConverters();
        ((api.java.util.HashMap) o0).put(o1, o2);
        o1 = api.androidx.work.impl.model.PreferenceDao.class;
        o2 = api.androidx.work.impl.model.PreferenceDao_Impl.getRequiredConverters();
        ((api.java.util.HashMap) o0).put(o1, o2);
        o1 = api.androidx.work.impl.model.RawWorkInfoDao.class;
        o2 = api.androidx.work.impl.model.RawWorkInfoDao_Impl.getRequiredConverters();
        ((api.java.util.HashMap) o0).put(o1, o2);
        return o0;
    }

    /** preferenceDao()Landroidx/work/impl/model/PreferenceDao; */
    public static Object preferenceDao(Object self) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.WorkDatabase_Impl) self)._preferenceDao;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.work.impl.WorkDatabase_Impl) self)._preferenceDao;
                    return o0;
                case 2:
                    bridge.Runtime.lock(self);
                case 3:
                    try {
                        o0 = ((api.androidx.work.impl.WorkDatabase_Impl) self)._preferenceDao;
                        if (o0 != null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        o0 = api.androidx.work.impl.model.PreferenceDao_Impl.$allocate();
                        ((api.androidx.work.impl.model.PreferenceDao_Impl) o0).$init(self);
                        ((api.androidx.work.impl.WorkDatabase_Impl) self)._preferenceDao = o0;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        o0 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        o0 = ((api.androidx.work.impl.WorkDatabase_Impl) self)._preferenceDao;
                        bridge.Runtime.unlock(self);
                        return o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    throw (Throwable) o0;
            }
        }
    }

    /** rawWorkInfoDao()Landroidx/work/impl/model/RawWorkInfoDao; */
    public static Object rawWorkInfoDao(Object self) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.WorkDatabase_Impl) self)._rawWorkInfoDao;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.work.impl.WorkDatabase_Impl) self)._rawWorkInfoDao;
                    return o0;
                case 2:
                    bridge.Runtime.lock(self);
                case 3:
                    try {
                        o0 = ((api.androidx.work.impl.WorkDatabase_Impl) self)._rawWorkInfoDao;
                        if (o0 != null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        o0 = api.androidx.work.impl.model.RawWorkInfoDao_Impl.$allocate();
                        ((api.androidx.work.impl.model.RawWorkInfoDao_Impl) o0).$init(self);
                        ((api.androidx.work.impl.WorkDatabase_Impl) self)._rawWorkInfoDao = o0;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        o0 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        o0 = ((api.androidx.work.impl.WorkDatabase_Impl) self)._rawWorkInfoDao;
                        bridge.Runtime.unlock(self);
                        return o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    throw (Throwable) o0;
            }
        }
    }

    /** systemIdInfoDao()Landroidx/work/impl/model/SystemIdInfoDao; */
    public static Object systemIdInfoDao(Object self) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.WorkDatabase_Impl) self)._systemIdInfoDao;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.work.impl.WorkDatabase_Impl) self)._systemIdInfoDao;
                    return o0;
                case 2:
                    bridge.Runtime.lock(self);
                case 3:
                    try {
                        o0 = ((api.androidx.work.impl.WorkDatabase_Impl) self)._systemIdInfoDao;
                        if (o0 != null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        o0 = api.androidx.work.impl.model.SystemIdInfoDao_Impl.$allocate();
                        ((api.androidx.work.impl.model.SystemIdInfoDao_Impl) o0).$init(self);
                        ((api.androidx.work.impl.WorkDatabase_Impl) self)._systemIdInfoDao = o0;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        o0 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        o0 = ((api.androidx.work.impl.WorkDatabase_Impl) self)._systemIdInfoDao;
                        bridge.Runtime.unlock(self);
                        return o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    throw (Throwable) o0;
            }
        }
    }

    /** workNameDao()Landroidx/work/impl/model/WorkNameDao; */
    public static Object workNameDao(Object self) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.WorkDatabase_Impl) self)._workNameDao;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.work.impl.WorkDatabase_Impl) self)._workNameDao;
                    return o0;
                case 2:
                    bridge.Runtime.lock(self);
                case 3:
                    try {
                        o0 = ((api.androidx.work.impl.WorkDatabase_Impl) self)._workNameDao;
                        if (o0 != null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        o0 = api.androidx.work.impl.model.WorkNameDao_Impl.$allocate();
                        ((api.androidx.work.impl.model.WorkNameDao_Impl) o0).$init(self);
                        ((api.androidx.work.impl.WorkDatabase_Impl) self)._workNameDao = o0;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        o0 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        o0 = ((api.androidx.work.impl.WorkDatabase_Impl) self)._workNameDao;
                        bridge.Runtime.unlock(self);
                        return o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    throw (Throwable) o0;
            }
        }
    }

    /** workProgressDao()Landroidx/work/impl/model/WorkProgressDao; */
    public static Object workProgressDao(Object self) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.WorkDatabase_Impl) self)._workProgressDao;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.work.impl.WorkDatabase_Impl) self)._workProgressDao;
                    return o0;
                case 2:
                    bridge.Runtime.lock(self);
                case 3:
                    try {
                        o0 = ((api.androidx.work.impl.WorkDatabase_Impl) self)._workProgressDao;
                        if (o0 != null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        o0 = api.androidx.work.impl.model.WorkProgressDao_Impl.$allocate();
                        ((api.androidx.work.impl.model.WorkProgressDao_Impl) o0).$init(self);
                        ((api.androidx.work.impl.WorkDatabase_Impl) self)._workProgressDao = o0;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        o0 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        o0 = ((api.androidx.work.impl.WorkDatabase_Impl) self)._workProgressDao;
                        bridge.Runtime.unlock(self);
                        return o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    throw (Throwable) o0;
            }
        }
    }

    /** workSpecDao()Landroidx/work/impl/model/WorkSpecDao; */
    public static Object workSpecDao(Object self) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.WorkDatabase_Impl) self)._workSpecDao;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.work.impl.WorkDatabase_Impl) self)._workSpecDao;
                    return o0;
                case 2:
                    bridge.Runtime.lock(self);
                case 3:
                    try {
                        o0 = ((api.androidx.work.impl.WorkDatabase_Impl) self)._workSpecDao;
                        if (o0 != null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        o0 = api.androidx.work.impl.model.WorkSpecDao_Impl.$allocate();
                        ((api.androidx.work.impl.model.WorkSpecDao_Impl) o0).$init(self);
                        ((api.androidx.work.impl.WorkDatabase_Impl) self)._workSpecDao = o0;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        o0 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        o0 = ((api.androidx.work.impl.WorkDatabase_Impl) self)._workSpecDao;
                        bridge.Runtime.unlock(self);
                        return o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    throw (Throwable) o0;
            }
        }
    }

    /** workTagDao()Landroidx/work/impl/model/WorkTagDao; */
    public static Object workTagDao(Object self) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.WorkDatabase_Impl) self)._workTagDao;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.work.impl.WorkDatabase_Impl) self)._workTagDao;
                    return o0;
                case 2:
                    bridge.Runtime.lock(self);
                case 3:
                    try {
                        o0 = ((api.androidx.work.impl.WorkDatabase_Impl) self)._workTagDao;
                        if (o0 != null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        o0 = api.androidx.work.impl.model.WorkTagDao_Impl.$allocate();
                        ((api.androidx.work.impl.model.WorkTagDao_Impl) o0).$init(self);
                        ((api.androidx.work.impl.WorkDatabase_Impl) self)._workTagDao = o0;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        o0 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        o0 = ((api.androidx.work.impl.WorkDatabase_Impl) self)._workTagDao;
                        bridge.Runtime.unlock(self);
                        return o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    throw (Throwable) o0;
            }
        }
    }
}
