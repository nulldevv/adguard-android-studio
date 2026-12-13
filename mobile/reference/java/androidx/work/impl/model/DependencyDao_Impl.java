package androidx.work.impl.model;

import android.database.Cursor;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.DBUtil;
import androidx.sqlite.p274db.SupportSQLiteStatement;
import io.sentry.ISpan;
import io.sentry.Sentry;
import io.sentry.SpanStatus;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class DependencyDao_Impl implements DependencyDao {
    private final RoomDatabase __db;
    private final EntityInsertionAdapter<Dependency> __insertionAdapterOfDependency;

    public DependencyDao_Impl(RoomDatabase roomDatabase) {
        this.__db = roomDatabase;
        this.__insertionAdapterOfDependency = new EntityInsertionAdapter<Dependency>(roomDatabase) { // from class: androidx.work.impl.model.DependencyDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
            }

            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, Dependency dependency) {
                if (dependency.getWorkSpecId() == null) {
                    supportSQLiteStatement.bindNull(1);
                } else {
                    supportSQLiteStatement.bindString(1, dependency.getWorkSpecId());
                }
                if (dependency.getPrerequisiteId() == null) {
                    supportSQLiteStatement.bindNull(2);
                } else {
                    supportSQLiteStatement.bindString(2, dependency.getPrerequisiteId());
                }
            }
        };
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.emptyList();
    }

    @Override // androidx.work.impl.model.DependencyDao
    public List<String> getDependentWorkIds(String str) {
        ISpan iSpanM32343q = Sentry.m32343q();
        ISpan iSpanMo30135v = iSpanM32343q != null ? iSpanM32343q.mo30135v("db", "androidx.work.impl.model.DependencyDao") : null;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT work_spec_id FROM dependency WHERE prerequisite_id=?", 1);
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

    @Override // androidx.work.impl.model.DependencyDao
    public List<String> getPrerequisites(String str) {
        ISpan iSpanM32343q = Sentry.m32343q();
        ISpan iSpanMo30135v = iSpanM32343q != null ? iSpanM32343q.mo30135v("db", "androidx.work.impl.model.DependencyDao") : null;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT prerequisite_id FROM dependency WHERE work_spec_id=?", 1);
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

    @Override // androidx.work.impl.model.DependencyDao
    public boolean hasCompletedAllPrerequisites(String str) {
        ISpan iSpanM32343q = Sentry.m32343q();
        ISpan iSpanMo30135v = iSpanM32343q != null ? iSpanM32343q.mo30135v("db", "androidx.work.impl.model.DependencyDao") : null;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)", 1);
        if (str == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, str);
        }
        this.__db.assertNotSuspendingTransaction();
        boolean z9 = false;
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            try {
                if (cursorQuery.moveToFirst()) {
                    z9 = cursorQuery.getInt(0) != 0;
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

    @Override // androidx.work.impl.model.DependencyDao
    public boolean hasDependents(String str) {
        ISpan iSpanM32343q = Sentry.m32343q();
        ISpan iSpanMo30135v = iSpanM32343q != null ? iSpanM32343q.mo30135v("db", "androidx.work.impl.model.DependencyDao") : null;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=?", 1);
        if (str == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, str);
        }
        this.__db.assertNotSuspendingTransaction();
        boolean z9 = false;
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            try {
                if (cursorQuery.moveToFirst()) {
                    z9 = cursorQuery.getInt(0) != 0;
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

    /* JADX WARN: Bottom block not found for handler: all -> 0x002c */
    @Override // androidx.work.impl.model.DependencyDao
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void insertDependency(androidx.work.impl.model.Dependency r4) {
        /*
            r3 = this;
            io.sentry.a0 r0 = io.sentry.Sentry.m32343q()
            if (r0 == 0) goto Lf
            java.lang.String r1 = "db"
            java.lang.String r2 = "androidx.work.impl.model.DependencyDao"
            io.sentry.a0 r0 = r0.mo30135v(r1, r2)
            goto L10
        Lf:
            r0 = 0
        L10:
            androidx.room.RoomDatabase r1 = r3.__db
            r1.assertNotSuspendingTransaction()
            androidx.room.RoomDatabase r1 = r3.__db
            r1.beginTransaction()
            androidx.room.EntityInsertionAdapter<androidx.work.impl.model.Dependency> r1 = r3.__insertionAdapterOfDependency     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.model.DependencyDao_Impl.insertDependency(androidx.work.impl.model.Dependency):void");
    }
}
