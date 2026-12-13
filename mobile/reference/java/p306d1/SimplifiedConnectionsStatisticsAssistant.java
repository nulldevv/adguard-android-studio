package p306d1;

import android.icu.util.TimeZone;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.text.SimpleDateFormat;
import java.util.Date;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p022C1.StatisticsTable;
import p056F5.Localization;
import p116L5.TimeRangeUnit3;
import p116L5.TimeRangeUnit4;
import p116L5.TimeRangeUnit5;
import p116L5.TimeRangeUnit6;
import p139N8.Indent;
import p288c1.StatisticsDataResolver;
import p323e7.Tuples;
import p323e7.Tuples3;
import p323e7.Unit;
import p350h1.SimplifiedConnectionsStatisticsReducer;
import p353h4.Row2;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: d1.i, reason: use source file name */
/* JADX INFO: compiled from: SimplifiedConnectionsStatisticsAssistant.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u00182\u00020\u0001:\u0002\u001a\u001cB=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012$\u0010\u000b\u001a \u0012\u0004\u0012\u00020\u0007\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b\u0012\u0004\u0012\u00020\n0\u0006¢\u0006\u0004\b\f\u0010\rJ=\u0010\u0018\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR2\u0010\u000b\u001a \u0012\u0004\u0012\u00020\u0007\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b\u0012\u0004\u0012\u00020\n0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, m34209d2 = {"Ld1/i;", "", "LF5/f;", "localization", "Lc1/l;", "statisticsDataResolver", "Lkotlin/Function2;", "", "Lkotlin/Function1;", "Lh4/e;", "Le7/E;", "databaseRowAccess", "<init>", "(LF5/f;Lc1/l;Lkotlin/jvm/functions/Function2;)V", "", "dnsStatistics", "", "minAvgTime", "maxAvgTime", "now", "Lh1/c;", "simplifiedConnectionsStatisticsReducer", "LL5/l;", "timeRangeUnit", DateTokenConverter.CONVERTER_KEY, "(ZJJJLh1/c;LL5/l;)V", "a", "LF5/f;", "b", "Lc1/l;", "c", "Lkotlin/jvm/functions/Function2;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class SimplifiedConnectionsStatisticsAssistant {

    /* JADX INFO: renamed from: e */
    public static final Logger2 f26644e = LoggerFactory.f756a.m1215b(Reflection.m34216b(SimplifiedConnectionsStatisticsAssistant.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Localization localization;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final StatisticsDataResolver statisticsDataResolver;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Function2<String, Function1<? super Row2, Unit>, Unit> databaseRowAccess;

    /* JADX INFO: renamed from: d1.i$b */
    /* JADX INFO: compiled from: SimplifiedConnectionsStatisticsAssistant.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, m34209d2 = {"Ld1/i$b;", "", "", "", Action.KEY_ATTRIBUTE, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getKey", "()Ljava/lang/String;", "ColumnTimeGroup", "ColumnTotalBytesSent", "ColumnTotalBytesReceived", "ColumnTotalBytesSaved", "ColumnTotalBlockedAds", "ColumnTotalBlockedThreats", "ColumnTotalBlockedTrackers", "ColumnTotalRequests", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum b {
        ColumnTimeGroup("time_group"),
        ColumnTotalBytesSent("total_bytes_sent"),
        ColumnTotalBytesReceived("total_bytes_received"),
        ColumnTotalBytesSaved("total_bytes_saved"),
        ColumnTotalBlockedAds("total_blocked_ads"),
        ColumnTotalBlockedThreats("total_blocked_threats"),
        ColumnTotalBlockedTrackers("total_blocked_trackers"),
        ColumnTotalRequests("total_requests");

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

    /* JADX INFO: renamed from: d1.i$c */
    /* JADX INFO: compiled from: SimplifiedConnectionsStatisticsAssistant.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lh4/e;", "row", "Le7/E;", "a", "(Lh4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<Row2, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f26648e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ SimplifiedConnectionsStatisticsAssistant f26649i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ SimplifiedConnectionsStatisticsReducer f26650j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ boolean f26651k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ long f26652l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, SimplifiedConnectionsStatisticsAssistant simplifiedConnectionsStatisticsAssistant, SimplifiedConnectionsStatisticsReducer simplifiedConnectionsStatisticsReducer, boolean z9, long j10) {
            super(1);
            this.f26648e = str;
            this.f26649i = simplifiedConnectionsStatisticsAssistant;
            this.f26650j = simplifiedConnectionsStatisticsReducer;
            this.f26651k = z9;
            this.f26652l = j10;
        }

        /* JADX INFO: renamed from: a */
        public final void m26370a(Row2 row) {
            Intrinsics3.m34267g(row, "row");
            try {
                Integer numMo29550b = row.mo29550b(StatisticsTable.ColumnNetworkType.getKey());
                String strMo29552d = row.mo29552d(b.ColumnTimeGroup.getKey());
                if (numMo29550b != null && strMo29552d != null) {
                    Long lMo29549a = row.mo29549a(b.ColumnTotalBytesSent.getKey());
                    long jLongValue = lMo29549a != null ? lMo29549a.longValue() : 0L;
                    Long lMo29549a2 = row.mo29549a(b.ColumnTotalBytesReceived.getKey());
                    long jLongValue2 = lMo29549a2 != null ? lMo29549a2.longValue() : 0L;
                    Long lMo29549a3 = row.mo29549a(b.ColumnTotalBytesSaved.getKey());
                    long jLongValue3 = lMo29549a3 != null ? lMo29549a3.longValue() : 0L;
                    Long lMo29549a4 = row.mo29549a(b.ColumnTotalBlockedAds.getKey());
                    long jLongValue4 = lMo29549a4 != null ? lMo29549a4.longValue() : 0L;
                    Long lMo29549a5 = row.mo29549a(b.ColumnTotalBlockedThreats.getKey());
                    long jLongValue5 = lMo29549a5 != null ? lMo29549a5.longValue() : 0L;
                    Long lMo29549a6 = row.mo29549a(b.ColumnTotalBlockedTrackers.getKey());
                    long jLongValue6 = lMo29549a6 != null ? lMo29549a6.longValue() : 0L;
                    Long lMo29549a7 = row.mo29549a(b.ColumnTotalRequests.getKey());
                    long jLongValue7 = lMo29549a7 != null ? lMo29549a7.longValue() : 0L;
                    Date date = new SimpleDateFormat(this.f26648e, this.f26649i.localization.m3187a().getLocale().getPlatformLocale()).parse(strMo29552d);
                    if (date != null) {
                        this.f26650j.m29493j(this.f26651k, this.f26649i.statisticsDataResolver.mo16089a(numMo29550b.intValue()), jLongValue, jLongValue2, jLongValue3, jLongValue4, jLongValue5, jLongValue6, jLongValue7, date.getTime(), this.f26652l);
                    }
                }
            } catch (Throwable th) {
                SimplifiedConnectionsStatisticsAssistant.f26644e.error("An error occurred while accessing the cursor's row", th);
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Row2 row2) {
            m26370a(row2);
            return Unit.f31232a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SimplifiedConnectionsStatisticsAssistant(Localization localization, StatisticsDataResolver statisticsDataResolver, Function2<? super String, ? super Function1<? super Row2, Unit>, Unit> databaseRowAccess) {
        Intrinsics3.m34267g(localization, "localization");
        Intrinsics3.m34267g(statisticsDataResolver, "statisticsDataResolver");
        Intrinsics3.m34267g(databaseRowAccess, "databaseRowAccess");
        this.localization = localization;
        this.statisticsDataResolver = statisticsDataResolver;
        this.databaseRowAccess = databaseRowAccess;
    }

    /* JADX INFO: renamed from: d */
    public final void m26369d(boolean dnsStatistics, long minAvgTime, long maxAvgTime, long now, SimplifiedConnectionsStatisticsReducer simplifiedConnectionsStatisticsReducer, TimeRangeUnit6 timeRangeUnit) {
        int rawOffset;
        String str;
        Tuples tuplesM27680a;
        Intrinsics3.m34267g(simplifiedConnectionsStatisticsReducer, "simplifiedConnectionsStatisticsReducer");
        Intrinsics3.m34267g(timeRangeUnit, "timeRangeUnit");
        f26644e.debug("Request 'inflate reducers from " + minAvgTime + " to " + maxAvgTime + ", for " + (dnsStatistics ? "DNS package name" : "not DNS package name") + "' received");
        try {
            rawOffset = TimeZone.getDefault().getRawOffset() / 3600000;
        } catch (Throwable th) {
            f26644e.debug("Failed to get UTC offset", th);
            rawOffset = 0;
        }
        if (rawOffset == 0) {
            str = "";
        } else if (rawOffset > 0) {
            str = ", '+" + rawOffset + " hours'";
        } else {
            str = ", '" + rawOffset + " hours'";
        }
        if (timeRangeUnit instanceof TimeRangeUnit3) {
            tuplesM27680a = Tuples3.m27680a("strftime('%Y-%m-%d %H:00:00', " + StatisticsTable.ColumnAverageTime.getKey() + " / 1000, 'unixepoch')", "yyyy-MM-dd HH:mm:ss");
        } else if (timeRangeUnit instanceof TimeRangeUnit5) {
            StatisticsTable statisticsTable = StatisticsTable.ColumnAverageTime;
            tuplesM27680a = Tuples3.m27680a("strftime('%Y-%m-%d %H:00:00', " + statisticsTable.getKey() + " / 1000 - (" + statisticsTable.getKey() + " / 1000 % 21600), 'unixepoch'" + str + ")", "yyyy-MM-dd HH:mm:ss");
        } else if (timeRangeUnit instanceof TimeRangeUnit4) {
            tuplesM27680a = Tuples3.m27680a("strftime('%Y-%m-%d', " + StatisticsTable.ColumnAverageTime.getKey() + " / 1000, 'unixepoch'" + str + ")", "yyyy-MM-dd");
        } else {
            tuplesM27680a = Tuples3.m27680a("strftime('%Y-%m', " + StatisticsTable.ColumnAverageTime.getKey() + " / 1000, 'unixepoch'" + str + ")", "yyyy-MM");
        }
        String str2 = (String) tuplesM27680a.m27664a();
        String str3 = (String) tuplesM27680a.m27665b();
        StatisticsTable statisticsTable2 = StatisticsTable.ColumnNetworkType;
        String key = statisticsTable2.getKey();
        String key2 = b.ColumnTimeGroup.getKey();
        String key3 = StatisticsTable.ColumnBytesSent.getKey();
        String key4 = b.ColumnTotalBytesSent.getKey();
        String key5 = StatisticsTable.ColumnBytesReceived.getKey();
        String key6 = b.ColumnTotalBytesReceived.getKey();
        String key7 = StatisticsTable.ColumnBytesSaved.getKey();
        String key8 = b.ColumnTotalBytesSaved.getKey();
        String key9 = StatisticsTable.ColumnBlockedAds.getKey();
        String key10 = b.ColumnTotalBlockedAds.getKey();
        String key11 = StatisticsTable.ColumnBlockedThreats.getKey();
        String key12 = b.ColumnTotalBlockedThreats.getKey();
        String key13 = StatisticsTable.ColumnBlockedTrackers.getKey();
        String key14 = b.ColumnTotalBlockedTrackers.getKey();
        String key15 = StatisticsTable.ColumnTotalRequests.getKey();
        String key16 = b.ColumnTotalRequests.getKey();
        String key17 = StatisticsTable.TableName.getKey();
        String key18 = StatisticsTable.ColumnAverageTime.getKey();
        String key19 = StatisticsTable.ColumnPackageName.getKey();
        String str4 = dnsStatistics ? "=" : "!=";
        this.databaseRowAccess.mo40893invoke(Indent.m8965g("\n            SELECT\n                " + key + ",\n                " + str2 + "                                      AS " + key2 + ",\n                SUM(" + key3 + ")         AS " + key4 + ",\n                SUM(" + key5 + ")     AS " + key6 + ",\n                SUM(" + key7 + ")        AS " + key8 + ",\n                SUM(" + key9 + ")        AS " + key10 + ",\n                SUM(" + key11 + ")    AS " + key12 + ",\n                SUM(" + key13 + ")   AS " + key14 + ",\n                SUM(" + key15 + ")     AS " + key16 + "\n            FROM " + key17 + "\n            WHERE " + key18 + " BETWEEN " + minAvgTime + " AND " + maxAvgTime + "\n            AND " + key19 + " " + str4 + " 'com.adguard.dns'\n            GROUP BY " + statisticsTable2.getKey() + "\n        "), new c(str3, this, simplifiedConnectionsStatisticsReducer, dnsStatistics, now));
    }
}
