package p306d1;

import ch.qos.logback.core.joran.action.Action;
import java.util.HashMap;
import java.util.Map;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p022C1.StatisticsTable;
import p116L5.TimeRangeUnit6;
import p288c1.DomainRequestsStatisticsData;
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

/* JADX INFO: renamed from: d1.k, reason: use source file name */
/* JADX INFO: compiled from: SubdomainsByDomainStatisticsAssistant.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0002\u0013\u0011B-\u0012$\u0010\u0007\u001a \u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0004\u0012\u00020\u00060\u0002¢\u0006\u0004\b\b\u0010\tJ)\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0011\u0010\u0012R2\u0010\u0007\u001a \u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0004\u0012\u00020\u00060\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m34209d2 = {"Ld1/k;", "", "Lkotlin/Function2;", "", "Lkotlin/Function1;", "Lh4/e;", "Le7/E;", "databaseRowAccess", "<init>", "(Lkotlin/jvm/functions/Function2;)V", "LL5/l;", "timeRangeUnit", "domain", "", "Lc1/g;", "c", "(LL5/l;Ljava/lang/String;)Ljava/util/Map;", "b", "(LL5/l;Ljava/lang/String;)Ljava/lang/String;", "a", "Lkotlin/jvm/functions/Function2;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class SubdomainsByDomainStatisticsAssistant {

    /* JADX INFO: renamed from: c */
    public static final Logger2 f26667c = LoggerFactory.f756a.m1215b(Reflection.m34216b(SubdomainsByDomainStatisticsAssistant.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Function2<String, Function1<? super Row2, Unit>, Unit> databaseRowAccess;

    /* JADX INFO: renamed from: d1.k$b */
    /* JADX INFO: compiled from: SubdomainsByDomainStatisticsAssistant.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, m34209d2 = {"Ld1/k$b;", "", "", "", Action.KEY_ATTRIBUTE, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getKey", "()Ljava/lang/String;", "ColumnIsSubdomain", "ColumnTotalBlockedAds", "ColumnTotalBlockedTrackers", "ColumnTotalRequests", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum b {
        ColumnIsSubdomain("is_subdomain"),
        ColumnTotalBlockedAds("total_blocked_ads"),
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

    /* JADX INFO: renamed from: d1.k$c */
    /* JADX INFO: compiled from: SubdomainsByDomainStatisticsAssistant.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lh4/e;", "row", "Le7/E;", "a", "(Lh4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<Row2, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ HashMap<String, DomainRequestsStatisticsData> f26669e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f26670i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(HashMap<String, DomainRequestsStatisticsData> map, String str) {
            super(1);
            this.f26669e = map;
            this.f26670i = str;
        }

        /* JADX INFO: renamed from: a */
        public final void m26378a(Row2 row) {
            Intrinsics3.m34267g(row, "row");
            try {
                String strMo29552d = row.mo29552d(StatisticsTable.ColumnServerAddress.getKey());
                if (strMo29552d == null) {
                    return;
                }
                Long lMo29549a = row.mo29549a(b.ColumnTotalBlockedAds.getKey());
                if (lMo29549a == null) {
                    SubdomainsByDomainStatisticsAssistant.f26667c.error("Failed to get blocked ads");
                    return;
                }
                long jLongValue = lMo29549a.longValue();
                Long lMo29549a2 = row.mo29549a(b.ColumnTotalBlockedTrackers.getKey());
                if (lMo29549a2 == null) {
                    SubdomainsByDomainStatisticsAssistant.f26667c.error("Failed to get blocked trackers");
                    return;
                }
                long jLongValue2 = lMo29549a2.longValue();
                Long lMo29549a3 = row.mo29549a(b.ColumnTotalRequests.getKey());
                if (lMo29549a3 == null) {
                    SubdomainsByDomainStatisticsAssistant.f26667c.error("Failed to get total requests");
                } else {
                    this.f26669e.put(strMo29552d, new DomainRequestsStatisticsData(strMo29552d, jLongValue, jLongValue2, lMo29549a3.longValue()));
                }
            } catch (Throwable th) {
                SubdomainsByDomainStatisticsAssistant.f26667c.error("Failed to get subdomains statistics for domain with query " + this.f26670i, th);
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Row2 row2) {
            m26378a(row2);
            return Unit.f31232a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SubdomainsByDomainStatisticsAssistant(Function2<? super String, ? super Function1<? super Row2, Unit>, Unit> databaseRowAccess) {
        Intrinsics3.m34267g(databaseRowAccess, "databaseRowAccess");
        this.databaseRowAccess = databaseRowAccess;
    }

    /* JADX INFO: renamed from: b */
    public final String m26376b(TimeRangeUnit6 timeRangeUnit, String domain) {
        StatisticsTable statisticsTable = StatisticsTable.ColumnServerAddress;
        String key = statisticsTable.getKey();
        b bVar = b.ColumnIsSubdomain;
        return "\n            SELECT\n                IS_SUBDOMAIN('" + domain + "', " + key + ") AS " + bVar.getKey() + ",\n                " + statisticsTable.getKey() + ",\n                SUM(" + StatisticsTable.ColumnBlockedAds.getKey() + ")        AS " + b.ColumnTotalBlockedAds.getKey() + ",\n                SUM(" + StatisticsTable.ColumnBlockedTrackers.getKey() + ")   AS " + b.ColumnTotalBlockedTrackers.getKey() + ",\n                SUM(" + StatisticsTable.ColumnTotalRequests.getKey() + ")     AS " + b.ColumnTotalRequests.getKey() + "\n            FROM " + StatisticsTable.TableName.getKey() + "\n            WHERE " + bVar.getKey() + " = 1 AND " + StatisticsTable.ColumnAverageTime.getKey() + " BETWEEN " + timeRangeUnit.getFrom() + " AND " + timeRangeUnit.getTo() + "\n            GROUP BY " + statisticsTable.getKey() + "\n        ";
    }

    /* JADX INFO: renamed from: c */
    public final Map<String, DomainRequestsStatisticsData> m26377c(TimeRangeUnit6 timeRangeUnit, String domain) {
        Intrinsics3.m34267g(timeRangeUnit, "timeRangeUnit");
        Intrinsics3.m34267g(domain, "domain");
        f26667c.debug("Request 'get subdomains statistics for domain " + domain + " from " + timeRangeUnit.getFrom() + " to " + timeRangeUnit.getTo() + " for period " + timeRangeUnit + "' received");
        HashMap map = new HashMap();
        String strM26376b = m26376b(timeRangeUnit, domain);
        this.databaseRowAccess.mo40893invoke(strM26376b, new c(map, strM26376b));
        return map;
    }
}
