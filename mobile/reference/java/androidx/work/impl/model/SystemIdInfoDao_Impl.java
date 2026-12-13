package androidx.work.impl.model;

import android.database.Cursor;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.p274db.SupportSQLiteStatement;
import io.sentry.ISpan;
import io.sentry.Sentry;
import io.sentry.SpanStatus;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class SystemIdInfoDao_Impl implements SystemIdInfoDao {
    private final RoomDatabase __db;
    private final EntityInsertionAdapter<SystemIdInfo> __insertionAdapterOfSystemIdInfo;
    private final SharedSQLiteStatement __preparedStmtOfRemoveSystemIdInfo;
    private final SharedSQLiteStatement __preparedStmtOfRemoveSystemIdInfo_1;

    public SystemIdInfoDao_Impl(RoomDatabase roomDatabase) {
        this.__db = roomDatabase;
        this.__insertionAdapterOfSystemIdInfo = new EntityInsertionAdapter<SystemIdInfo>(roomDatabase) { // from class: androidx.work.impl.model.SystemIdInfoDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`generation`,`system_id`) VALUES (?,?,?)";
            }

            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, SystemIdInfo systemIdInfo) {
                String str = systemIdInfo.workSpecId;
                if (str == null) {
                    supportSQLiteStatement.bindNull(1);
                } else {
                    supportSQLiteStatement.bindString(1, str);
                }
                supportSQLiteStatement.bindLong(2, systemIdInfo.getGeneration());
                supportSQLiteStatement.bindLong(3, systemIdInfo.systemId);
            }
        };
        this.__preparedStmtOfRemoveSystemIdInfo = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.model.SystemIdInfoDao_Impl.2
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM SystemIdInfo where work_spec_id=? AND generation=?";
            }
        };
        this.__preparedStmtOfRemoveSystemIdInfo_1 = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.model.SystemIdInfoDao_Impl.3
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM SystemIdInfo where work_spec_id=?";
            }
        };
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.emptyList();
    }

    @Override // androidx.work.impl.model.SystemIdInfoDao
    public SystemIdInfo getSystemIdInfo(String str, int i10) {
        ISpan iSpanM32343q = Sentry.m32343q();
        SystemIdInfo systemIdInfo = null;
        String string = null;
        ISpan iSpanMo30135v = iSpanM32343q != null ? iSpanM32343q.mo30135v("db", "androidx.work.impl.model.SystemIdInfoDao") : null;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM SystemIdInfo WHERE work_spec_id=? AND generation=?", 2);
        if (str == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, str);
        }
        roomSQLiteQueryAcquire.bindLong(2, i10);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            try {
                int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "work_spec_id");
                int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "generation");
                int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "system_id");
                if (cursorQuery.moveToFirst()) {
                    if (!cursorQuery.isNull(columnIndexOrThrow)) {
                        string = cursorQuery.getString(columnIndexOrThrow);
                    }
                    systemIdInfo = new SystemIdInfo(string, cursorQuery.getInt(columnIndexOrThrow2), cursorQuery.getInt(columnIndexOrThrow3));
                }
                cursorQuery.close();
                if (iSpanMo30135v != null) {
                    iSpanMo30135v.mo30118h(SpanStatus.OK);
                }
                roomSQLiteQueryAcquire.release();
                return systemIdInfo;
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

    @Override // androidx.work.impl.model.SystemIdInfoDao
    public List<String> getWorkSpecIds() {
        ISpan iSpanM32343q = Sentry.m32343q();
        ISpan iSpanMo30135v = iSpanM32343q != null ? iSpanM32343q.mo30135v("db", "androidx.work.impl.model.SystemIdInfoDao") : null;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT DISTINCT work_spec_id FROM SystemIdInfo", 0);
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

    /* JADX WARN: Bottom block not found for handler: all -> 0x002c */
    @Override // androidx.work.impl.model.SystemIdInfoDao
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void insertSystemIdInfo(androidx.work.impl.model.SystemIdInfo r4) {
        /*
            r3 = this;
            io.sentry.a0 r0 = io.sentry.Sentry.m32343q()
            if (r0 == 0) goto Lf
            java.lang.String r1 = "db"
            java.lang.String r2 = "androidx.work.impl.model.SystemIdInfoDao"
            io.sentry.a0 r0 = r0.mo30135v(r1, r2)
            goto L10
        Lf:
            r0 = 0
        L10:
            androidx.room.RoomDatabase r1 = r3.__db
            r1.assertNotSuspendingTransaction()
            androidx.room.RoomDatabase r1 = r3.__db
            r1.beginTransaction()
            androidx.room.EntityInsertionAdapter<androidx.work.impl.model.SystemIdInfo> r1 = r3.__insertionAdapterOfSystemIdInfo     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.model.SystemIdInfoDao_Impl.insertSystemIdInfo(androidx.work.impl.model.SystemIdInfo):void");
    }

    @Override // androidx.work.impl.model.SystemIdInfoDao
    public void removeSystemIdInfo(String str, int i10) {
        ISpan iSpanM32343q = Sentry.m32343q();
        ISpan iSpanMo30135v = iSpanM32343q != null ? iSpanM32343q.mo30135v("db", "androidx.work.impl.model.SystemIdInfoDao") : null;
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfRemoveSystemIdInfo.acquire();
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
                this.__preparedStmtOfRemoveSystemIdInfo.release(supportSQLiteStatementAcquire);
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
            this.__preparedStmtOfRemoveSystemIdInfo.release(supportSQLiteStatementAcquire);
            throw th;
        }
    }

    @Override // androidx.work.impl.model.SystemIdInfoDao
    public void removeSystemIdInfo(String str) {
        ISpan iSpanM32343q = Sentry.m32343q();
        ISpan iSpanMo30135v = iSpanM32343q != null ? iSpanM32343q.mo30135v("db", "androidx.work.impl.model.SystemIdInfoDao") : null;
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfRemoveSystemIdInfo_1.acquire();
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
                this.__preparedStmtOfRemoveSystemIdInfo_1.release(supportSQLiteStatementAcquire);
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
            this.__preparedStmtOfRemoveSystemIdInfo_1.release(supportSQLiteStatementAcquire);
            throw th;
        }
    }

    @Override // androidx.work.impl.model.SystemIdInfoDao
    public SystemIdInfo getSystemIdInfo(WorkGenerationalId workGenerationalId) {
        return SystemIdInfoDao.DefaultImpls.getSystemIdInfo(this, workGenerationalId);
    }

    @Override // androidx.work.impl.model.SystemIdInfoDao
    public void removeSystemIdInfo(WorkGenerationalId workGenerationalId) {
        SystemIdInfoDao.DefaultImpls.removeSystemIdInfo(this, workGenerationalId);
    }
}
