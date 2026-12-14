package lowered.androidx.work.impl;

/** androidx.work.impl.WorkDatabase_Impl$1 */
public final class WorkDatabase_Impl$1 {
    /** Landroidx/work/impl/WorkDatabase_Impl; */
    public Object this$0;

    /** <init>(Landroidx/work/impl/WorkDatabase_Impl;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.androidx.work.impl.WorkDatabase_Impl$1) self).this$0 = arg1;
        ((api.androidx.room.RoomOpenHelper$Delegate) self).$init(arg2);
        return;
    }

    /** createAllTables(Landroidx/sqlite/db/SupportSQLiteDatabase;)V */
    public static void createAllTables(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "CREATE TABLE IF NOT EXISTS `Dependency` (`work_spec_id` TEXT NOT NULL, `prerequisite_id` TEXT NOT NULL, PRIMARY KEY(`work_spec_id`, `prerequisite_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE , FOREIGN KEY(`prerequisite_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )";
        ((api.androidx.sqlite.db.SupportSQLiteDatabase) arg1).execSQL(o0);
        o0 = "CREATE INDEX IF NOT EXISTS `index_Dependency_work_spec_id` ON `Dependency` (`work_spec_id`)";
        ((api.androidx.sqlite.db.SupportSQLiteDatabase) arg1).execSQL(o0);
        o0 = "CREATE INDEX IF NOT EXISTS `index_Dependency_prerequisite_id` ON `Dependency` (`prerequisite_id`)";
        ((api.androidx.sqlite.db.SupportSQLiteDatabase) arg1).execSQL(o0);
        o0 = "CREATE TABLE IF NOT EXISTS `WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT NOT NULL, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `last_enqueue_time` INTEGER NOT NULL DEFAULT -1, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `out_of_quota_policy` INTEGER NOT NULL, `period_count` INTEGER NOT NULL DEFAULT 0, `generation` INTEGER NOT NULL DEFAULT 0, `next_schedule_time_override` INTEGER NOT NULL DEFAULT 9223372036854775807, `next_schedule_time_override_generation` INTEGER NOT NULL DEFAULT 0, `stop_reason` INTEGER NOT NULL DEFAULT -256, `required_network_type` INTEGER NOT NULL, `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB NOT NULL, PRIMARY KEY(`id`))";
        ((api.androidx.sqlite.db.SupportSQLiteDatabase) arg1).execSQL(o0);
        o0 = "CREATE INDEX IF NOT EXISTS `index_WorkSpec_schedule_requested_at` ON `WorkSpec` (`schedule_requested_at`)";
        ((api.androidx.sqlite.db.SupportSQLiteDatabase) arg1).execSQL(o0);
        o0 = "CREATE INDEX IF NOT EXISTS `index_WorkSpec_last_enqueue_time` ON `WorkSpec` (`last_enqueue_time`)";
        ((api.androidx.sqlite.db.SupportSQLiteDatabase) arg1).execSQL(o0);
        o0 = "CREATE TABLE IF NOT EXISTS `WorkTag` (`tag` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`tag`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )";
        ((api.androidx.sqlite.db.SupportSQLiteDatabase) arg1).execSQL(o0);
        o0 = "CREATE INDEX IF NOT EXISTS `index_WorkTag_work_spec_id` ON `WorkTag` (`work_spec_id`)";
        ((api.androidx.sqlite.db.SupportSQLiteDatabase) arg1).execSQL(o0);
        o0 = "CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `generation` INTEGER NOT NULL DEFAULT 0, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`, `generation`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )";
        ((api.androidx.sqlite.db.SupportSQLiteDatabase) arg1).execSQL(o0);
        o0 = "CREATE TABLE IF NOT EXISTS `WorkName` (`name` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`name`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )";
        ((api.androidx.sqlite.db.SupportSQLiteDatabase) arg1).execSQL(o0);
        o0 = "CREATE INDEX IF NOT EXISTS `index_WorkName_work_spec_id` ON `WorkName` (`work_spec_id`)";
        ((api.androidx.sqlite.db.SupportSQLiteDatabase) arg1).execSQL(o0);
        o0 = "CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )";
        ((api.androidx.sqlite.db.SupportSQLiteDatabase) arg1).execSQL(o0);
        o0 = "CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))";
        ((api.androidx.sqlite.db.SupportSQLiteDatabase) arg1).execSQL(o0);
        o0 = "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)";
        ((api.androidx.sqlite.db.SupportSQLiteDatabase) arg1).execSQL(o0);
        o0 = "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, \'7d73d21f1bd82c9e5268b6dcf9fde2cb\')";
        ((api.androidx.sqlite.db.SupportSQLiteDatabase) arg1).execSQL(o0);
        return;
    }

    /** dropAllTables(Landroidx/sqlite/db/SupportSQLiteDatabase;)V */
    public static void dropAllTables(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "DROP TABLE IF EXISTS `Dependency`";
                    ((api.androidx.sqlite.db.SupportSQLiteDatabase) arg1).execSQL(o0);
                    o0 = "DROP TABLE IF EXISTS `WorkSpec`";
                    ((api.androidx.sqlite.db.SupportSQLiteDatabase) arg1).execSQL(o0);
                    o0 = "DROP TABLE IF EXISTS `WorkTag`";
                    ((api.androidx.sqlite.db.SupportSQLiteDatabase) arg1).execSQL(o0);
                    o0 = "DROP TABLE IF EXISTS `SystemIdInfo`";
                    ((api.androidx.sqlite.db.SupportSQLiteDatabase) arg1).execSQL(o0);
                    o0 = "DROP TABLE IF EXISTS `WorkName`";
                    ((api.androidx.sqlite.db.SupportSQLiteDatabase) arg1).execSQL(o0);
                    o0 = "DROP TABLE IF EXISTS `WorkProgress`";
                    ((api.androidx.sqlite.db.SupportSQLiteDatabase) arg1).execSQL(o0);
                    o0 = "DROP TABLE IF EXISTS `Preference`";
                    ((api.androidx.sqlite.db.SupportSQLiteDatabase) arg1).execSQL(o0);
                    o0 = ((api.androidx.work.impl.WorkDatabase_Impl$1) self).this$0;
                    o0 = api.androidx.work.impl.WorkDatabase_Impl.access$000(o0);
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.work.impl.WorkDatabase_Impl$1) self).this$0;
                    o0 = api.androidx.work.impl.WorkDatabase_Impl.access$100(o0);
                    i0 = ((api.java.util.List) o0).size();
                    i1 = 0;
                    o1 = null;
                case 2:
                    if (i1 >= i0) { block = 4; continue; }
                case 3:
                    o2 = ((api.androidx.work.impl.WorkDatabase_Impl$1) self).this$0;
                    o2 = api.androidx.work.impl.WorkDatabase_Impl.access$200(o2);
                    o2 = ((api.java.util.List) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.room.RoomDatabase$Callback.class);
                    ((api.androidx.room.RoomDatabase$Callback) o2).onDestructiveMigration(arg1);
                    i1 = i1 + 1;
                    block = 2; continue;
                case 4:
                    return;
            }
        }
    }

    /** onCreate(Landroidx/sqlite/db/SupportSQLiteDatabase;)V */
    public static void onCreate(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.WorkDatabase_Impl$1) self).this$0;
                    o0 = api.androidx.work.impl.WorkDatabase_Impl.access$300(o0);
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.work.impl.WorkDatabase_Impl$1) self).this$0;
                    o0 = api.androidx.work.impl.WorkDatabase_Impl.access$400(o0);
                    i0 = ((api.java.util.List) o0).size();
                    i1 = 0;
                    o1 = null;
                case 2:
                    if (i1 >= i0) { block = 4; continue; }
                case 3:
                    o2 = ((api.androidx.work.impl.WorkDatabase_Impl$1) self).this$0;
                    o2 = api.androidx.work.impl.WorkDatabase_Impl.access$500(o2);
                    o2 = ((api.java.util.List) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.room.RoomDatabase$Callback.class);
                    ((api.androidx.room.RoomDatabase$Callback) o2).onCreate(arg1);
                    i1 = i1 + 1;
                    block = 2; continue;
                case 4:
                    return;
            }
        }
    }

    /** onOpen(Landroidx/sqlite/db/SupportSQLiteDatabase;)V */
    public static void onOpen(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.WorkDatabase_Impl$1) self).this$0;
                    api.androidx.work.impl.WorkDatabase_Impl.access$602(o0, arg1);
                    o0 = "PRAGMA foreign_keys = ON";
                    ((api.androidx.sqlite.db.SupportSQLiteDatabase) arg1).execSQL(o0);
                    o0 = ((api.androidx.work.impl.WorkDatabase_Impl$1) self).this$0;
                    api.androidx.work.impl.WorkDatabase_Impl.access$700(o0, arg1);
                    o0 = ((api.androidx.work.impl.WorkDatabase_Impl$1) self).this$0;
                    o0 = api.androidx.work.impl.WorkDatabase_Impl.access$800(o0);
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.work.impl.WorkDatabase_Impl$1) self).this$0;
                    o0 = api.androidx.work.impl.WorkDatabase_Impl.access$900(o0);
                    i0 = ((api.java.util.List) o0).size();
                    i1 = 0;
                    o1 = null;
                case 2:
                    if (i1 >= i0) { block = 4; continue; }
                case 3:
                    o2 = ((api.androidx.work.impl.WorkDatabase_Impl$1) self).this$0;
                    o2 = api.androidx.work.impl.WorkDatabase_Impl.access$1000(o2);
                    o2 = ((api.java.util.List) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.room.RoomDatabase$Callback.class);
                    ((api.androidx.room.RoomDatabase$Callback) o2).onOpen(arg1);
                    i1 = i1 + 1;
                    block = 2; continue;
                case 4:
                    return;
            }
        }
    }

    /** onPostMigrate(Landroidx/sqlite/db/SupportSQLiteDatabase;)V */
    public static void onPostMigrate(Object self, Object arg1) throws Throwable {
        return;
    }

    /** onPreMigrate(Landroidx/sqlite/db/SupportSQLiteDatabase;)V */
    public static void onPreMigrate(Object self, Object arg1) throws Throwable {
        api.androidx.room.util.DBUtil.dropFtsSyncTriggers(arg1);
        return;
    }

    /** onValidateSchema(Landroidx/sqlite/db/SupportSQLiteDatabase;)Landroidx/room/RoomOpenHelper$ValidationResult; */
    public static Object onValidateSchema(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o21 = null, o22 = null, o23 = null, o25 = null, o26 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i12 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i24 = 0, i25 = 0, i26 = 0, i27 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    o1 = api.java.util.HashMap.$allocate();
                    i2 = 2;
                    ((api.java.util.HashMap) o1).$init(i2);
                    o10 = api.androidx.room.util.TableInfo$Column.$allocate();
                    i8 = 0;
                    o8 = null;
                    i9 = 1;
                    o4 = "work_spec_id";
                    o5 = "TEXT";
                    i6 = 1;
                    i7 = 1;
                    o3 = o10;
                    ((api.androidx.room.util.TableInfo$Column) o3).$init(o4, o5, i6, i7, o8, i9);
                    o3 = "work_spec_id";
                    ((api.java.util.HashMap) o1).put(o3, o10);
                    o4 = api.androidx.room.util.TableInfo$Column.$allocate();
                    i16 = 0;
                    o16 = null;
                    i17 = 1;
                    o12 = "prerequisite_id";
                    o13 = "TEXT";
                    i14 = 1;
                    i15 = 2;
                    o11 = o4;
                    ((api.androidx.room.util.TableInfo$Column) o11).$init(o12, o13, i14, i15, o16, i17);
                    o5 = "prerequisite_id";
                    ((api.java.util.HashMap) o1).put(o5, o4);
                    o4 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o4).$init(i2);
                    o12 = api.androidx.room.util.TableInfo$ForeignKey.$allocate();
                    o6 = new api.java.lang.String[] {(api.java.lang.String) o3};
                    o10 = api.java.util.Arrays.asList(o6);
                    o13 = "id";
                    o6 = new api.java.lang.String[] {(api.java.lang.String) o13};
                    o11 = api.java.util.Arrays.asList(o6);
                    o7 = "WorkSpec";
                    o8 = "CASCADE";
                    o9 = "CASCADE";
                    o6 = o12;
                    ((api.androidx.room.util.TableInfo$ForeignKey) o6).$init(o7, o8, o9, o10, o11);
                    ((api.java.util.HashSet) o4).add(o12);
                    o6 = api.androidx.room.util.TableInfo$ForeignKey.$allocate();
                    o7 = new api.java.lang.String[] {(api.java.lang.String) o5};
                    o18 = api.java.util.Arrays.asList(o7);
                    o7 = new api.java.lang.String[] {(api.java.lang.String) o13};
                    o19 = api.java.util.Arrays.asList(o7);
                    o15 = "WorkSpec";
                    o16 = "CASCADE";
                    o17 = "CASCADE";
                    o14 = o6;
                    ((api.androidx.room.util.TableInfo$ForeignKey) o14).$init(o15, o16, o17, o18, o19);
                    ((api.java.util.HashSet) o4).add(o6);
                    o6 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o6).$init(i2);
                    o7 = api.androidx.room.util.TableInfo$Index.$allocate();
                    o8 = new api.java.lang.String[] {(api.java.lang.String) o3};
                    o8 = api.java.util.Arrays.asList(o8);
                    o9 = "ASC";
                    o10 = new api.java.lang.String[] {(api.java.lang.String) o9};
                    o10 = api.java.util.Arrays.asList(o10);
                    o11 = "index_Dependency_work_spec_id";
                    i12 = 0;
                    o12 = null;
                    ((api.androidx.room.util.TableInfo$Index) o7).$init(o11, i12, o8, o10);
                    ((api.java.util.HashSet) o6).add(o7);
                    o7 = api.androidx.room.util.TableInfo$Index.$allocate();
                    o5 = new api.java.lang.String[] {(api.java.lang.String) o5};
                    o5 = api.java.util.Arrays.asList(o5);
                    o8 = new api.java.lang.String[] {(api.java.lang.String) o9};
                    o8 = api.java.util.Arrays.asList(o8);
                    o10 = "index_Dependency_prerequisite_id";
                    ((api.androidx.room.util.TableInfo$Index) o7).$init(o10, i12, o5, o8);
                    ((api.java.util.HashSet) o6).add(o7);
                    o5 = api.androidx.room.util.TableInfo.$allocate();
                    o7 = "Dependency";
                    ((api.androidx.room.util.TableInfo) o5).$init(o7, o1, o4, o6);
                    o1 = api.androidx.room.util.TableInfo.read(o0, o7);
                    i4 = ((api.androidx.room.util.TableInfo) o5).$equals(o1);
                    o6 = "\n Found:\n";
                    if (i4 != 0) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.room.RoomOpenHelper$ValidationResult.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Dependency(androidx.work.impl.model.Dependency).\n Expected:\n";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o5);
                    ((api.java.lang.StringBuilder) o2).append(o6);
                    ((api.java.lang.StringBuilder) o2).append$2(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.androidx.room.RoomOpenHelper$ValidationResult) o0).$init(i12, o1);
                    return o0;
                case 2:
                    o1 = api.java.util.HashMap.$allocate();
                    i4 = 30;
                    ((api.java.util.HashMap) o1).$init(i4);
                    o4 = api.androidx.room.util.TableInfo$Column.$allocate();
                    i19 = 0;
                    o19 = null;
                    i20 = 1;
                    i17 = 1;
                    i18 = 1;
                    o15 = "id";
                    o16 = "TEXT";
                    o14 = o4;
                    ((api.androidx.room.util.TableInfo$Column) o14).$init(o15, o16, i17, i18, o19, i20);
                    ((api.java.util.HashMap) o1).put(o13, o4);
                    o4 = api.androidx.room.util.TableInfo$Column.$allocate();
                    i26 = 0;
                    o26 = null;
                    i27 = 1;
                    i24 = 1;
                    i25 = 0;
                    o25 = null;
                    o22 = "state";
                    o23 = "INTEGER";
                    o21 = o4;
                    ((api.androidx.room.util.TableInfo$Column) o21).$init(o22, o23, i24, i25, o26, i27);
                    o5 = "state";
                    ((api.java.util.HashMap) o1).put(o5, o4);
                    o4 = api.androidx.room.util.TableInfo$Column.$allocate();
                    i18 = 0;
                    o18 = null;
                    o15 = "worker_class_name";
                    o16 = "TEXT";
                    o14 = o4;
                    ((api.androidx.room.util.TableInfo$Column) o14).$init(o15, o16, i17, i18, o19, i20);
                    o5 = "worker_class_name";
                    ((api.java.util.HashMap) o1).put(o5, o4);
                    o4 = api.androidx.room.util.TableInfo$Column.$allocate();
                    o15 = "input_merger_class_name";
                    o16 = "TEXT";
                    o14 = o4;
                    ((api.androidx.room.util.TableInfo$Column) o14).$init(o15, o16, i17, i18, o19, i20);
                    o5 = "input_merger_class_name";
                    ((api.java.util.HashMap) o1).put(o5, o4);
                    o4 = api.androidx.room.util.TableInfo$Column.$allocate();
                    o15 = "input";
                    o16 = "BLOB";
                    o14 = o4;
                    ((api.androidx.room.util.TableInfo$Column) o14).$init(o15, o16, i17, i18, o19, i20);
                    o5 = "input";
                    ((api.java.util.HashMap) o1).put(o5, o4);
                    o4 = api.androidx.room.util.TableInfo$Column.$allocate();
                    o15 = "output";
                    o16 = "BLOB";
                    o14 = o4;
                    ((api.androidx.room.util.TableInfo$Column) o14).$init(o15, o16, i17, i18, o19, i20);
                    o5 = "output";
                    ((api.java.util.HashMap) o1).put(o5, o4);
                    o4 = api.androidx.room.util.TableInfo$Column.$allocate();
                    o15 = "initial_delay";
                    o16 = "INTEGER";
                    o14 = o4;
                    ((api.androidx.room.util.TableInfo$Column) o14).$init(o15, o16, i17, i18, o19, i20);
                    o5 = "initial_delay";
                    ((api.java.util.HashMap) o1).put(o5, o4);
                    o4 = api.androidx.room.util.TableInfo$Column.$allocate();
                    o15 = "interval_duration";
                    o16 = "INTEGER";
                    o14 = o4;
                    ((api.androidx.room.util.TableInfo$Column) o14).$init(o15, o16, i17, i18, o19, i20);
                    o5 = "interval_duration";
                    ((api.java.util.HashMap) o1).put(o5, o4);
                    o4 = api.androidx.room.util.TableInfo$Column.$allocate();
                    o15 = "flex_duration";
                    o16 = "INTEGER";
                    o14 = o4;
                    ((api.androidx.room.util.TableInfo$Column) o14).$init(o15, o16, i17, i18, o19, i20);
                    o5 = "flex_duration";
                    ((api.java.util.HashMap) o1).put(o5, o4);
                    o4 = api.androidx.room.util.TableInfo$Column.$allocate();
                    o15 = "run_attempt_count";
                    o16 = "INTEGER";
                    o14 = o4;
                    ((api.androidx.room.util.TableInfo$Column) o14).$init(o15, o16, i17, i18, o19, i20);
                    o5 = "run_attempt_count";
                    ((api.java.util.HashMap) o1).put(o5, o4);
                    o4 = api.androidx.room.util.TableInfo$Column.$allocate();
                    o15 = "backoff_policy";
                    o16 = "INTEGER";
                    o14 = o4;
                    ((api.androidx.room.util.TableInfo$Column) o14).$init(o15, o16, i17, i18, o19, i20);
                    o5 = "backoff_policy";
                    ((api.java.util.HashMap) o1).put(o5, o4);
                    o4 = api.androidx.room.util.TableInfo$Column.$allocate();
                    o15 = "backoff_delay_duration";
                    o16 = "INTEGER";
                    o14 = o4;
                    ((api.androidx.room.util.TableInfo$Column) o14).$init(o15, o16, i17, i18, o19, i20);
                    o5 = "backoff_delay_duration";
                    ((api.java.util.HashMap) o1).put(o5, o4);
                    o4 = api.androidx.room.util.TableInfo$Column.$allocate();
                    o19 = "-1";
                    o15 = "last_enqueue_time";
                    o16 = "INTEGER";
                    o14 = o4;
                    ((api.androidx.room.util.TableInfo$Column) o14).$init(o15, o16, i17, i18, o19, i20);
                    o5 = "last_enqueue_time";
                    ((api.java.util.HashMap) o1).put(o5, o4);
                    o4 = api.androidx.room.util.TableInfo$Column.$allocate();
                    i19 = 0;
                    o19 = null;
                    o15 = "minimum_retention_duration";
                    o16 = "INTEGER";
                    o14 = o4;
                    ((api.androidx.room.util.TableInfo$Column) o14).$init(o15, o16, i17, i18, o19, i20);
                    o7 = "minimum_retention_duration";
                    ((api.java.util.HashMap) o1).put(o7, o4);
                    o4 = api.androidx.room.util.TableInfo$Column.$allocate();
                    o15 = "schedule_requested_at";
                    o16 = "INTEGER";
                    o14 = o4;
                    ((api.androidx.room.util.TableInfo$Column) o14).$init(o15, o16, i17, i18, o19, i20);
                    o7 = "schedule_requested_at";
                    ((api.java.util.HashMap) o1).put(o7, o4);
                    o4 = api.androidx.room.util.TableInfo$Column.$allocate();
                    o15 = "run_in_foreground";
                    o16 = "INTEGER";
                    o14 = o4;
                    ((api.androidx.room.util.TableInfo$Column) o14).$init(o15, o16, i17, i18, o19, i20);
                    o8 = "run_in_foreground";
                    ((api.java.util.HashMap) o1).put(o8, o4);
                    o4 = api.androidx.room.util.TableInfo$Column.$allocate();
                    o15 = "out_of_quota_policy";
                    o16 = "INTEGER";
                    o14 = o4;
                    ((api.androidx.room.util.TableInfo$Column) o14).$init(o15, o16, i17, i18, o19, i20);
                    o8 = "out_of_quota_policy";
                    ((api.java.util.HashMap) o1).put(o8, o4);
                    o4 = api.androidx.room.util.TableInfo$Column.$allocate();
                    o19 = "0";
                    o15 = "period_count";
                    o16 = "INTEGER";
                    o14 = o4;
                    ((api.androidx.room.util.TableInfo$Column) o14).$init(o15, o16, i17, i18, o19, i20);
                    o8 = "period_count";
                    ((api.java.util.HashMap) o1).put(o8, o4);
                    o4 = api.androidx.room.util.TableInfo$Column.$allocate();
                    o19 = "0";
                    o15 = "generation";
                    o16 = "INTEGER";
                    o14 = o4;
                    ((api.androidx.room.util.TableInfo$Column) o14).$init(o15, o16, i17, i18, o19, i20);
                    o8 = "generation";
                    ((api.java.util.HashMap) o1).put(o8, o4);
                    o4 = api.androidx.room.util.TableInfo$Column.$allocate();
                    o19 = "9223372036854775807";
                    o15 = "next_schedule_time_override";
                    o16 = "INTEGER";
                    o14 = o4;
                    ((api.androidx.room.util.TableInfo$Column) o14).$init(o15, o16, i17, i18, o19, i20);
                    o10 = "next_schedule_time_override";
                    ((api.java.util.HashMap) o1).put(o10, o4);
                    o4 = api.androidx.room.util.TableInfo$Column.$allocate();
                    o19 = "0";
                    o15 = "next_schedule_time_override_generation";
                    o16 = "INTEGER";
                    o14 = o4;
                    ((api.androidx.room.util.TableInfo$Column) o14).$init(o15, o16, i17, i18, o19, i20);
                    o10 = "next_schedule_time_override_generation";
                    ((api.java.util.HashMap) o1).put(o10, o4);
                    o4 = api.androidx.room.util.TableInfo$Column.$allocate();
                    o19 = "-256";
                    o15 = "stop_reason";
                    o16 = "INTEGER";
                    o14 = o4;
                    ((api.androidx.room.util.TableInfo$Column) o14).$init(o15, o16, i17, i18, o19, i20);
                    o10 = "stop_reason";
                    ((api.java.util.HashMap) o1).put(o10, o4);
                    o4 = api.androidx.room.util.TableInfo$Column.$allocate();
                    i19 = 0;
                    o19 = null;
                    o15 = "required_network_type";
                    o16 = "INTEGER";
                    o14 = o4;
                    ((api.androidx.room.util.TableInfo$Column) o14).$init(o15, o16, i17, i18, o19, i20);
                    o10 = "required_network_type";
                    ((api.java.util.HashMap) o1).put(o10, o4);
                    o4 = api.androidx.room.util.TableInfo$Column.$allocate();
                    o15 = "requires_charging";
                    o16 = "INTEGER";
                    o14 = o4;
                    ((api.androidx.room.util.TableInfo$Column) o14).$init(o15, o16, i17, i18, o19, i20);
                    o10 = "requires_charging";
                    ((api.java.util.HashMap) o1).put(o10, o4);
                    o4 = api.androidx.room.util.TableInfo$Column.$allocate();
                    o15 = "requires_device_idle";
                    o16 = "INTEGER";
                    o14 = o4;
                    ((api.androidx.room.util.TableInfo$Column) o14).$init(o15, o16, i17, i18, o19, i20);
                    o10 = "requires_device_idle";
                    ((api.java.util.HashMap) o1).put(o10, o4);
                    o4 = api.androidx.room.util.TableInfo$Column.$allocate();
                    o15 = "requires_battery_not_low";
                    o16 = "INTEGER";
                    o14 = o4;
                    ((api.androidx.room.util.TableInfo$Column) o14).$init(o15, o16, i17, i18, o19, i20);
                    o10 = "requires_battery_not_low";
                    ((api.java.util.HashMap) o1).put(o10, o4);
                    o4 = api.androidx.room.util.TableInfo$Column.$allocate();
                    o15 = "requires_storage_not_low";
                    o16 = "INTEGER";
                    o14 = o4;
                    ((api.androidx.room.util.TableInfo$Column) o14).$init(o15, o16, i17, i18, o19, i20);
                    o10 = "requires_storage_not_low";
                    ((api.java.util.HashMap) o1).put(o10, o4);
                    o4 = api.androidx.room.util.TableInfo$Column.$allocate();
                    o15 = "trigger_content_update_delay";
                    o16 = "INTEGER";
                    o14 = o4;
                    ((api.androidx.room.util.TableInfo$Column) o14).$init(o15, o16, i17, i18, o19, i20);
                    o10 = "trigger_content_update_delay";
                    ((api.java.util.HashMap) o1).put(o10, o4);
                    o4 = api.androidx.room.util.TableInfo$Column.$allocate();
                    o15 = "trigger_max_content_delay";
                    o16 = "INTEGER";
                    o14 = o4;
                    ((api.androidx.room.util.TableInfo$Column) o14).$init(o15, o16, i17, i18, o19, i20);
                    o10 = "trigger_max_content_delay";
                    ((api.java.util.HashMap) o1).put(o10, o4);
                    o4 = api.androidx.room.util.TableInfo$Column.$allocate();
                    o15 = "content_uri_triggers";
                    o16 = "BLOB";
                    o14 = o4;
                    ((api.androidx.room.util.TableInfo$Column) o14).$init(o15, o16, i17, i18, o19, i20);
                    o10 = "content_uri_triggers";
                    ((api.java.util.HashMap) o1).put(o10, o4);
                    o4 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o4).$init(i12);
                    o10 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o10).$init(i2);
                    o11 = api.androidx.room.util.TableInfo$Index.$allocate();
                    o7 = new api.java.lang.String[] {(api.java.lang.String) o7};
                    o7 = api.java.util.Arrays.asList(o7);
                    o14 = new api.java.lang.String[] {(api.java.lang.String) o9};
                    o14 = api.java.util.Arrays.asList(o14);
                    o15 = "index_WorkSpec_schedule_requested_at";
                    ((api.androidx.room.util.TableInfo$Index) o11).$init(o15, i12, o7, o14);
                    ((api.java.util.HashSet) o10).add(o11);
                    o7 = api.androidx.room.util.TableInfo$Index.$allocate();
                    o5 = new api.java.lang.String[] {(api.java.lang.String) o5};
                    o5 = api.java.util.Arrays.asList(o5);
                    o11 = new api.java.lang.String[] {(api.java.lang.String) o9};
                    o11 = api.java.util.Arrays.asList(o11);
                    o14 = "index_WorkSpec_last_enqueue_time";
                    ((api.androidx.room.util.TableInfo$Index) o7).$init(o14, i12, o5, o11);
                    ((api.java.util.HashSet) o10).add(o7);
                    o5 = api.androidx.room.util.TableInfo.$allocate();
                    o7 = "WorkSpec";
                    ((api.androidx.room.util.TableInfo) o5).$init(o7, o1, o4, o10);
                    o1 = api.androidx.room.util.TableInfo.read(o0, o7);
                    i4 = ((api.androidx.room.util.TableInfo) o5).$equals(o1);
                    if (i4 != 0) { block = 4; continue; }
                case 3:
                    o0 = api.androidx.room.RoomOpenHelper$ValidationResult.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "WorkSpec(androidx.work.impl.model.WorkSpec).\n Expected:\n";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o5);
                    ((api.java.lang.StringBuilder) o2).append(o6);
                    ((api.java.lang.StringBuilder) o2).append$2(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.androidx.room.RoomOpenHelper$ValidationResult) o0).$init(i12, o1);
                    return o0;
                case 4:
                    o1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o1).$init(i2);
                    o4 = api.androidx.room.util.TableInfo$Column.$allocate();
                    i19 = 0;
                    o19 = null;
                    i20 = 1;
                    o15 = "tag";
                    o16 = "TEXT";
                    i17 = 1;
                    i18 = 1;
                    o14 = o4;
                    ((api.androidx.room.util.TableInfo$Column) o14).$init(o15, o16, i17, i18, o19, i20);
                    o5 = "tag";
                    ((api.java.util.HashMap) o1).put(o5, o4);
                    o4 = api.androidx.room.util.TableInfo$Column.$allocate();
                    o15 = "work_spec_id";
                    o16 = "TEXT";
                    i18 = 2;
                    o14 = o4;
                    ((api.androidx.room.util.TableInfo$Column) o14).$init(o15, o16, i17, i18, o19, i20);
                    ((api.java.util.HashMap) o1).put(o3, o4);
                    o4 = api.java.util.HashSet.$allocate();
                    i5 = 1;
                    ((api.java.util.HashSet) o4).$init(i5);
                    o7 = api.androidx.room.util.TableInfo$ForeignKey.$allocate();
                    o10 = new api.java.lang.String[] {(api.java.lang.String) o3};
                    o18 = api.java.util.Arrays.asList(o10);
                    o10 = new api.java.lang.String[] {(api.java.lang.String) o13};
                    o19 = api.java.util.Arrays.asList(o10);
                    o15 = "WorkSpec";
                    o16 = "CASCADE";
                    o17 = "CASCADE";
                    o14 = o7;
                    ((api.androidx.room.util.TableInfo$ForeignKey) o14).$init(o15, o16, o17, o18, o19);
                    ((api.java.util.HashSet) o4).add(o7);
                    o7 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o7).$init(i5);
                    o10 = api.androidx.room.util.TableInfo$Index.$allocate();
                    o11 = new api.java.lang.String[] {(api.java.lang.String) o3};
                    o11 = api.java.util.Arrays.asList(o11);
                    o14 = new api.java.lang.String[] {(api.java.lang.String) o9};
                    o14 = api.java.util.Arrays.asList(o14);
                    o15 = "index_WorkTag_work_spec_id";
                    ((api.androidx.room.util.TableInfo$Index) o10).$init(o15, i12, o11, o14);
                    ((api.java.util.HashSet) o7).add(o10);
                    o10 = api.androidx.room.util.TableInfo.$allocate();
                    o11 = "WorkTag";
                    ((api.androidx.room.util.TableInfo) o10).$init(o11, o1, o4, o7);
                    o1 = api.androidx.room.util.TableInfo.read(o0, o11);
                    i4 = ((api.androidx.room.util.TableInfo) o10).$equals(o1);
                    if (i4 != 0) { block = 6; continue; }
                case 5:
                    o0 = api.androidx.room.RoomOpenHelper$ValidationResult.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "WorkTag(androidx.work.impl.model.WorkTag).\n Expected:\n";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o10);
                    ((api.java.lang.StringBuilder) o2).append(o6);
                    ((api.java.lang.StringBuilder) o2).append$2(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.androidx.room.RoomOpenHelper$ValidationResult) o0).$init(i12, o1);
                    return o0;
                case 6:
                    o1 = api.java.util.HashMap.$allocate();
                    i4 = 3;
                    ((api.java.util.HashMap) o1).$init(i4);
                    o4 = api.androidx.room.util.TableInfo$Column.$allocate();
                    i19 = 0;
                    o19 = null;
                    i20 = 1;
                    o15 = "work_spec_id";
                    o16 = "TEXT";
                    i17 = 1;
                    i18 = 1;
                    o14 = o4;
                    ((api.androidx.room.util.TableInfo$Column) o14).$init(o15, o16, i17, i18, o19, i20);
                    ((api.java.util.HashMap) o1).put(o3, o4);
                    o4 = api.androidx.room.util.TableInfo$Column.$allocate();
                    o26 = "0";
                    i27 = 1;
                    o22 = "generation";
                    o23 = "INTEGER";
                    i24 = 1;
                    i25 = 2;
                    o21 = o4;
                    ((api.androidx.room.util.TableInfo$Column) o21).$init(o22, o23, i24, i25, o26, i27);
                    ((api.java.util.HashMap) o1).put(o8, o4);
                    o4 = api.androidx.room.util.TableInfo$Column.$allocate();
                    o15 = "system_id";
                    o16 = "INTEGER";
                    i18 = 0;
                    o18 = null;
                    o14 = o4;
                    ((api.androidx.room.util.TableInfo$Column) o14).$init(o15, o16, i17, i18, o19, i20);
                    o7 = "system_id";
                    ((api.java.util.HashMap) o1).put(o7, o4);
                    o4 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o4).$init(i5);
                    o7 = api.androidx.room.util.TableInfo$ForeignKey.$allocate();
                    o8 = new api.java.lang.String[] {(api.java.lang.String) o3};
                    o18 = api.java.util.Arrays.asList(o8);
                    o8 = new api.java.lang.String[] {(api.java.lang.String) o13};
                    o19 = api.java.util.Arrays.asList(o8);
                    o15 = "WorkSpec";
                    o16 = "CASCADE";
                    o17 = "CASCADE";
                    o14 = o7;
                    ((api.androidx.room.util.TableInfo$ForeignKey) o14).$init(o15, o16, o17, o18, o19);
                    ((api.java.util.HashSet) o4).add(o7);
                    o7 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o7).$init(i12);
                    o8 = api.androidx.room.util.TableInfo.$allocate();
                    o10 = "SystemIdInfo";
                    ((api.androidx.room.util.TableInfo) o8).$init(o10, o1, o4, o7);
                    o1 = api.androidx.room.util.TableInfo.read(o0, o10);
                    i4 = ((api.androidx.room.util.TableInfo) o8).$equals(o1);
                    if (i4 != 0) { block = 8; continue; }
                case 7:
                    o0 = api.androidx.room.RoomOpenHelper$ValidationResult.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "SystemIdInfo(androidx.work.impl.model.SystemIdInfo).\n Expected:\n";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o8);
                    ((api.java.lang.StringBuilder) o2).append(o6);
                    ((api.java.lang.StringBuilder) o2).append$2(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.androidx.room.RoomOpenHelper$ValidationResult) o0).$init(i12, o1);
                    return o0;
                case 8:
                    o1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o1).$init(i2);
                    o4 = api.androidx.room.util.TableInfo$Column.$allocate();
                    i19 = 0;
                    o19 = null;
                    i20 = 1;
                    o15 = "name";
                    o16 = "TEXT";
                    i17 = 1;
                    i18 = 1;
                    o14 = o4;
                    ((api.androidx.room.util.TableInfo$Column) o14).$init(o15, o16, i17, i18, o19, i20);
                    o7 = "name";
                    ((api.java.util.HashMap) o1).put(o7, o4);
                    o4 = api.androidx.room.util.TableInfo$Column.$allocate();
                    o15 = "work_spec_id";
                    o16 = "TEXT";
                    i18 = 2;
                    o14 = o4;
                    ((api.androidx.room.util.TableInfo$Column) o14).$init(o15, o16, i17, i18, o19, i20);
                    ((api.java.util.HashMap) o1).put(o3, o4);
                    o4 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o4).$init(i5);
                    o7 = api.androidx.room.util.TableInfo$ForeignKey.$allocate();
                    o8 = new api.java.lang.String[] {(api.java.lang.String) o3};
                    o18 = api.java.util.Arrays.asList(o8);
                    o8 = new api.java.lang.String[] {(api.java.lang.String) o13};
                    o19 = api.java.util.Arrays.asList(o8);
                    o15 = "WorkSpec";
                    o16 = "CASCADE";
                    o17 = "CASCADE";
                    o14 = o7;
                    ((api.androidx.room.util.TableInfo$ForeignKey) o14).$init(o15, o16, o17, o18, o19);
                    ((api.java.util.HashSet) o4).add(o7);
                    o7 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o7).$init(i5);
                    o8 = api.androidx.room.util.TableInfo$Index.$allocate();
                    o10 = new api.java.lang.String[] {(api.java.lang.String) o3};
                    o10 = api.java.util.Arrays.asList(o10);
                    o9 = new api.java.lang.String[] {(api.java.lang.String) o9};
                    o9 = api.java.util.Arrays.asList(o9);
                    o11 = "index_WorkName_work_spec_id";
                    ((api.androidx.room.util.TableInfo$Index) o8).$init(o11, i12, o10, o9);
                    ((api.java.util.HashSet) o7).add(o8);
                    o8 = api.androidx.room.util.TableInfo.$allocate();
                    o9 = "WorkName";
                    ((api.androidx.room.util.TableInfo) o8).$init(o9, o1, o4, o7);
                    o1 = api.androidx.room.util.TableInfo.read(o0, o9);
                    i4 = ((api.androidx.room.util.TableInfo) o8).$equals(o1);
                    if (i4 != 0) { block = 10; continue; }
                case 9:
                    o0 = api.androidx.room.RoomOpenHelper$ValidationResult.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "WorkName(androidx.work.impl.model.WorkName).\n Expected:\n";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o8);
                    ((api.java.lang.StringBuilder) o2).append(o6);
                    ((api.java.lang.StringBuilder) o2).append$2(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.androidx.room.RoomOpenHelper$ValidationResult) o0).$init(i12, o1);
                    return o0;
                case 10:
                    o1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o1).$init(i2);
                    o4 = api.androidx.room.util.TableInfo$Column.$allocate();
                    i19 = 0;
                    o19 = null;
                    i20 = 1;
                    o15 = "work_spec_id";
                    o16 = "TEXT";
                    i17 = 1;
                    i18 = 1;
                    o14 = o4;
                    ((api.androidx.room.util.TableInfo$Column) o14).$init(o15, o16, i17, i18, o19, i20);
                    ((api.java.util.HashMap) o1).put(o3, o4);
                    o4 = api.androidx.room.util.TableInfo$Column.$allocate();
                    i26 = 0;
                    o26 = null;
                    i27 = 1;
                    o22 = "progress";
                    o23 = "BLOB";
                    i24 = 1;
                    i25 = 0;
                    o25 = null;
                    o21 = o4;
                    ((api.androidx.room.util.TableInfo$Column) o21).$init(o22, o23, i24, i25, o26, i27);
                    o7 = "progress";
                    ((api.java.util.HashMap) o1).put(o7, o4);
                    o4 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o4).$init(i5);
                    o7 = api.androidx.room.util.TableInfo$ForeignKey.$allocate();
                    o3 = new api.java.lang.String[] {(api.java.lang.String) o3};
                    o18 = api.java.util.Arrays.asList(o3);
                    o3 = new api.java.lang.String[] {(api.java.lang.String) o13};
                    o19 = api.java.util.Arrays.asList(o3);
                    o15 = "WorkSpec";
                    o16 = "CASCADE";
                    o17 = "CASCADE";
                    o14 = o7;
                    ((api.androidx.room.util.TableInfo$ForeignKey) o14).$init(o15, o16, o17, o18, o19);
                    ((api.java.util.HashSet) o4).add(o7);
                    o3 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o3).$init(i12);
                    o7 = api.androidx.room.util.TableInfo.$allocate();
                    o8 = "WorkProgress";
                    ((api.androidx.room.util.TableInfo) o7).$init(o8, o1, o4, o3);
                    o1 = api.androidx.room.util.TableInfo.read(o0, o8);
                    i3 = ((api.androidx.room.util.TableInfo) o7).$equals(o1);
                    if (i3 != 0) { block = 12; continue; }
                case 11:
                    o0 = api.androidx.room.RoomOpenHelper$ValidationResult.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "WorkProgress(androidx.work.impl.model.WorkProgress).\n Expected:\n";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o7);
                    ((api.java.lang.StringBuilder) o2).append(o6);
                    ((api.java.lang.StringBuilder) o2).append$2(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.androidx.room.RoomOpenHelper$ValidationResult) o0).$init(i12, o1);
                    return o0;
                case 12:
                    o1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o1).$init(i2);
                    o2 = api.androidx.room.util.TableInfo$Column.$allocate();
                    i18 = 0;
                    o18 = null;
                    i19 = 1;
                    o14 = "key";
                    o15 = "TEXT";
                    i16 = 1;
                    i17 = 1;
                    o13 = o2;
                    ((api.androidx.room.util.TableInfo$Column) o13).$init(o14, o15, i16, i17, o18, i19);
                    o3 = "key";
                    ((api.java.util.HashMap) o1).put(o3, o2);
                    o2 = api.androidx.room.util.TableInfo$Column.$allocate();
                    o14 = "long_value";
                    o15 = "INTEGER";
                    i16 = 0;
                    o16 = null;
                    i17 = 0;
                    o17 = null;
                    o13 = o2;
                    ((api.androidx.room.util.TableInfo$Column) o13).$init(o14, o15, i16, i17, o18, i19);
                    o3 = "long_value";
                    ((api.java.util.HashMap) o1).put(o3, o2);
                    o2 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o2).$init(i12);
                    o3 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o3).$init(i12);
                    o4 = api.androidx.room.util.TableInfo.$allocate();
                    o7 = "Preference";
                    ((api.androidx.room.util.TableInfo) o4).$init(o7, o1, o2, o3);
                    o0 = api.androidx.room.util.TableInfo.read(o0, o7);
                    i1 = ((api.androidx.room.util.TableInfo) o4).$equals(o0);
                    if (i1 != 0) { block = 14; continue; }
                case 13:
                    o1 = api.androidx.room.RoomOpenHelper$ValidationResult.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Preference(androidx.work.impl.model.Preference).\n Expected:\n";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o4);
                    ((api.java.lang.StringBuilder) o2).append(o6);
                    ((api.java.lang.StringBuilder) o2).append$2(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.androidx.room.RoomOpenHelper$ValidationResult) o1).$init(i12, o0);
                    return o1;
                case 14:
                    o0 = api.androidx.room.RoomOpenHelper$ValidationResult.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.room.RoomOpenHelper$ValidationResult) o0).$init(i5, o1);
                    return o0;
            }
        }
    }
}
