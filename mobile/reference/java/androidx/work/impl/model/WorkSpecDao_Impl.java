package androidx.work.impl.model;

import android.database.Cursor;
import androidx.p562lifecycle.LiveData;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.p274db.SupportSQLiteStatement;
import androidx.work.BackoffPolicy;
import androidx.work.Constraints;
import androidx.work.Data;
import androidx.work.NetworkType;
import androidx.work.OutOfQuotaPolicy;
import androidx.work.WorkInfo;
import io.sentry.ISpan;
import io.sentry.Sentry;
import io.sentry.SpanStatus;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import p189S8.Flow3;

/* JADX INFO: loaded from: classes.dex */
public final class WorkSpecDao_Impl implements WorkSpecDao {
    private final RoomDatabase __db;
    private final EntityInsertionAdapter<WorkSpec> __insertionAdapterOfWorkSpec;
    private final SharedSQLiteStatement __preparedStmtOfDelete;
    private final SharedSQLiteStatement __preparedStmtOfIncrementGeneration;
    private final SharedSQLiteStatement __preparedStmtOfIncrementPeriodCount;
    private final SharedSQLiteStatement __preparedStmtOfIncrementWorkSpecRunAttemptCount;
    private final SharedSQLiteStatement __preparedStmtOfMarkWorkSpecScheduled;

    /* JADX INFO: renamed from: __preparedStmtOfPruneFinishedWorkWithZeroDependentsIgnoringKeepForAtLeast */
    private final SharedSQLiteStatement f13643xd91a9514;
    private final SharedSQLiteStatement __preparedStmtOfResetScheduledState;
    private final SharedSQLiteStatement __preparedStmtOfResetWorkSpecNextScheduleTimeOverride;
    private final SharedSQLiteStatement __preparedStmtOfResetWorkSpecRunAttemptCount;
    private final SharedSQLiteStatement __preparedStmtOfSetCancelledState;
    private final SharedSQLiteStatement __preparedStmtOfSetLastEnqueueTime;
    private final SharedSQLiteStatement __preparedStmtOfSetNextScheduleTimeOverride;
    private final SharedSQLiteStatement __preparedStmtOfSetOutput;
    private final SharedSQLiteStatement __preparedStmtOfSetState;
    private final SharedSQLiteStatement __preparedStmtOfSetStopReason;
    private final EntityDeletionOrUpdateAdapter<WorkSpec> __updateAdapterOfWorkSpec;

    public WorkSpecDao_Impl(RoomDatabase roomDatabase) {
        this.__db = roomDatabase;
        this.__insertionAdapterOfWorkSpec = new EntityInsertionAdapter<WorkSpec>(roomDatabase) { // from class: androidx.work.impl.model.WorkSpecDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`last_enqueue_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`period_count`,`generation`,`next_schedule_time_override`,`next_schedule_time_override_generation`,`stop_reason`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            }

            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, WorkSpec workSpec) throws Throwable {
                String str = workSpec.id;
                if (str == null) {
                    supportSQLiteStatement.bindNull(1);
                } else {
                    supportSQLiteStatement.bindString(1, str);
                }
                WorkTypeConverters workTypeConverters = WorkTypeConverters.INSTANCE;
                supportSQLiteStatement.bindLong(2, WorkTypeConverters.stateToInt(workSpec.state));
                String str2 = workSpec.workerClassName;
                if (str2 == null) {
                    supportSQLiteStatement.bindNull(3);
                } else {
                    supportSQLiteStatement.bindString(3, str2);
                }
                String str3 = workSpec.inputMergerClassName;
                if (str3 == null) {
                    supportSQLiteStatement.bindNull(4);
                } else {
                    supportSQLiteStatement.bindString(4, str3);
                }
                byte[] byteArrayInternal = Data.toByteArrayInternal(workSpec.input);
                if (byteArrayInternal == null) {
                    supportSQLiteStatement.bindNull(5);
                } else {
                    supportSQLiteStatement.bindBlob(5, byteArrayInternal);
                }
                byte[] byteArrayInternal2 = Data.toByteArrayInternal(workSpec.output);
                if (byteArrayInternal2 == null) {
                    supportSQLiteStatement.bindNull(6);
                } else {
                    supportSQLiteStatement.bindBlob(6, byteArrayInternal2);
                }
                supportSQLiteStatement.bindLong(7, workSpec.initialDelay);
                supportSQLiteStatement.bindLong(8, workSpec.intervalDuration);
                supportSQLiteStatement.bindLong(9, workSpec.flexDuration);
                supportSQLiteStatement.bindLong(10, workSpec.runAttemptCount);
                supportSQLiteStatement.bindLong(11, WorkTypeConverters.backoffPolicyToInt(workSpec.backoffPolicy));
                supportSQLiteStatement.bindLong(12, workSpec.backoffDelayDuration);
                supportSQLiteStatement.bindLong(13, workSpec.lastEnqueueTime);
                supportSQLiteStatement.bindLong(14, workSpec.minimumRetentionDuration);
                supportSQLiteStatement.bindLong(15, workSpec.scheduleRequestedAt);
                supportSQLiteStatement.bindLong(16, workSpec.expedited ? 1L : 0L);
                supportSQLiteStatement.bindLong(17, WorkTypeConverters.outOfQuotaPolicyToInt(workSpec.outOfQuotaPolicy));
                supportSQLiteStatement.bindLong(18, workSpec.getPeriodCount());
                supportSQLiteStatement.bindLong(19, workSpec.getGeneration());
                supportSQLiteStatement.bindLong(20, workSpec.getNextScheduleTimeOverride());
                supportSQLiteStatement.bindLong(21, workSpec.getNextScheduleTimeOverrideGeneration());
                supportSQLiteStatement.bindLong(22, workSpec.getStopReason());
                Constraints constraints = workSpec.constraints;
                if (constraints == null) {
                    supportSQLiteStatement.bindNull(23);
                    supportSQLiteStatement.bindNull(24);
                    supportSQLiteStatement.bindNull(25);
                    supportSQLiteStatement.bindNull(26);
                    supportSQLiteStatement.bindNull(27);
                    supportSQLiteStatement.bindNull(28);
                    supportSQLiteStatement.bindNull(29);
                    supportSQLiteStatement.bindNull(30);
                    return;
                }
                supportSQLiteStatement.bindLong(23, WorkTypeConverters.networkTypeToInt(constraints.getRequiredNetworkType()));
                supportSQLiteStatement.bindLong(24, constraints.getRequiresCharging() ? 1L : 0L);
                supportSQLiteStatement.bindLong(25, constraints.getRequiresDeviceIdle() ? 1L : 0L);
                supportSQLiteStatement.bindLong(26, constraints.getRequiresBatteryNotLow() ? 1L : 0L);
                supportSQLiteStatement.bindLong(27, constraints.getRequiresStorageNotLow() ? 1L : 0L);
                supportSQLiteStatement.bindLong(28, constraints.getContentTriggerUpdateDelayMillis());
                supportSQLiteStatement.bindLong(29, constraints.getContentTriggerMaxDelayMillis());
                byte[] ofTriggersToByteArray = WorkTypeConverters.setOfTriggersToByteArray(constraints.getContentUriTriggers());
                if (ofTriggersToByteArray == null) {
                    supportSQLiteStatement.bindNull(30);
                } else {
                    supportSQLiteStatement.bindBlob(30, ofTriggersToByteArray);
                }
            }
        };
        this.__updateAdapterOfWorkSpec = new EntityDeletionOrUpdateAdapter<WorkSpec>(roomDatabase) { // from class: androidx.work.impl.model.WorkSpecDao_Impl.2
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE OR ABORT `WorkSpec` SET `id` = ?,`state` = ?,`worker_class_name` = ?,`input_merger_class_name` = ?,`input` = ?,`output` = ?,`initial_delay` = ?,`interval_duration` = ?,`flex_duration` = ?,`run_attempt_count` = ?,`backoff_policy` = ?,`backoff_delay_duration` = ?,`last_enqueue_time` = ?,`minimum_retention_duration` = ?,`schedule_requested_at` = ?,`run_in_foreground` = ?,`out_of_quota_policy` = ?,`period_count` = ?,`generation` = ?,`next_schedule_time_override` = ?,`next_schedule_time_override_generation` = ?,`stop_reason` = ?,`required_network_type` = ?,`requires_charging` = ?,`requires_device_idle` = ?,`requires_battery_not_low` = ?,`requires_storage_not_low` = ?,`trigger_content_update_delay` = ?,`trigger_max_content_delay` = ?,`content_uri_triggers` = ? WHERE `id` = ?";
            }

            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, WorkSpec workSpec) throws Throwable {
                String str = workSpec.id;
                if (str == null) {
                    supportSQLiteStatement.bindNull(1);
                } else {
                    supportSQLiteStatement.bindString(1, str);
                }
                WorkTypeConverters workTypeConverters = WorkTypeConverters.INSTANCE;
                supportSQLiteStatement.bindLong(2, WorkTypeConverters.stateToInt(workSpec.state));
                String str2 = workSpec.workerClassName;
                if (str2 == null) {
                    supportSQLiteStatement.bindNull(3);
                } else {
                    supportSQLiteStatement.bindString(3, str2);
                }
                String str3 = workSpec.inputMergerClassName;
                if (str3 == null) {
                    supportSQLiteStatement.bindNull(4);
                } else {
                    supportSQLiteStatement.bindString(4, str3);
                }
                byte[] byteArrayInternal = Data.toByteArrayInternal(workSpec.input);
                if (byteArrayInternal == null) {
                    supportSQLiteStatement.bindNull(5);
                } else {
                    supportSQLiteStatement.bindBlob(5, byteArrayInternal);
                }
                byte[] byteArrayInternal2 = Data.toByteArrayInternal(workSpec.output);
                if (byteArrayInternal2 == null) {
                    supportSQLiteStatement.bindNull(6);
                } else {
                    supportSQLiteStatement.bindBlob(6, byteArrayInternal2);
                }
                supportSQLiteStatement.bindLong(7, workSpec.initialDelay);
                supportSQLiteStatement.bindLong(8, workSpec.intervalDuration);
                supportSQLiteStatement.bindLong(9, workSpec.flexDuration);
                supportSQLiteStatement.bindLong(10, workSpec.runAttemptCount);
                supportSQLiteStatement.bindLong(11, WorkTypeConverters.backoffPolicyToInt(workSpec.backoffPolicy));
                supportSQLiteStatement.bindLong(12, workSpec.backoffDelayDuration);
                supportSQLiteStatement.bindLong(13, workSpec.lastEnqueueTime);
                supportSQLiteStatement.bindLong(14, workSpec.minimumRetentionDuration);
                supportSQLiteStatement.bindLong(15, workSpec.scheduleRequestedAt);
                supportSQLiteStatement.bindLong(16, workSpec.expedited ? 1L : 0L);
                supportSQLiteStatement.bindLong(17, WorkTypeConverters.outOfQuotaPolicyToInt(workSpec.outOfQuotaPolicy));
                supportSQLiteStatement.bindLong(18, workSpec.getPeriodCount());
                supportSQLiteStatement.bindLong(19, workSpec.getGeneration());
                supportSQLiteStatement.bindLong(20, workSpec.getNextScheduleTimeOverride());
                supportSQLiteStatement.bindLong(21, workSpec.getNextScheduleTimeOverrideGeneration());
                supportSQLiteStatement.bindLong(22, workSpec.getStopReason());
                Constraints constraints = workSpec.constraints;
                if (constraints != null) {
                    supportSQLiteStatement.bindLong(23, WorkTypeConverters.networkTypeToInt(constraints.getRequiredNetworkType()));
                    supportSQLiteStatement.bindLong(24, constraints.getRequiresCharging() ? 1L : 0L);
                    supportSQLiteStatement.bindLong(25, constraints.getRequiresDeviceIdle() ? 1L : 0L);
                    supportSQLiteStatement.bindLong(26, constraints.getRequiresBatteryNotLow() ? 1L : 0L);
                    supportSQLiteStatement.bindLong(27, constraints.getRequiresStorageNotLow() ? 1L : 0L);
                    supportSQLiteStatement.bindLong(28, constraints.getContentTriggerUpdateDelayMillis());
                    supportSQLiteStatement.bindLong(29, constraints.getContentTriggerMaxDelayMillis());
                    byte[] ofTriggersToByteArray = WorkTypeConverters.setOfTriggersToByteArray(constraints.getContentUriTriggers());
                    if (ofTriggersToByteArray == null) {
                        supportSQLiteStatement.bindNull(30);
                    } else {
                        supportSQLiteStatement.bindBlob(30, ofTriggersToByteArray);
                    }
                } else {
                    supportSQLiteStatement.bindNull(23);
                    supportSQLiteStatement.bindNull(24);
                    supportSQLiteStatement.bindNull(25);
                    supportSQLiteStatement.bindNull(26);
                    supportSQLiteStatement.bindNull(27);
                    supportSQLiteStatement.bindNull(28);
                    supportSQLiteStatement.bindNull(29);
                    supportSQLiteStatement.bindNull(30);
                }
                String str4 = workSpec.id;
                if (str4 == null) {
                    supportSQLiteStatement.bindNull(31);
                } else {
                    supportSQLiteStatement.bindString(31, str4);
                }
            }
        };
        this.__preparedStmtOfDelete = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.model.WorkSpecDao_Impl.3
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM workspec WHERE id=?";
            }
        };
        this.__preparedStmtOfSetState = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.model.WorkSpecDao_Impl.4
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE workspec SET state=? WHERE id=?";
            }
        };
        this.__preparedStmtOfSetCancelledState = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.model.WorkSpecDao_Impl.5
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE workspec SET stop_reason = CASE WHEN state=1 THEN 1 ELSE -256 END, state=5 WHERE id=?";
            }
        };
        this.__preparedStmtOfIncrementPeriodCount = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.model.WorkSpecDao_Impl.6
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE workspec SET period_count=period_count+1 WHERE id=?";
            }
        };
        this.__preparedStmtOfSetOutput = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.model.WorkSpecDao_Impl.7
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE workspec SET output=? WHERE id=?";
            }
        };
        this.__preparedStmtOfSetLastEnqueueTime = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.model.WorkSpecDao_Impl.8
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE workspec SET last_enqueue_time=? WHERE id=?";
            }
        };
        this.__preparedStmtOfIncrementWorkSpecRunAttemptCount = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.model.WorkSpecDao_Impl.9
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE workspec SET run_attempt_count=run_attempt_count+1 WHERE id=?";
            }
        };
        this.__preparedStmtOfResetWorkSpecRunAttemptCount = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.model.WorkSpecDao_Impl.10
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE workspec SET run_attempt_count=0 WHERE id=?";
            }
        };
        this.__preparedStmtOfSetNextScheduleTimeOverride = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.model.WorkSpecDao_Impl.11
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE workspec SET next_schedule_time_override=? WHERE id=?";
            }
        };
        this.__preparedStmtOfResetWorkSpecNextScheduleTimeOverride = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.model.WorkSpecDao_Impl.12
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE workspec SET next_schedule_time_override=9223372036854775807 WHERE (id=? AND next_schedule_time_override_generation=?)";
            }
        };
        this.__preparedStmtOfMarkWorkSpecScheduled = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.model.WorkSpecDao_Impl.13
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE workspec SET schedule_requested_at=? WHERE id=?";
            }
        };
        this.__preparedStmtOfResetScheduledState = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.model.WorkSpecDao_Impl.14
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE workspec SET schedule_requested_at=-1 WHERE state NOT IN (2, 3, 5)";
            }
        };
        this.f13643xd91a9514 = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.model.WorkSpecDao_Impl.15
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
            }
        };
        this.__preparedStmtOfIncrementGeneration = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.model.WorkSpecDao_Impl.16
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE workspec SET generation=generation+1 WHERE id=?";
            }
        };
        this.__preparedStmtOfSetStopReason = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.model.WorkSpecDao_Impl.17
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE workspec SET stop_reason=? WHERE id=?";
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void __fetchRelationshipWorkProgressAsandroidxWorkData(HashMap<String, ArrayList<Data>> map) {
        int i10;
        Set<String> setKeySet = map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (map.size() > 999) {
            HashMap<String, ArrayList<Data>> map2 = new HashMap<>(RoomDatabase.MAX_BIND_PARAMETER_CNT);
            Iterator<String> it = setKeySet.iterator();
            loop0: while (true) {
                i10 = 0;
                do {
                    if (!it.hasNext()) {
                        break loop0;
                    }
                    String next = it.next();
                    map2.put(next, map.get(next));
                    i10++;
                } while (i10 != 999);
                __fetchRelationshipWorkProgressAsandroidxWorkData(map2);
                map2 = new HashMap<>(RoomDatabase.MAX_BIND_PARAMETER_CNT);
            }
            if (i10 > 0) {
                __fetchRelationshipWorkProgressAsandroidxWorkData(map2);
                return;
            }
            return;
        }
        StringBuilder sbNewStringBuilder = StringUtil.newStringBuilder();
        sbNewStringBuilder.append("SELECT `progress`,`work_spec_id` FROM `WorkProgress` WHERE `work_spec_id` IN (");
        int size = setKeySet.size();
        StringUtil.appendPlaceholders(sbNewStringBuilder, size);
        sbNewStringBuilder.append(")");
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire(sbNewStringBuilder.toString(), size);
        int i11 = 1;
        for (String str : setKeySet) {
            if (str == null) {
                roomSQLiteQueryAcquire.bindNull(i11);
            } else {
                roomSQLiteQueryAcquire.bindString(i11, str);
            }
            i11++;
        }
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndex = CursorUtil.getColumnIndex(cursorQuery, "work_spec_id");
            if (columnIndex == -1) {
                return;
            }
            while (cursorQuery.moveToNext()) {
                ArrayList<Data> arrayList = map.get(cursorQuery.getString(columnIndex));
                if (arrayList != null) {
                    arrayList.add(Data.fromByteArray(cursorQuery.isNull(0) ? null : cursorQuery.getBlob(0)));
                }
            }
        } finally {
            cursorQuery.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void __fetchRelationshipWorkTagAsjavaLangString(HashMap<String, ArrayList<String>> map) {
        int i10;
        Set<String> setKeySet = map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (map.size() > 999) {
            HashMap<String, ArrayList<String>> map2 = new HashMap<>(RoomDatabase.MAX_BIND_PARAMETER_CNT);
            Iterator<String> it = setKeySet.iterator();
            loop0: while (true) {
                i10 = 0;
                do {
                    if (!it.hasNext()) {
                        break loop0;
                    }
                    String next = it.next();
                    map2.put(next, map.get(next));
                    i10++;
                } while (i10 != 999);
                __fetchRelationshipWorkTagAsjavaLangString(map2);
                map2 = new HashMap<>(RoomDatabase.MAX_BIND_PARAMETER_CNT);
            }
            if (i10 > 0) {
                __fetchRelationshipWorkTagAsjavaLangString(map2);
                return;
            }
            return;
        }
        StringBuilder sbNewStringBuilder = StringUtil.newStringBuilder();
        sbNewStringBuilder.append("SELECT `tag`,`work_spec_id` FROM `WorkTag` WHERE `work_spec_id` IN (");
        int size = setKeySet.size();
        StringUtil.appendPlaceholders(sbNewStringBuilder, size);
        sbNewStringBuilder.append(")");
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire(sbNewStringBuilder.toString(), size);
        int i11 = 1;
        for (String str : setKeySet) {
            if (str == null) {
                roomSQLiteQueryAcquire.bindNull(i11);
            } else {
                roomSQLiteQueryAcquire.bindString(i11, str);
            }
            i11++;
        }
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndex = CursorUtil.getColumnIndex(cursorQuery, "work_spec_id");
            if (columnIndex == -1) {
                return;
            }
            while (cursorQuery.moveToNext()) {
                ArrayList<String> arrayList = map.get(cursorQuery.getString(columnIndex));
                if (arrayList != null) {
                    arrayList.add(cursorQuery.isNull(0) ? null : cursorQuery.getString(0));
                }
            }
        } finally {
            cursorQuery.close();
        }
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.emptyList();
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public int countNonFinishedContentUriTriggerWorkers() {
        ISpan iSpanM32343q = Sentry.m32343q();
        ISpan iSpanMo30135v = iSpanM32343q != null ? iSpanM32343q.mo30135v("db", "androidx.work.impl.model.WorkSpecDao") : null;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("Select COUNT(*) FROM workspec WHERE LENGTH(content_uri_triggers)<>0 AND state NOT IN (2, 3, 5)", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            try {
                int i10 = cursorQuery.moveToFirst() ? cursorQuery.getInt(0) : 0;
                cursorQuery.close();
                if (iSpanMo30135v != null) {
                    iSpanMo30135v.mo30118h(SpanStatus.OK);
                }
                roomSQLiteQueryAcquire.release();
                return i10;
            } catch (Exception e10) {
                if (iSpanMo30135v != null) {
                    iSpanMo30135v.mo30104a(SpanStatus.INTERNAL_ERROR);
                    iSpanMo30135v.mo30116g(e10);
                }
                throw e10;
            }
        } catch (Throwable th) {
            cursorQuery.close();
            if (iSpanMo30135v != null) {
                iSpanMo30135v.mo30122j();
            }
            roomSQLiteQueryAcquire.release();
            throw th;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public void delete(String str) {
        ISpan iSpanM32343q = Sentry.m32343q();
        ISpan iSpanMo30135v = iSpanM32343q != null ? iSpanM32343q.mo30135v("db", "androidx.work.impl.model.WorkSpecDao") : null;
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfDelete.acquire();
        if (str == null) {
            supportSQLiteStatementAcquire.bindNull(1);
        } else {
            supportSQLiteStatementAcquire.bindString(1, str);
        }
        this.__db.beginTransaction();
        try {
            try {
                supportSQLiteStatementAcquire.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
                if (iSpanMo30135v != null) {
                    iSpanMo30135v.mo30104a(SpanStatus.OK);
                }
                this.__db.endTransaction();
                if (iSpanMo30135v != null) {
                    iSpanMo30135v.mo30122j();
                }
                this.__preparedStmtOfDelete.release(supportSQLiteStatementAcquire);
            } catch (Exception e10) {
                if (iSpanMo30135v != null) {
                    iSpanMo30135v.mo30104a(SpanStatus.INTERNAL_ERROR);
                    iSpanMo30135v.mo30116g(e10);
                }
                throw e10;
            }
        } catch (Throwable th) {
            this.__db.endTransaction();
            if (iSpanMo30135v != null) {
                iSpanMo30135v.mo30122j();
            }
            this.__preparedStmtOfDelete.release(supportSQLiteStatementAcquire);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:84:0x02b3  */
    @Override // androidx.work.impl.model.WorkSpecDao
    public List<WorkSpec> getAllEligibleWorkSpecsForScheduling(int i10) throws Throwable {
        ISpan iSpan;
        RoomSQLiteQuery roomSQLiteQuery;
        ISpan iSpanM32343q = Sentry.m32343q();
        ISpan iSpanMo30135v = iSpanM32343q != null ? iSpanM32343q.mo30135v("db", "androidx.work.impl.model.WorkSpecDao") : null;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM workspec WHERE state=0 ORDER BY last_enqueue_time LIMIT ?", 1);
        roomSQLiteQueryAcquire.bindLong(1, i10);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "state");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "worker_class_name");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "input_merger_class_name");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "input");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "output");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "initial_delay");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "interval_duration");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "flex_duration");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "run_attempt_count");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "backoff_policy");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "backoff_delay_duration");
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "last_enqueue_time");
            roomSQLiteQuery = roomSQLiteQueryAcquire;
            try {
                int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "minimum_retention_duration");
                ISpan iSpan2 = iSpanMo30135v;
                try {
                    int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "schedule_requested_at");
                    int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "run_in_foreground");
                    int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "out_of_quota_policy");
                    int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "period_count");
                    int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "generation");
                    int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "next_schedule_time_override");
                    int columnIndexOrThrow21 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "next_schedule_time_override_generation");
                    int columnIndexOrThrow22 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "stop_reason");
                    int columnIndexOrThrow23 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "required_network_type");
                    int columnIndexOrThrow24 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "requires_charging");
                    int columnIndexOrThrow25 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "requires_device_idle");
                    int columnIndexOrThrow26 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "requires_battery_not_low");
                    int columnIndexOrThrow27 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "requires_storage_not_low");
                    int columnIndexOrThrow28 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "trigger_content_update_delay");
                    int columnIndexOrThrow29 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "trigger_max_content_delay");
                    int columnIndexOrThrow30 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "content_uri_triggers");
                    int i11 = columnIndexOrThrow14;
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        String string = cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow);
                        WorkInfo.State stateIntToState = WorkTypeConverters.intToState(cursorQuery.getInt(columnIndexOrThrow2));
                        String string2 = cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3);
                        String string3 = cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4);
                        Data dataFromByteArray = Data.fromByteArray(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getBlob(columnIndexOrThrow5));
                        Data dataFromByteArray2 = Data.fromByteArray(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getBlob(columnIndexOrThrow6));
                        long j10 = cursorQuery.getLong(columnIndexOrThrow7);
                        long j11 = cursorQuery.getLong(columnIndexOrThrow8);
                        long j12 = cursorQuery.getLong(columnIndexOrThrow9);
                        int i12 = cursorQuery.getInt(columnIndexOrThrow10);
                        BackoffPolicy backoffPolicyIntToBackoffPolicy = WorkTypeConverters.intToBackoffPolicy(cursorQuery.getInt(columnIndexOrThrow11));
                        long j13 = cursorQuery.getLong(columnIndexOrThrow12);
                        long j14 = cursorQuery.getLong(columnIndexOrThrow13);
                        int i13 = i11;
                        long j15 = cursorQuery.getLong(i13);
                        int i14 = columnIndexOrThrow;
                        int i15 = columnIndexOrThrow15;
                        long j16 = cursorQuery.getLong(i15);
                        columnIndexOrThrow15 = i15;
                        columnIndexOrThrow16 = columnIndexOrThrow16;
                        boolean z9 = cursorQuery.getInt(columnIndexOrThrow16) != 0;
                        OutOfQuotaPolicy outOfQuotaPolicyIntToOutOfQuotaPolicy = WorkTypeConverters.intToOutOfQuotaPolicy(cursorQuery.getInt(columnIndexOrThrow17));
                        columnIndexOrThrow17 = columnIndexOrThrow17;
                        int i16 = columnIndexOrThrow18;
                        int i17 = cursorQuery.getInt(i16);
                        columnIndexOrThrow18 = i16;
                        int i18 = columnIndexOrThrow19;
                        int i19 = cursorQuery.getInt(i18);
                        columnIndexOrThrow19 = i18;
                        int i20 = columnIndexOrThrow20;
                        long j17 = cursorQuery.getLong(i20);
                        columnIndexOrThrow20 = i20;
                        int i21 = columnIndexOrThrow21;
                        int i22 = cursorQuery.getInt(i21);
                        columnIndexOrThrow21 = i21;
                        int i23 = columnIndexOrThrow22;
                        int i24 = cursorQuery.getInt(i23);
                        columnIndexOrThrow22 = i23;
                        int i25 = columnIndexOrThrow23;
                        NetworkType networkTypeIntToNetworkType = WorkTypeConverters.intToNetworkType(cursorQuery.getInt(i25));
                        columnIndexOrThrow23 = i25;
                        columnIndexOrThrow24 = columnIndexOrThrow24;
                        boolean z10 = cursorQuery.getInt(columnIndexOrThrow24) != 0;
                        boolean z11 = cursorQuery.getInt(columnIndexOrThrow25) != 0;
                        boolean z12 = cursorQuery.getInt(columnIndexOrThrow26) != 0;
                        boolean z13 = cursorQuery.getInt(columnIndexOrThrow27) != 0;
                        long j18 = cursorQuery.getLong(columnIndexOrThrow28);
                        columnIndexOrThrow28 = columnIndexOrThrow28;
                        int i26 = columnIndexOrThrow29;
                        long j19 = cursorQuery.getLong(i26);
                        columnIndexOrThrow29 = i26;
                        int i27 = columnIndexOrThrow30;
                        columnIndexOrThrow30 = i27;
                        arrayList.add(new WorkSpec(string, stateIntToState, string2, string3, dataFromByteArray, dataFromByteArray2, j10, j11, j12, new Constraints(networkTypeIntToNetworkType, z10, z11, z12, z13, j18, j19, WorkTypeConverters.byteArrayToSetOfTriggers(cursorQuery.isNull(i27) ? null : cursorQuery.getBlob(i27))), i12, backoffPolicyIntToBackoffPolicy, j13, j14, j15, j16, z9, outOfQuotaPolicyIntToOutOfQuotaPolicy, i17, i19, j17, i22, i24));
                        columnIndexOrThrow = i14;
                        i11 = i13;
                    }
                    cursorQuery.close();
                    if (iSpan2 != null) {
                        iSpan2.mo30118h(SpanStatus.OK);
                    }
                    roomSQLiteQuery.release();
                    return arrayList;
                } catch (Exception e10) {
                    e = e10;
                    iSpan = iSpan2;
                    if (iSpan != null) {
                        try {
                            iSpan.mo30104a(SpanStatus.INTERNAL_ERROR);
                            iSpan.mo30116g(e);
                        } catch (Throwable th) {
                            th = th;
                            cursorQuery.close();
                            if (iSpan != null) {
                                iSpan.mo30122j();
                            }
                            roomSQLiteQuery.release();
                            throw th;
                        }
                    }
                    throw e;
                } catch (Throwable th2) {
                    th = th2;
                    iSpan = iSpan2;
                    cursorQuery.close();
                    if (iSpan != null) {
                        iSpan.mo30122j();
                    }
                    roomSQLiteQuery.release();
                    throw th;
                }
            } catch (Exception e11) {
                e = e11;
                iSpan = iSpanMo30135v;
            } catch (Throwable th3) {
                th = th3;
                iSpan = iSpanMo30135v;
            }
        } catch (Exception e12) {
            e = e12;
            iSpan = iSpanMo30135v;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        } catch (Throwable th4) {
            th = th4;
            iSpan = iSpanMo30135v;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public List<String> getAllUnfinishedWork() {
        ISpan iSpanM32343q = Sentry.m32343q();
        ISpan iSpanMo30135v = iSpanM32343q != null ? iSpanM32343q.mo30135v("db", "androidx.work.impl.model.WorkSpecDao") : null;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5)", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            try {
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    arrayList.add(cursorQuery.isNull(0) ? null : cursorQuery.getString(0));
                }
                cursorQuery.close();
                if (iSpanMo30135v != null) {
                    iSpanMo30135v.mo30118h(SpanStatus.OK);
                }
                roomSQLiteQueryAcquire.release();
                return arrayList;
            } catch (Exception e10) {
                if (iSpanMo30135v != null) {
                    iSpanMo30135v.mo30104a(SpanStatus.INTERNAL_ERROR);
                    iSpanMo30135v.mo30116g(e10);
                }
                throw e10;
            }
        } catch (Throwable th) {
            cursorQuery.close();
            if (iSpanMo30135v != null) {
                iSpanMo30135v.mo30122j();
            }
            roomSQLiteQueryAcquire.release();
            throw th;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public List<String> getAllWorkSpecIds() {
        ISpan iSpanM32343q = Sentry.m32343q();
        ISpan iSpanMo30135v = iSpanM32343q != null ? iSpanM32343q.mo30135v("db", "androidx.work.impl.model.WorkSpecDao") : null;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT id FROM workspec", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            try {
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    arrayList.add(cursorQuery.isNull(0) ? null : cursorQuery.getString(0));
                }
                cursorQuery.close();
                if (iSpanMo30135v != null) {
                    iSpanMo30135v.mo30118h(SpanStatus.OK);
                }
                roomSQLiteQueryAcquire.release();
                return arrayList;
            } catch (Exception e10) {
                if (iSpanMo30135v != null) {
                    iSpanMo30135v.mo30104a(SpanStatus.INTERNAL_ERROR);
                    iSpanMo30135v.mo30116g(e10);
                }
                throw e10;
            }
        } catch (Throwable th) {
            cursorQuery.close();
            if (iSpanMo30135v != null) {
                iSpanMo30135v.mo30122j();
            }
            roomSQLiteQueryAcquire.release();
            throw th;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public LiveData<List<String>> getAllWorkSpecIdsLiveData() {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT id FROM workspec", 0);
        return this.__db.getInvalidationTracker().createLiveData(new String[]{"workspec"}, true, new Callable<List<String>>() { // from class: androidx.work.impl.model.WorkSpecDao_Impl.18
            public void finalize() {
                roomSQLiteQueryAcquire.release();
            }

            @Override // java.util.concurrent.Callable
            public List<String> call() {
                ISpan iSpanM32343q = Sentry.m32343q();
                ISpan iSpanMo30135v = iSpanM32343q != null ? iSpanM32343q.mo30135v("db", "androidx.work.impl.model.WorkSpecDao") : null;
                WorkSpecDao_Impl.this.__db.beginTransaction();
                try {
                    try {
                        Cursor cursorQuery = DBUtil.query(WorkSpecDao_Impl.this.__db, roomSQLiteQueryAcquire, false, null);
                        try {
                            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                            while (cursorQuery.moveToNext()) {
                                arrayList.add(cursorQuery.isNull(0) ? null : cursorQuery.getString(0));
                            }
                            WorkSpecDao_Impl.this.__db.setTransactionSuccessful();
                            if (iSpanMo30135v != null) {
                                iSpanMo30135v.mo30104a(SpanStatus.OK);
                            }
                            cursorQuery.close();
                            WorkSpecDao_Impl.this.__db.endTransaction();
                            if (iSpanMo30135v != null) {
                                iSpanMo30135v.mo30122j();
                            }
                            return arrayList;
                        } catch (Throwable th) {
                            cursorQuery.close();
                            throw th;
                        }
                    } catch (Exception e10) {
                        if (iSpanMo30135v != null) {
                            iSpanMo30135v.mo30104a(SpanStatus.INTERNAL_ERROR);
                            iSpanMo30135v.mo30116g(e10);
                        }
                        throw e10;
                    }
                } catch (Throwable th2) {
                    WorkSpecDao_Impl.this.__db.endTransaction();
                    if (iSpanMo30135v != null) {
                        iSpanMo30135v.mo30122j();
                    }
                    throw th2;
                }
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:84:0x02b3  */
    @Override // androidx.work.impl.model.WorkSpecDao
    public List<WorkSpec> getEligibleWorkForScheduling(int i10) throws Throwable {
        ISpan iSpan;
        RoomSQLiteQuery roomSQLiteQuery;
        ISpan iSpanM32343q = Sentry.m32343q();
        ISpan iSpanMo30135v = iSpanM32343q != null ? iSpanM32343q.mo30135v("db", "androidx.work.impl.model.WorkSpecDao") : null;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY last_enqueue_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND LENGTH(content_uri_triggers)=0 AND state NOT IN (2, 3, 5))", 1);
        roomSQLiteQueryAcquire.bindLong(1, i10);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "state");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "worker_class_name");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "input_merger_class_name");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "input");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "output");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "initial_delay");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "interval_duration");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "flex_duration");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "run_attempt_count");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "backoff_policy");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "backoff_delay_duration");
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "last_enqueue_time");
            roomSQLiteQuery = roomSQLiteQueryAcquire;
            try {
                int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "minimum_retention_duration");
                ISpan iSpan2 = iSpanMo30135v;
                try {
                    int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "schedule_requested_at");
                    int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "run_in_foreground");
                    int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "out_of_quota_policy");
                    int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "period_count");
                    int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "generation");
                    int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "next_schedule_time_override");
                    int columnIndexOrThrow21 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "next_schedule_time_override_generation");
                    int columnIndexOrThrow22 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "stop_reason");
                    int columnIndexOrThrow23 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "required_network_type");
                    int columnIndexOrThrow24 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "requires_charging");
                    int columnIndexOrThrow25 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "requires_device_idle");
                    int columnIndexOrThrow26 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "requires_battery_not_low");
                    int columnIndexOrThrow27 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "requires_storage_not_low");
                    int columnIndexOrThrow28 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "trigger_content_update_delay");
                    int columnIndexOrThrow29 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "trigger_max_content_delay");
                    int columnIndexOrThrow30 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "content_uri_triggers");
                    int i11 = columnIndexOrThrow14;
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        String string = cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow);
                        WorkInfo.State stateIntToState = WorkTypeConverters.intToState(cursorQuery.getInt(columnIndexOrThrow2));
                        String string2 = cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3);
                        String string3 = cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4);
                        Data dataFromByteArray = Data.fromByteArray(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getBlob(columnIndexOrThrow5));
                        Data dataFromByteArray2 = Data.fromByteArray(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getBlob(columnIndexOrThrow6));
                        long j10 = cursorQuery.getLong(columnIndexOrThrow7);
                        long j11 = cursorQuery.getLong(columnIndexOrThrow8);
                        long j12 = cursorQuery.getLong(columnIndexOrThrow9);
                        int i12 = cursorQuery.getInt(columnIndexOrThrow10);
                        BackoffPolicy backoffPolicyIntToBackoffPolicy = WorkTypeConverters.intToBackoffPolicy(cursorQuery.getInt(columnIndexOrThrow11));
                        long j13 = cursorQuery.getLong(columnIndexOrThrow12);
                        long j14 = cursorQuery.getLong(columnIndexOrThrow13);
                        int i13 = i11;
                        long j15 = cursorQuery.getLong(i13);
                        int i14 = columnIndexOrThrow;
                        int i15 = columnIndexOrThrow15;
                        long j16 = cursorQuery.getLong(i15);
                        columnIndexOrThrow15 = i15;
                        columnIndexOrThrow16 = columnIndexOrThrow16;
                        boolean z9 = cursorQuery.getInt(columnIndexOrThrow16) != 0;
                        OutOfQuotaPolicy outOfQuotaPolicyIntToOutOfQuotaPolicy = WorkTypeConverters.intToOutOfQuotaPolicy(cursorQuery.getInt(columnIndexOrThrow17));
                        columnIndexOrThrow17 = columnIndexOrThrow17;
                        int i16 = columnIndexOrThrow18;
                        int i17 = cursorQuery.getInt(i16);
                        columnIndexOrThrow18 = i16;
                        int i18 = columnIndexOrThrow19;
                        int i19 = cursorQuery.getInt(i18);
                        columnIndexOrThrow19 = i18;
                        int i20 = columnIndexOrThrow20;
                        long j17 = cursorQuery.getLong(i20);
                        columnIndexOrThrow20 = i20;
                        int i21 = columnIndexOrThrow21;
                        int i22 = cursorQuery.getInt(i21);
                        columnIndexOrThrow21 = i21;
                        int i23 = columnIndexOrThrow22;
                        int i24 = cursorQuery.getInt(i23);
                        columnIndexOrThrow22 = i23;
                        int i25 = columnIndexOrThrow23;
                        NetworkType networkTypeIntToNetworkType = WorkTypeConverters.intToNetworkType(cursorQuery.getInt(i25));
                        columnIndexOrThrow23 = i25;
                        columnIndexOrThrow24 = columnIndexOrThrow24;
                        boolean z10 = cursorQuery.getInt(columnIndexOrThrow24) != 0;
                        boolean z11 = cursorQuery.getInt(columnIndexOrThrow25) != 0;
                        boolean z12 = cursorQuery.getInt(columnIndexOrThrow26) != 0;
                        boolean z13 = cursorQuery.getInt(columnIndexOrThrow27) != 0;
                        long j18 = cursorQuery.getLong(columnIndexOrThrow28);
                        columnIndexOrThrow28 = columnIndexOrThrow28;
                        int i26 = columnIndexOrThrow29;
                        long j19 = cursorQuery.getLong(i26);
                        columnIndexOrThrow29 = i26;
                        int i27 = columnIndexOrThrow30;
                        columnIndexOrThrow30 = i27;
                        arrayList.add(new WorkSpec(string, stateIntToState, string2, string3, dataFromByteArray, dataFromByteArray2, j10, j11, j12, new Constraints(networkTypeIntToNetworkType, z10, z11, z12, z13, j18, j19, WorkTypeConverters.byteArrayToSetOfTriggers(cursorQuery.isNull(i27) ? null : cursorQuery.getBlob(i27))), i12, backoffPolicyIntToBackoffPolicy, j13, j14, j15, j16, z9, outOfQuotaPolicyIntToOutOfQuotaPolicy, i17, i19, j17, i22, i24));
                        columnIndexOrThrow = i14;
                        i11 = i13;
                    }
                    cursorQuery.close();
                    if (iSpan2 != null) {
                        iSpan2.mo30118h(SpanStatus.OK);
                    }
                    roomSQLiteQuery.release();
                    return arrayList;
                } catch (Exception e10) {
                    e = e10;
                    iSpan = iSpan2;
                    if (iSpan != null) {
                        try {
                            iSpan.mo30104a(SpanStatus.INTERNAL_ERROR);
                            iSpan.mo30116g(e);
                        } catch (Throwable th) {
                            th = th;
                            cursorQuery.close();
                            if (iSpan != null) {
                                iSpan.mo30122j();
                            }
                            roomSQLiteQuery.release();
                            throw th;
                        }
                    }
                    throw e;
                } catch (Throwable th2) {
                    th = th2;
                    iSpan = iSpan2;
                    cursorQuery.close();
                    if (iSpan != null) {
                        iSpan.mo30122j();
                    }
                    roomSQLiteQuery.release();
                    throw th;
                }
            } catch (Exception e11) {
                e = e11;
                iSpan = iSpanMo30135v;
            } catch (Throwable th3) {
                th = th3;
                iSpan = iSpanMo30135v;
            }
        } catch (Exception e12) {
            e = e12;
            iSpan = iSpanMo30135v;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        } catch (Throwable th4) {
            th = th4;
            iSpan = iSpanMo30135v;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
    }

    /* JADX WARN: Code duplicated, block: B:84:0x02ae  */
    @Override // androidx.work.impl.model.WorkSpecDao
    public List<WorkSpec> getEligibleWorkForSchedulingWithContentUris() throws Throwable {
        ISpan iSpan;
        RoomSQLiteQuery roomSQLiteQuery;
        ISpan iSpanM32343q = Sentry.m32343q();
        ISpan iSpanMo30135v = iSpanM32343q != null ? iSpanM32343q.mo30135v("db", "androidx.work.impl.model.WorkSpecDao") : null;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 AND LENGTH(content_uri_triggers)<>0 ORDER BY last_enqueue_time", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "state");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "worker_class_name");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "input_merger_class_name");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "input");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "output");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "initial_delay");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "interval_duration");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "flex_duration");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "run_attempt_count");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "backoff_policy");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "backoff_delay_duration");
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "last_enqueue_time");
            roomSQLiteQuery = roomSQLiteQueryAcquire;
            try {
                int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "minimum_retention_duration");
                ISpan iSpan2 = iSpanMo30135v;
                try {
                    int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "schedule_requested_at");
                    int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "run_in_foreground");
                    int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "out_of_quota_policy");
                    int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "period_count");
                    int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "generation");
                    int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "next_schedule_time_override");
                    int columnIndexOrThrow21 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "next_schedule_time_override_generation");
                    int columnIndexOrThrow22 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "stop_reason");
                    int columnIndexOrThrow23 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "required_network_type");
                    int columnIndexOrThrow24 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "requires_charging");
                    int columnIndexOrThrow25 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "requires_device_idle");
                    int columnIndexOrThrow26 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "requires_battery_not_low");
                    int columnIndexOrThrow27 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "requires_storage_not_low");
                    int columnIndexOrThrow28 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "trigger_content_update_delay");
                    int columnIndexOrThrow29 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "trigger_max_content_delay");
                    int columnIndexOrThrow30 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "content_uri_triggers");
                    int i10 = columnIndexOrThrow14;
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        String string = cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow);
                        WorkInfo.State stateIntToState = WorkTypeConverters.intToState(cursorQuery.getInt(columnIndexOrThrow2));
                        String string2 = cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3);
                        String string3 = cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4);
                        Data dataFromByteArray = Data.fromByteArray(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getBlob(columnIndexOrThrow5));
                        Data dataFromByteArray2 = Data.fromByteArray(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getBlob(columnIndexOrThrow6));
                        long j10 = cursorQuery.getLong(columnIndexOrThrow7);
                        long j11 = cursorQuery.getLong(columnIndexOrThrow8);
                        long j12 = cursorQuery.getLong(columnIndexOrThrow9);
                        int i11 = cursorQuery.getInt(columnIndexOrThrow10);
                        BackoffPolicy backoffPolicyIntToBackoffPolicy = WorkTypeConverters.intToBackoffPolicy(cursorQuery.getInt(columnIndexOrThrow11));
                        long j13 = cursorQuery.getLong(columnIndexOrThrow12);
                        long j14 = cursorQuery.getLong(columnIndexOrThrow13);
                        int i12 = i10;
                        long j15 = cursorQuery.getLong(i12);
                        int i13 = columnIndexOrThrow;
                        int i14 = columnIndexOrThrow15;
                        long j16 = cursorQuery.getLong(i14);
                        columnIndexOrThrow15 = i14;
                        columnIndexOrThrow16 = columnIndexOrThrow16;
                        boolean z9 = cursorQuery.getInt(columnIndexOrThrow16) != 0;
                        OutOfQuotaPolicy outOfQuotaPolicyIntToOutOfQuotaPolicy = WorkTypeConverters.intToOutOfQuotaPolicy(cursorQuery.getInt(columnIndexOrThrow17));
                        columnIndexOrThrow17 = columnIndexOrThrow17;
                        int i15 = columnIndexOrThrow18;
                        int i16 = cursorQuery.getInt(i15);
                        columnIndexOrThrow18 = i15;
                        int i17 = columnIndexOrThrow19;
                        int i18 = cursorQuery.getInt(i17);
                        columnIndexOrThrow19 = i17;
                        int i19 = columnIndexOrThrow20;
                        long j17 = cursorQuery.getLong(i19);
                        columnIndexOrThrow20 = i19;
                        int i20 = columnIndexOrThrow21;
                        int i21 = cursorQuery.getInt(i20);
                        columnIndexOrThrow21 = i20;
                        int i22 = columnIndexOrThrow22;
                        int i23 = cursorQuery.getInt(i22);
                        columnIndexOrThrow22 = i22;
                        int i24 = columnIndexOrThrow23;
                        NetworkType networkTypeIntToNetworkType = WorkTypeConverters.intToNetworkType(cursorQuery.getInt(i24));
                        columnIndexOrThrow23 = i24;
                        columnIndexOrThrow24 = columnIndexOrThrow24;
                        boolean z10 = cursorQuery.getInt(columnIndexOrThrow24) != 0;
                        boolean z11 = cursorQuery.getInt(columnIndexOrThrow25) != 0;
                        boolean z12 = cursorQuery.getInt(columnIndexOrThrow26) != 0;
                        boolean z13 = cursorQuery.getInt(columnIndexOrThrow27) != 0;
                        long j18 = cursorQuery.getLong(columnIndexOrThrow28);
                        columnIndexOrThrow28 = columnIndexOrThrow28;
                        int i25 = columnIndexOrThrow29;
                        long j19 = cursorQuery.getLong(i25);
                        columnIndexOrThrow29 = i25;
                        int i26 = columnIndexOrThrow30;
                        columnIndexOrThrow30 = i26;
                        arrayList.add(new WorkSpec(string, stateIntToState, string2, string3, dataFromByteArray, dataFromByteArray2, j10, j11, j12, new Constraints(networkTypeIntToNetworkType, z10, z11, z12, z13, j18, j19, WorkTypeConverters.byteArrayToSetOfTriggers(cursorQuery.isNull(i26) ? null : cursorQuery.getBlob(i26))), i11, backoffPolicyIntToBackoffPolicy, j13, j14, j15, j16, z9, outOfQuotaPolicyIntToOutOfQuotaPolicy, i16, i18, j17, i21, i23));
                        columnIndexOrThrow = i13;
                        i10 = i12;
                    }
                    cursorQuery.close();
                    if (iSpan2 != null) {
                        iSpan2.mo30118h(SpanStatus.OK);
                    }
                    roomSQLiteQuery.release();
                    return arrayList;
                } catch (Exception e10) {
                    e = e10;
                    iSpan = iSpan2;
                    if (iSpan != null) {
                        try {
                            iSpan.mo30104a(SpanStatus.INTERNAL_ERROR);
                            iSpan.mo30116g(e);
                        } catch (Throwable th) {
                            th = th;
                            cursorQuery.close();
                            if (iSpan != null) {
                                iSpan.mo30122j();
                            }
                            roomSQLiteQuery.release();
                            throw th;
                        }
                    }
                    throw e;
                } catch (Throwable th2) {
                    th = th2;
                    iSpan = iSpan2;
                    cursorQuery.close();
                    if (iSpan != null) {
                        iSpan.mo30122j();
                    }
                    roomSQLiteQuery.release();
                    throw th;
                }
            } catch (Exception e11) {
                e = e11;
                iSpan = iSpanMo30135v;
            } catch (Throwable th3) {
                th = th3;
                iSpan = iSpanMo30135v;
            }
        } catch (Exception e12) {
            e = e12;
            iSpan = iSpanMo30135v;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        } catch (Throwable th4) {
            th = th4;
            iSpan = iSpanMo30135v;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public List<Data> getInputsFromPrerequisites(String str) {
        ISpan iSpanM32343q = Sentry.m32343q();
        ISpan iSpanMo30135v = iSpanM32343q != null ? iSpanM32343q.mo30135v("db", "androidx.work.impl.model.WorkSpecDao") : null;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT output FROM workspec WHERE id IN\n             (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)", 1);
        if (str == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, str);
        }
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            try {
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    arrayList.add(Data.fromByteArray(cursorQuery.isNull(0) ? null : cursorQuery.getBlob(0)));
                }
                cursorQuery.close();
                if (iSpanMo30135v != null) {
                    iSpanMo30135v.mo30118h(SpanStatus.OK);
                }
                roomSQLiteQueryAcquire.release();
                return arrayList;
            } catch (Exception e10) {
                if (iSpanMo30135v != null) {
                    iSpanMo30135v.mo30104a(SpanStatus.INTERNAL_ERROR);
                    iSpanMo30135v.mo30116g(e10);
                }
                throw e10;
            }
        } catch (Throwable th) {
            cursorQuery.close();
            if (iSpanMo30135v != null) {
                iSpanMo30135v.mo30122j();
            }
            roomSQLiteQueryAcquire.release();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:84:0x02b2  */
    @Override // androidx.work.impl.model.WorkSpecDao
    public List<WorkSpec> getRecentlyCompletedWork(long j10) throws Throwable {
        ISpan iSpan;
        RoomSQLiteQuery roomSQLiteQuery;
        ISpan iSpanM32343q = Sentry.m32343q();
        ISpan iSpanMo30135v = iSpanM32343q != null ? iSpanM32343q.mo30135v("db", "androidx.work.impl.model.WorkSpecDao") : null;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM workspec WHERE last_enqueue_time >= ? AND state IN (2, 3, 5) ORDER BY last_enqueue_time DESC", 1);
        roomSQLiteQueryAcquire.bindLong(1, j10);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "state");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "worker_class_name");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "input_merger_class_name");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "input");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "output");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "initial_delay");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "interval_duration");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "flex_duration");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "run_attempt_count");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "backoff_policy");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "backoff_delay_duration");
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "last_enqueue_time");
            roomSQLiteQuery = roomSQLiteQueryAcquire;
            try {
                int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "minimum_retention_duration");
                ISpan iSpan2 = iSpanMo30135v;
                try {
                    int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "schedule_requested_at");
                    int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "run_in_foreground");
                    int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "out_of_quota_policy");
                    int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "period_count");
                    int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "generation");
                    int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "next_schedule_time_override");
                    int columnIndexOrThrow21 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "next_schedule_time_override_generation");
                    int columnIndexOrThrow22 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "stop_reason");
                    int columnIndexOrThrow23 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "required_network_type");
                    int columnIndexOrThrow24 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "requires_charging");
                    int columnIndexOrThrow25 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "requires_device_idle");
                    int columnIndexOrThrow26 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "requires_battery_not_low");
                    int columnIndexOrThrow27 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "requires_storage_not_low");
                    int columnIndexOrThrow28 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "trigger_content_update_delay");
                    int columnIndexOrThrow29 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "trigger_max_content_delay");
                    int columnIndexOrThrow30 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "content_uri_triggers");
                    int i10 = columnIndexOrThrow14;
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        String string = cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow);
                        WorkInfo.State stateIntToState = WorkTypeConverters.intToState(cursorQuery.getInt(columnIndexOrThrow2));
                        String string2 = cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3);
                        String string3 = cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4);
                        Data dataFromByteArray = Data.fromByteArray(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getBlob(columnIndexOrThrow5));
                        Data dataFromByteArray2 = Data.fromByteArray(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getBlob(columnIndexOrThrow6));
                        long j11 = cursorQuery.getLong(columnIndexOrThrow7);
                        long j12 = cursorQuery.getLong(columnIndexOrThrow8);
                        long j13 = cursorQuery.getLong(columnIndexOrThrow9);
                        int i11 = cursorQuery.getInt(columnIndexOrThrow10);
                        BackoffPolicy backoffPolicyIntToBackoffPolicy = WorkTypeConverters.intToBackoffPolicy(cursorQuery.getInt(columnIndexOrThrow11));
                        long j14 = cursorQuery.getLong(columnIndexOrThrow12);
                        long j15 = cursorQuery.getLong(columnIndexOrThrow13);
                        int i12 = i10;
                        long j16 = cursorQuery.getLong(i12);
                        int i13 = columnIndexOrThrow;
                        int i14 = columnIndexOrThrow15;
                        long j17 = cursorQuery.getLong(i14);
                        columnIndexOrThrow15 = i14;
                        columnIndexOrThrow16 = columnIndexOrThrow16;
                        boolean z9 = cursorQuery.getInt(columnIndexOrThrow16) != 0;
                        OutOfQuotaPolicy outOfQuotaPolicyIntToOutOfQuotaPolicy = WorkTypeConverters.intToOutOfQuotaPolicy(cursorQuery.getInt(columnIndexOrThrow17));
                        columnIndexOrThrow17 = columnIndexOrThrow17;
                        int i15 = columnIndexOrThrow18;
                        int i16 = cursorQuery.getInt(i15);
                        columnIndexOrThrow18 = i15;
                        int i17 = columnIndexOrThrow19;
                        int i18 = cursorQuery.getInt(i17);
                        columnIndexOrThrow19 = i17;
                        int i19 = columnIndexOrThrow20;
                        long j18 = cursorQuery.getLong(i19);
                        columnIndexOrThrow20 = i19;
                        int i20 = columnIndexOrThrow21;
                        int i21 = cursorQuery.getInt(i20);
                        columnIndexOrThrow21 = i20;
                        int i22 = columnIndexOrThrow22;
                        int i23 = cursorQuery.getInt(i22);
                        columnIndexOrThrow22 = i22;
                        int i24 = columnIndexOrThrow23;
                        NetworkType networkTypeIntToNetworkType = WorkTypeConverters.intToNetworkType(cursorQuery.getInt(i24));
                        columnIndexOrThrow23 = i24;
                        columnIndexOrThrow24 = columnIndexOrThrow24;
                        boolean z10 = cursorQuery.getInt(columnIndexOrThrow24) != 0;
                        boolean z11 = cursorQuery.getInt(columnIndexOrThrow25) != 0;
                        boolean z12 = cursorQuery.getInt(columnIndexOrThrow26) != 0;
                        boolean z13 = cursorQuery.getInt(columnIndexOrThrow27) != 0;
                        long j19 = cursorQuery.getLong(columnIndexOrThrow28);
                        columnIndexOrThrow28 = columnIndexOrThrow28;
                        int i25 = columnIndexOrThrow29;
                        long j20 = cursorQuery.getLong(i25);
                        columnIndexOrThrow29 = i25;
                        int i26 = columnIndexOrThrow30;
                        columnIndexOrThrow30 = i26;
                        arrayList.add(new WorkSpec(string, stateIntToState, string2, string3, dataFromByteArray, dataFromByteArray2, j11, j12, j13, new Constraints(networkTypeIntToNetworkType, z10, z11, z12, z13, j19, j20, WorkTypeConverters.byteArrayToSetOfTriggers(cursorQuery.isNull(i26) ? null : cursorQuery.getBlob(i26))), i11, backoffPolicyIntToBackoffPolicy, j14, j15, j16, j17, z9, outOfQuotaPolicyIntToOutOfQuotaPolicy, i16, i18, j18, i21, i23));
                        columnIndexOrThrow = i13;
                        i10 = i12;
                    }
                    cursorQuery.close();
                    if (iSpan2 != null) {
                        iSpan2.mo30118h(SpanStatus.OK);
                    }
                    roomSQLiteQuery.release();
                    return arrayList;
                } catch (Exception e10) {
                    e = e10;
                    iSpan = iSpan2;
                    if (iSpan != null) {
                        try {
                            iSpan.mo30104a(SpanStatus.INTERNAL_ERROR);
                            iSpan.mo30116g(e);
                        } catch (Throwable th) {
                            th = th;
                            cursorQuery.close();
                            if (iSpan != null) {
                                iSpan.mo30122j();
                            }
                            roomSQLiteQuery.release();
                            throw th;
                        }
                    }
                    throw e;
                } catch (Throwable th2) {
                    th = th2;
                    iSpan = iSpan2;
                    cursorQuery.close();
                    if (iSpan != null) {
                        iSpan.mo30122j();
                    }
                    roomSQLiteQuery.release();
                    throw th;
                }
            } catch (Exception e11) {
                e = e11;
                iSpan = iSpanMo30135v;
            } catch (Throwable th3) {
                th = th3;
                iSpan = iSpanMo30135v;
            }
        } catch (Exception e12) {
            e = e12;
            iSpan = iSpanMo30135v;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        } catch (Throwable th4) {
            th = th4;
            iSpan = iSpanMo30135v;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
    }

    /* JADX WARN: Code duplicated, block: B:84:0x02ae  */
    @Override // androidx.work.impl.model.WorkSpecDao
    public List<WorkSpec> getRunningWork() throws Throwable {
        ISpan iSpan;
        RoomSQLiteQuery roomSQLiteQuery;
        ISpan iSpanM32343q = Sentry.m32343q();
        ISpan iSpanMo30135v = iSpanM32343q != null ? iSpanM32343q.mo30135v("db", "androidx.work.impl.model.WorkSpecDao") : null;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM workspec WHERE state=1", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "state");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "worker_class_name");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "input_merger_class_name");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "input");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "output");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "initial_delay");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "interval_duration");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "flex_duration");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "run_attempt_count");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "backoff_policy");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "backoff_delay_duration");
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "last_enqueue_time");
            roomSQLiteQuery = roomSQLiteQueryAcquire;
            try {
                int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "minimum_retention_duration");
                ISpan iSpan2 = iSpanMo30135v;
                try {
                    int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "schedule_requested_at");
                    int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "run_in_foreground");
                    int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "out_of_quota_policy");
                    int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "period_count");
                    int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "generation");
                    int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "next_schedule_time_override");
                    int columnIndexOrThrow21 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "next_schedule_time_override_generation");
                    int columnIndexOrThrow22 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "stop_reason");
                    int columnIndexOrThrow23 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "required_network_type");
                    int columnIndexOrThrow24 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "requires_charging");
                    int columnIndexOrThrow25 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "requires_device_idle");
                    int columnIndexOrThrow26 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "requires_battery_not_low");
                    int columnIndexOrThrow27 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "requires_storage_not_low");
                    int columnIndexOrThrow28 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "trigger_content_update_delay");
                    int columnIndexOrThrow29 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "trigger_max_content_delay");
                    int columnIndexOrThrow30 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "content_uri_triggers");
                    int i10 = columnIndexOrThrow14;
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        String string = cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow);
                        WorkInfo.State stateIntToState = WorkTypeConverters.intToState(cursorQuery.getInt(columnIndexOrThrow2));
                        String string2 = cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3);
                        String string3 = cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4);
                        Data dataFromByteArray = Data.fromByteArray(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getBlob(columnIndexOrThrow5));
                        Data dataFromByteArray2 = Data.fromByteArray(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getBlob(columnIndexOrThrow6));
                        long j10 = cursorQuery.getLong(columnIndexOrThrow7);
                        long j11 = cursorQuery.getLong(columnIndexOrThrow8);
                        long j12 = cursorQuery.getLong(columnIndexOrThrow9);
                        int i11 = cursorQuery.getInt(columnIndexOrThrow10);
                        BackoffPolicy backoffPolicyIntToBackoffPolicy = WorkTypeConverters.intToBackoffPolicy(cursorQuery.getInt(columnIndexOrThrow11));
                        long j13 = cursorQuery.getLong(columnIndexOrThrow12);
                        long j14 = cursorQuery.getLong(columnIndexOrThrow13);
                        int i12 = i10;
                        long j15 = cursorQuery.getLong(i12);
                        int i13 = columnIndexOrThrow;
                        int i14 = columnIndexOrThrow15;
                        long j16 = cursorQuery.getLong(i14);
                        columnIndexOrThrow15 = i14;
                        columnIndexOrThrow16 = columnIndexOrThrow16;
                        boolean z9 = cursorQuery.getInt(columnIndexOrThrow16) != 0;
                        OutOfQuotaPolicy outOfQuotaPolicyIntToOutOfQuotaPolicy = WorkTypeConverters.intToOutOfQuotaPolicy(cursorQuery.getInt(columnIndexOrThrow17));
                        columnIndexOrThrow17 = columnIndexOrThrow17;
                        int i15 = columnIndexOrThrow18;
                        int i16 = cursorQuery.getInt(i15);
                        columnIndexOrThrow18 = i15;
                        int i17 = columnIndexOrThrow19;
                        int i18 = cursorQuery.getInt(i17);
                        columnIndexOrThrow19 = i17;
                        int i19 = columnIndexOrThrow20;
                        long j17 = cursorQuery.getLong(i19);
                        columnIndexOrThrow20 = i19;
                        int i20 = columnIndexOrThrow21;
                        int i21 = cursorQuery.getInt(i20);
                        columnIndexOrThrow21 = i20;
                        int i22 = columnIndexOrThrow22;
                        int i23 = cursorQuery.getInt(i22);
                        columnIndexOrThrow22 = i22;
                        int i24 = columnIndexOrThrow23;
                        NetworkType networkTypeIntToNetworkType = WorkTypeConverters.intToNetworkType(cursorQuery.getInt(i24));
                        columnIndexOrThrow23 = i24;
                        columnIndexOrThrow24 = columnIndexOrThrow24;
                        boolean z10 = cursorQuery.getInt(columnIndexOrThrow24) != 0;
                        boolean z11 = cursorQuery.getInt(columnIndexOrThrow25) != 0;
                        boolean z12 = cursorQuery.getInt(columnIndexOrThrow26) != 0;
                        boolean z13 = cursorQuery.getInt(columnIndexOrThrow27) != 0;
                        long j18 = cursorQuery.getLong(columnIndexOrThrow28);
                        columnIndexOrThrow28 = columnIndexOrThrow28;
                        int i25 = columnIndexOrThrow29;
                        long j19 = cursorQuery.getLong(i25);
                        columnIndexOrThrow29 = i25;
                        int i26 = columnIndexOrThrow30;
                        columnIndexOrThrow30 = i26;
                        arrayList.add(new WorkSpec(string, stateIntToState, string2, string3, dataFromByteArray, dataFromByteArray2, j10, j11, j12, new Constraints(networkTypeIntToNetworkType, z10, z11, z12, z13, j18, j19, WorkTypeConverters.byteArrayToSetOfTriggers(cursorQuery.isNull(i26) ? null : cursorQuery.getBlob(i26))), i11, backoffPolicyIntToBackoffPolicy, j13, j14, j15, j16, z9, outOfQuotaPolicyIntToOutOfQuotaPolicy, i16, i18, j17, i21, i23));
                        columnIndexOrThrow = i13;
                        i10 = i12;
                    }
                    cursorQuery.close();
                    if (iSpan2 != null) {
                        iSpan2.mo30118h(SpanStatus.OK);
                    }
                    roomSQLiteQuery.release();
                    return arrayList;
                } catch (Exception e10) {
                    e = e10;
                    iSpan = iSpan2;
                    if (iSpan != null) {
                        try {
                            iSpan.mo30104a(SpanStatus.INTERNAL_ERROR);
                            iSpan.mo30116g(e);
                        } catch (Throwable th) {
                            th = th;
                            cursorQuery.close();
                            if (iSpan != null) {
                                iSpan.mo30122j();
                            }
                            roomSQLiteQuery.release();
                            throw th;
                        }
                    }
                    throw e;
                } catch (Throwable th2) {
                    th = th2;
                    iSpan = iSpan2;
                    cursorQuery.close();
                    if (iSpan != null) {
                        iSpan.mo30122j();
                    }
                    roomSQLiteQuery.release();
                    throw th;
                }
            } catch (Exception e11) {
                e = e11;
                iSpan = iSpanMo30135v;
            } catch (Throwable th3) {
                th = th3;
                iSpan = iSpanMo30135v;
            }
        } catch (Exception e12) {
            e = e12;
            iSpan = iSpanMo30135v;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        } catch (Throwable th4) {
            th = th4;
            iSpan = iSpanMo30135v;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public LiveData<Long> getScheduleRequestedAtLiveData(String str) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT schedule_requested_at FROM workspec WHERE id=?", 1);
        if (str == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, str);
        }
        return this.__db.getInvalidationTracker().createLiveData(new String[]{"workspec"}, false, new Callable<Long>() { // from class: androidx.work.impl.model.WorkSpecDao_Impl.25
            public void finalize() {
                roomSQLiteQueryAcquire.release();
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Long call() {
                ISpan iSpanM32343q = Sentry.m32343q();
                ISpan iSpanMo30135v = iSpanM32343q != null ? iSpanM32343q.mo30135v("db", "androidx.work.impl.model.WorkSpecDao") : null;
                Cursor cursorQuery = DBUtil.query(WorkSpecDao_Impl.this.__db, roomSQLiteQueryAcquire, false, null);
                try {
                    try {
                        Long lValueOf = Long.valueOf(cursorQuery.moveToFirst() ? cursorQuery.getLong(0) : 0L);
                        cursorQuery.close();
                        if (iSpanMo30135v != null) {
                            iSpanMo30135v.mo30118h(SpanStatus.OK);
                        }
                        return lValueOf;
                    } catch (Exception e10) {
                        if (iSpanMo30135v != null) {
                            iSpanMo30135v.mo30104a(SpanStatus.INTERNAL_ERROR);
                            iSpanMo30135v.mo30116g(e10);
                        }
                        throw e10;
                    }
                } catch (Throwable th) {
                    cursorQuery.close();
                    if (iSpanMo30135v != null) {
                        iSpanMo30135v.mo30122j();
                    }
                    throw th;
                }
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:84:0x02ae  */
    @Override // androidx.work.impl.model.WorkSpecDao
    public List<WorkSpec> getScheduledWork() throws Throwable {
        ISpan iSpan;
        RoomSQLiteQuery roomSQLiteQuery;
        ISpan iSpanM32343q = Sentry.m32343q();
        ISpan iSpanMo30135v = iSpanM32343q != null ? iSpanM32343q.mo30135v("db", "androidx.work.impl.model.WorkSpecDao") : null;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at<>-1", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "state");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "worker_class_name");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "input_merger_class_name");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "input");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "output");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "initial_delay");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "interval_duration");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "flex_duration");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "run_attempt_count");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "backoff_policy");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "backoff_delay_duration");
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "last_enqueue_time");
            roomSQLiteQuery = roomSQLiteQueryAcquire;
            try {
                int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "minimum_retention_duration");
                ISpan iSpan2 = iSpanMo30135v;
                try {
                    int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "schedule_requested_at");
                    int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "run_in_foreground");
                    int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "out_of_quota_policy");
                    int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "period_count");
                    int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "generation");
                    int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "next_schedule_time_override");
                    int columnIndexOrThrow21 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "next_schedule_time_override_generation");
                    int columnIndexOrThrow22 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "stop_reason");
                    int columnIndexOrThrow23 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "required_network_type");
                    int columnIndexOrThrow24 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "requires_charging");
                    int columnIndexOrThrow25 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "requires_device_idle");
                    int columnIndexOrThrow26 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "requires_battery_not_low");
                    int columnIndexOrThrow27 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "requires_storage_not_low");
                    int columnIndexOrThrow28 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "trigger_content_update_delay");
                    int columnIndexOrThrow29 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "trigger_max_content_delay");
                    int columnIndexOrThrow30 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "content_uri_triggers");
                    int i10 = columnIndexOrThrow14;
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        String string = cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow);
                        WorkInfo.State stateIntToState = WorkTypeConverters.intToState(cursorQuery.getInt(columnIndexOrThrow2));
                        String string2 = cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3);
                        String string3 = cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4);
                        Data dataFromByteArray = Data.fromByteArray(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getBlob(columnIndexOrThrow5));
                        Data dataFromByteArray2 = Data.fromByteArray(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getBlob(columnIndexOrThrow6));
                        long j10 = cursorQuery.getLong(columnIndexOrThrow7);
                        long j11 = cursorQuery.getLong(columnIndexOrThrow8);
                        long j12 = cursorQuery.getLong(columnIndexOrThrow9);
                        int i11 = cursorQuery.getInt(columnIndexOrThrow10);
                        BackoffPolicy backoffPolicyIntToBackoffPolicy = WorkTypeConverters.intToBackoffPolicy(cursorQuery.getInt(columnIndexOrThrow11));
                        long j13 = cursorQuery.getLong(columnIndexOrThrow12);
                        long j14 = cursorQuery.getLong(columnIndexOrThrow13);
                        int i12 = i10;
                        long j15 = cursorQuery.getLong(i12);
                        int i13 = columnIndexOrThrow;
                        int i14 = columnIndexOrThrow15;
                        long j16 = cursorQuery.getLong(i14);
                        columnIndexOrThrow15 = i14;
                        columnIndexOrThrow16 = columnIndexOrThrow16;
                        boolean z9 = cursorQuery.getInt(columnIndexOrThrow16) != 0;
                        OutOfQuotaPolicy outOfQuotaPolicyIntToOutOfQuotaPolicy = WorkTypeConverters.intToOutOfQuotaPolicy(cursorQuery.getInt(columnIndexOrThrow17));
                        columnIndexOrThrow17 = columnIndexOrThrow17;
                        int i15 = columnIndexOrThrow18;
                        int i16 = cursorQuery.getInt(i15);
                        columnIndexOrThrow18 = i15;
                        int i17 = columnIndexOrThrow19;
                        int i18 = cursorQuery.getInt(i17);
                        columnIndexOrThrow19 = i17;
                        int i19 = columnIndexOrThrow20;
                        long j17 = cursorQuery.getLong(i19);
                        columnIndexOrThrow20 = i19;
                        int i20 = columnIndexOrThrow21;
                        int i21 = cursorQuery.getInt(i20);
                        columnIndexOrThrow21 = i20;
                        int i22 = columnIndexOrThrow22;
                        int i23 = cursorQuery.getInt(i22);
                        columnIndexOrThrow22 = i22;
                        int i24 = columnIndexOrThrow23;
                        NetworkType networkTypeIntToNetworkType = WorkTypeConverters.intToNetworkType(cursorQuery.getInt(i24));
                        columnIndexOrThrow23 = i24;
                        columnIndexOrThrow24 = columnIndexOrThrow24;
                        boolean z10 = cursorQuery.getInt(columnIndexOrThrow24) != 0;
                        boolean z11 = cursorQuery.getInt(columnIndexOrThrow25) != 0;
                        boolean z12 = cursorQuery.getInt(columnIndexOrThrow26) != 0;
                        boolean z13 = cursorQuery.getInt(columnIndexOrThrow27) != 0;
                        long j18 = cursorQuery.getLong(columnIndexOrThrow28);
                        columnIndexOrThrow28 = columnIndexOrThrow28;
                        int i25 = columnIndexOrThrow29;
                        long j19 = cursorQuery.getLong(i25);
                        columnIndexOrThrow29 = i25;
                        int i26 = columnIndexOrThrow30;
                        columnIndexOrThrow30 = i26;
                        arrayList.add(new WorkSpec(string, stateIntToState, string2, string3, dataFromByteArray, dataFromByteArray2, j10, j11, j12, new Constraints(networkTypeIntToNetworkType, z10, z11, z12, z13, j18, j19, WorkTypeConverters.byteArrayToSetOfTriggers(cursorQuery.isNull(i26) ? null : cursorQuery.getBlob(i26))), i11, backoffPolicyIntToBackoffPolicy, j13, j14, j15, j16, z9, outOfQuotaPolicyIntToOutOfQuotaPolicy, i16, i18, j17, i21, i23));
                        columnIndexOrThrow = i13;
                        i10 = i12;
                    }
                    cursorQuery.close();
                    if (iSpan2 != null) {
                        iSpan2.mo30118h(SpanStatus.OK);
                    }
                    roomSQLiteQuery.release();
                    return arrayList;
                } catch (Exception e10) {
                    e = e10;
                    iSpan = iSpan2;
                    if (iSpan != null) {
                        try {
                            iSpan.mo30104a(SpanStatus.INTERNAL_ERROR);
                            iSpan.mo30116g(e);
                        } catch (Throwable th) {
                            th = th;
                            cursorQuery.close();
                            if (iSpan != null) {
                                iSpan.mo30122j();
                            }
                            roomSQLiteQuery.release();
                            throw th;
                        }
                    }
                    throw e;
                } catch (Throwable th2) {
                    th = th2;
                    iSpan = iSpan2;
                    cursorQuery.close();
                    if (iSpan != null) {
                        iSpan.mo30122j();
                    }
                    roomSQLiteQuery.release();
                    throw th;
                }
            } catch (Exception e11) {
                e = e11;
                iSpan = iSpanMo30135v;
            } catch (Throwable th3) {
                th = th3;
                iSpan = iSpanMo30135v;
            }
        } catch (Exception e12) {
            e = e12;
            iSpan = iSpanMo30135v;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        } catch (Throwable th4) {
            th = th4;
            iSpan = iSpanMo30135v;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public WorkInfo.State getState(String str) {
        ISpan iSpanM32343q = Sentry.m32343q();
        WorkInfo.State stateIntToState = null;
        ISpan iSpanMo30135v = iSpanM32343q != null ? iSpanM32343q.mo30135v("db", "androidx.work.impl.model.WorkSpecDao") : null;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT state FROM workspec WHERE id=?", 1);
        if (str == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, str);
        }
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            try {
                if (cursorQuery.moveToFirst()) {
                    Integer numValueOf = cursorQuery.isNull(0) ? null : Integer.valueOf(cursorQuery.getInt(0));
                    if (numValueOf != null) {
                        WorkTypeConverters workTypeConverters = WorkTypeConverters.INSTANCE;
                        stateIntToState = WorkTypeConverters.intToState(numValueOf.intValue());
                    }
                }
                cursorQuery.close();
                if (iSpanMo30135v != null) {
                    iSpanMo30135v.mo30118h(SpanStatus.OK);
                }
                roomSQLiteQueryAcquire.release();
                return stateIntToState;
            } catch (Exception e10) {
                if (iSpanMo30135v != null) {
                    iSpanMo30135v.mo30104a(SpanStatus.INTERNAL_ERROR);
                    iSpanMo30135v.mo30116g(e10);
                }
                throw e10;
            }
        } catch (Throwable th) {
            cursorQuery.close();
            if (iSpanMo30135v != null) {
                iSpanMo30135v.mo30122j();
            }
            roomSQLiteQueryAcquire.release();
            throw th;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public List<String> getUnfinishedWorkWithName(String str) {
        ISpan iSpanM32343q = Sentry.m32343q();
        ISpan iSpanMo30135v = iSpanM32343q != null ? iSpanM32343q.mo30135v("db", "androidx.work.impl.model.WorkSpecDao") : null;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (str == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, str);
        }
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            try {
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    arrayList.add(cursorQuery.isNull(0) ? null : cursorQuery.getString(0));
                }
                cursorQuery.close();
                if (iSpanMo30135v != null) {
                    iSpanMo30135v.mo30118h(SpanStatus.OK);
                }
                roomSQLiteQueryAcquire.release();
                return arrayList;
            } catch (Exception e10) {
                if (iSpanMo30135v != null) {
                    iSpanMo30135v.mo30104a(SpanStatus.INTERNAL_ERROR);
                    iSpanMo30135v.mo30116g(e10);
                }
                throw e10;
            }
        } catch (Throwable th) {
            cursorQuery.close();
            if (iSpanMo30135v != null) {
                iSpanMo30135v.mo30122j();
            }
            roomSQLiteQueryAcquire.release();
            throw th;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public List<String> getUnfinishedWorkWithTag(String str) {
        ISpan iSpanM32343q = Sentry.m32343q();
        ISpan iSpanMo30135v = iSpanM32343q != null ? iSpanM32343q.mo30135v("db", "androidx.work.impl.model.WorkSpecDao") : null;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM worktag WHERE tag=?)", 1);
        if (str == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, str);
        }
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            try {
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    arrayList.add(cursorQuery.isNull(0) ? null : cursorQuery.getString(0));
                }
                cursorQuery.close();
                if (iSpanMo30135v != null) {
                    iSpanMo30135v.mo30118h(SpanStatus.OK);
                }
                roomSQLiteQueryAcquire.release();
                return arrayList;
            } catch (Exception e10) {
                if (iSpanMo30135v != null) {
                    iSpanMo30135v.mo30104a(SpanStatus.INTERNAL_ERROR);
                    iSpanMo30135v.mo30116g(e10);
                }
                throw e10;
            }
        } catch (Throwable th) {
            cursorQuery.close();
            if (iSpanMo30135v != null) {
                iSpanMo30135v.mo30122j();
            }
            roomSQLiteQueryAcquire.release();
            throw th;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public WorkSpec getWorkSpec(String str) throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        WorkSpec workSpec;
        ISpan iSpanM32343q = Sentry.m32343q();
        ISpan iSpanMo30135v = iSpanM32343q != null ? iSpanM32343q.mo30135v("db", "androidx.work.impl.model.WorkSpecDao") : null;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM workspec WHERE id=?", 1);
        if (str == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, str);
        }
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            try {
                int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
                int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "state");
                int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "worker_class_name");
                int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "input_merger_class_name");
                int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "input");
                int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "output");
                int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "initial_delay");
                int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "interval_duration");
                int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "flex_duration");
                int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "run_attempt_count");
                int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "backoff_policy");
                int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "backoff_delay_duration");
                int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "last_enqueue_time");
                roomSQLiteQuery = roomSQLiteQueryAcquire;
                try {
                    int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "minimum_retention_duration");
                    ISpan iSpan = iSpanMo30135v;
                    try {
                        int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "schedule_requested_at");
                        int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "run_in_foreground");
                        int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "out_of_quota_policy");
                        int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "period_count");
                        int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "generation");
                        int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "next_schedule_time_override");
                        int columnIndexOrThrow21 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "next_schedule_time_override_generation");
                        int columnIndexOrThrow22 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "stop_reason");
                        int columnIndexOrThrow23 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "required_network_type");
                        int columnIndexOrThrow24 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "requires_charging");
                        int columnIndexOrThrow25 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "requires_device_idle");
                        int columnIndexOrThrow26 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "requires_battery_not_low");
                        int columnIndexOrThrow27 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "requires_storage_not_low");
                        int columnIndexOrThrow28 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "trigger_content_update_delay");
                        int columnIndexOrThrow29 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "trigger_max_content_delay");
                        int columnIndexOrThrow30 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "content_uri_triggers");
                        if (cursorQuery.moveToFirst()) {
                            workSpec = new WorkSpec(cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow), WorkTypeConverters.intToState(cursorQuery.getInt(columnIndexOrThrow2)), cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3), cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4), Data.fromByteArray(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getBlob(columnIndexOrThrow5)), Data.fromByteArray(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getBlob(columnIndexOrThrow6)), cursorQuery.getLong(columnIndexOrThrow7), cursorQuery.getLong(columnIndexOrThrow8), cursorQuery.getLong(columnIndexOrThrow9), new Constraints(WorkTypeConverters.intToNetworkType(cursorQuery.getInt(columnIndexOrThrow23)), cursorQuery.getInt(columnIndexOrThrow24) != 0, cursorQuery.getInt(columnIndexOrThrow25) != 0, cursorQuery.getInt(columnIndexOrThrow26) != 0, cursorQuery.getInt(columnIndexOrThrow27) != 0, cursorQuery.getLong(columnIndexOrThrow28), cursorQuery.getLong(columnIndexOrThrow29), WorkTypeConverters.byteArrayToSetOfTriggers(cursorQuery.isNull(columnIndexOrThrow30) ? null : cursorQuery.getBlob(columnIndexOrThrow30))), cursorQuery.getInt(columnIndexOrThrow10), WorkTypeConverters.intToBackoffPolicy(cursorQuery.getInt(columnIndexOrThrow11)), cursorQuery.getLong(columnIndexOrThrow12), cursorQuery.getLong(columnIndexOrThrow13), cursorQuery.getLong(columnIndexOrThrow14), cursorQuery.getLong(columnIndexOrThrow15), cursorQuery.getInt(columnIndexOrThrow16) != 0, WorkTypeConverters.intToOutOfQuotaPolicy(cursorQuery.getInt(columnIndexOrThrow17)), cursorQuery.getInt(columnIndexOrThrow18), cursorQuery.getInt(columnIndexOrThrow19), cursorQuery.getLong(columnIndexOrThrow20), cursorQuery.getInt(columnIndexOrThrow21), cursorQuery.getInt(columnIndexOrThrow22));
                        } else {
                            workSpec = null;
                        }
                        cursorQuery.close();
                        if (iSpan != null) {
                            iSpan.mo30118h(SpanStatus.OK);
                        }
                        roomSQLiteQuery.release();
                        return workSpec;
                    } catch (Exception e10) {
                        e = e10;
                        iSpanMo30135v = iSpan;
                        if (iSpanMo30135v != null) {
                            iSpanMo30135v.mo30104a(SpanStatus.INTERNAL_ERROR);
                            iSpanMo30135v.mo30116g(e);
                        }
                        throw e;
                    } catch (Throwable th) {
                        th = th;
                        iSpanMo30135v = iSpan;
                        cursorQuery.close();
                        if (iSpanMo30135v != null) {
                            iSpanMo30135v.mo30122j();
                        }
                        roomSQLiteQuery.release();
                        throw th;
                    }
                } catch (Exception e11) {
                    e = e11;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e12) {
            e = e12;
        } catch (Throwable th3) {
            th = th3;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public List<WorkSpec.IdAndState> getWorkSpecIdAndStatesForName(String str) {
        ISpan iSpanM32343q = Sentry.m32343q();
        ISpan iSpanMo30135v = iSpanM32343q != null ? iSpanM32343q.mo30135v("db", "androidx.work.impl.model.WorkSpecDao") : null;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (str == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, str);
        }
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            try {
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    arrayList.add(new WorkSpec.IdAndState(cursorQuery.isNull(0) ? null : cursorQuery.getString(0), WorkTypeConverters.intToState(cursorQuery.getInt(1))));
                }
                cursorQuery.close();
                if (iSpanMo30135v != null) {
                    iSpanMo30135v.mo30118h(SpanStatus.OK);
                }
                roomSQLiteQueryAcquire.release();
                return arrayList;
            } catch (Exception e10) {
                if (iSpanMo30135v != null) {
                    iSpanMo30135v.mo30104a(SpanStatus.INTERNAL_ERROR);
                    iSpanMo30135v.mo30116g(e10);
                }
                throw e10;
            }
        } catch (Throwable th) {
            cursorQuery.close();
            if (iSpanMo30135v != null) {
                iSpanMo30135v.mo30122j();
            }
            roomSQLiteQueryAcquire.release();
            throw th;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public Flow3<List<WorkSpec.WorkInfoPojo>> getWorkStatusPojoFlowDataForIds(List<String> list) {
        StringBuilder sbNewStringBuilder = StringUtil.newStringBuilder();
        sbNewStringBuilder.append("SELECT id, state, output, run_attempt_count, generation, required_network_type, requires_charging,requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (");
        int size = list.size();
        StringUtil.appendPlaceholders(sbNewStringBuilder, size);
        sbNewStringBuilder.append(")");
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire(sbNewStringBuilder.toString(), size);
        int i10 = 1;
        for (String str : list) {
            if (str == null) {
                roomSQLiteQueryAcquire.bindNull(i10);
            } else {
                roomSQLiteQueryAcquire.bindString(i10, str);
            }
            i10++;
        }
        return CoroutinesRoom.createFlow(this.__db, true, new String[]{"WorkTag", "WorkProgress", "workspec"}, new Callable<List<WorkSpec.WorkInfoPojo>>() { // from class: androidx.work.impl.model.WorkSpecDao_Impl.20
            public void finalize() {
                roomSQLiteQueryAcquire.release();
            }

            @Override // java.util.concurrent.Callable
            public List<WorkSpec.WorkInfoPojo> call() {
                ISpan iSpanM32343q = Sentry.m32343q();
                ISpan iSpanMo30135v = iSpanM32343q != null ? iSpanM32343q.mo30135v("db", "androidx.work.impl.model.WorkSpecDao") : null;
                WorkSpecDao_Impl.this.__db.beginTransaction();
                try {
                    try {
                        Cursor cursorQuery = DBUtil.query(WorkSpecDao_Impl.this.__db, roomSQLiteQueryAcquire, true, null);
                        try {
                            HashMap map = new HashMap();
                            HashMap map2 = new HashMap();
                            while (cursorQuery.moveToNext()) {
                                String string = cursorQuery.getString(0);
                                if (((ArrayList) map.get(string)) == null) {
                                    map.put(string, new ArrayList());
                                }
                                String string2 = cursorQuery.getString(0);
                                if (((ArrayList) map2.get(string2)) == null) {
                                    map2.put(string2, new ArrayList());
                                }
                            }
                            cursorQuery.moveToPosition(-1);
                            WorkSpecDao_Impl.this.__fetchRelationshipWorkTagAsjavaLangString(map);
                            WorkSpecDao_Impl.this.__fetchRelationshipWorkProgressAsandroidxWorkData(map2);
                            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                            while (cursorQuery.moveToNext()) {
                                String string3 = cursorQuery.isNull(0) ? null : cursorQuery.getString(0);
                                WorkInfo.State stateIntToState = WorkTypeConverters.intToState(cursorQuery.getInt(1));
                                Data dataFromByteArray = Data.fromByteArray(cursorQuery.isNull(2) ? null : cursorQuery.getBlob(2));
                                int i11 = cursorQuery.getInt(3);
                                int i12 = cursorQuery.getInt(4);
                                long j10 = cursorQuery.getLong(13);
                                long j11 = cursorQuery.getLong(14);
                                long j12 = cursorQuery.getLong(15);
                                BackoffPolicy backoffPolicyIntToBackoffPolicy = WorkTypeConverters.intToBackoffPolicy(cursorQuery.getInt(16));
                                long j13 = cursorQuery.getLong(17);
                                long j14 = cursorQuery.getLong(18);
                                int i13 = cursorQuery.getInt(19);
                                long j15 = cursorQuery.getLong(20);
                                int i14 = cursorQuery.getInt(21);
                                Constraints constraints = new Constraints(WorkTypeConverters.intToNetworkType(cursorQuery.getInt(5)), cursorQuery.getInt(6) != 0, cursorQuery.getInt(7) != 0, cursorQuery.getInt(8) != 0, cursorQuery.getInt(9) != 0, cursorQuery.getLong(10), cursorQuery.getLong(11), WorkTypeConverters.byteArrayToSetOfTriggers(cursorQuery.isNull(12) ? null : cursorQuery.getBlob(12)));
                                ArrayList arrayList2 = (ArrayList) map.get(cursorQuery.getString(0));
                                if (arrayList2 == null) {
                                    arrayList2 = new ArrayList();
                                }
                                ArrayList arrayList3 = arrayList2;
                                ArrayList arrayList4 = (ArrayList) map2.get(cursorQuery.getString(0));
                                if (arrayList4 == null) {
                                    arrayList4 = new ArrayList();
                                }
                                arrayList.add(new WorkSpec.WorkInfoPojo(string3, stateIntToState, dataFromByteArray, j10, j11, j12, constraints, i11, backoffPolicyIntToBackoffPolicy, j13, j14, i13, i12, j15, i14, arrayList3, arrayList4));
                            }
                            WorkSpecDao_Impl.this.__db.setTransactionSuccessful();
                            if (iSpanMo30135v != null) {
                                iSpanMo30135v.mo30104a(SpanStatus.OK);
                            }
                            cursorQuery.close();
                            WorkSpecDao_Impl.this.__db.endTransaction();
                            if (iSpanMo30135v != null) {
                                iSpanMo30135v.mo30122j();
                            }
                            return arrayList;
                        } catch (Throwable th) {
                            cursorQuery.close();
                            throw th;
                        }
                    } catch (Exception e10) {
                        if (iSpanMo30135v != null) {
                            iSpanMo30135v.mo30104a(SpanStatus.INTERNAL_ERROR);
                            iSpanMo30135v.mo30116g(e10);
                        }
                        throw e10;
                    }
                } catch (Throwable th2) {
                    WorkSpecDao_Impl.this.__db.endTransaction();
                    if (iSpanMo30135v != null) {
                        iSpanMo30135v.mo30122j();
                    }
                    throw th2;
                }
            }
        });
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public Flow3<List<WorkSpec.WorkInfoPojo>> getWorkStatusPojoFlowForName(String str) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT id, state, output, run_attempt_count, generation, required_network_type, requires_charging,requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (str == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, str);
        }
        return CoroutinesRoom.createFlow(this.__db, true, new String[]{"WorkTag", "WorkProgress", "workspec", "workname"}, new Callable<List<WorkSpec.WorkInfoPojo>>() { // from class: androidx.work.impl.model.WorkSpecDao_Impl.24
            public void finalize() {
                roomSQLiteQueryAcquire.release();
            }

            @Override // java.util.concurrent.Callable
            public List<WorkSpec.WorkInfoPojo> call() {
                ISpan iSpanM32343q = Sentry.m32343q();
                ISpan iSpanMo30135v = iSpanM32343q != null ? iSpanM32343q.mo30135v("db", "androidx.work.impl.model.WorkSpecDao") : null;
                WorkSpecDao_Impl.this.__db.beginTransaction();
                try {
                    try {
                        Cursor cursorQuery = DBUtil.query(WorkSpecDao_Impl.this.__db, roomSQLiteQueryAcquire, true, null);
                        try {
                            HashMap map = new HashMap();
                            HashMap map2 = new HashMap();
                            while (cursorQuery.moveToNext()) {
                                String string = cursorQuery.getString(0);
                                if (((ArrayList) map.get(string)) == null) {
                                    map.put(string, new ArrayList());
                                }
                                String string2 = cursorQuery.getString(0);
                                if (((ArrayList) map2.get(string2)) == null) {
                                    map2.put(string2, new ArrayList());
                                }
                            }
                            cursorQuery.moveToPosition(-1);
                            WorkSpecDao_Impl.this.__fetchRelationshipWorkTagAsjavaLangString(map);
                            WorkSpecDao_Impl.this.__fetchRelationshipWorkProgressAsandroidxWorkData(map2);
                            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                            while (cursorQuery.moveToNext()) {
                                String string3 = cursorQuery.isNull(0) ? null : cursorQuery.getString(0);
                                WorkInfo.State stateIntToState = WorkTypeConverters.intToState(cursorQuery.getInt(1));
                                Data dataFromByteArray = Data.fromByteArray(cursorQuery.isNull(2) ? null : cursorQuery.getBlob(2));
                                int i10 = cursorQuery.getInt(3);
                                int i11 = cursorQuery.getInt(4);
                                long j10 = cursorQuery.getLong(13);
                                long j11 = cursorQuery.getLong(14);
                                long j12 = cursorQuery.getLong(15);
                                BackoffPolicy backoffPolicyIntToBackoffPolicy = WorkTypeConverters.intToBackoffPolicy(cursorQuery.getInt(16));
                                long j13 = cursorQuery.getLong(17);
                                long j14 = cursorQuery.getLong(18);
                                int i12 = cursorQuery.getInt(19);
                                long j15 = cursorQuery.getLong(20);
                                int i13 = cursorQuery.getInt(21);
                                Constraints constraints = new Constraints(WorkTypeConverters.intToNetworkType(cursorQuery.getInt(5)), cursorQuery.getInt(6) != 0, cursorQuery.getInt(7) != 0, cursorQuery.getInt(8) != 0, cursorQuery.getInt(9) != 0, cursorQuery.getLong(10), cursorQuery.getLong(11), WorkTypeConverters.byteArrayToSetOfTriggers(cursorQuery.isNull(12) ? null : cursorQuery.getBlob(12)));
                                ArrayList arrayList2 = (ArrayList) map.get(cursorQuery.getString(0));
                                if (arrayList2 == null) {
                                    arrayList2 = new ArrayList();
                                }
                                ArrayList arrayList3 = arrayList2;
                                ArrayList arrayList4 = (ArrayList) map2.get(cursorQuery.getString(0));
                                if (arrayList4 == null) {
                                    arrayList4 = new ArrayList();
                                }
                                arrayList.add(new WorkSpec.WorkInfoPojo(string3, stateIntToState, dataFromByteArray, j10, j11, j12, constraints, i10, backoffPolicyIntToBackoffPolicy, j13, j14, i12, i11, j15, i13, arrayList3, arrayList4));
                            }
                            WorkSpecDao_Impl.this.__db.setTransactionSuccessful();
                            if (iSpanMo30135v != null) {
                                iSpanMo30135v.mo30104a(SpanStatus.OK);
                            }
                            cursorQuery.close();
                            WorkSpecDao_Impl.this.__db.endTransaction();
                            if (iSpanMo30135v != null) {
                                iSpanMo30135v.mo30122j();
                            }
                            return arrayList;
                        } catch (Throwable th) {
                            cursorQuery.close();
                            throw th;
                        }
                    } catch (Exception e10) {
                        if (iSpanMo30135v != null) {
                            iSpanMo30135v.mo30104a(SpanStatus.INTERNAL_ERROR);
                            iSpanMo30135v.mo30116g(e10);
                        }
                        throw e10;
                    }
                } catch (Throwable th2) {
                    WorkSpecDao_Impl.this.__db.endTransaction();
                    if (iSpanMo30135v != null) {
                        iSpanMo30135v.mo30122j();
                    }
                    throw th2;
                }
            }
        });
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public Flow3<List<WorkSpec.WorkInfoPojo>> getWorkStatusPojoFlowForTag(String str) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT id, state, output, run_attempt_count, generation, required_network_type, requires_charging,requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN\n            (SELECT work_spec_id FROM worktag WHERE tag=?)", 1);
        if (str == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, str);
        }
        return CoroutinesRoom.createFlow(this.__db, true, new String[]{"WorkTag", "WorkProgress", "workspec", "worktag"}, new Callable<List<WorkSpec.WorkInfoPojo>>() { // from class: androidx.work.impl.model.WorkSpecDao_Impl.21
            public void finalize() {
                roomSQLiteQueryAcquire.release();
            }

            @Override // java.util.concurrent.Callable
            public List<WorkSpec.WorkInfoPojo> call() {
                ISpan iSpanM32343q = Sentry.m32343q();
                ISpan iSpanMo30135v = iSpanM32343q != null ? iSpanM32343q.mo30135v("db", "androidx.work.impl.model.WorkSpecDao") : null;
                WorkSpecDao_Impl.this.__db.beginTransaction();
                try {
                    try {
                        Cursor cursorQuery = DBUtil.query(WorkSpecDao_Impl.this.__db, roomSQLiteQueryAcquire, true, null);
                        try {
                            HashMap map = new HashMap();
                            HashMap map2 = new HashMap();
                            while (cursorQuery.moveToNext()) {
                                String string = cursorQuery.getString(0);
                                if (((ArrayList) map.get(string)) == null) {
                                    map.put(string, new ArrayList());
                                }
                                String string2 = cursorQuery.getString(0);
                                if (((ArrayList) map2.get(string2)) == null) {
                                    map2.put(string2, new ArrayList());
                                }
                            }
                            cursorQuery.moveToPosition(-1);
                            WorkSpecDao_Impl.this.__fetchRelationshipWorkTagAsjavaLangString(map);
                            WorkSpecDao_Impl.this.__fetchRelationshipWorkProgressAsandroidxWorkData(map2);
                            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                            while (cursorQuery.moveToNext()) {
                                String string3 = cursorQuery.isNull(0) ? null : cursorQuery.getString(0);
                                WorkInfo.State stateIntToState = WorkTypeConverters.intToState(cursorQuery.getInt(1));
                                Data dataFromByteArray = Data.fromByteArray(cursorQuery.isNull(2) ? null : cursorQuery.getBlob(2));
                                int i10 = cursorQuery.getInt(3);
                                int i11 = cursorQuery.getInt(4);
                                long j10 = cursorQuery.getLong(13);
                                long j11 = cursorQuery.getLong(14);
                                long j12 = cursorQuery.getLong(15);
                                BackoffPolicy backoffPolicyIntToBackoffPolicy = WorkTypeConverters.intToBackoffPolicy(cursorQuery.getInt(16));
                                long j13 = cursorQuery.getLong(17);
                                long j14 = cursorQuery.getLong(18);
                                int i12 = cursorQuery.getInt(19);
                                long j15 = cursorQuery.getLong(20);
                                int i13 = cursorQuery.getInt(21);
                                Constraints constraints = new Constraints(WorkTypeConverters.intToNetworkType(cursorQuery.getInt(5)), cursorQuery.getInt(6) != 0, cursorQuery.getInt(7) != 0, cursorQuery.getInt(8) != 0, cursorQuery.getInt(9) != 0, cursorQuery.getLong(10), cursorQuery.getLong(11), WorkTypeConverters.byteArrayToSetOfTriggers(cursorQuery.isNull(12) ? null : cursorQuery.getBlob(12)));
                                ArrayList arrayList2 = (ArrayList) map.get(cursorQuery.getString(0));
                                if (arrayList2 == null) {
                                    arrayList2 = new ArrayList();
                                }
                                ArrayList arrayList3 = arrayList2;
                                ArrayList arrayList4 = (ArrayList) map2.get(cursorQuery.getString(0));
                                if (arrayList4 == null) {
                                    arrayList4 = new ArrayList();
                                }
                                arrayList.add(new WorkSpec.WorkInfoPojo(string3, stateIntToState, dataFromByteArray, j10, j11, j12, constraints, i10, backoffPolicyIntToBackoffPolicy, j13, j14, i12, i11, j15, i13, arrayList3, arrayList4));
                            }
                            WorkSpecDao_Impl.this.__db.setTransactionSuccessful();
                            if (iSpanMo30135v != null) {
                                iSpanMo30135v.mo30104a(SpanStatus.OK);
                            }
                            cursorQuery.close();
                            WorkSpecDao_Impl.this.__db.endTransaction();
                            if (iSpanMo30135v != null) {
                                iSpanMo30135v.mo30122j();
                            }
                            return arrayList;
                        } catch (Throwable th) {
                            cursorQuery.close();
                            throw th;
                        }
                    } catch (Exception e10) {
                        if (iSpanMo30135v != null) {
                            iSpanMo30135v.mo30104a(SpanStatus.INTERNAL_ERROR);
                            iSpanMo30135v.mo30116g(e10);
                        }
                        throw e10;
                    }
                } catch (Throwable th2) {
                    WorkSpecDao_Impl.this.__db.endTransaction();
                    if (iSpanMo30135v != null) {
                        iSpanMo30135v.mo30122j();
                    }
                    throw th2;
                }
            }
        });
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public WorkSpec.WorkInfoPojo getWorkStatusPojoForId(String str) {
        ISpan iSpanM32343q = Sentry.m32343q();
        WorkSpec.WorkInfoPojo workInfoPojo = null;
        byte[] blob = null;
        ISpan iSpanMo30135v = iSpanM32343q != null ? iSpanM32343q.mo30135v("db", "androidx.work.impl.model.WorkSpecDao") : null;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT id, state, output, run_attempt_count, generation, required_network_type, requires_charging,requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id=?", 1);
        if (str == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, str);
        }
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            try {
                Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, true, null);
                try {
                    HashMap<String, ArrayList<String>> map = new HashMap<>();
                    HashMap<String, ArrayList<Data>> map2 = new HashMap<>();
                    while (cursorQuery.moveToNext()) {
                        String string = cursorQuery.getString(0);
                        if (map.get(string) == null) {
                            map.put(string, new ArrayList<>());
                        }
                        String string2 = cursorQuery.getString(0);
                        if (map2.get(string2) == null) {
                            map2.put(string2, new ArrayList<>());
                        }
                    }
                    cursorQuery.moveToPosition(-1);
                    __fetchRelationshipWorkTagAsjavaLangString(map);
                    __fetchRelationshipWorkProgressAsandroidxWorkData(map2);
                    if (cursorQuery.moveToFirst()) {
                        String string3 = cursorQuery.isNull(0) ? null : cursorQuery.getString(0);
                        WorkInfo.State stateIntToState = WorkTypeConverters.intToState(cursorQuery.getInt(1));
                        Data dataFromByteArray = Data.fromByteArray(cursorQuery.isNull(2) ? null : cursorQuery.getBlob(2));
                        int i10 = cursorQuery.getInt(3);
                        int i11 = cursorQuery.getInt(4);
                        long j10 = cursorQuery.getLong(13);
                        long j11 = cursorQuery.getLong(14);
                        long j12 = cursorQuery.getLong(15);
                        BackoffPolicy backoffPolicyIntToBackoffPolicy = WorkTypeConverters.intToBackoffPolicy(cursorQuery.getInt(16));
                        long j13 = cursorQuery.getLong(17);
                        long j14 = cursorQuery.getLong(18);
                        int i12 = cursorQuery.getInt(19);
                        long j15 = cursorQuery.getLong(20);
                        int i13 = cursorQuery.getInt(21);
                        NetworkType networkTypeIntToNetworkType = WorkTypeConverters.intToNetworkType(cursorQuery.getInt(5));
                        boolean z9 = cursorQuery.getInt(6) != 0;
                        boolean z10 = cursorQuery.getInt(7) != 0;
                        boolean z11 = cursorQuery.getInt(8) != 0;
                        boolean z12 = cursorQuery.getInt(9) != 0;
                        long j16 = cursorQuery.getLong(10);
                        long j17 = cursorQuery.getLong(11);
                        if (!cursorQuery.isNull(12)) {
                            blob = cursorQuery.getBlob(12);
                        }
                        Constraints constraints = new Constraints(networkTypeIntToNetworkType, z9, z10, z11, z12, j16, j17, WorkTypeConverters.byteArrayToSetOfTriggers(blob));
                        ArrayList<String> arrayList = map.get(cursorQuery.getString(0));
                        if (arrayList == null) {
                            arrayList = new ArrayList<>();
                        }
                        ArrayList<String> arrayList2 = arrayList;
                        ArrayList<Data> arrayList3 = map2.get(cursorQuery.getString(0));
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList<>();
                        }
                        workInfoPojo = new WorkSpec.WorkInfoPojo(string3, stateIntToState, dataFromByteArray, j10, j11, j12, constraints, i10, backoffPolicyIntToBackoffPolicy, j13, j14, i12, i11, j15, i13, arrayList2, arrayList3);
                    }
                    this.__db.setTransactionSuccessful();
                    if (iSpanMo30135v != null) {
                        iSpanMo30135v.mo30104a(SpanStatus.OK);
                    }
                    cursorQuery.close();
                    roomSQLiteQueryAcquire.release();
                    this.__db.endTransaction();
                    if (iSpanMo30135v != null) {
                        iSpanMo30135v.mo30122j();
                    }
                    return workInfoPojo;
                } catch (Throwable th) {
                    cursorQuery.close();
                    roomSQLiteQueryAcquire.release();
                    throw th;
                }
            } catch (Exception e10) {
                if (iSpanMo30135v != null) {
                    iSpanMo30135v.mo30104a(SpanStatus.INTERNAL_ERROR);
                    iSpanMo30135v.mo30116g(e10);
                }
                throw e10;
            }
        } catch (Throwable th2) {
            this.__db.endTransaction();
            if (iSpanMo30135v != null) {
                iSpanMo30135v.mo30122j();
            }
            throw th2;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public List<WorkSpec.WorkInfoPojo> getWorkStatusPojoForIds(List<String> list) {
        ISpan iSpanM32343q = Sentry.m32343q();
        ISpan iSpanMo30135v = iSpanM32343q != null ? iSpanM32343q.mo30135v("db", "androidx.work.impl.model.WorkSpecDao") : null;
        StringBuilder sbNewStringBuilder = StringUtil.newStringBuilder();
        sbNewStringBuilder.append("SELECT id, state, output, run_attempt_count, generation, required_network_type, requires_charging,requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (");
        int size = list.size();
        StringUtil.appendPlaceholders(sbNewStringBuilder, size);
        sbNewStringBuilder.append(")");
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire(sbNewStringBuilder.toString(), size);
        int i10 = 1;
        for (String str : list) {
            if (str == null) {
                roomSQLiteQueryAcquire.bindNull(i10);
            } else {
                roomSQLiteQueryAcquire.bindString(i10, str);
            }
            i10++;
        }
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            try {
                Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, true, null);
                try {
                    HashMap<String, ArrayList<String>> map = new HashMap<>();
                    HashMap<String, ArrayList<Data>> map2 = new HashMap<>();
                    while (cursorQuery.moveToNext()) {
                        String string = cursorQuery.getString(0);
                        if (map.get(string) == null) {
                            map.put(string, new ArrayList<>());
                        }
                        String string2 = cursorQuery.getString(0);
                        if (map2.get(string2) == null) {
                            map2.put(string2, new ArrayList<>());
                        }
                    }
                    cursorQuery.moveToPosition(-1);
                    __fetchRelationshipWorkTagAsjavaLangString(map);
                    __fetchRelationshipWorkProgressAsandroidxWorkData(map2);
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        String string3 = cursorQuery.isNull(0) ? null : cursorQuery.getString(0);
                        WorkInfo.State stateIntToState = WorkTypeConverters.intToState(cursorQuery.getInt(1));
                        Data dataFromByteArray = Data.fromByteArray(cursorQuery.isNull(2) ? null : cursorQuery.getBlob(2));
                        int i11 = cursorQuery.getInt(3);
                        int i12 = cursorQuery.getInt(4);
                        long j10 = cursorQuery.getLong(13);
                        long j11 = cursorQuery.getLong(14);
                        long j12 = cursorQuery.getLong(15);
                        BackoffPolicy backoffPolicyIntToBackoffPolicy = WorkTypeConverters.intToBackoffPolicy(cursorQuery.getInt(16));
                        long j13 = cursorQuery.getLong(17);
                        long j14 = cursorQuery.getLong(18);
                        int i13 = cursorQuery.getInt(19);
                        long j15 = cursorQuery.getLong(20);
                        int i14 = cursorQuery.getInt(21);
                        Constraints constraints = new Constraints(WorkTypeConverters.intToNetworkType(cursorQuery.getInt(5)), cursorQuery.getInt(6) != 0, cursorQuery.getInt(7) != 0, cursorQuery.getInt(8) != 0, cursorQuery.getInt(9) != 0, cursorQuery.getLong(10), cursorQuery.getLong(11), WorkTypeConverters.byteArrayToSetOfTriggers(cursorQuery.isNull(12) ? null : cursorQuery.getBlob(12)));
                        ArrayList<String> arrayList2 = map.get(cursorQuery.getString(0));
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList<>();
                        }
                        ArrayList<String> arrayList3 = arrayList2;
                        ArrayList<Data> arrayList4 = map2.get(cursorQuery.getString(0));
                        if (arrayList4 == null) {
                            arrayList4 = new ArrayList<>();
                        }
                        arrayList.add(new WorkSpec.WorkInfoPojo(string3, stateIntToState, dataFromByteArray, j10, j11, j12, constraints, i11, backoffPolicyIntToBackoffPolicy, j13, j14, i13, i12, j15, i14, arrayList3, arrayList4));
                    }
                    this.__db.setTransactionSuccessful();
                    if (iSpanMo30135v != null) {
                        iSpanMo30135v.mo30104a(SpanStatus.OK);
                    }
                    cursorQuery.close();
                    roomSQLiteQueryAcquire.release();
                    this.__db.endTransaction();
                    if (iSpanMo30135v != null) {
                        iSpanMo30135v.mo30122j();
                    }
                    return arrayList;
                } catch (Throwable th) {
                    cursorQuery.close();
                    roomSQLiteQueryAcquire.release();
                    throw th;
                }
            } catch (Exception e10) {
                if (iSpanMo30135v != null) {
                    iSpanMo30135v.mo30104a(SpanStatus.INTERNAL_ERROR);
                    iSpanMo30135v.mo30116g(e10);
                }
                throw e10;
            }
        } catch (Throwable th2) {
            this.__db.endTransaction();
            if (iSpanMo30135v != null) {
                iSpanMo30135v.mo30122j();
            }
            throw th2;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public List<WorkSpec.WorkInfoPojo> getWorkStatusPojoForName(String str) {
        ISpan iSpanM32343q = Sentry.m32343q();
        ISpan iSpanMo30135v = iSpanM32343q != null ? iSpanM32343q.mo30135v("db", "androidx.work.impl.model.WorkSpecDao") : null;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT id, state, output, run_attempt_count, generation, required_network_type, requires_charging,requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (str == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, str);
        }
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            try {
                Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, true, null);
                try {
                    HashMap<String, ArrayList<String>> map = new HashMap<>();
                    HashMap<String, ArrayList<Data>> map2 = new HashMap<>();
                    while (cursorQuery.moveToNext()) {
                        String string = cursorQuery.getString(0);
                        if (map.get(string) == null) {
                            map.put(string, new ArrayList<>());
                        }
                        String string2 = cursorQuery.getString(0);
                        if (map2.get(string2) == null) {
                            map2.put(string2, new ArrayList<>());
                        }
                    }
                    cursorQuery.moveToPosition(-1);
                    __fetchRelationshipWorkTagAsjavaLangString(map);
                    __fetchRelationshipWorkProgressAsandroidxWorkData(map2);
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        String string3 = cursorQuery.isNull(0) ? null : cursorQuery.getString(0);
                        WorkInfo.State stateIntToState = WorkTypeConverters.intToState(cursorQuery.getInt(1));
                        Data dataFromByteArray = Data.fromByteArray(cursorQuery.isNull(2) ? null : cursorQuery.getBlob(2));
                        int i10 = cursorQuery.getInt(3);
                        int i11 = cursorQuery.getInt(4);
                        long j10 = cursorQuery.getLong(13);
                        long j11 = cursorQuery.getLong(14);
                        long j12 = cursorQuery.getLong(15);
                        BackoffPolicy backoffPolicyIntToBackoffPolicy = WorkTypeConverters.intToBackoffPolicy(cursorQuery.getInt(16));
                        long j13 = cursorQuery.getLong(17);
                        long j14 = cursorQuery.getLong(18);
                        int i12 = cursorQuery.getInt(19);
                        long j15 = cursorQuery.getLong(20);
                        int i13 = cursorQuery.getInt(21);
                        Constraints constraints = new Constraints(WorkTypeConverters.intToNetworkType(cursorQuery.getInt(5)), cursorQuery.getInt(6) != 0, cursorQuery.getInt(7) != 0, cursorQuery.getInt(8) != 0, cursorQuery.getInt(9) != 0, cursorQuery.getLong(10), cursorQuery.getLong(11), WorkTypeConverters.byteArrayToSetOfTriggers(cursorQuery.isNull(12) ? null : cursorQuery.getBlob(12)));
                        ArrayList<String> arrayList2 = map.get(cursorQuery.getString(0));
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList<>();
                        }
                        ArrayList<String> arrayList3 = arrayList2;
                        ArrayList<Data> arrayList4 = map2.get(cursorQuery.getString(0));
                        if (arrayList4 == null) {
                            arrayList4 = new ArrayList<>();
                        }
                        arrayList.add(new WorkSpec.WorkInfoPojo(string3, stateIntToState, dataFromByteArray, j10, j11, j12, constraints, i10, backoffPolicyIntToBackoffPolicy, j13, j14, i12, i11, j15, i13, arrayList3, arrayList4));
                    }
                    this.__db.setTransactionSuccessful();
                    if (iSpanMo30135v != null) {
                        iSpanMo30135v.mo30104a(SpanStatus.OK);
                    }
                    cursorQuery.close();
                    roomSQLiteQueryAcquire.release();
                    this.__db.endTransaction();
                    if (iSpanMo30135v != null) {
                        iSpanMo30135v.mo30122j();
                    }
                    return arrayList;
                } catch (Throwable th) {
                    cursorQuery.close();
                    roomSQLiteQueryAcquire.release();
                    throw th;
                }
            } catch (Exception e10) {
                if (iSpanMo30135v != null) {
                    iSpanMo30135v.mo30104a(SpanStatus.INTERNAL_ERROR);
                    iSpanMo30135v.mo30116g(e10);
                }
                throw e10;
            }
        } catch (Throwable th2) {
            this.__db.endTransaction();
            if (iSpanMo30135v != null) {
                iSpanMo30135v.mo30122j();
            }
            throw th2;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public List<WorkSpec.WorkInfoPojo> getWorkStatusPojoForTag(String str) {
        ISpan iSpanM32343q = Sentry.m32343q();
        ISpan iSpanMo30135v = iSpanM32343q != null ? iSpanM32343q.mo30135v("db", "androidx.work.impl.model.WorkSpecDao") : null;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT id, state, output, run_attempt_count, generation, required_network_type, requires_charging,requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN\n            (SELECT work_spec_id FROM worktag WHERE tag=?)", 1);
        if (str == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, str);
        }
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            try {
                Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, true, null);
                try {
                    HashMap<String, ArrayList<String>> map = new HashMap<>();
                    HashMap<String, ArrayList<Data>> map2 = new HashMap<>();
                    while (cursorQuery.moveToNext()) {
                        String string = cursorQuery.getString(0);
                        if (map.get(string) == null) {
                            map.put(string, new ArrayList<>());
                        }
                        String string2 = cursorQuery.getString(0);
                        if (map2.get(string2) == null) {
                            map2.put(string2, new ArrayList<>());
                        }
                    }
                    cursorQuery.moveToPosition(-1);
                    __fetchRelationshipWorkTagAsjavaLangString(map);
                    __fetchRelationshipWorkProgressAsandroidxWorkData(map2);
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        String string3 = cursorQuery.isNull(0) ? null : cursorQuery.getString(0);
                        WorkInfo.State stateIntToState = WorkTypeConverters.intToState(cursorQuery.getInt(1));
                        Data dataFromByteArray = Data.fromByteArray(cursorQuery.isNull(2) ? null : cursorQuery.getBlob(2));
                        int i10 = cursorQuery.getInt(3);
                        int i11 = cursorQuery.getInt(4);
                        long j10 = cursorQuery.getLong(13);
                        long j11 = cursorQuery.getLong(14);
                        long j12 = cursorQuery.getLong(15);
                        BackoffPolicy backoffPolicyIntToBackoffPolicy = WorkTypeConverters.intToBackoffPolicy(cursorQuery.getInt(16));
                        long j13 = cursorQuery.getLong(17);
                        long j14 = cursorQuery.getLong(18);
                        int i12 = cursorQuery.getInt(19);
                        long j15 = cursorQuery.getLong(20);
                        int i13 = cursorQuery.getInt(21);
                        Constraints constraints = new Constraints(WorkTypeConverters.intToNetworkType(cursorQuery.getInt(5)), cursorQuery.getInt(6) != 0, cursorQuery.getInt(7) != 0, cursorQuery.getInt(8) != 0, cursorQuery.getInt(9) != 0, cursorQuery.getLong(10), cursorQuery.getLong(11), WorkTypeConverters.byteArrayToSetOfTriggers(cursorQuery.isNull(12) ? null : cursorQuery.getBlob(12)));
                        ArrayList<String> arrayList2 = map.get(cursorQuery.getString(0));
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList<>();
                        }
                        ArrayList<String> arrayList3 = arrayList2;
                        ArrayList<Data> arrayList4 = map2.get(cursorQuery.getString(0));
                        if (arrayList4 == null) {
                            arrayList4 = new ArrayList<>();
                        }
                        arrayList.add(new WorkSpec.WorkInfoPojo(string3, stateIntToState, dataFromByteArray, j10, j11, j12, constraints, i10, backoffPolicyIntToBackoffPolicy, j13, j14, i12, i11, j15, i13, arrayList3, arrayList4));
                    }
                    this.__db.setTransactionSuccessful();
                    if (iSpanMo30135v != null) {
                        iSpanMo30135v.mo30104a(SpanStatus.OK);
                    }
                    cursorQuery.close();
                    roomSQLiteQueryAcquire.release();
                    this.__db.endTransaction();
                    if (iSpanMo30135v != null) {
                        iSpanMo30135v.mo30122j();
                    }
                    return arrayList;
                } catch (Throwable th) {
                    cursorQuery.close();
                    roomSQLiteQueryAcquire.release();
                    throw th;
                }
            } catch (Exception e10) {
                if (iSpanMo30135v != null) {
                    iSpanMo30135v.mo30104a(SpanStatus.INTERNAL_ERROR);
                    iSpanMo30135v.mo30116g(e10);
                }
                throw e10;
            }
        } catch (Throwable th2) {
            this.__db.endTransaction();
            if (iSpanMo30135v != null) {
                iSpanMo30135v.mo30122j();
            }
            throw th2;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public LiveData<List<WorkSpec.WorkInfoPojo>> getWorkStatusPojoLiveDataForIds(List<String> list) {
        StringBuilder sbNewStringBuilder = StringUtil.newStringBuilder();
        sbNewStringBuilder.append("SELECT id, state, output, run_attempt_count, generation, required_network_type, requires_charging,requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (");
        int size = list.size();
        StringUtil.appendPlaceholders(sbNewStringBuilder, size);
        sbNewStringBuilder.append(")");
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire(sbNewStringBuilder.toString(), size);
        int i10 = 1;
        for (String str : list) {
            if (str == null) {
                roomSQLiteQueryAcquire.bindNull(i10);
            } else {
                roomSQLiteQueryAcquire.bindString(i10, str);
            }
            i10++;
        }
        return this.__db.getInvalidationTracker().createLiveData(new String[]{"WorkTag", "WorkProgress", "workspec"}, true, new Callable<List<WorkSpec.WorkInfoPojo>>() { // from class: androidx.work.impl.model.WorkSpecDao_Impl.19
            public void finalize() {
                roomSQLiteQueryAcquire.release();
            }

            @Override // java.util.concurrent.Callable
            public List<WorkSpec.WorkInfoPojo> call() {
                ISpan iSpanM32343q = Sentry.m32343q();
                ISpan iSpanMo30135v = iSpanM32343q != null ? iSpanM32343q.mo30135v("db", "androidx.work.impl.model.WorkSpecDao") : null;
                WorkSpecDao_Impl.this.__db.beginTransaction();
                try {
                    try {
                        Cursor cursorQuery = DBUtil.query(WorkSpecDao_Impl.this.__db, roomSQLiteQueryAcquire, true, null);
                        try {
                            HashMap map = new HashMap();
                            HashMap map2 = new HashMap();
                            while (cursorQuery.moveToNext()) {
                                String string = cursorQuery.getString(0);
                                if (((ArrayList) map.get(string)) == null) {
                                    map.put(string, new ArrayList());
                                }
                                String string2 = cursorQuery.getString(0);
                                if (((ArrayList) map2.get(string2)) == null) {
                                    map2.put(string2, new ArrayList());
                                }
                            }
                            cursorQuery.moveToPosition(-1);
                            WorkSpecDao_Impl.this.__fetchRelationshipWorkTagAsjavaLangString(map);
                            WorkSpecDao_Impl.this.__fetchRelationshipWorkProgressAsandroidxWorkData(map2);
                            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                            while (cursorQuery.moveToNext()) {
                                String string3 = cursorQuery.isNull(0) ? null : cursorQuery.getString(0);
                                WorkInfo.State stateIntToState = WorkTypeConverters.intToState(cursorQuery.getInt(1));
                                Data dataFromByteArray = Data.fromByteArray(cursorQuery.isNull(2) ? null : cursorQuery.getBlob(2));
                                int i11 = cursorQuery.getInt(3);
                                int i12 = cursorQuery.getInt(4);
                                long j10 = cursorQuery.getLong(13);
                                long j11 = cursorQuery.getLong(14);
                                long j12 = cursorQuery.getLong(15);
                                BackoffPolicy backoffPolicyIntToBackoffPolicy = WorkTypeConverters.intToBackoffPolicy(cursorQuery.getInt(16));
                                long j13 = cursorQuery.getLong(17);
                                long j14 = cursorQuery.getLong(18);
                                int i13 = cursorQuery.getInt(19);
                                long j15 = cursorQuery.getLong(20);
                                int i14 = cursorQuery.getInt(21);
                                Constraints constraints = new Constraints(WorkTypeConverters.intToNetworkType(cursorQuery.getInt(5)), cursorQuery.getInt(6) != 0, cursorQuery.getInt(7) != 0, cursorQuery.getInt(8) != 0, cursorQuery.getInt(9) != 0, cursorQuery.getLong(10), cursorQuery.getLong(11), WorkTypeConverters.byteArrayToSetOfTriggers(cursorQuery.isNull(12) ? null : cursorQuery.getBlob(12)));
                                ArrayList arrayList2 = (ArrayList) map.get(cursorQuery.getString(0));
                                if (arrayList2 == null) {
                                    arrayList2 = new ArrayList();
                                }
                                ArrayList arrayList3 = arrayList2;
                                ArrayList arrayList4 = (ArrayList) map2.get(cursorQuery.getString(0));
                                if (arrayList4 == null) {
                                    arrayList4 = new ArrayList();
                                }
                                arrayList.add(new WorkSpec.WorkInfoPojo(string3, stateIntToState, dataFromByteArray, j10, j11, j12, constraints, i11, backoffPolicyIntToBackoffPolicy, j13, j14, i13, i12, j15, i14, arrayList3, arrayList4));
                            }
                            WorkSpecDao_Impl.this.__db.setTransactionSuccessful();
                            if (iSpanMo30135v != null) {
                                iSpanMo30135v.mo30104a(SpanStatus.OK);
                            }
                            cursorQuery.close();
                            WorkSpecDao_Impl.this.__db.endTransaction();
                            if (iSpanMo30135v != null) {
                                iSpanMo30135v.mo30122j();
                            }
                            return arrayList;
                        } catch (Throwable th) {
                            cursorQuery.close();
                            throw th;
                        }
                    } catch (Exception e10) {
                        if (iSpanMo30135v != null) {
                            iSpanMo30135v.mo30104a(SpanStatus.INTERNAL_ERROR);
                            iSpanMo30135v.mo30116g(e10);
                        }
                        throw e10;
                    }
                } catch (Throwable th2) {
                    WorkSpecDao_Impl.this.__db.endTransaction();
                    if (iSpanMo30135v != null) {
                        iSpanMo30135v.mo30122j();
                    }
                    throw th2;
                }
            }
        });
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public LiveData<List<WorkSpec.WorkInfoPojo>> getWorkStatusPojoLiveDataForName(String str) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT id, state, output, run_attempt_count, generation, required_network_type, requires_charging,requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (str == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, str);
        }
        return this.__db.getInvalidationTracker().createLiveData(new String[]{"WorkTag", "WorkProgress", "workspec", "workname"}, true, new Callable<List<WorkSpec.WorkInfoPojo>>() { // from class: androidx.work.impl.model.WorkSpecDao_Impl.23
            public void finalize() {
                roomSQLiteQueryAcquire.release();
            }

            @Override // java.util.concurrent.Callable
            public List<WorkSpec.WorkInfoPojo> call() {
                ISpan iSpanM32343q = Sentry.m32343q();
                ISpan iSpanMo30135v = iSpanM32343q != null ? iSpanM32343q.mo30135v("db", "androidx.work.impl.model.WorkSpecDao") : null;
                WorkSpecDao_Impl.this.__db.beginTransaction();
                try {
                    try {
                        Cursor cursorQuery = DBUtil.query(WorkSpecDao_Impl.this.__db, roomSQLiteQueryAcquire, true, null);
                        try {
                            HashMap map = new HashMap();
                            HashMap map2 = new HashMap();
                            while (cursorQuery.moveToNext()) {
                                String string = cursorQuery.getString(0);
                                if (((ArrayList) map.get(string)) == null) {
                                    map.put(string, new ArrayList());
                                }
                                String string2 = cursorQuery.getString(0);
                                if (((ArrayList) map2.get(string2)) == null) {
                                    map2.put(string2, new ArrayList());
                                }
                            }
                            cursorQuery.moveToPosition(-1);
                            WorkSpecDao_Impl.this.__fetchRelationshipWorkTagAsjavaLangString(map);
                            WorkSpecDao_Impl.this.__fetchRelationshipWorkProgressAsandroidxWorkData(map2);
                            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                            while (cursorQuery.moveToNext()) {
                                String string3 = cursorQuery.isNull(0) ? null : cursorQuery.getString(0);
                                WorkInfo.State stateIntToState = WorkTypeConverters.intToState(cursorQuery.getInt(1));
                                Data dataFromByteArray = Data.fromByteArray(cursorQuery.isNull(2) ? null : cursorQuery.getBlob(2));
                                int i10 = cursorQuery.getInt(3);
                                int i11 = cursorQuery.getInt(4);
                                long j10 = cursorQuery.getLong(13);
                                long j11 = cursorQuery.getLong(14);
                                long j12 = cursorQuery.getLong(15);
                                BackoffPolicy backoffPolicyIntToBackoffPolicy = WorkTypeConverters.intToBackoffPolicy(cursorQuery.getInt(16));
                                long j13 = cursorQuery.getLong(17);
                                long j14 = cursorQuery.getLong(18);
                                int i12 = cursorQuery.getInt(19);
                                long j15 = cursorQuery.getLong(20);
                                int i13 = cursorQuery.getInt(21);
                                Constraints constraints = new Constraints(WorkTypeConverters.intToNetworkType(cursorQuery.getInt(5)), cursorQuery.getInt(6) != 0, cursorQuery.getInt(7) != 0, cursorQuery.getInt(8) != 0, cursorQuery.getInt(9) != 0, cursorQuery.getLong(10), cursorQuery.getLong(11), WorkTypeConverters.byteArrayToSetOfTriggers(cursorQuery.isNull(12) ? null : cursorQuery.getBlob(12)));
                                ArrayList arrayList2 = (ArrayList) map.get(cursorQuery.getString(0));
                                if (arrayList2 == null) {
                                    arrayList2 = new ArrayList();
                                }
                                ArrayList arrayList3 = arrayList2;
                                ArrayList arrayList4 = (ArrayList) map2.get(cursorQuery.getString(0));
                                if (arrayList4 == null) {
                                    arrayList4 = new ArrayList();
                                }
                                arrayList.add(new WorkSpec.WorkInfoPojo(string3, stateIntToState, dataFromByteArray, j10, j11, j12, constraints, i10, backoffPolicyIntToBackoffPolicy, j13, j14, i12, i11, j15, i13, arrayList3, arrayList4));
                            }
                            WorkSpecDao_Impl.this.__db.setTransactionSuccessful();
                            if (iSpanMo30135v != null) {
                                iSpanMo30135v.mo30104a(SpanStatus.OK);
                            }
                            cursorQuery.close();
                            WorkSpecDao_Impl.this.__db.endTransaction();
                            if (iSpanMo30135v != null) {
                                iSpanMo30135v.mo30122j();
                            }
                            return arrayList;
                        } catch (Throwable th) {
                            cursorQuery.close();
                            throw th;
                        }
                    } catch (Exception e10) {
                        if (iSpanMo30135v != null) {
                            iSpanMo30135v.mo30104a(SpanStatus.INTERNAL_ERROR);
                            iSpanMo30135v.mo30116g(e10);
                        }
                        throw e10;
                    }
                } catch (Throwable th2) {
                    WorkSpecDao_Impl.this.__db.endTransaction();
                    if (iSpanMo30135v != null) {
                        iSpanMo30135v.mo30122j();
                    }
                    throw th2;
                }
            }
        });
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public LiveData<List<WorkSpec.WorkInfoPojo>> getWorkStatusPojoLiveDataForTag(String str) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT id, state, output, run_attempt_count, generation, required_network_type, requires_charging,requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN\n            (SELECT work_spec_id FROM worktag WHERE tag=?)", 1);
        if (str == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, str);
        }
        return this.__db.getInvalidationTracker().createLiveData(new String[]{"WorkTag", "WorkProgress", "workspec", "worktag"}, true, new Callable<List<WorkSpec.WorkInfoPojo>>() { // from class: androidx.work.impl.model.WorkSpecDao_Impl.22
            public void finalize() {
                roomSQLiteQueryAcquire.release();
            }

            @Override // java.util.concurrent.Callable
            public List<WorkSpec.WorkInfoPojo> call() {
                ISpan iSpanM32343q = Sentry.m32343q();
                ISpan iSpanMo30135v = iSpanM32343q != null ? iSpanM32343q.mo30135v("db", "androidx.work.impl.model.WorkSpecDao") : null;
                WorkSpecDao_Impl.this.__db.beginTransaction();
                try {
                    try {
                        Cursor cursorQuery = DBUtil.query(WorkSpecDao_Impl.this.__db, roomSQLiteQueryAcquire, true, null);
                        try {
                            HashMap map = new HashMap();
                            HashMap map2 = new HashMap();
                            while (cursorQuery.moveToNext()) {
                                String string = cursorQuery.getString(0);
                                if (((ArrayList) map.get(string)) == null) {
                                    map.put(string, new ArrayList());
                                }
                                String string2 = cursorQuery.getString(0);
                                if (((ArrayList) map2.get(string2)) == null) {
                                    map2.put(string2, new ArrayList());
                                }
                            }
                            cursorQuery.moveToPosition(-1);
                            WorkSpecDao_Impl.this.__fetchRelationshipWorkTagAsjavaLangString(map);
                            WorkSpecDao_Impl.this.__fetchRelationshipWorkProgressAsandroidxWorkData(map2);
                            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                            while (cursorQuery.moveToNext()) {
                                String string3 = cursorQuery.isNull(0) ? null : cursorQuery.getString(0);
                                WorkInfo.State stateIntToState = WorkTypeConverters.intToState(cursorQuery.getInt(1));
                                Data dataFromByteArray = Data.fromByteArray(cursorQuery.isNull(2) ? null : cursorQuery.getBlob(2));
                                int i10 = cursorQuery.getInt(3);
                                int i11 = cursorQuery.getInt(4);
                                long j10 = cursorQuery.getLong(13);
                                long j11 = cursorQuery.getLong(14);
                                long j12 = cursorQuery.getLong(15);
                                BackoffPolicy backoffPolicyIntToBackoffPolicy = WorkTypeConverters.intToBackoffPolicy(cursorQuery.getInt(16));
                                long j13 = cursorQuery.getLong(17);
                                long j14 = cursorQuery.getLong(18);
                                int i12 = cursorQuery.getInt(19);
                                long j15 = cursorQuery.getLong(20);
                                int i13 = cursorQuery.getInt(21);
                                Constraints constraints = new Constraints(WorkTypeConverters.intToNetworkType(cursorQuery.getInt(5)), cursorQuery.getInt(6) != 0, cursorQuery.getInt(7) != 0, cursorQuery.getInt(8) != 0, cursorQuery.getInt(9) != 0, cursorQuery.getLong(10), cursorQuery.getLong(11), WorkTypeConverters.byteArrayToSetOfTriggers(cursorQuery.isNull(12) ? null : cursorQuery.getBlob(12)));
                                ArrayList arrayList2 = (ArrayList) map.get(cursorQuery.getString(0));
                                if (arrayList2 == null) {
                                    arrayList2 = new ArrayList();
                                }
                                ArrayList arrayList3 = arrayList2;
                                ArrayList arrayList4 = (ArrayList) map2.get(cursorQuery.getString(0));
                                if (arrayList4 == null) {
                                    arrayList4 = new ArrayList();
                                }
                                arrayList.add(new WorkSpec.WorkInfoPojo(string3, stateIntToState, dataFromByteArray, j10, j11, j12, constraints, i10, backoffPolicyIntToBackoffPolicy, j13, j14, i12, i11, j15, i13, arrayList3, arrayList4));
                            }
                            WorkSpecDao_Impl.this.__db.setTransactionSuccessful();
                            if (iSpanMo30135v != null) {
                                iSpanMo30135v.mo30104a(SpanStatus.OK);
                            }
                            cursorQuery.close();
                            WorkSpecDao_Impl.this.__db.endTransaction();
                            if (iSpanMo30135v != null) {
                                iSpanMo30135v.mo30122j();
                            }
                            return arrayList;
                        } catch (Throwable th) {
                            cursorQuery.close();
                            throw th;
                        }
                    } catch (Exception e10) {
                        if (iSpanMo30135v != null) {
                            iSpanMo30135v.mo30104a(SpanStatus.INTERNAL_ERROR);
                            iSpanMo30135v.mo30116g(e10);
                        }
                        throw e10;
                    }
                } catch (Throwable th2) {
                    WorkSpecDao_Impl.this.__db.endTransaction();
                    if (iSpanMo30135v != null) {
                        iSpanMo30135v.mo30122j();
                    }
                    throw th2;
                }
            }
        });
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public boolean hasUnfinishedWork() {
        ISpan iSpanM32343q = Sentry.m32343q();
        ISpan iSpanMo30135v = iSpanM32343q != null ? iSpanM32343q.mo30135v("db", "androidx.work.impl.model.WorkSpecDao") : null;
        boolean z9 = false;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            try {
                if (cursorQuery.moveToFirst() && cursorQuery.getInt(0) != 0) {
                    z9 = true;
                }
                cursorQuery.close();
                if (iSpanMo30135v != null) {
                    iSpanMo30135v.mo30118h(SpanStatus.OK);
                }
                roomSQLiteQueryAcquire.release();
                return z9;
            } catch (Exception e10) {
                if (iSpanMo30135v != null) {
                    iSpanMo30135v.mo30104a(SpanStatus.INTERNAL_ERROR);
                    iSpanMo30135v.mo30116g(e10);
                }
                throw e10;
            }
        } catch (Throwable th) {
            cursorQuery.close();
            if (iSpanMo30135v != null) {
                iSpanMo30135v.mo30122j();
            }
            roomSQLiteQueryAcquire.release();
            throw th;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public void incrementGeneration(String str) {
        ISpan iSpanM32343q = Sentry.m32343q();
        ISpan iSpanMo30135v = iSpanM32343q != null ? iSpanM32343q.mo30135v("db", "androidx.work.impl.model.WorkSpecDao") : null;
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfIncrementGeneration.acquire();
        if (str == null) {
            supportSQLiteStatementAcquire.bindNull(1);
        } else {
            supportSQLiteStatementAcquire.bindString(1, str);
        }
        this.__db.beginTransaction();
        try {
            try {
                supportSQLiteStatementAcquire.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
                if (iSpanMo30135v != null) {
                    iSpanMo30135v.mo30104a(SpanStatus.OK);
                }
                this.__db.endTransaction();
                if (iSpanMo30135v != null) {
                    iSpanMo30135v.mo30122j();
                }
                this.__preparedStmtOfIncrementGeneration.release(supportSQLiteStatementAcquire);
            } catch (Exception e10) {
                if (iSpanMo30135v != null) {
                    iSpanMo30135v.mo30104a(SpanStatus.INTERNAL_ERROR);
                    iSpanMo30135v.mo30116g(e10);
                }
                throw e10;
            }
        } catch (Throwable th) {
            this.__db.endTransaction();
            if (iSpanMo30135v != null) {
                iSpanMo30135v.mo30122j();
            }
            this.__preparedStmtOfIncrementGeneration.release(supportSQLiteStatementAcquire);
            throw th;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public void incrementPeriodCount(String str) {
        ISpan iSpanM32343q = Sentry.m32343q();
        ISpan iSpanMo30135v = iSpanM32343q != null ? iSpanM32343q.mo30135v("db", "androidx.work.impl.model.WorkSpecDao") : null;
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfIncrementPeriodCount.acquire();
        if (str == null) {
            supportSQLiteStatementAcquire.bindNull(1);
        } else {
            supportSQLiteStatementAcquire.bindString(1, str);
        }
        this.__db.beginTransaction();
        try {
            try {
                supportSQLiteStatementAcquire.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
                if (iSpanMo30135v != null) {
                    iSpanMo30135v.mo30104a(SpanStatus.OK);
                }
                this.__db.endTransaction();
                if (iSpanMo30135v != null) {
                    iSpanMo30135v.mo30122j();
                }
                this.__preparedStmtOfIncrementPeriodCount.release(supportSQLiteStatementAcquire);
            } catch (Exception e10) {
                if (iSpanMo30135v != null) {
                    iSpanMo30135v.mo30104a(SpanStatus.INTERNAL_ERROR);
                    iSpanMo30135v.mo30116g(e10);
                }
                throw e10;
            }
        } catch (Throwable th) {
            this.__db.endTransaction();
            if (iSpanMo30135v != null) {
                iSpanMo30135v.mo30122j();
            }
            this.__preparedStmtOfIncrementPeriodCount.release(supportSQLiteStatementAcquire);
            throw th;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public int incrementWorkSpecRunAttemptCount(String str) {
        ISpan iSpanM32343q = Sentry.m32343q();
        ISpan iSpanMo30135v = iSpanM32343q != null ? iSpanM32343q.mo30135v("db", "androidx.work.impl.model.WorkSpecDao") : null;
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfIncrementWorkSpecRunAttemptCount.acquire();
        if (str == null) {
            supportSQLiteStatementAcquire.bindNull(1);
        } else {
            supportSQLiteStatementAcquire.bindString(1, str);
        }
        this.__db.beginTransaction();
        try {
            try {
                int iExecuteUpdateDelete = supportSQLiteStatementAcquire.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
                if (iSpanMo30135v != null) {
                    iSpanMo30135v.mo30104a(SpanStatus.OK);
                }
                this.__db.endTransaction();
                if (iSpanMo30135v != null) {
                    iSpanMo30135v.mo30122j();
                }
                this.__preparedStmtOfIncrementWorkSpecRunAttemptCount.release(supportSQLiteStatementAcquire);
                return iExecuteUpdateDelete;
            } catch (Exception e10) {
                if (iSpanMo30135v != null) {
                    iSpanMo30135v.mo30104a(SpanStatus.INTERNAL_ERROR);
                    iSpanMo30135v.mo30116g(e10);
                }
                throw e10;
            }
        } catch (Throwable th) {
            this.__db.endTransaction();
            if (iSpanMo30135v != null) {
                iSpanMo30135v.mo30122j();
            }
            this.__preparedStmtOfIncrementWorkSpecRunAttemptCount.release(supportSQLiteStatementAcquire);
            throw th;
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x002c */
    @Override // androidx.work.impl.model.WorkSpecDao
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void insertWorkSpec(androidx.work.impl.model.WorkSpec r4) {
        /*
            r3 = this;
            io.sentry.a0 r0 = io.sentry.Sentry.m32343q()
            if (r0 == 0) goto Lf
            java.lang.String r1 = "db"
            java.lang.String r2 = "androidx.work.impl.model.WorkSpecDao"
            io.sentry.a0 r0 = r0.mo30135v(r1, r2)
            goto L10
        Lf:
            r0 = 0
        L10:
            androidx.room.RoomDatabase r1 = r3.__db
            r1.assertNotSuspendingTransaction()
            androidx.room.RoomDatabase r1 = r3.__db
            r1.beginTransaction()
            androidx.room.EntityInsertionAdapter<androidx.work.impl.model.WorkSpec> r1 = r3.__insertionAdapterOfWorkSpec     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
            r1.insert(r4)     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
            androidx.room.RoomDatabase r4 = r3.__db     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
            r4.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
            if (r0 == 0) goto L30
            io.sentry.P2 r4 = io.sentry.SpanStatus.OK     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
            r0.mo30104a(r4)     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
            goto L30
        L2c:
            r4 = move-exception
            goto L46
        L2e:
            r4 = move-exception
            goto L3b
        L30:
            androidx.room.RoomDatabase r4 = r3.__db
            r4.endTransaction()
            if (r0 == 0) goto L3a
            r0.mo30122j()
        L3a:
            return
        L3b:
            if (r0 == 0) goto L45
            io.sentry.P2 r1 = io.sentry.SpanStatus.INTERNAL_ERROR     // Catch: java.lang.Throwable -> L2c
            r0.mo30104a(r1)     // Catch: java.lang.Throwable -> L2c
            r0.mo30116g(r4)     // Catch: java.lang.Throwable -> L2c
        L45:
            throw r4     // Catch: java.lang.Throwable -> L2c
        L46:
            androidx.room.RoomDatabase r1 = r3.__db
            r1.endTransaction()
            if (r0 == 0) goto L50
            r0.mo30122j()
        L50:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.model.WorkSpecDao_Impl.insertWorkSpec(androidx.work.impl.model.WorkSpec):void");
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public int markWorkSpecScheduled(String str, long j10) {
        ISpan iSpanM32343q = Sentry.m32343q();
        ISpan iSpanMo30135v = iSpanM32343q != null ? iSpanM32343q.mo30135v("db", "androidx.work.impl.model.WorkSpecDao") : null;
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfMarkWorkSpecScheduled.acquire();
        supportSQLiteStatementAcquire.bindLong(1, j10);
        if (str == null) {
            supportSQLiteStatementAcquire.bindNull(2);
        } else {
            supportSQLiteStatementAcquire.bindString(2, str);
        }
        this.__db.beginTransaction();
        try {
            try {
                int iExecuteUpdateDelete = supportSQLiteStatementAcquire.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
                if (iSpanMo30135v != null) {
                    iSpanMo30135v.mo30104a(SpanStatus.OK);
                }
                this.__db.endTransaction();
                if (iSpanMo30135v != null) {
                    iSpanMo30135v.mo30122j();
                }
                this.__preparedStmtOfMarkWorkSpecScheduled.release(supportSQLiteStatementAcquire);
                return iExecuteUpdateDelete;
            } catch (Exception e10) {
                if (iSpanMo30135v != null) {
                    iSpanMo30135v.mo30104a(SpanStatus.INTERNAL_ERROR);
                    iSpanMo30135v.mo30116g(e10);
                }
                throw e10;
            }
        } catch (Throwable th) {
            this.__db.endTransaction();
            if (iSpanMo30135v != null) {
                iSpanMo30135v.mo30122j();
            }
            this.__preparedStmtOfMarkWorkSpecScheduled.release(supportSQLiteStatementAcquire);
            throw th;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public void pruneFinishedWorkWithZeroDependentsIgnoringKeepForAtLeast() {
        ISpan iSpanM32343q = Sentry.m32343q();
        ISpan iSpanMo30135v = iSpanM32343q != null ? iSpanM32343q.mo30135v("db", "androidx.work.impl.model.WorkSpecDao") : null;
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.f13643xd91a9514.acquire();
        this.__db.beginTransaction();
        try {
            try {
                supportSQLiteStatementAcquire.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
                if (iSpanMo30135v != null) {
                    iSpanMo30135v.mo30104a(SpanStatus.OK);
                }
                this.__db.endTransaction();
                if (iSpanMo30135v != null) {
                    iSpanMo30135v.mo30122j();
                }
                this.f13643xd91a9514.release(supportSQLiteStatementAcquire);
            } catch (Exception e10) {
                if (iSpanMo30135v != null) {
                    iSpanMo30135v.mo30104a(SpanStatus.INTERNAL_ERROR);
                    iSpanMo30135v.mo30116g(e10);
                }
                throw e10;
            }
        } catch (Throwable th) {
            this.__db.endTransaction();
            if (iSpanMo30135v != null) {
                iSpanMo30135v.mo30122j();
            }
            this.f13643xd91a9514.release(supportSQLiteStatementAcquire);
            throw th;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public int resetScheduledState() {
        ISpan iSpanM32343q = Sentry.m32343q();
        ISpan iSpanMo30135v = iSpanM32343q != null ? iSpanM32343q.mo30135v("db", "androidx.work.impl.model.WorkSpecDao") : null;
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfResetScheduledState.acquire();
        this.__db.beginTransaction();
        try {
            try {
                int iExecuteUpdateDelete = supportSQLiteStatementAcquire.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
                if (iSpanMo30135v != null) {
                    iSpanMo30135v.mo30104a(SpanStatus.OK);
                }
                this.__db.endTransaction();
                if (iSpanMo30135v != null) {
                    iSpanMo30135v.mo30122j();
                }
                this.__preparedStmtOfResetScheduledState.release(supportSQLiteStatementAcquire);
                return iExecuteUpdateDelete;
            } catch (Exception e10) {
                if (iSpanMo30135v != null) {
                    iSpanMo30135v.mo30104a(SpanStatus.INTERNAL_ERROR);
                    iSpanMo30135v.mo30116g(e10);
                }
                throw e10;
            }
        } catch (Throwable th) {
            this.__db.endTransaction();
            if (iSpanMo30135v != null) {
                iSpanMo30135v.mo30122j();
            }
            this.__preparedStmtOfResetScheduledState.release(supportSQLiteStatementAcquire);
            throw th;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public void resetWorkSpecNextScheduleTimeOverride(String str, int i10) {
        ISpan iSpanM32343q = Sentry.m32343q();
        ISpan iSpanMo30135v = iSpanM32343q != null ? iSpanM32343q.mo30135v("db", "androidx.work.impl.model.WorkSpecDao") : null;
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfResetWorkSpecNextScheduleTimeOverride.acquire();
        if (str == null) {
            supportSQLiteStatementAcquire.bindNull(1);
        } else {
            supportSQLiteStatementAcquire.bindString(1, str);
        }
        supportSQLiteStatementAcquire.bindLong(2, i10);
        this.__db.beginTransaction();
        try {
            try {
                supportSQLiteStatementAcquire.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
                if (iSpanMo30135v != null) {
                    iSpanMo30135v.mo30104a(SpanStatus.OK);
                }
                this.__db.endTransaction();
                if (iSpanMo30135v != null) {
                    iSpanMo30135v.mo30122j();
                }
                this.__preparedStmtOfResetWorkSpecNextScheduleTimeOverride.release(supportSQLiteStatementAcquire);
            } catch (Exception e10) {
                if (iSpanMo30135v != null) {
                    iSpanMo30135v.mo30104a(SpanStatus.INTERNAL_ERROR);
                    iSpanMo30135v.mo30116g(e10);
                }
                throw e10;
            }
        } catch (Throwable th) {
            this.__db.endTransaction();
            if (iSpanMo30135v != null) {
                iSpanMo30135v.mo30122j();
            }
            this.__preparedStmtOfResetWorkSpecNextScheduleTimeOverride.release(supportSQLiteStatementAcquire);
            throw th;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public int resetWorkSpecRunAttemptCount(String str) {
        ISpan iSpanM32343q = Sentry.m32343q();
        ISpan iSpanMo30135v = iSpanM32343q != null ? iSpanM32343q.mo30135v("db", "androidx.work.impl.model.WorkSpecDao") : null;
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfResetWorkSpecRunAttemptCount.acquire();
        if (str == null) {
            supportSQLiteStatementAcquire.bindNull(1);
        } else {
            supportSQLiteStatementAcquire.bindString(1, str);
        }
        this.__db.beginTransaction();
        try {
            try {
                int iExecuteUpdateDelete = supportSQLiteStatementAcquire.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
                if (iSpanMo30135v != null) {
                    iSpanMo30135v.mo30104a(SpanStatus.OK);
                }
                this.__db.endTransaction();
                if (iSpanMo30135v != null) {
                    iSpanMo30135v.mo30122j();
                }
                this.__preparedStmtOfResetWorkSpecRunAttemptCount.release(supportSQLiteStatementAcquire);
                return iExecuteUpdateDelete;
            } catch (Exception e10) {
                if (iSpanMo30135v != null) {
                    iSpanMo30135v.mo30104a(SpanStatus.INTERNAL_ERROR);
                    iSpanMo30135v.mo30116g(e10);
                }
                throw e10;
            }
        } catch (Throwable th) {
            this.__db.endTransaction();
            if (iSpanMo30135v != null) {
                iSpanMo30135v.mo30122j();
            }
            this.__preparedStmtOfResetWorkSpecRunAttemptCount.release(supportSQLiteStatementAcquire);
            throw th;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public int setCancelledState(String str) {
        ISpan iSpanM32343q = Sentry.m32343q();
        ISpan iSpanMo30135v = iSpanM32343q != null ? iSpanM32343q.mo30135v("db", "androidx.work.impl.model.WorkSpecDao") : null;
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfSetCancelledState.acquire();
        if (str == null) {
            supportSQLiteStatementAcquire.bindNull(1);
        } else {
            supportSQLiteStatementAcquire.bindString(1, str);
        }
        this.__db.beginTransaction();
        try {
            try {
                int iExecuteUpdateDelete = supportSQLiteStatementAcquire.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
                if (iSpanMo30135v != null) {
                    iSpanMo30135v.mo30104a(SpanStatus.OK);
                }
                this.__db.endTransaction();
                if (iSpanMo30135v != null) {
                    iSpanMo30135v.mo30122j();
                }
                this.__preparedStmtOfSetCancelledState.release(supportSQLiteStatementAcquire);
                return iExecuteUpdateDelete;
            } catch (Exception e10) {
                if (iSpanMo30135v != null) {
                    iSpanMo30135v.mo30104a(SpanStatus.INTERNAL_ERROR);
                    iSpanMo30135v.mo30116g(e10);
                }
                throw e10;
            }
        } catch (Throwable th) {
            this.__db.endTransaction();
            if (iSpanMo30135v != null) {
                iSpanMo30135v.mo30122j();
            }
            this.__preparedStmtOfSetCancelledState.release(supportSQLiteStatementAcquire);
            throw th;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public void setLastEnqueueTime(String str, long j10) {
        ISpan iSpanM32343q = Sentry.m32343q();
        ISpan iSpanMo30135v = iSpanM32343q != null ? iSpanM32343q.mo30135v("db", "androidx.work.impl.model.WorkSpecDao") : null;
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfSetLastEnqueueTime.acquire();
        supportSQLiteStatementAcquire.bindLong(1, j10);
        if (str == null) {
            supportSQLiteStatementAcquire.bindNull(2);
        } else {
            supportSQLiteStatementAcquire.bindString(2, str);
        }
        this.__db.beginTransaction();
        try {
            try {
                supportSQLiteStatementAcquire.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
                if (iSpanMo30135v != null) {
                    iSpanMo30135v.mo30104a(SpanStatus.OK);
                }
                this.__db.endTransaction();
                if (iSpanMo30135v != null) {
                    iSpanMo30135v.mo30122j();
                }
                this.__preparedStmtOfSetLastEnqueueTime.release(supportSQLiteStatementAcquire);
            } catch (Exception e10) {
                if (iSpanMo30135v != null) {
                    iSpanMo30135v.mo30104a(SpanStatus.INTERNAL_ERROR);
                    iSpanMo30135v.mo30116g(e10);
                }
                throw e10;
            }
        } catch (Throwable th) {
            this.__db.endTransaction();
            if (iSpanMo30135v != null) {
                iSpanMo30135v.mo30122j();
            }
            this.__preparedStmtOfSetLastEnqueueTime.release(supportSQLiteStatementAcquire);
            throw th;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public void setNextScheduleTimeOverride(String str, long j10) {
        ISpan iSpanM32343q = Sentry.m32343q();
        ISpan iSpanMo30135v = iSpanM32343q != null ? iSpanM32343q.mo30135v("db", "androidx.work.impl.model.WorkSpecDao") : null;
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfSetNextScheduleTimeOverride.acquire();
        supportSQLiteStatementAcquire.bindLong(1, j10);
        if (str == null) {
            supportSQLiteStatementAcquire.bindNull(2);
        } else {
            supportSQLiteStatementAcquire.bindString(2, str);
        }
        this.__db.beginTransaction();
        try {
            try {
                supportSQLiteStatementAcquire.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
                if (iSpanMo30135v != null) {
                    iSpanMo30135v.mo30104a(SpanStatus.OK);
                }
                this.__db.endTransaction();
                if (iSpanMo30135v != null) {
                    iSpanMo30135v.mo30122j();
                }
                this.__preparedStmtOfSetNextScheduleTimeOverride.release(supportSQLiteStatementAcquire);
            } catch (Exception e10) {
                if (iSpanMo30135v != null) {
                    iSpanMo30135v.mo30104a(SpanStatus.INTERNAL_ERROR);
                    iSpanMo30135v.mo30116g(e10);
                }
                throw e10;
            }
        } catch (Throwable th) {
            this.__db.endTransaction();
            if (iSpanMo30135v != null) {
                iSpanMo30135v.mo30122j();
            }
            this.__preparedStmtOfSetNextScheduleTimeOverride.release(supportSQLiteStatementAcquire);
            throw th;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public void setOutput(String str, Data data) throws Throwable {
        ISpan iSpanM32343q = Sentry.m32343q();
        ISpan iSpanMo30135v = iSpanM32343q != null ? iSpanM32343q.mo30135v("db", "androidx.work.impl.model.WorkSpecDao") : null;
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfSetOutput.acquire();
        byte[] byteArrayInternal = Data.toByteArrayInternal(data);
        if (byteArrayInternal == null) {
            supportSQLiteStatementAcquire.bindNull(1);
        } else {
            supportSQLiteStatementAcquire.bindBlob(1, byteArrayInternal);
        }
        if (str == null) {
            supportSQLiteStatementAcquire.bindNull(2);
        } else {
            supportSQLiteStatementAcquire.bindString(2, str);
        }
        this.__db.beginTransaction();
        try {
            try {
                supportSQLiteStatementAcquire.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
                if (iSpanMo30135v != null) {
                    iSpanMo30135v.mo30104a(SpanStatus.OK);
                }
                this.__db.endTransaction();
                if (iSpanMo30135v != null) {
                    iSpanMo30135v.mo30122j();
                }
                this.__preparedStmtOfSetOutput.release(supportSQLiteStatementAcquire);
            } catch (Exception e10) {
                if (iSpanMo30135v != null) {
                    iSpanMo30135v.mo30104a(SpanStatus.INTERNAL_ERROR);
                    iSpanMo30135v.mo30116g(e10);
                }
                throw e10;
            }
        } catch (Throwable th) {
            this.__db.endTransaction();
            if (iSpanMo30135v != null) {
                iSpanMo30135v.mo30122j();
            }
            this.__preparedStmtOfSetOutput.release(supportSQLiteStatementAcquire);
            throw th;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public int setState(WorkInfo.State state, String str) {
        ISpan iSpanM32343q = Sentry.m32343q();
        ISpan iSpanMo30135v = iSpanM32343q != null ? iSpanM32343q.mo30135v("db", "androidx.work.impl.model.WorkSpecDao") : null;
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfSetState.acquire();
        supportSQLiteStatementAcquire.bindLong(1, WorkTypeConverters.stateToInt(state));
        if (str == null) {
            supportSQLiteStatementAcquire.bindNull(2);
        } else {
            supportSQLiteStatementAcquire.bindString(2, str);
        }
        this.__db.beginTransaction();
        try {
            try {
                int iExecuteUpdateDelete = supportSQLiteStatementAcquire.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
                if (iSpanMo30135v != null) {
                    iSpanMo30135v.mo30104a(SpanStatus.OK);
                }
                this.__db.endTransaction();
                if (iSpanMo30135v != null) {
                    iSpanMo30135v.mo30122j();
                }
                this.__preparedStmtOfSetState.release(supportSQLiteStatementAcquire);
                return iExecuteUpdateDelete;
            } catch (Exception e10) {
                if (iSpanMo30135v != null) {
                    iSpanMo30135v.mo30104a(SpanStatus.INTERNAL_ERROR);
                    iSpanMo30135v.mo30116g(e10);
                }
                throw e10;
            }
        } catch (Throwable th) {
            this.__db.endTransaction();
            if (iSpanMo30135v != null) {
                iSpanMo30135v.mo30122j();
            }
            this.__preparedStmtOfSetState.release(supportSQLiteStatementAcquire);
            throw th;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public void setStopReason(String str, int i10) {
        ISpan iSpanM32343q = Sentry.m32343q();
        ISpan iSpanMo30135v = iSpanM32343q != null ? iSpanM32343q.mo30135v("db", "androidx.work.impl.model.WorkSpecDao") : null;
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfSetStopReason.acquire();
        supportSQLiteStatementAcquire.bindLong(1, i10);
        if (str == null) {
            supportSQLiteStatementAcquire.bindNull(2);
        } else {
            supportSQLiteStatementAcquire.bindString(2, str);
        }
        this.__db.beginTransaction();
        try {
            try {
                supportSQLiteStatementAcquire.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
                if (iSpanMo30135v != null) {
                    iSpanMo30135v.mo30104a(SpanStatus.OK);
                }
                this.__db.endTransaction();
                if (iSpanMo30135v != null) {
                    iSpanMo30135v.mo30122j();
                }
                this.__preparedStmtOfSetStopReason.release(supportSQLiteStatementAcquire);
            } catch (Exception e10) {
                if (iSpanMo30135v != null) {
                    iSpanMo30135v.mo30104a(SpanStatus.INTERNAL_ERROR);
                    iSpanMo30135v.mo30116g(e10);
                }
                throw e10;
            }
        } catch (Throwable th) {
            this.__db.endTransaction();
            if (iSpanMo30135v != null) {
                iSpanMo30135v.mo30122j();
            }
            this.__preparedStmtOfSetStopReason.release(supportSQLiteStatementAcquire);
            throw th;
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x002c */
    @Override // androidx.work.impl.model.WorkSpecDao
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void updateWorkSpec(androidx.work.impl.model.WorkSpec r4) {
        /*
            r3 = this;
            io.sentry.a0 r0 = io.sentry.Sentry.m32343q()
            if (r0 == 0) goto Lf
            java.lang.String r1 = "db"
            java.lang.String r2 = "androidx.work.impl.model.WorkSpecDao"
            io.sentry.a0 r0 = r0.mo30135v(r1, r2)
            goto L10
        Lf:
            r0 = 0
        L10:
            androidx.room.RoomDatabase r1 = r3.__db
            r1.assertNotSuspendingTransaction()
            androidx.room.RoomDatabase r1 = r3.__db
            r1.beginTransaction()
            androidx.room.EntityDeletionOrUpdateAdapter<androidx.work.impl.model.WorkSpec> r1 = r3.__updateAdapterOfWorkSpec     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
            r1.handle(r4)     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
            androidx.room.RoomDatabase r4 = r3.__db     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
            r4.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
            if (r0 == 0) goto L30
            io.sentry.P2 r4 = io.sentry.SpanStatus.OK     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
            r0.mo30104a(r4)     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
            goto L30
        L2c:
            r4 = move-exception
            goto L46
        L2e:
            r4 = move-exception
            goto L3b
        L30:
            androidx.room.RoomDatabase r4 = r3.__db
            r4.endTransaction()
            if (r0 == 0) goto L3a
            r0.mo30122j()
        L3a:
            return
        L3b:
            if (r0 == 0) goto L45
            io.sentry.P2 r1 = io.sentry.SpanStatus.INTERNAL_ERROR     // Catch: java.lang.Throwable -> L2c
            r0.mo30104a(r1)     // Catch: java.lang.Throwable -> L2c
            r0.mo30116g(r4)     // Catch: java.lang.Throwable -> L2c
        L45:
            throw r4     // Catch: java.lang.Throwable -> L2c
        L46:
            androidx.room.RoomDatabase r1 = r3.__db
            r1.endTransaction()
            if (r0 == 0) goto L50
            r0.mo30122j()
        L50:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.model.WorkSpecDao_Impl.updateWorkSpec(androidx.work.impl.model.WorkSpec):void");
    }
}
