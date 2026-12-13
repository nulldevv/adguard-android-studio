package p420r0;

import android.content.Context;
import android.database.sqlite.SQLiteException;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.List;
import kotlinx.datetime.Instant;
import kotlinx.datetime.TimeZoneJvm2;
import kotlinx.datetime.TimeZoneKt;
import kotlinx.datetime.internal.dateCalculations;
import p016B6.InterfaceC0107a;
import p068H4.TimeCalculator;
import p197V7.Indent;
import p353k3.DatabaseAdapter;
import p353k3.DatabaseInfo;
import p353k3.Row2;
import p353k3.RowIterator;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p376m6.Unit;
import p386n6.Collections5;
import p386n6._Collections;
import p393o3.InterfaceC6790a;
import p413q3.Adaptation;
import p413q3.AdaptationResult;
import p413q3.InterfaceC6946g;
import p421r1.StatisticsTableInfo;
import p506z6.AutoCloseableJVM;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: r0.a, reason: use source file name */
/* JADX INFO: compiled from: Adaptation_N88.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u000b2\u00020\u0001:\u0002\t-B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0018\u001a\u00020\u000e2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00110\u00162\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020!2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\"\u0010#J\u001f\u0010%\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020\u001a2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010'R\u001b\u0010,\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010)\u001a\u0004\b*\u0010+¨\u0006."}, m19802d2 = {"Lr0/a;", "Lq3/a;", "Lq3/g;", "adapterFactory", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Lq3/g;Landroid/content/Context;)V", "Lq3/b;", "a", "()Lq3/b;", "f", "Lk3/a;", "dbAdapter", "Lm6/E;", DateTokenConverter.CONVERTER_KEY, "(Lk3/a;)V", "Lr0/a$b;", "timePeriod", "", "e", "(Lr0/a$b;Lk3/a;)Z", "", "periods", "k", "(Ljava/util/List;Lk3/a;)V", "", "tempTableName", "l", "(Ljava/lang/String;Lk3/a;)V", "", "j", "(Lk3/a;)I", "", "h", "(Lk3/a;)J", "tableName", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;Lk3/a;)I", "Landroid/content/Context;", "Lo3/a;", "Lm6/g;", "g", "()Lo3/a;", "fsAdapter", "b", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class Adaptation_N88 extends Adaptation {

    /* JADX INFO: renamed from: g */
    public static final Logger2 f20032g = LoggerFactory.f1319a.m1582b(Reflection.m19809b(Adaptation_N88.class));

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Lazy5 fsAdapter;

    /* JADX INFO: renamed from: r0.a$b, reason: from toString */
    /* JADX INFO: compiled from: Adaptation_N88.kt */
    @Metadata(m19801d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\u0014¨\u0006\u0015"}, m19802d2 = {"Lr0/a$b;", "", "", "start", "end", "<init>", "(JJ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "b", "()J", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class TimePeriod {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final long start;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final long end;

        public TimePeriod(long j9, long j10) {
            this.start = j9;
            this.end = j10;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getEnd() {
            return this.end;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final long getStart() {
            return this.start;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TimePeriod)) {
                return false;
            }
            TimePeriod timePeriod = (TimePeriod) other;
            return this.start == timePeriod.start && this.end == timePeriod.end;
        }

        public int hashCode() {
            return (Long.hashCode(this.start) * 31) + Long.hashCode(this.end);
        }

        public String toString() {
            Instant.Companion companion = Instant.INSTANCE;
            Instant instantFromEpochMilliseconds = companion.fromEpochMilliseconds(this.start);
            TimeZoneJvm2.Companion companion2 = TimeZoneJvm2.INSTANCE;
            return "TimePeriod(start=" + TimeZoneKt.toLocalDateTime(instantFromEpochMilliseconds, companion2.currentSystemDefault()) + ", end=" + TimeZoneKt.toLocalDateTime(companion.fromEpochMilliseconds(this.end), companion2.currentSystemDefault()) + ")";
        }
    }

    /* JADX INFO: renamed from: r0.a$c */
    /* JADX INFO: compiled from: Adaptation_N88.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lo3/a;", "a", "()Lo3/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC0107a<InterfaceC6790a> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC6946g f20037e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC6946g interfaceC6946g) {
            super(0);
            this.f20037e = interfaceC6946g;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC6790a invoke() {
            return this.f20037e.getFsAdapter();
        }
    }

    /* JADX INFO: renamed from: r0.a$d */
    /* JADX INFO: compiled from: Adaptation_N88.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lr0/a$b;", "it", "", "a", "(Lr0/a$b;)Ljava/lang/CharSequence;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<TimePeriod, CharSequence> {

        /* JADX INFO: renamed from: e */
        public static final d f20038e = new d();

        public d() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(TimePeriod it) {
            Intrinsics.m19859f(it, "it");
            return "(average_time < " + it.getStart() + " OR average_time >= " + it.getEnd() + ")";
        }
    }

    /* JADX INFO: renamed from: r0.a$e */
    /* JADX INFO: compiled from: Adaptation_N88.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"<no name provided>", "", Action.NAME_ATTRIBUTE, "", "invoke", "(Ljava/lang/String;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class e extends Lambda implements Function1<String, Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ DatabaseAdapter f20039e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(DatabaseAdapter databaseAdapter) {
            super(1);
            this.f20039e = databaseAdapter;
        }

        @Override // p522kotlin.jvm.functions.Function1
        public final Boolean invoke(String name) throws Exception {
            Intrinsics.m19859f(name, "name");
            RowIterator rowIteratorM15359a = this.f20039e.mo19230R(StatisticsTableInfo.f20041c, "SELECT name FROM sqlite_master WHERE type='table' AND name='" + name + "'").m15359a();
            boolean z9 = false;
            if (rowIteratorM15359a != null) {
                try {
                    z9 = rowIteratorM15359a.mo19273X() != null;
                    Unit unit = Unit.f18551a;
                    AutoCloseableJVM.m26383a(rowIteratorM15359a, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AutoCloseableJVM.m26383a(rowIteratorM15359a, th);
                        throw th2;
                    }
                }
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Adaptation_N88(InterfaceC6946g adapterFactory, Context context) {
        super(adapterFactory);
        Intrinsics.m19859f(adapterFactory, "adapterFactory");
        Intrinsics.m19859f(context, "context");
        this.context = context;
        this.fsAdapter = LazyJVM.m21605a(new c(adapterFactory));
    }

    @Override // p413q3.Adaptation
    /* JADX INFO: renamed from: a */
    public AdaptationResult mo60a() {
        f20032g.info("Applying adaptation N88: fixing statistics with abnormally large values");
        return m23670f();
    }

    /* JADX INFO: renamed from: d */
    public final void m23668d(DatabaseAdapter dbAdapter) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        TimeCalculator timeCalculator = TimeCalculator.f1877a;
        long jM2200a = timeCalculator.m2200a(jCurrentTimeMillis, -1);
        long jM2200a2 = timeCalculator.m2200a(jCurrentTimeMillis, -7);
        long jM2200a3 = timeCalculator.m2200a(jCurrentTimeMillis, -30);
        Logger2 logger2 = f20032g;
        logger2.info("Time boundaries: now=" + jCurrentTimeMillis + ", dayAgo=" + jM2200a + ", weekAgo=" + jM2200a2 + ", monthAgo=" + jM2200a3);
        long jM23672h = m23672h(dbAdapter);
        StringBuilder sb = new StringBuilder();
        sb.append("Oldest record timestamp: ");
        sb.append(jM23672h);
        logger2.info(sb.toString());
        List listM22331s = Collections5.m22331s(new TimePeriod(jM2200a2, jM2200a), new TimePeriod(jM2200a3, jM2200a2));
        if (jM23672h < jM2200a3) {
            listM22331s.add(new TimePeriod(jM23672h, jM2200a3));
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM22331s) {
            if (m23669e((TimePeriod) obj, dbAdapter)) {
                arrayList.add(obj);
            }
        }
        m23675k(arrayList, dbAdapter);
        int iM23674j = m23674j(dbAdapter);
        f20032g.info("Total records remaining after cleanup: " + iM23674j);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m23669e(TimePeriod timePeriod, DatabaseAdapter dbAdapter) {
        long jLongValue;
        Long lMo19269a;
        try {
            Logger2 logger2 = f20032g;
            logger2.info("Checking period " + timePeriod);
            RowIterator rowIteratorM15359a = dbAdapter.mo19230R(StatisticsTableInfo.f20041c, Indent.m7111g("SELECT SUM(bytes_received) as total_sum FROM statistics WHERE average_time >= " + timePeriod.getStart() + " AND average_time < " + timePeriod.getEnd())).m15359a();
            if (rowIteratorM15359a != null) {
                try {
                    Row2 row2Mo19273X = rowIteratorM15359a.mo19273X();
                    jLongValue = (row2Mo19273X == null || (lMo19269a = row2Mo19273X.mo19269a("total_sum")) == null) ? 0L : lMo19269a.longValue();
                    Unit unit = Unit.f18551a;
                    AutoCloseableJVM.m26383a(rowIteratorM15359a, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AutoCloseableJVM.m26383a(rowIteratorM15359a, th);
                        throw th2;
                    }
                }
            } else {
                jLongValue = 0;
            }
            long end = (timePeriod.getEnd() - timePeriod.getStart()) / ((long) dateCalculations.MILLIS_PER_DAY);
            logger2.info("Total bytes received: " + jLongValue + ". Days in period: " + end);
            if (end > 0) {
                jLongValue /= end;
            }
            logger2.info("Daily average Mb: " + (jLongValue / ((long) 1048576)) + ". Limit Mb: 71680");
            if (jLongValue < 75161927680L) {
                return false;
            }
        } catch (SQLiteException e9) {
            f20032g.warn("SQLiteException while querying statistics table", e9);
        } catch (Exception e10) {
            f20032g.error("General error while querying statistics table, skipping the cleanup", e10);
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final AdaptationResult m23670f() {
        DatabaseAdapter databaseAdapterMo21178c = getAdapterFactory().mo21178c(new DatabaseInfo(m23671g().mo18832q().mo22546b("databases").mo22546b("base.db")));
        if (m23673i("statistics", databaseAdapterMo21178c) > 0) {
            m23668d(databaseAdapterMo21178c);
            return AdaptationResult.a.f19660a;
        }
        f20032g.info("Statistics table is empty, no cleanup needed");
        return AdaptationResult.a.f19660a;
    }

    /* JADX INFO: renamed from: g */
    public final InterfaceC6790a m23671g() {
        return (InterfaceC6790a) this.fsAdapter.getValue();
    }

    /* JADX INFO: renamed from: h */
    public final long m23672h(DatabaseAdapter dbAdapter) {
        Long lMo19269a;
        try {
            RowIterator rowIteratorM15359a = dbAdapter.mo19230R(StatisticsTableInfo.f20041c, "SELECT MIN(average_time) as oldest_timestamp FROM statistics").m15359a();
            if (rowIteratorM15359a == null) {
                return 0L;
            }
            try {
                Row2 row2Mo19273X = rowIteratorM15359a.mo19273X();
                long jLongValue = (row2Mo19273X == null || (lMo19269a = row2Mo19273X.mo19269a("oldest_timestamp")) == null) ? 0L : lMo19269a.longValue();
                Unit unit = Unit.f18551a;
                AutoCloseableJVM.m26383a(rowIteratorM15359a, null);
                return jLongValue;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AutoCloseableJVM.m26383a(rowIteratorM15359a, th);
                    throw th2;
                }
            }
        } catch (Exception e9) {
            f20032g.error("Error while querying statistics table", e9);
            return 0L;
        }
    }

    /* JADX INFO: renamed from: i */
    public final int m23673i(String tableName, DatabaseAdapter dbAdapter) {
        Integer numMo19270b;
        try {
            RowIterator rowIteratorM15359a = dbAdapter.mo19230R(StatisticsTableInfo.f20041c, "SELECT COUNT(*) as row_count FROM " + tableName).m15359a();
            int iIntValue = 0;
            if (rowIteratorM15359a == null) {
                return 0;
            }
            try {
                Row2 row2Mo19273X = rowIteratorM15359a.mo19273X();
                if (row2Mo19273X != null && (numMo19270b = row2Mo19273X.mo19270b("row_count")) != null) {
                    iIntValue = numMo19270b.intValue();
                }
                Unit unit = Unit.f18551a;
                AutoCloseableJVM.m26383a(rowIteratorM15359a, null);
                return iIntValue;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AutoCloseableJVM.m26383a(rowIteratorM15359a, th);
                    throw th2;
                }
            }
        } catch (Exception e9) {
            f20032g.error("Error while querying statistics table", e9);
            return -1;
        }
    }

    /* JADX INFO: renamed from: j */
    public final int m23674j(DatabaseAdapter dbAdapter) {
        Integer numMo19270b;
        int iIntValue = 0;
        try {
            RowIterator rowIteratorM15359a = dbAdapter.mo19230R(StatisticsTableInfo.f20041c, "SELECT COUNT(*) as total_count FROM statistics").m15359a();
            if (rowIteratorM15359a != null) {
                try {
                    Row2 row2Mo19273X = rowIteratorM15359a.mo19273X();
                    if (row2Mo19273X != null && (numMo19270b = row2Mo19273X.mo19270b("total_count")) != null) {
                        iIntValue = numMo19270b.intValue();
                    }
                    Unit unit = Unit.f18551a;
                    AutoCloseableJVM.m26383a(rowIteratorM15359a, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AutoCloseableJVM.m26383a(rowIteratorM15359a, th);
                        throw th2;
                    }
                }
            }
        } catch (Exception e9) {
            f20032g.error("Error getting total record count", e9);
        }
        return iIntValue;
    }

    /* JADX INFO: renamed from: k */
    public final void m23675k(List<TimePeriod> periods, DatabaseAdapter dbAdapter) {
        if (periods.isEmpty()) {
            return;
        }
        Logger2 logger2 = f20032g;
        logger2.info("Removing " + periods.size() + " problematic time periods");
        String str = "statistics_temp_" + System.currentTimeMillis();
        try {
            dbAdapter.mo19227F0("BEGIN TRANSACTION");
            dbAdapter.mo19227F0("ALTER TABLE statistics RENAME TO " + str);
            dbAdapter.mo19227F0("CREATE TABLE statistics AS SELECT * FROM " + str + " WHERE 0=1");
            dbAdapter.mo19227F0("INSERT INTO statistics SELECT * FROM " + str + " WHERE " + _Collections.m21932v0(periods, " AND ", null, null, 0, null, d.f20038e, 30, null));
            StringBuilder sb = new StringBuilder();
            sb.append("DROP TABLE IF EXISTS ");
            sb.append(str);
            dbAdapter.mo19227F0(sb.toString());
            dbAdapter.mo19227F0("COMMIT");
            logger2.info("Successfully removed invalid time periods");
        } catch (Exception e9) {
            f20032g.error("Failed to remove invalid data: " + e9.getMessage(), e9);
            dbAdapter.mo19227F0("ROLLBACK");
            m23676l(str, dbAdapter);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m23676l(String tempTableName, DatabaseAdapter dbAdapter) {
        try {
            e eVar = new e(dbAdapter);
            if (!eVar.invoke(tempTableName).booleanValue()) {
                f20032g.info("Recovery not needed, temp table doesn't exist");
                return;
            }
            if (eVar.invoke("statistics").booleanValue()) {
                f20032g.info("Dropping partially recreated main table");
                dbAdapter.mo19228G0(StatisticsTableInfo.f20041c);
            }
            dbAdapter.mo19227F0("ALTER TABLE " + tempTableName + " RENAME TO statistics");
            f20032g.info("Recovery successful");
        } catch (Exception e9) {
            f20032g.error("Recovery failed: " + e9.getMessage(), e9);
        }
    }
}
