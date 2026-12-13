package p514w0;

import android.content.Context;
import android.database.sqlite.SQLiteException;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.List;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import kotlinx.datetime.Instant;
import kotlinx.datetime.TimeZoneJvm2;
import kotlinx.datetime.TimeZoneKt;
import kotlinx.datetime.internal.dateCalculations;
import p022C1.StatisticsTableInfo;
import p116L5.TimeCalculator;
import p139N8.Indent;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7._Collections;
import p353h4.DatabaseAdapter;
import p353h4.DatabaseInfo;
import p353h4.Row2;
import p353h4.RowIterator;
import p397l4.InterfaceC9494c;
import p419n4.Adaptation;
import p419n4.AdaptationResult;
import p419n4.InterfaceC9676g;
import p466r7.AutoCloseableJVM;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: w0.a, reason: use source file name */
/* JADX INFO: compiled from: Adaptation_N88.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u000b2\u00020\u0001:\u0002\t-B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0018\u001a\u00020\u000e2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00110\u00162\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020!2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\"\u0010#J\u001f\u0010%\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020\u001a2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010'R\u001b\u0010,\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010)\u001a\u0004\b*\u0010+¨\u0006."}, m34209d2 = {"Lw0/a;", "Ln4/a;", "Ln4/g;", "adapterFactory", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Ln4/g;Landroid/content/Context;)V", "Ln4/b;", "a", "()Ln4/b;", "f", "Lh4/a;", "dbAdapter", "Le7/E;", DateTokenConverter.CONVERTER_KEY, "(Lh4/a;)V", "Lw0/a$b;", "timePeriod", "", "e", "(Lw0/a$b;Lh4/a;)Z", "", "periods", "k", "(Ljava/util/List;Lh4/a;)V", "", "tempTableName", "l", "(Ljava/lang/String;Lh4/a;)V", "", "j", "(Lh4/a;)I", "", "h", "(Lh4/a;)J", "tableName", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;Lh4/a;)I", "Landroid/content/Context;", "Ll4/c;", "Le7/g;", "g", "()Ll4/c;", "fsAdapter", "b", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class Adaptation_N88 extends Adaptation {

    /* JADX INFO: renamed from: g */
    public static final Logger2 f41345g = LoggerFactory.f756a.m1215b(Reflection.m34216b(Adaptation_N88.class));

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Lazy5 fsAdapter;

    /* JADX INFO: renamed from: w0.a$b, reason: from toString */
    /* JADX INFO: compiled from: Adaptation_N88.kt */
    @Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\u0014¨\u0006\u0015"}, m34209d2 = {"Lw0/a$b;", "", "", "start", "end", "<init>", "(JJ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "b", "()J", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class TimePeriod {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final long start;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final long end;

        public TimePeriod(long j10, long j11) {
            this.start = j10;
            this.end = j11;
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

    /* JADX INFO: renamed from: w0.a$c */
    /* JADX INFO: compiled from: Adaptation_N88.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Ll4/c;", "a", "()Ll4/c;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<InterfaceC9494c> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC9676g f41350e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC9676g interfaceC9676g) {
            super(0);
            this.f41350e = interfaceC9676g;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC9494c invoke() {
            return this.f41350e.getFsAdapter();
        }
    }

    /* JADX INFO: renamed from: w0.a$d */
    /* JADX INFO: compiled from: Adaptation_N88.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lw0/a$b;", "it", "", "a", "(Lw0/a$b;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<TimePeriod, CharSequence> {

        /* JADX INFO: renamed from: e */
        public static final d f41351e = new d();

        public d() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(TimePeriod it) {
            Intrinsics3.m34267g(it, "it");
            return "(average_time < " + it.getStart() + " OR average_time >= " + it.getEnd() + ")";
        }
    }

    /* JADX INFO: renamed from: w0.a$e */
    /* JADX INFO: compiled from: Adaptation_N88.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"<no name provided>", "", Action.NAME_ATTRIBUTE, "", "invoke", "(Ljava/lang/String;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class e extends Lambda implements Function1<String, Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ DatabaseAdapter f41352e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(DatabaseAdapter databaseAdapter) {
            super(1);
            this.f41352e = databaseAdapter;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public final Boolean invoke(String name) throws Exception {
            Intrinsics3.m34267g(name, "name");
            RowIterator rowIteratorM27612a = this.f41352e.mo635A(StatisticsTableInfo.f681c, "SELECT name FROM sqlite_master WHERE type='table' AND name='" + name + "'").m27612a();
            boolean z9 = false;
            if (rowIteratorM27612a != null) {
                try {
                    z9 = rowIteratorM27612a.mo29553V() != null;
                    Unit unit = Unit.f31232a;
                    AutoCloseableJVM.m37778a(rowIteratorM27612a, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AutoCloseableJVM.m37778a(rowIteratorM27612a, th);
                        throw th2;
                    }
                }
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Adaptation_N88(InterfaceC9676g adapterFactory, Context context) {
        super(adapterFactory);
        Intrinsics3.m34267g(adapterFactory, "adapterFactory");
        Intrinsics3.m34267g(context, "context");
        this.context = context;
        this.fsAdapter = LazyJVM.m27662b(new c(adapterFactory));
    }

    @Override // p419n4.Adaptation
    /* JADX INFO: renamed from: a */
    public AdaptationResult mo16a() {
        f41345g.info("Applying adaptation N88: fixing statistics with abnormally large values");
        return m39453f();
    }

    /* JADX INFO: renamed from: d */
    public final void m39451d(DatabaseAdapter dbAdapter) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        TimeCalculator timeCalculator = TimeCalculator.f6678a;
        long jM7714a = timeCalculator.m7714a(jCurrentTimeMillis, -1);
        long jM7714a2 = timeCalculator.m7714a(jCurrentTimeMillis, -7);
        long jM7714a3 = timeCalculator.m7714a(jCurrentTimeMillis, -30);
        Logger2 logger2 = f41345g;
        logger2.info("Time boundaries: now=" + jCurrentTimeMillis + ", dayAgo=" + jM7714a + ", weekAgo=" + jM7714a2 + ", monthAgo=" + jM7714a3);
        long jM39455h = m39455h(dbAdapter);
        StringBuilder sb = new StringBuilder();
        sb.append("Oldest record timestamp: ");
        sb.append(jM39455h);
        logger2.info(sb.toString());
        List listM28630s = Collections4.m28630s(new TimePeriod(jM7714a2, jM7714a), new TimePeriod(jM7714a3, jM7714a2));
        if (jM39455h < jM7714a3) {
            listM28630s.add(new TimePeriod(jM39455h, jM7714a3));
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM28630s) {
            if (m39452e((TimePeriod) obj, dbAdapter)) {
                arrayList.add(obj);
            }
        }
        m39458k(arrayList, dbAdapter);
        int iM39457j = m39457j(dbAdapter);
        f41345g.info("Total records remaining after cleanup: " + iM39457j);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m39452e(TimePeriod timePeriod, DatabaseAdapter dbAdapter) {
        long jLongValue;
        Long lMo29549a;
        try {
            Logger2 logger2 = f41345g;
            logger2.info("Checking period " + timePeriod);
            RowIterator rowIteratorM27612a = dbAdapter.mo635A(StatisticsTableInfo.f681c, Indent.m8965g("SELECT SUM(bytes_received) as total_sum FROM statistics WHERE average_time >= " + timePeriod.getStart() + " AND average_time < " + timePeriod.getEnd())).m27612a();
            if (rowIteratorM27612a != null) {
                try {
                    Row2 row2Mo29553V = rowIteratorM27612a.mo29553V();
                    jLongValue = (row2Mo29553V == null || (lMo29549a = row2Mo29553V.mo29549a("total_sum")) == null) ? 0L : lMo29549a.longValue();
                    Unit unit = Unit.f31232a;
                    AutoCloseableJVM.m37778a(rowIteratorM27612a, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AutoCloseableJVM.m37778a(rowIteratorM27612a, th);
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
        } catch (SQLiteException e10) {
            f41345g.warn("SQLiteException while querying statistics table", e10);
        } catch (Exception e11) {
            f41345g.error("General error while querying statistics table, skipping the cleanup", e11);
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final AdaptationResult m39453f() {
        DatabaseAdapter databaseAdapterMo9076a = getAdapterFactory().mo9076a(new DatabaseInfo(m39454g().getVirtualRootDir().mo34367b("databases").mo34367b("base.db")));
        if (m39456i("statistics", databaseAdapterMo9076a) > 0) {
            m39451d(databaseAdapterMo9076a);
            return AdaptationResult.a.f37562a;
        }
        f41345g.info("Statistics table is empty, no cleanup needed");
        return AdaptationResult.a.f37562a;
    }

    /* JADX INFO: renamed from: g */
    public final InterfaceC9494c m39454g() {
        return (InterfaceC9494c) this.fsAdapter.getValue();
    }

    /* JADX INFO: renamed from: h */
    public final long m39455h(DatabaseAdapter dbAdapter) {
        Long lMo29549a;
        try {
            RowIterator rowIteratorM27612a = dbAdapter.mo635A(StatisticsTableInfo.f681c, "SELECT MIN(average_time) as oldest_timestamp FROM statistics").m27612a();
            if (rowIteratorM27612a == null) {
                return 0L;
            }
            try {
                Row2 row2Mo29553V = rowIteratorM27612a.mo29553V();
                long jLongValue = (row2Mo29553V == null || (lMo29549a = row2Mo29553V.mo29549a("oldest_timestamp")) == null) ? 0L : lMo29549a.longValue();
                Unit unit = Unit.f31232a;
                AutoCloseableJVM.m37778a(rowIteratorM27612a, null);
                return jLongValue;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AutoCloseableJVM.m37778a(rowIteratorM27612a, th);
                    throw th2;
                }
            }
        } catch (Exception e10) {
            f41345g.error("Error while querying statistics table", e10);
            return 0L;
        }
    }

    /* JADX INFO: renamed from: i */
    public final int m39456i(String tableName, DatabaseAdapter dbAdapter) {
        Integer numMo29550b;
        try {
            RowIterator rowIteratorM27612a = dbAdapter.mo635A(StatisticsTableInfo.f681c, "SELECT COUNT(*) as row_count FROM " + tableName).m27612a();
            int iIntValue = 0;
            if (rowIteratorM27612a == null) {
                return 0;
            }
            try {
                Row2 row2Mo29553V = rowIteratorM27612a.mo29553V();
                if (row2Mo29553V != null && (numMo29550b = row2Mo29553V.mo29550b("row_count")) != null) {
                    iIntValue = numMo29550b.intValue();
                }
                Unit unit = Unit.f31232a;
                AutoCloseableJVM.m37778a(rowIteratorM27612a, null);
                return iIntValue;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AutoCloseableJVM.m37778a(rowIteratorM27612a, th);
                    throw th2;
                }
            }
        } catch (Exception e10) {
            f41345g.error("Error while querying statistics table", e10);
            return -1;
        }
    }

    /* JADX INFO: renamed from: j */
    public final int m39457j(DatabaseAdapter dbAdapter) {
        Integer numMo29550b;
        int iIntValue = 0;
        try {
            RowIterator rowIteratorM27612a = dbAdapter.mo635A(StatisticsTableInfo.f681c, "SELECT COUNT(*) as total_count FROM statistics").m27612a();
            if (rowIteratorM27612a != null) {
                try {
                    Row2 row2Mo29553V = rowIteratorM27612a.mo29553V();
                    if (row2Mo29553V != null && (numMo29550b = row2Mo29553V.mo29550b("total_count")) != null) {
                        iIntValue = numMo29550b.intValue();
                    }
                    Unit unit = Unit.f31232a;
                    AutoCloseableJVM.m37778a(rowIteratorM27612a, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AutoCloseableJVM.m37778a(rowIteratorM27612a, th);
                        throw th2;
                    }
                }
            }
        } catch (Exception e10) {
            f41345g.error("Error getting total record count", e10);
        }
        return iIntValue;
    }

    /* JADX INFO: renamed from: k */
    public final void m39458k(List<TimePeriod> periods, DatabaseAdapter dbAdapter) {
        if (periods.isEmpty()) {
            return;
        }
        Logger2 logger2 = f41345g;
        logger2.info("Removing " + periods.size() + " problematic time periods");
        String str = "statistics_temp_" + System.currentTimeMillis();
        try {
            dbAdapter.mo639M0("BEGIN TRANSACTION");
            dbAdapter.mo639M0("ALTER TABLE statistics RENAME TO " + str);
            dbAdapter.mo639M0("CREATE TABLE statistics AS SELECT * FROM " + str + " WHERE 0=1");
            dbAdapter.mo639M0("INSERT INTO statistics SELECT * FROM " + str + " WHERE " + _Collections.m28223u0(periods, " AND ", null, null, 0, null, d.f41351e, 30, null));
            StringBuilder sb = new StringBuilder();
            sb.append("DROP TABLE IF EXISTS ");
            sb.append(str);
            dbAdapter.mo639M0(sb.toString());
            dbAdapter.mo639M0("COMMIT");
            logger2.info("Successfully removed invalid time periods");
        } catch (Exception e10) {
            f41345g.error("Failed to remove invalid data: " + e10.getMessage(), e10);
            dbAdapter.mo639M0("ROLLBACK");
            m39459l(str, dbAdapter);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m39459l(String tempTableName, DatabaseAdapter dbAdapter) {
        try {
            e eVar = new e(dbAdapter);
            if (!eVar.invoke(tempTableName).booleanValue()) {
                f41345g.info("Recovery not needed, temp table doesn't exist");
                return;
            }
            if (eVar.invoke("statistics").booleanValue()) {
                f41345g.info("Dropping partially recreated main table");
                dbAdapter.mo655m0(StatisticsTableInfo.f681c);
            }
            dbAdapter.mo639M0("ALTER TABLE " + tempTableName + " RENAME TO statistics");
            f41345g.info("Recovery successful");
        } catch (Exception e10) {
            f41345g.error("Recovery failed: " + e10.getMessage(), e10);
        }
    }
}
