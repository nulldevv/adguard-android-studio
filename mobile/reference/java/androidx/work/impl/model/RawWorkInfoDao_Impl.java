package androidx.work.impl.model;

import android.database.Cursor;
import androidx.p562lifecycle.LiveData;
import androidx.room.CoroutinesRoom;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.p274db.SupportSQLiteQuery;
import androidx.work.BackoffPolicy;
import androidx.work.Constraints;
import androidx.work.Data;
import androidx.work.NetworkType;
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
public final class RawWorkInfoDao_Impl implements RawWorkInfoDao {
    private final RoomDatabase __db;

    public RawWorkInfoDao_Impl(RoomDatabase roomDatabase) {
        this.__db = roomDatabase;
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

    /* JADX WARN: Code duplicated, block: B:153:0x0335  */
    @Override // androidx.work.impl.model.RawWorkInfoDao
    public List<WorkSpec.WorkInfoPojo> getWorkInfoPojos(SupportSQLiteQuery supportSQLiteQuery) throws Throwable {
        ISpan iSpan;
        Data dataFromByteArray;
        boolean z9;
        boolean z10;
        boolean z11;
        Set<Constraints.ContentUriTrigger> setByteArrayToSetOfTriggers;
        ISpan iSpanM32343q = Sentry.m32343q();
        ISpan iSpanMo30135v = iSpanM32343q != null ? iSpanM32343q.mo30135v("db", "androidx.work.impl.model.RawWorkInfoDao") : null;
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, supportSQLiteQuery, true, null);
        try {
            int columnIndex = CursorUtil.getColumnIndex(cursorQuery, "id");
            int columnIndex2 = CursorUtil.getColumnIndex(cursorQuery, "state");
            int columnIndex3 = CursorUtil.getColumnIndex(cursorQuery, "output");
            int columnIndex4 = CursorUtil.getColumnIndex(cursorQuery, "initial_delay");
            int columnIndex5 = CursorUtil.getColumnIndex(cursorQuery, "interval_duration");
            int columnIndex6 = CursorUtil.getColumnIndex(cursorQuery, "flex_duration");
            int columnIndex7 = CursorUtil.getColumnIndex(cursorQuery, "run_attempt_count");
            int columnIndex8 = CursorUtil.getColumnIndex(cursorQuery, "backoff_policy");
            int columnIndex9 = CursorUtil.getColumnIndex(cursorQuery, "backoff_delay_duration");
            int columnIndex10 = CursorUtil.getColumnIndex(cursorQuery, "last_enqueue_time");
            int columnIndex11 = CursorUtil.getColumnIndex(cursorQuery, "period_count");
            int columnIndex12 = CursorUtil.getColumnIndex(cursorQuery, "generation");
            int columnIndex13 = CursorUtil.getColumnIndex(cursorQuery, "next_schedule_time_override");
            ISpan iSpan2 = iSpanMo30135v;
            try {
                int columnIndex14 = CursorUtil.getColumnIndex(cursorQuery, "stop_reason");
                int columnIndex15 = CursorUtil.getColumnIndex(cursorQuery, "required_network_type");
                int columnIndex16 = CursorUtil.getColumnIndex(cursorQuery, "requires_charging");
                int columnIndex17 = CursorUtil.getColumnIndex(cursorQuery, "requires_device_idle");
                int columnIndex18 = CursorUtil.getColumnIndex(cursorQuery, "requires_battery_not_low");
                int columnIndex19 = CursorUtil.getColumnIndex(cursorQuery, "requires_storage_not_low");
                int columnIndex20 = CursorUtil.getColumnIndex(cursorQuery, "trigger_content_update_delay");
                int columnIndex21 = CursorUtil.getColumnIndex(cursorQuery, "trigger_max_content_delay");
                int columnIndex22 = CursorUtil.getColumnIndex(cursorQuery, "content_uri_triggers");
                HashMap<String, ArrayList<String>> map = new HashMap<>();
                int i10 = columnIndex13;
                HashMap<String, ArrayList<Data>> map2 = new HashMap<>();
                while (cursorQuery.moveToNext()) {
                    int i11 = columnIndex12;
                    String string = cursorQuery.getString(columnIndex);
                    if (map.get(string) == null) {
                        map.put(string, new ArrayList<>());
                    }
                    String string2 = cursorQuery.getString(columnIndex);
                    if (map2.get(string2) == null) {
                        map2.put(string2, new ArrayList<>());
                    }
                    columnIndex12 = i11;
                    columnIndex11 = columnIndex11;
                }
                int i12 = columnIndex12;
                int i13 = columnIndex11;
                cursorQuery.moveToPosition(-1);
                __fetchRelationshipWorkTagAsjavaLangString(map);
                __fetchRelationshipWorkProgressAsandroidxWorkData(map2);
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    String string3 = (columnIndex == -1 || cursorQuery.isNull(columnIndex)) ? null : cursorQuery.getString(columnIndex);
                    WorkInfo.State stateIntToState = columnIndex2 == -1 ? null : WorkTypeConverters.intToState(cursorQuery.getInt(columnIndex2));
                    if (columnIndex3 == -1) {
                        dataFromByteArray = null;
                    } else {
                        dataFromByteArray = Data.fromByteArray(cursorQuery.isNull(columnIndex3) ? null : cursorQuery.getBlob(columnIndex3));
                    }
                    long j10 = columnIndex4 == -1 ? 0L : cursorQuery.getLong(columnIndex4);
                    long j11 = columnIndex5 == -1 ? 0L : cursorQuery.getLong(columnIndex5);
                    long j12 = columnIndex6 == -1 ? 0L : cursorQuery.getLong(columnIndex6);
                    boolean z12 = false;
                    int i14 = columnIndex7 == -1 ? 0 : cursorQuery.getInt(columnIndex7);
                    BackoffPolicy backoffPolicyIntToBackoffPolicy = columnIndex8 == -1 ? null : WorkTypeConverters.intToBackoffPolicy(cursorQuery.getInt(columnIndex8));
                    long j13 = columnIndex9 == -1 ? 0L : cursorQuery.getLong(columnIndex9);
                    long j14 = columnIndex10 == -1 ? 0L : cursorQuery.getLong(columnIndex10);
                    int i15 = i13 == -1 ? 0 : cursorQuery.getInt(i13);
                    int i16 = i12;
                    int i17 = i13;
                    int i18 = i16 == -1 ? 0 : cursorQuery.getInt(i16);
                    int i19 = i10;
                    long j15 = i19 == -1 ? 0L : cursorQuery.getLong(i19);
                    int i20 = columnIndex14;
                    int i21 = i20 == -1 ? 0 : cursorQuery.getInt(i20);
                    int i22 = columnIndex15;
                    NetworkType networkTypeIntToNetworkType = i22 == -1 ? null : WorkTypeConverters.intToNetworkType(cursorQuery.getInt(i22));
                    int i23 = columnIndex16;
                    if (i23 == -1) {
                        z9 = false;
                    } else {
                        z9 = cursorQuery.getInt(i23) != 0;
                    }
                    int i24 = columnIndex17;
                    if (i24 == -1) {
                        z10 = false;
                    } else {
                        z10 = cursorQuery.getInt(i24) != 0;
                    }
                    int i25 = columnIndex18;
                    if (i25 == -1) {
                        z11 = false;
                    } else {
                        z11 = cursorQuery.getInt(i25) != 0;
                    }
                    int i26 = columnIndex19;
                    if (i26 != -1 && cursorQuery.getInt(i26) != 0) {
                        z12 = true;
                    }
                    boolean z13 = z12;
                    int i27 = columnIndex20;
                    long j16 = i27 == -1 ? 0L : cursorQuery.getLong(i27);
                    int i28 = columnIndex21;
                    long j17 = i28 != -1 ? cursorQuery.getLong(i28) : 0L;
                    int i29 = columnIndex22;
                    if (i29 == -1) {
                        setByteArrayToSetOfTriggers = null;
                    } else {
                        setByteArrayToSetOfTriggers = WorkTypeConverters.byteArrayToSetOfTriggers(cursorQuery.isNull(i29) ? null : cursorQuery.getBlob(i29));
                    }
                    Constraints constraints = new Constraints(networkTypeIntToNetworkType, z9, z10, z11, z13, j16, j17, setByteArrayToSetOfTriggers);
                    ArrayList<String> arrayList2 = map.get(cursorQuery.getString(columnIndex));
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList<>();
                    }
                    ArrayList<String> arrayList3 = arrayList2;
                    ArrayList<Data> arrayList4 = map2.get(cursorQuery.getString(columnIndex));
                    if (arrayList4 == null) {
                        arrayList4 = new ArrayList<>();
                    }
                    arrayList.add(new WorkSpec.WorkInfoPojo(string3, stateIntToState, dataFromByteArray, j10, j11, j12, constraints, i14, backoffPolicyIntToBackoffPolicy, j13, j14, i15, i18, j15, i21, arrayList3, arrayList4));
                    i13 = i17;
                    i12 = i16;
                    i10 = i19;
                    columnIndex14 = i20;
                    columnIndex15 = i22;
                    columnIndex16 = i23;
                    columnIndex17 = i24;
                    columnIndex18 = i25;
                    columnIndex19 = i26;
                    columnIndex20 = i27;
                    columnIndex21 = i28;
                    columnIndex22 = i29;
                }
                cursorQuery.close();
                if (iSpan2 != null) {
                    iSpan2.mo30118h(SpanStatus.OK);
                }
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
                throw th;
            }
        } catch (Exception e11) {
            e = e11;
            iSpan = iSpanMo30135v;
        } catch (Throwable th3) {
            th = th3;
            iSpan = iSpanMo30135v;
        }
    }

    @Override // androidx.work.impl.model.RawWorkInfoDao
    public Flow3<List<WorkSpec.WorkInfoPojo>> getWorkInfoPojosFlow(final SupportSQLiteQuery supportSQLiteQuery) {
        return CoroutinesRoom.createFlow(this.__db, false, new String[]{"WorkTag", "WorkProgress", "WorkSpec"}, new Callable<List<WorkSpec.WorkInfoPojo>>() { // from class: androidx.work.impl.model.RawWorkInfoDao_Impl.2
            /* JADX WARN: Code duplicated, block: B:153:0x0338  */
            @Override // java.util.concurrent.Callable
            public List<WorkSpec.WorkInfoPojo> call() throws Throwable {
                ISpan iSpan;
                Data dataFromByteArray;
                boolean z9;
                boolean z10;
                boolean z11;
                Set<Constraints.ContentUriTrigger> setByteArrayToSetOfTriggers;
                ISpan iSpanM32343q = Sentry.m32343q();
                ISpan iSpanMo30135v = iSpanM32343q != null ? iSpanM32343q.mo30135v("db", "androidx.work.impl.model.RawWorkInfoDao") : null;
                Cursor cursorQuery = DBUtil.query(RawWorkInfoDao_Impl.this.__db, supportSQLiteQuery, true, null);
                try {
                    int columnIndex = CursorUtil.getColumnIndex(cursorQuery, "id");
                    int columnIndex2 = CursorUtil.getColumnIndex(cursorQuery, "state");
                    int columnIndex3 = CursorUtil.getColumnIndex(cursorQuery, "output");
                    int columnIndex4 = CursorUtil.getColumnIndex(cursorQuery, "initial_delay");
                    int columnIndex5 = CursorUtil.getColumnIndex(cursorQuery, "interval_duration");
                    int columnIndex6 = CursorUtil.getColumnIndex(cursorQuery, "flex_duration");
                    int columnIndex7 = CursorUtil.getColumnIndex(cursorQuery, "run_attempt_count");
                    int columnIndex8 = CursorUtil.getColumnIndex(cursorQuery, "backoff_policy");
                    int columnIndex9 = CursorUtil.getColumnIndex(cursorQuery, "backoff_delay_duration");
                    int columnIndex10 = CursorUtil.getColumnIndex(cursorQuery, "last_enqueue_time");
                    int columnIndex11 = CursorUtil.getColumnIndex(cursorQuery, "period_count");
                    int columnIndex12 = CursorUtil.getColumnIndex(cursorQuery, "generation");
                    int columnIndex13 = CursorUtil.getColumnIndex(cursorQuery, "next_schedule_time_override");
                    ISpan iSpan2 = iSpanMo30135v;
                    try {
                        int columnIndex14 = CursorUtil.getColumnIndex(cursorQuery, "stop_reason");
                        int columnIndex15 = CursorUtil.getColumnIndex(cursorQuery, "required_network_type");
                        int columnIndex16 = CursorUtil.getColumnIndex(cursorQuery, "requires_charging");
                        int columnIndex17 = CursorUtil.getColumnIndex(cursorQuery, "requires_device_idle");
                        int columnIndex18 = CursorUtil.getColumnIndex(cursorQuery, "requires_battery_not_low");
                        int columnIndex19 = CursorUtil.getColumnIndex(cursorQuery, "requires_storage_not_low");
                        int columnIndex20 = CursorUtil.getColumnIndex(cursorQuery, "trigger_content_update_delay");
                        int columnIndex21 = CursorUtil.getColumnIndex(cursorQuery, "trigger_max_content_delay");
                        int columnIndex22 = CursorUtil.getColumnIndex(cursorQuery, "content_uri_triggers");
                        HashMap map = new HashMap();
                        int i10 = columnIndex13;
                        HashMap map2 = new HashMap();
                        while (cursorQuery.moveToNext()) {
                            int i11 = columnIndex12;
                            String string = cursorQuery.getString(columnIndex);
                            if (((ArrayList) map.get(string)) == null) {
                                map.put(string, new ArrayList());
                            }
                            String string2 = cursorQuery.getString(columnIndex);
                            if (((ArrayList) map2.get(string2)) == null) {
                                map2.put(string2, new ArrayList());
                            }
                            columnIndex12 = i11;
                            columnIndex11 = columnIndex11;
                        }
                        int i12 = columnIndex12;
                        int i13 = columnIndex11;
                        cursorQuery.moveToPosition(-1);
                        RawWorkInfoDao_Impl.this.__fetchRelationshipWorkTagAsjavaLangString(map);
                        RawWorkInfoDao_Impl.this.__fetchRelationshipWorkProgressAsandroidxWorkData(map2);
                        ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                        while (cursorQuery.moveToNext()) {
                            String string3 = (columnIndex == -1 || cursorQuery.isNull(columnIndex)) ? null : cursorQuery.getString(columnIndex);
                            WorkInfo.State stateIntToState = columnIndex2 == -1 ? null : WorkTypeConverters.intToState(cursorQuery.getInt(columnIndex2));
                            if (columnIndex3 == -1) {
                                dataFromByteArray = null;
                            } else {
                                dataFromByteArray = Data.fromByteArray(cursorQuery.isNull(columnIndex3) ? null : cursorQuery.getBlob(columnIndex3));
                            }
                            long j10 = columnIndex4 == -1 ? 0L : cursorQuery.getLong(columnIndex4);
                            long j11 = columnIndex5 == -1 ? 0L : cursorQuery.getLong(columnIndex5);
                            long j12 = columnIndex6 == -1 ? 0L : cursorQuery.getLong(columnIndex6);
                            boolean z12 = false;
                            int i14 = columnIndex7 == -1 ? 0 : cursorQuery.getInt(columnIndex7);
                            BackoffPolicy backoffPolicyIntToBackoffPolicy = columnIndex8 == -1 ? null : WorkTypeConverters.intToBackoffPolicy(cursorQuery.getInt(columnIndex8));
                            long j13 = columnIndex9 == -1 ? 0L : cursorQuery.getLong(columnIndex9);
                            long j14 = columnIndex10 == -1 ? 0L : cursorQuery.getLong(columnIndex10);
                            int i15 = i13 == -1 ? 0 : cursorQuery.getInt(i13);
                            int i16 = i12;
                            int i17 = i13;
                            int i18 = i16 == -1 ? 0 : cursorQuery.getInt(i16);
                            int i19 = i10;
                            long j15 = i19 == -1 ? 0L : cursorQuery.getLong(i19);
                            int i20 = columnIndex14;
                            int i21 = i20 == -1 ? 0 : cursorQuery.getInt(i20);
                            int i22 = columnIndex15;
                            NetworkType networkTypeIntToNetworkType = i22 == -1 ? null : WorkTypeConverters.intToNetworkType(cursorQuery.getInt(i22));
                            int i23 = columnIndex16;
                            if (i23 == -1) {
                                z9 = false;
                            } else {
                                z9 = cursorQuery.getInt(i23) != 0;
                            }
                            int i24 = columnIndex17;
                            if (i24 == -1) {
                                z10 = false;
                            } else {
                                z10 = cursorQuery.getInt(i24) != 0;
                            }
                            int i25 = columnIndex18;
                            if (i25 == -1) {
                                z11 = false;
                            } else {
                                z11 = cursorQuery.getInt(i25) != 0;
                            }
                            int i26 = columnIndex19;
                            if (i26 != -1 && cursorQuery.getInt(i26) != 0) {
                                z12 = true;
                            }
                            boolean z13 = z12;
                            int i27 = columnIndex20;
                            long j16 = i27 == -1 ? 0L : cursorQuery.getLong(i27);
                            int i28 = columnIndex21;
                            long j17 = i28 != -1 ? cursorQuery.getLong(i28) : 0L;
                            int i29 = columnIndex22;
                            if (i29 == -1) {
                                setByteArrayToSetOfTriggers = null;
                            } else {
                                setByteArrayToSetOfTriggers = WorkTypeConverters.byteArrayToSetOfTriggers(cursorQuery.isNull(i29) ? null : cursorQuery.getBlob(i29));
                            }
                            Constraints constraints = new Constraints(networkTypeIntToNetworkType, z9, z10, z11, z13, j16, j17, setByteArrayToSetOfTriggers);
                            ArrayList arrayList2 = (ArrayList) map.get(cursorQuery.getString(columnIndex));
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                            }
                            ArrayList arrayList3 = arrayList2;
                            ArrayList arrayList4 = (ArrayList) map2.get(cursorQuery.getString(columnIndex));
                            if (arrayList4 == null) {
                                arrayList4 = new ArrayList();
                            }
                            arrayList.add(new WorkSpec.WorkInfoPojo(string3, stateIntToState, dataFromByteArray, j10, j11, j12, constraints, i14, backoffPolicyIntToBackoffPolicy, j13, j14, i15, i18, j15, i21, arrayList3, arrayList4));
                            i13 = i17;
                            i12 = i16;
                            i10 = i19;
                            columnIndex14 = i20;
                            columnIndex15 = i22;
                            columnIndex16 = i23;
                            columnIndex17 = i24;
                            columnIndex18 = i25;
                            columnIndex19 = i26;
                            columnIndex20 = i27;
                            columnIndex21 = i28;
                            columnIndex22 = i29;
                        }
                        cursorQuery.close();
                        if (iSpan2 != null) {
                            iSpan2.mo30118h(SpanStatus.OK);
                        }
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
                        throw th;
                    }
                } catch (Exception e11) {
                    e = e11;
                    iSpan = iSpanMo30135v;
                } catch (Throwable th3) {
                    th = th3;
                    iSpan = iSpanMo30135v;
                }
            }
        });
    }

    @Override // androidx.work.impl.model.RawWorkInfoDao
    public LiveData<List<WorkSpec.WorkInfoPojo>> getWorkInfoPojosLiveData(final SupportSQLiteQuery supportSQLiteQuery) {
        return this.__db.getInvalidationTracker().createLiveData(new String[]{"WorkTag", "WorkProgress", "WorkSpec"}, false, new Callable<List<WorkSpec.WorkInfoPojo>>() { // from class: androidx.work.impl.model.RawWorkInfoDao_Impl.1
            /* JADX WARN: Code duplicated, block: B:153:0x0338  */
            @Override // java.util.concurrent.Callable
            public List<WorkSpec.WorkInfoPojo> call() throws Throwable {
                ISpan iSpan;
                Data dataFromByteArray;
                boolean z9;
                boolean z10;
                boolean z11;
                Set<Constraints.ContentUriTrigger> setByteArrayToSetOfTriggers;
                ISpan iSpanM32343q = Sentry.m32343q();
                ISpan iSpanMo30135v = iSpanM32343q != null ? iSpanM32343q.mo30135v("db", "androidx.work.impl.model.RawWorkInfoDao") : null;
                Cursor cursorQuery = DBUtil.query(RawWorkInfoDao_Impl.this.__db, supportSQLiteQuery, true, null);
                try {
                    int columnIndex = CursorUtil.getColumnIndex(cursorQuery, "id");
                    int columnIndex2 = CursorUtil.getColumnIndex(cursorQuery, "state");
                    int columnIndex3 = CursorUtil.getColumnIndex(cursorQuery, "output");
                    int columnIndex4 = CursorUtil.getColumnIndex(cursorQuery, "initial_delay");
                    int columnIndex5 = CursorUtil.getColumnIndex(cursorQuery, "interval_duration");
                    int columnIndex6 = CursorUtil.getColumnIndex(cursorQuery, "flex_duration");
                    int columnIndex7 = CursorUtil.getColumnIndex(cursorQuery, "run_attempt_count");
                    int columnIndex8 = CursorUtil.getColumnIndex(cursorQuery, "backoff_policy");
                    int columnIndex9 = CursorUtil.getColumnIndex(cursorQuery, "backoff_delay_duration");
                    int columnIndex10 = CursorUtil.getColumnIndex(cursorQuery, "last_enqueue_time");
                    int columnIndex11 = CursorUtil.getColumnIndex(cursorQuery, "period_count");
                    int columnIndex12 = CursorUtil.getColumnIndex(cursorQuery, "generation");
                    int columnIndex13 = CursorUtil.getColumnIndex(cursorQuery, "next_schedule_time_override");
                    ISpan iSpan2 = iSpanMo30135v;
                    try {
                        int columnIndex14 = CursorUtil.getColumnIndex(cursorQuery, "stop_reason");
                        int columnIndex15 = CursorUtil.getColumnIndex(cursorQuery, "required_network_type");
                        int columnIndex16 = CursorUtil.getColumnIndex(cursorQuery, "requires_charging");
                        int columnIndex17 = CursorUtil.getColumnIndex(cursorQuery, "requires_device_idle");
                        int columnIndex18 = CursorUtil.getColumnIndex(cursorQuery, "requires_battery_not_low");
                        int columnIndex19 = CursorUtil.getColumnIndex(cursorQuery, "requires_storage_not_low");
                        int columnIndex20 = CursorUtil.getColumnIndex(cursorQuery, "trigger_content_update_delay");
                        int columnIndex21 = CursorUtil.getColumnIndex(cursorQuery, "trigger_max_content_delay");
                        int columnIndex22 = CursorUtil.getColumnIndex(cursorQuery, "content_uri_triggers");
                        HashMap map = new HashMap();
                        int i10 = columnIndex13;
                        HashMap map2 = new HashMap();
                        while (cursorQuery.moveToNext()) {
                            int i11 = columnIndex12;
                            String string = cursorQuery.getString(columnIndex);
                            if (((ArrayList) map.get(string)) == null) {
                                map.put(string, new ArrayList());
                            }
                            String string2 = cursorQuery.getString(columnIndex);
                            if (((ArrayList) map2.get(string2)) == null) {
                                map2.put(string2, new ArrayList());
                            }
                            columnIndex12 = i11;
                            columnIndex11 = columnIndex11;
                        }
                        int i12 = columnIndex12;
                        int i13 = columnIndex11;
                        cursorQuery.moveToPosition(-1);
                        RawWorkInfoDao_Impl.this.__fetchRelationshipWorkTagAsjavaLangString(map);
                        RawWorkInfoDao_Impl.this.__fetchRelationshipWorkProgressAsandroidxWorkData(map2);
                        ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                        while (cursorQuery.moveToNext()) {
                            String string3 = (columnIndex == -1 || cursorQuery.isNull(columnIndex)) ? null : cursorQuery.getString(columnIndex);
                            WorkInfo.State stateIntToState = columnIndex2 == -1 ? null : WorkTypeConverters.intToState(cursorQuery.getInt(columnIndex2));
                            if (columnIndex3 == -1) {
                                dataFromByteArray = null;
                            } else {
                                dataFromByteArray = Data.fromByteArray(cursorQuery.isNull(columnIndex3) ? null : cursorQuery.getBlob(columnIndex3));
                            }
                            long j10 = columnIndex4 == -1 ? 0L : cursorQuery.getLong(columnIndex4);
                            long j11 = columnIndex5 == -1 ? 0L : cursorQuery.getLong(columnIndex5);
                            long j12 = columnIndex6 == -1 ? 0L : cursorQuery.getLong(columnIndex6);
                            boolean z12 = false;
                            int i14 = columnIndex7 == -1 ? 0 : cursorQuery.getInt(columnIndex7);
                            BackoffPolicy backoffPolicyIntToBackoffPolicy = columnIndex8 == -1 ? null : WorkTypeConverters.intToBackoffPolicy(cursorQuery.getInt(columnIndex8));
                            long j13 = columnIndex9 == -1 ? 0L : cursorQuery.getLong(columnIndex9);
                            long j14 = columnIndex10 == -1 ? 0L : cursorQuery.getLong(columnIndex10);
                            int i15 = i13 == -1 ? 0 : cursorQuery.getInt(i13);
                            int i16 = i12;
                            int i17 = i13;
                            int i18 = i16 == -1 ? 0 : cursorQuery.getInt(i16);
                            int i19 = i10;
                            long j15 = i19 == -1 ? 0L : cursorQuery.getLong(i19);
                            int i20 = columnIndex14;
                            int i21 = i20 == -1 ? 0 : cursorQuery.getInt(i20);
                            int i22 = columnIndex15;
                            NetworkType networkTypeIntToNetworkType = i22 == -1 ? null : WorkTypeConverters.intToNetworkType(cursorQuery.getInt(i22));
                            int i23 = columnIndex16;
                            if (i23 == -1) {
                                z9 = false;
                            } else {
                                z9 = cursorQuery.getInt(i23) != 0;
                            }
                            int i24 = columnIndex17;
                            if (i24 == -1) {
                                z10 = false;
                            } else {
                                z10 = cursorQuery.getInt(i24) != 0;
                            }
                            int i25 = columnIndex18;
                            if (i25 == -1) {
                                z11 = false;
                            } else {
                                z11 = cursorQuery.getInt(i25) != 0;
                            }
                            int i26 = columnIndex19;
                            if (i26 != -1 && cursorQuery.getInt(i26) != 0) {
                                z12 = true;
                            }
                            boolean z13 = z12;
                            int i27 = columnIndex20;
                            long j16 = i27 == -1 ? 0L : cursorQuery.getLong(i27);
                            int i28 = columnIndex21;
                            long j17 = i28 != -1 ? cursorQuery.getLong(i28) : 0L;
                            int i29 = columnIndex22;
                            if (i29 == -1) {
                                setByteArrayToSetOfTriggers = null;
                            } else {
                                setByteArrayToSetOfTriggers = WorkTypeConverters.byteArrayToSetOfTriggers(cursorQuery.isNull(i29) ? null : cursorQuery.getBlob(i29));
                            }
                            Constraints constraints = new Constraints(networkTypeIntToNetworkType, z9, z10, z11, z13, j16, j17, setByteArrayToSetOfTriggers);
                            ArrayList arrayList2 = (ArrayList) map.get(cursorQuery.getString(columnIndex));
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                            }
                            ArrayList arrayList3 = arrayList2;
                            ArrayList arrayList4 = (ArrayList) map2.get(cursorQuery.getString(columnIndex));
                            if (arrayList4 == null) {
                                arrayList4 = new ArrayList();
                            }
                            arrayList.add(new WorkSpec.WorkInfoPojo(string3, stateIntToState, dataFromByteArray, j10, j11, j12, constraints, i14, backoffPolicyIntToBackoffPolicy, j13, j14, i15, i18, j15, i21, arrayList3, arrayList4));
                            i13 = i17;
                            i12 = i16;
                            i10 = i19;
                            columnIndex14 = i20;
                            columnIndex15 = i22;
                            columnIndex16 = i23;
                            columnIndex17 = i24;
                            columnIndex18 = i25;
                            columnIndex19 = i26;
                            columnIndex20 = i27;
                            columnIndex21 = i28;
                            columnIndex22 = i29;
                        }
                        cursorQuery.close();
                        if (iSpan2 != null) {
                            iSpan2.mo30118h(SpanStatus.OK);
                        }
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
                        throw th;
                    }
                } catch (Exception e11) {
                    e = e11;
                    iSpan = iSpanMo30135v;
                } catch (Throwable th3) {
                    th = th3;
                    iSpan = iSpanMo30135v;
                }
            }
        });
    }
}
