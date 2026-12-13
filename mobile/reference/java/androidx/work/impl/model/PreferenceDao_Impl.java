package androidx.work.impl.model;

import android.database.Cursor;
import androidx.p562lifecycle.LiveData;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.DBUtil;
import androidx.sqlite.p274db.SupportSQLiteStatement;
import io.sentry.ISpan;
import io.sentry.Sentry;
import io.sentry.SpanStatus;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class PreferenceDao_Impl implements PreferenceDao {
    private final RoomDatabase __db;
    private final EntityInsertionAdapter<Preference> __insertionAdapterOfPreference;

    public PreferenceDao_Impl(RoomDatabase roomDatabase) {
        this.__db = roomDatabase;
        this.__insertionAdapterOfPreference = new EntityInsertionAdapter<Preference>(roomDatabase) { // from class: androidx.work.impl.model.PreferenceDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)";
            }

            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, Preference preference) {
                if (preference.getKey() == null) {
                    supportSQLiteStatement.bindNull(1);
                } else {
                    supportSQLiteStatement.bindString(1, preference.getKey());
                }
                if (preference.getValue() == null) {
                    supportSQLiteStatement.bindNull(2);
                } else {
                    supportSQLiteStatement.bindLong(2, preference.getValue().longValue());
                }
            }
        };
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.emptyList();
    }

    @Override // androidx.work.impl.model.PreferenceDao
    public Long getLongValue(String str) {
        ISpan iSpanM32343q = Sentry.m32343q();
        Long lValueOf = null;
        ISpan iSpanMo30135v = iSpanM32343q != null ? iSpanM32343q.mo30135v("db", "androidx.work.impl.model.PreferenceDao") : null;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT long_value FROM Preference where `key`=?", 1);
        if (str == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, str);
        }
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            try {
                if (cursorQuery.moveToFirst() && !cursorQuery.isNull(0)) {
                    lValueOf = Long.valueOf(cursorQuery.getLong(0));
                }
                cursorQuery.close();
                if (iSpanMo30135v != null) {
                    iSpanMo30135v.mo30118h(SpanStatus.OK);
                }
                roomSQLiteQueryAcquire.release();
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
            roomSQLiteQueryAcquire.release();
            throw th;
        }
    }

    @Override // androidx.work.impl.model.PreferenceDao
    public LiveData<Long> getObservableLongValue(String str) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT long_value FROM Preference where `key`=?", 1);
        if (str == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, str);
        }
        return this.__db.getInvalidationTracker().createLiveData(new String[]{"Preference"}, false, new Callable<Long>() { // from class: androidx.work.impl.model.PreferenceDao_Impl.2
            public void finalize() {
                roomSQLiteQueryAcquire.release();
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Long call() {
                ISpan iSpanM32343q = Sentry.m32343q();
                Long lValueOf = null;
                ISpan iSpanMo30135v = iSpanM32343q != null ? iSpanM32343q.mo30135v("db", "androidx.work.impl.model.PreferenceDao") : null;
                Cursor cursorQuery = DBUtil.query(PreferenceDao_Impl.this.__db, roomSQLiteQueryAcquire, false, null);
                try {
                    try {
                        if (cursorQuery.moveToFirst() && !cursorQuery.isNull(0)) {
                            lValueOf = Long.valueOf(cursorQuery.getLong(0));
                        }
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

    /* JADX WARN: Bottom block not found for handler: all -> 0x002c */
    @Override // androidx.work.impl.model.PreferenceDao
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void insertPreference(androidx.work.impl.model.Preference r4) {
        /*
            r3 = this;
            io.sentry.a0 r0 = io.sentry.Sentry.m32343q()
            if (r0 == 0) goto Lf
            java.lang.String r1 = "db"
            java.lang.String r2 = "androidx.work.impl.model.PreferenceDao"
            io.sentry.a0 r0 = r0.mo30135v(r1, r2)
            goto L10
        Lf:
            r0 = 0
        L10:
            androidx.room.RoomDatabase r1 = r3.__db
            r1.assertNotSuspendingTransaction()
            androidx.room.RoomDatabase r1 = r3.__db
            r1.beginTransaction()
            androidx.room.EntityInsertionAdapter<androidx.work.impl.model.Preference> r1 = r3.__insertionAdapterOfPreference     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.model.PreferenceDao_Impl.insertPreference(androidx.work.impl.model.Preference):void");
    }
}
