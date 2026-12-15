package androidx.work.impl;

import androidx.room.RoomDatabase$Callback;
import androidx.room.RoomOpenHelper$Delegate;
import androidx.room.RoomOpenHelper$ValidationResult;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.room.util.TableInfo$Column;
import androidx.room.util.TableInfo$ForeignKey;
import androidx.room.util.TableInfo$Index;
import androidx.sqlite.db.SupportSQLiteDatabase;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;

/** WorkDatabase_Impl.java */
class WorkDatabase_Impl$1 extends RoomOpenHelper$Delegate {
    final WorkDatabase_Impl this$0;

    public WorkDatabase_Impl$1(WorkDatabase_Impl this$0, int number) {
        super(number);
        this.this$0 = this$0;
    }

    public void createAllTables(SupportSQLiteDatabase supportSQLiteDatabase) {
        supportSQLiteDatabase.execSQL(
            "CREATE TABLE IF NOT EXISTS `Dependency` (`work_spec_id` TEXT NOT NULL, `prerequisite_id` TEXT NOT NULL, PRIMARY KEY(`work_spec_id`, `prerequisite_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE , FOREIGN KEY(`prerequisite_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )"
        );
        supportSQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS `index_Dependency_work_spec_id` ON `Dependency` (`work_spec_id`)");
        supportSQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS `index_Dependency_prerequisite_id` ON `Dependency` (`prerequisite_id`)");
        supportSQLiteDatabase.execSQL(
            "CREATE TABLE IF NOT EXISTS `WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT NOT NULL, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `last_enqueue_time` INTEGER NOT NULL DEFAULT -1, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `out_of_quota_policy` INTEGER NOT NULL, `period_count` INTEGER NOT NULL DEFAULT 0, `generation` INTEGER NOT NULL DEFAULT 0, `next_schedule_time_override` INTEGER NOT NULL DEFAULT 9223372036854775807, `next_schedule_time_override_generation` INTEGER NOT NULL DEFAULT 0, `stop_reason` INTEGER NOT NULL DEFAULT -256, `required_network_type` INTEGER NOT NULL, `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB NOT NULL, PRIMARY KEY(`id`))"
        );
        supportSQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS `index_WorkSpec_schedule_requested_at` ON `WorkSpec` (`schedule_requested_at`)");
        supportSQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS `index_WorkSpec_last_enqueue_time` ON `WorkSpec` (`last_enqueue_time`)");
        supportSQLiteDatabase.execSQL(
            "CREATE TABLE IF NOT EXISTS `WorkTag` (`tag` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`tag`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )"
        );
        supportSQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS `index_WorkTag_work_spec_id` ON `WorkTag` (`work_spec_id`)");
        supportSQLiteDatabase.execSQL(
            "CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `generation` INTEGER NOT NULL DEFAULT 0, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`, `generation`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )"
        );
        supportSQLiteDatabase.execSQL(
            "CREATE TABLE IF NOT EXISTS `WorkName` (`name` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`name`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )"
        );
        supportSQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS `index_WorkName_work_spec_id` ON `WorkName` (`work_spec_id`)");
        supportSQLiteDatabase.execSQL(
            "CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )"
        );
        supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
        supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        supportSQLiteDatabase.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '7d73d21f1bd82c9e5268b6dcf9fde2cb')");
    }

    public void dropAllTables(SupportSQLiteDatabase supportSQLiteDatabase) {
        supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `Dependency`");
        supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `WorkSpec`");
        supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `WorkTag`");
        supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `SystemIdInfo`");
        supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `WorkName`");
        supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `WorkProgress`");
        supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `Preference`");
        if (WorkDatabase_Impl.access$000(this.this$0) != null) {
            int number = WorkDatabase_Impl.access$100(this.this$0).size();

            for (int index = 0; index < number; index++) {
                ((RoomDatabase$Callback)WorkDatabase_Impl.access$200(this.this$0).get(index)).onDestructiveMigration(supportSQLiteDatabase);
            }
        }
    }

    public void onCreate(SupportSQLiteDatabase supportSQLiteDatabase) {
        if (WorkDatabase_Impl.access$300(this.this$0) != null) {
            int number = WorkDatabase_Impl.access$400(this.this$0).size();

            for (int index = 0; index < number; index++) {
                ((RoomDatabase$Callback)WorkDatabase_Impl.access$500(this.this$0).get(index)).onCreate(supportSQLiteDatabase);
            }
        }
    }

    public void onOpen(SupportSQLiteDatabase supportSQLiteDatabase) {
        WorkDatabase_Impl.access$602(this.this$0, supportSQLiteDatabase);
        supportSQLiteDatabase.execSQL("PRAGMA foreign_keys = ON");
        WorkDatabase_Impl.access$700(this.this$0, supportSQLiteDatabase);
        if (WorkDatabase_Impl.access$800(this.this$0) != null) {
            int number = WorkDatabase_Impl.access$900(this.this$0).size();

            for (int index = 0; index < number; index++) {
                ((RoomDatabase$Callback)WorkDatabase_Impl.access$1000(this.this$0).get(index)).onOpen(supportSQLiteDatabase);
            }
        }
    }

    public void onPostMigrate(SupportSQLiteDatabase supportSQLiteDatabase) {
    }

    public void onPreMigrate(SupportSQLiteDatabase supportSQLiteDatabase) {
        DBUtil.dropFtsSyncTriggers(supportSQLiteDatabase);
    }

    public RoomOpenHelper$ValidationResult onValidateSchema(SupportSQLiteDatabase supportSQLiteDatabase) {
        HashMap hashMap = new HashMap(2);
        hashMap.put("work_spec_id", new TableInfo$Column("work_spec_id", "TEXT", true, 1, null, 1));
        hashMap.put("prerequisite_id", new TableInfo$Column("prerequisite_id", "TEXT", true, 2, null, 1));
        HashSet hashSet = new HashSet(2);
        hashSet.add(new TableInfo$ForeignKey("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
        hashSet.add(new TableInfo$ForeignKey("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("prerequisite_id"), Arrays.asList("id")));
        HashSet hashSet2 = new HashSet(2);
        hashSet2.add(new TableInfo$Index("index_Dependency_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
        hashSet2.add(new TableInfo$Index("index_Dependency_prerequisite_id", false, Arrays.asList("prerequisite_id"), Arrays.asList("ASC")));
        TableInfo tableInfo = new TableInfo("Dependency", hashMap, hashSet, hashSet2);
        TableInfo tableInfo2 = TableInfo.read(supportSQLiteDatabase, "Dependency");
        if (!tableInfo.equals(tableInfo2)) {
            StringBuilder builder = new StringBuilder();
            builder.append("Dependency(androidx.work.impl.model.Dependency).\n Expected:\n");
            builder.append(tableInfo);
            builder.append("\n Found:\n");
            builder.append(tableInfo2);
            return new RoomOpenHelper$ValidationResult(false, builder.toString());
        } else {
            HashMap hashMap2 = new HashMap(30);
            hashMap2.put("id", new TableInfo$Column("id", "TEXT", true, 1, null, 1));
            hashMap2.put("state", new TableInfo$Column("state", "INTEGER", true, 0, null, 1));
            hashMap2.put("worker_class_name", new TableInfo$Column("worker_class_name", "TEXT", true, 0, null, 1));
            hashMap2.put("input_merger_class_name", new TableInfo$Column("input_merger_class_name", "TEXT", true, 0, null, 1));
            hashMap2.put("input", new TableInfo$Column("input", "BLOB", true, 0, null, 1));
            hashMap2.put("output", new TableInfo$Column("output", "BLOB", true, 0, null, 1));
            hashMap2.put("initial_delay", new TableInfo$Column("initial_delay", "INTEGER", true, 0, null, 1));
            hashMap2.put("interval_duration", new TableInfo$Column("interval_duration", "INTEGER", true, 0, null, 1));
            hashMap2.put("flex_duration", new TableInfo$Column("flex_duration", "INTEGER", true, 0, null, 1));
            hashMap2.put("run_attempt_count", new TableInfo$Column("run_attempt_count", "INTEGER", true, 0, null, 1));
            hashMap2.put("backoff_policy", new TableInfo$Column("backoff_policy", "INTEGER", true, 0, null, 1));
            hashMap2.put("backoff_delay_duration", new TableInfo$Column("backoff_delay_duration", "INTEGER", true, 0, null, 1));
            hashMap2.put("last_enqueue_time", new TableInfo$Column("last_enqueue_time", "INTEGER", true, 0, "-1", 1));
            hashMap2.put("minimum_retention_duration", new TableInfo$Column("minimum_retention_duration", "INTEGER", true, 0, null, 1));
            hashMap2.put("schedule_requested_at", new TableInfo$Column("schedule_requested_at", "INTEGER", true, 0, null, 1));
            hashMap2.put("run_in_foreground", new TableInfo$Column("run_in_foreground", "INTEGER", true, 0, null, 1));
            hashMap2.put("out_of_quota_policy", new TableInfo$Column("out_of_quota_policy", "INTEGER", true, 0, null, 1));
            hashMap2.put("period_count", new TableInfo$Column("period_count", "INTEGER", true, 0, "0", 1));
            hashMap2.put("generation", new TableInfo$Column("generation", "INTEGER", true, 0, "0", 1));
            hashMap2.put("next_schedule_time_override", new TableInfo$Column("next_schedule_time_override", "INTEGER", true, 0, "9223372036854775807", 1));
            hashMap2.put("next_schedule_time_override_generation", new TableInfo$Column("next_schedule_time_override_generation", "INTEGER", true, 0, "0", 1));
            hashMap2.put("stop_reason", new TableInfo$Column("stop_reason", "INTEGER", true, 0, "-256", 1));
            hashMap2.put("required_network_type", new TableInfo$Column("required_network_type", "INTEGER", true, 0, null, 1));
            hashMap2.put("requires_charging", new TableInfo$Column("requires_charging", "INTEGER", true, 0, null, 1));
            hashMap2.put("requires_device_idle", new TableInfo$Column("requires_device_idle", "INTEGER", true, 0, null, 1));
            hashMap2.put("requires_battery_not_low", new TableInfo$Column("requires_battery_not_low", "INTEGER", true, 0, null, 1));
            hashMap2.put("requires_storage_not_low", new TableInfo$Column("requires_storage_not_low", "INTEGER", true, 0, null, 1));
            hashMap2.put("trigger_content_update_delay", new TableInfo$Column("trigger_content_update_delay", "INTEGER", true, 0, null, 1));
            hashMap2.put("trigger_max_content_delay", new TableInfo$Column("trigger_max_content_delay", "INTEGER", true, 0, null, 1));
            hashMap2.put("content_uri_triggers", new TableInfo$Column("content_uri_triggers", "BLOB", true, 0, null, 1));
            hashSet2 = new HashSet(0);
            HashSet hashSet3 = new HashSet(2);
            hashSet3.add(new TableInfo$Index("index_WorkSpec_schedule_requested_at", false, Arrays.asList("schedule_requested_at"), Arrays.asList("ASC")));
            hashSet3.add(new TableInfo$Index("index_WorkSpec_last_enqueue_time", false, Arrays.asList("last_enqueue_time"), Arrays.asList("ASC")));
            TableInfo tableInfo3 = new TableInfo("WorkSpec", hashMap2, hashSet2, hashSet3);
            TableInfo tableInfo4 = TableInfo.read(supportSQLiteDatabase, "WorkSpec");
            if (!tableInfo3.equals(tableInfo4)) {
                StringBuilder builder2 = new StringBuilder();
                builder2.append("WorkSpec(androidx.work.impl.model.WorkSpec).\n Expected:\n");
                builder2.append(tableInfo3);
                builder2.append("\n Found:\n");
                builder2.append(tableInfo4);
                return new RoomOpenHelper$ValidationResult(false, builder2.toString());
            } else {
                HashMap hashMap3 = new HashMap(2);
                hashMap3.put("tag", new TableInfo$Column("tag", "TEXT", true, 1, null, 1));
                hashMap3.put("work_spec_id", new TableInfo$Column("work_spec_id", "TEXT", true, 2, null, 1));
                hashSet = new HashSet(1);
                hashSet.add(new TableInfo$ForeignKey("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
                HashSet hashSet4 = new HashSet(1);
                hashSet4.add(new TableInfo$Index("index_WorkTag_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
                TableInfo tableInfo5 = new TableInfo("WorkTag", hashMap3, hashSet, hashSet4);
                TableInfo tableInfo6 = TableInfo.read(supportSQLiteDatabase, "WorkTag");
                if (!tableInfo5.equals(tableInfo6)) {
                    StringBuilder builder3 = new StringBuilder();
                    builder3.append("WorkTag(androidx.work.impl.model.WorkTag).\n Expected:\n");
                    builder3.append(tableInfo5);
                    builder3.append("\n Found:\n");
                    builder3.append(tableInfo6);
                    return new RoomOpenHelper$ValidationResult(false, builder3.toString());
                } else {
                    HashMap hashMap4 = new HashMap(3);
                    hashMap4.put("work_spec_id", new TableInfo$Column("work_spec_id", "TEXT", true, 1, null, 1));
                    hashMap4.put("generation", new TableInfo$Column("generation", "INTEGER", true, 2, "0", 1));
                    hashMap4.put("system_id", new TableInfo$Column("system_id", "INTEGER", true, 0, null, 1));
                    hashSet2 = new HashSet(1);
                    hashSet2.add(new TableInfo$ForeignKey("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
                    TableInfo tableInfo7 = new TableInfo("SystemIdInfo", hashMap4, hashSet2, new HashSet(0));
                    TableInfo tableInfo8 = TableInfo.read(supportSQLiteDatabase, "SystemIdInfo");
                    if (!tableInfo7.equals(tableInfo8)) {
                        StringBuilder builder4 = new StringBuilder();
                        builder4.append("SystemIdInfo(androidx.work.impl.model.SystemIdInfo).\n Expected:\n");
                        builder4.append(tableInfo7);
                        builder4.append("\n Found:\n");
                        builder4.append(tableInfo8);
                        return new RoomOpenHelper$ValidationResult(false, builder4.toString());
                    } else {
                        HashMap hashMap5 = new HashMap(2);
                        hashMap5.put("name", new TableInfo$Column("name", "TEXT", true, 1, null, 1));
                        hashMap5.put("work_spec_id", new TableInfo$Column("work_spec_id", "TEXT", true, 2, null, 1));
                        hashSet2 = new HashSet(1);
                        hashSet2.add(new TableInfo$ForeignKey("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
                        HashSet hashSet5 = new HashSet(1);
                        hashSet5.add(new TableInfo$Index("index_WorkName_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
                        TableInfo tableInfo9 = new TableInfo("WorkName", hashMap5, hashSet2, hashSet5);
                        TableInfo tableInfo10 = TableInfo.read(supportSQLiteDatabase, "WorkName");
                        if (!tableInfo9.equals(tableInfo10)) {
                            StringBuilder builder5 = new StringBuilder();
                            builder5.append("WorkName(androidx.work.impl.model.WorkName).\n Expected:\n");
                            builder5.append(tableInfo9);
                            builder5.append("\n Found:\n");
                            builder5.append(tableInfo10);
                            return new RoomOpenHelper$ValidationResult(false, builder5.toString());
                        } else {
                            HashMap hashMap6 = new HashMap(2);
                            hashMap6.put("work_spec_id", new TableInfo$Column("work_spec_id", "TEXT", true, 1, null, 1));
                            hashMap6.put("progress", new TableInfo$Column("progress", "BLOB", true, 0, null, 1));
                            hashSet = new HashSet(1);
                            hashSet.add(new TableInfo$ForeignKey("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
                            TableInfo tableInfo11 = new TableInfo("WorkProgress", hashMap6, hashSet, new HashSet(0));
                            TableInfo tableInfo12 = TableInfo.read(supportSQLiteDatabase, "WorkProgress");
                            if (!tableInfo11.equals(tableInfo12)) {
                                StringBuilder builder6 = new StringBuilder();
                                builder6.append("WorkProgress(androidx.work.impl.model.WorkProgress).\n Expected:\n");
                                builder6.append(tableInfo11);
                                builder6.append("\n Found:\n");
                                builder6.append(tableInfo12);
                                return new RoomOpenHelper$ValidationResult(false, builder6.toString());
                            } else {
                                HashMap hashMap7 = new HashMap(2);
                                hashMap7.put("key", new TableInfo$Column("key", "TEXT", true, 1, null, 1));
                                hashMap7.put("long_value", new TableInfo$Column("long_value", "INTEGER", false, 0, null, 1));
                                TableInfo tableInfo13 = new TableInfo("Preference", hashMap7, new HashSet(0), new HashSet(0));
                                TableInfo tableInfo14 = TableInfo.read(supportSQLiteDatabase, "Preference");
                                if (!tableInfo13.equals(tableInfo14)) {
                                    StringBuilder builder7 = new StringBuilder();
                                    builder7.append("Preference(androidx.work.impl.model.Preference).\n Expected:\n");
                                    builder7.append(tableInfo13);
                                    builder7.append("\n Found:\n");
                                    builder7.append(tableInfo14);
                                    return new RoomOpenHelper$ValidationResult(false, builder7.toString());
                                } else {
                                    return new RoomOpenHelper$ValidationResult(true, null);
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
