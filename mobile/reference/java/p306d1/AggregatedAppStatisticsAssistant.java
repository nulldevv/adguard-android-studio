package p306d1;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.ArrayList;
import java.util.List;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p022C1.StatisticsTable;
import p116L5.TimeRangeUnit6;
import p139N8.Indent;
import p288c1.AggregatedAppStatistics;
import p288c1.StatisticsDataResolver;
import p323e7.Unit;
import p353h4.Row2;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: d1.a, reason: use source file name */
/* JADX INFO: compiled from: AggregatedAppStatisticsAssistant.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00122\u00020\u0001:\u0002\u0014\u0016B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012$\u0010\t\u001a \u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0004\u0012\u00020\b0\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R2\u0010\t\u001a \u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0004\u0012\u00020\b0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m34209d2 = {"Ld1/a;", "", "Lc1/l;", "statisticsDataResolver", "Lkotlin/Function2;", "", "Lkotlin/Function1;", "Lh4/e;", "Le7/E;", "databaseRowAccess", "<init>", "(Lc1/l;Lkotlin/jvm/functions/Function2;)V", "LL5/l;", TypedValues.Cycle.S_WAVE_PERIOD, "", "Lc1/a;", DateTokenConverter.CONVERTER_KEY, "(LL5/l;)Ljava/util/List;", "c", "(LL5/l;)Ljava/lang/String;", "a", "Lc1/l;", "b", "Lkotlin/jvm/functions/Function2;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AggregatedAppStatisticsAssistant {

    /* JADX INFO: renamed from: d */
    public static final Logger2 f26576d = LoggerFactory.f756a.m1215b(Reflection.m34216b(AggregatedAppStatisticsAssistant.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final StatisticsDataResolver statisticsDataResolver;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Function2<String, Function1<? super Row2, Unit>, Unit> databaseRowAccess;

    /* JADX INFO: renamed from: d1.a$b */
    /* JADX INFO: compiled from: AggregatedAppStatisticsAssistant.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m34209d2 = {"Ld1/a$b;", "", "", "", Action.KEY_ATTRIBUTE, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getKey", "()Ljava/lang/String;", "ColumnPackageName", "ColumnNetworkType", "ColumnBlockedAds", "ColumnBlockedTrackers", "ColumnTotalRequests", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum b {
        ColumnPackageName("packageName"),
        ColumnNetworkType("networkType"),
        ColumnBlockedAds("blockedAds"),
        ColumnBlockedTrackers("blockedTrackers"),
        ColumnTotalRequests("totalRequests");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());
        private final String key;

        b(String str) {
            this.key = str;
        }

        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }

        public String getKey() {
            return this.key;
        }
    }

    /* JADX INFO: renamed from: d1.a$c */
    /* JADX INFO: compiled from: AggregatedAppStatisticsAssistant.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lh4/e;", "row", "Le7/E;", "a", "(Lh4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<Row2, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ArrayList<AggregatedAppStatistics> f26580i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ArrayList<AggregatedAppStatistics> arrayList) {
            super(1);
            this.f26580i = arrayList;
        }

        /* JADX INFO: renamed from: a */
        public final void m26338a(Row2 row) {
            Intrinsics3.m34267g(row, "row");
            try {
                String strMo29552d = row.mo29552d(b.ColumnPackageName.getKey());
                Integer numMo29550b = row.mo29550b(b.ColumnNetworkType.getKey());
                if (strMo29552d != null && numMo29550b != null) {
                    Long lMo29549a = row.mo29549a(b.ColumnBlockedAds.getKey());
                    long jLongValue = lMo29549a != null ? lMo29549a.longValue() : 0L;
                    Long lMo29549a2 = row.mo29549a(b.ColumnBlockedTrackers.getKey());
                    long jLongValue2 = lMo29549a2 != null ? lMo29549a2.longValue() : 0L;
                    Long lMo29549a3 = row.mo29549a(b.ColumnTotalRequests.getKey());
                    this.f26580i.add(new AggregatedAppStatistics(strMo29552d, AggregatedAppStatisticsAssistant.this.statisticsDataResolver.mo16089a(numMo29550b.intValue()), jLongValue, jLongValue2, lMo29549a3 != null ? lMo29549a3.longValue() : 0L));
                }
            } catch (Throwable th) {
                AggregatedAppStatisticsAssistant.f26576d.error("An error occurred while accessing the cursor's row", th);
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Row2 row2) {
            m26338a(row2);
            return Unit.f31232a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AggregatedAppStatisticsAssistant(StatisticsDataResolver statisticsDataResolver, Function2<? super String, ? super Function1<? super Row2, Unit>, Unit> databaseRowAccess) {
        Intrinsics3.m34267g(statisticsDataResolver, "statisticsDataResolver");
        Intrinsics3.m34267g(databaseRowAccess, "databaseRowAccess");
        this.statisticsDataResolver = statisticsDataResolver;
        this.databaseRowAccess = databaseRowAccess;
    }

    /* JADX INFO: renamed from: c */
    public final String m26336c(TimeRangeUnit6 period) {
        StatisticsTable statisticsTable = StatisticsTable.ColumnPackageName;
        String key = statisticsTable.getKey();
        String key2 = b.ColumnPackageName.getKey();
        StatisticsTable statisticsTable2 = StatisticsTable.ColumnNetworkType;
        return Indent.m8965g("\n            SELECT\n                " + key + "            AS " + key2 + ",\n                " + statisticsTable2.getKey() + "            AS " + b.ColumnNetworkType.getKey() + ",\n                SUM(" + StatisticsTable.ColumnBlockedAds.getKey() + ")        AS " + b.ColumnBlockedAds.getKey() + ",\n                SUM(" + StatisticsTable.ColumnBlockedTrackers.getKey() + ")   AS " + b.ColumnBlockedTrackers.getKey() + ",\n                SUM(" + StatisticsTable.ColumnTotalRequests.getKey() + ")     AS " + b.ColumnTotalRequests.getKey() + "\n            FROM " + StatisticsTable.TableName.getKey() + "\n            WHERE " + StatisticsTable.ColumnAverageTime.getKey() + " BETWEEN " + period.getFrom() + " AND " + period.getTo() + "\n            GROUP BY " + statisticsTable.getKey() + ", " + statisticsTable2.getKey() + "\n        ");
    }

    /* JADX INFO: renamed from: d */
    public final List<AggregatedAppStatistics> m26337d(TimeRangeUnit6 period) {
        Intrinsics3.m34267g(period, "period");
        f26576d.debug("Request 'get aggregated app statistics from " + period.getFrom() + " to " + period.getTo() + " for range " + period + "' received");
        ArrayList arrayList = new ArrayList();
        this.databaseRowAccess.mo40893invoke(m26336c(period), new c(arrayList));
        return arrayList;
    }
}
