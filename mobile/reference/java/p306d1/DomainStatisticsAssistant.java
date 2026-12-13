package p306d1;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.joran.action.Action;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p022C1.StatisticsTable;
import p116L5.TimeRangeUnit6;
import p288c1.AppRequestsStatisticsData;
import p288c1.DomainRequestsStatisticsData;
import p288c1.DomainStatistics;
import p288c1.LongPoints3;
import p288c1.Statistics3;
import p323e7.Unit;
import p353h4.Row2;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Ref3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: d1.f, reason: use source file name */
/* JADX INFO: compiled from: DomainStatisticsAssistant.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0002\u0012\u0010B-\u0012$\u0010\u0007\u001a \u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0004\u0012\u00020\u00060\u0002¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0010\u0010\u0011R2\u0010\u0007\u001a \u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0004\u0012\u00020\u00060\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m34209d2 = {"Ld1/f;", "", "Lkotlin/Function2;", "", "Lkotlin/Function1;", "Lh4/e;", "Le7/E;", "databaseRowAccess", "<init>", "(Lkotlin/jvm/functions/Function2;)V", "LL5/l;", TypedValues.Cycle.S_WAVE_PERIOD, "domain", "Lc1/h;", "c", "(LL5/l;Ljava/lang/String;)Lc1/h;", "b", "(LL5/l;Ljava/lang/String;)Ljava/lang/String;", "a", "Lkotlin/jvm/functions/Function2;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DomainStatisticsAssistant {

    /* JADX INFO: renamed from: c */
    public static final Logger2 f26626c = LoggerFactory.f756a.m1215b(Reflection.m34216b(DomainStatisticsAssistant.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Function2<String, Function1<? super Row2, Unit>, Unit> databaseRowAccess;

    /* JADX INFO: renamed from: d1.f$b */
    /* JADX INFO: compiled from: DomainStatisticsAssistant.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\n¨\u0006\u000b"}, m34209d2 = {"Ld1/f$b;", "", "", "", Action.KEY_ATTRIBUTE, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getKey", "()Ljava/lang/String;", "ColumnIsSubdomainOrDomain", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum b {
        ColumnIsSubdomainOrDomain("is_subdomain_or_domain");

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

    /* JADX INFO: renamed from: d1.f$c */
    /* JADX INFO: compiled from: DomainStatisticsAssistant.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lh4/e;", "row", "Le7/E;", "a", "(Lh4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<Row2, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Ref3 f26628e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Ref3 f26629i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Ref3 f26630j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Ref3 f26631k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ Ref3 f26632l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ Ref3 f26633m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ ArrayList<LongPoints3> f26634n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ String f26635o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ HashMap<String, DomainRequestsStatisticsData> f26636p;

        /* JADX INFO: renamed from: q */
        public final /* synthetic */ HashMap<String, AppRequestsStatisticsData> f26637q;

        /* JADX INFO: renamed from: r */
        public final /* synthetic */ Ref3 f26638r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Ref3 ref3, Ref3 ref4, Ref3 ref5, Ref3 ref6, Ref3 ref7, Ref3 ref8, ArrayList<LongPoints3> arrayList, String str, HashMap<String, DomainRequestsStatisticsData> map, HashMap<String, AppRequestsStatisticsData> map2, Ref3 ref9) {
            super(1);
            this.f26628e = ref3;
            this.f26629i = ref4;
            this.f26630j = ref5;
            this.f26631k = ref6;
            this.f26632l = ref7;
            this.f26633m = ref8;
            this.f26634n = arrayList;
            this.f26635o = str;
            this.f26636p = map;
            this.f26637q = map2;
            this.f26638r = ref9;
        }

        /* JADX INFO: renamed from: a */
        public final void m26362a(Row2 row) {
            Intrinsics3.m34267g(row, "row");
            try {
                String strMo29552d = row.mo29552d(StatisticsTable.ColumnServerAddress.getKey());
                String strMo29552d2 = row.mo29552d(StatisticsTable.ColumnPackageName.getKey());
                if (strMo29552d != null && strMo29552d.length() != 0 && strMo29552d2 != null && strMo29552d2.length() != 0) {
                    Long lMo29549a = row.mo29549a(StatisticsTable.ColumnAverageTime.getKey());
                    if (lMo29549a == null) {
                        DomainStatisticsAssistant.f26626c.error("Failed to get average time");
                        return;
                    }
                    long jLongValue = lMo29549a.longValue();
                    Long lMo29549a2 = row.mo29549a(StatisticsTable.ColumnBlockedAds.getKey());
                    if (lMo29549a2 == null) {
                        DomainStatisticsAssistant.f26626c.error("Failed to get blocked ads");
                        return;
                    }
                    long jLongValue2 = lMo29549a2.longValue();
                    Long lMo29549a3 = row.mo29549a(StatisticsTable.ColumnBlockedTrackers.getKey());
                    if (lMo29549a3 == null) {
                        DomainStatisticsAssistant.f26626c.error("Failed to get blocked trackers");
                        return;
                    }
                    long jLongValue3 = lMo29549a3.longValue();
                    Long lMo29549a4 = row.mo29549a(StatisticsTable.ColumnTotalRequests.getKey());
                    if (lMo29549a4 == null) {
                        DomainStatisticsAssistant.f26626c.error("Failed to get total requests");
                        return;
                    }
                    long jLongValue4 = lMo29549a4.longValue();
                    Long lMo29549a5 = row.mo29549a(StatisticsTable.ColumnBytesSaved.getKey());
                    if (lMo29549a5 == null) {
                        DomainStatisticsAssistant.f26626c.error("Failed to get bytes saved");
                        return;
                    }
                    long jLongValue5 = lMo29549a5.longValue();
                    Long lMo29549a6 = row.mo29549a(StatisticsTable.ColumnBytesSent.getKey());
                    if (lMo29549a6 == null) {
                        DomainStatisticsAssistant.f26626c.error("Failed to get bytes sent");
                        return;
                    }
                    long jLongValue6 = lMo29549a6.longValue();
                    Long lMo29549a7 = row.mo29549a(StatisticsTable.ColumnBytesReceived.getKey());
                    if (lMo29549a7 == null) {
                        DomainStatisticsAssistant.f26626c.error("Failed to get bytes received");
                        return;
                    }
                    long jLongValue7 = lMo29549a7.longValue();
                    this.f26628e.f36706e += jLongValue6;
                    this.f26629i.f36706e += jLongValue7;
                    this.f26630j.f36706e += jLongValue5;
                    this.f26631k.f36706e += jLongValue2;
                    this.f26632l.f36706e += jLongValue3;
                    this.f26633m.f36706e += jLongValue4;
                    this.f26634n.add(new LongPoints3(jLongValue, jLongValue2, jLongValue3, jLongValue4));
                    this.f26634n.add(new LongPoints3(jLongValue, jLongValue5, jLongValue6, jLongValue7));
                    if (Intrinsics3.m34262b(this.f26635o, strMo29552d)) {
                        jLongValue = jLongValue;
                    } else {
                        HashMap<String, DomainRequestsStatisticsData> map = this.f26636p;
                        DomainRequestsStatisticsData domainRequestsStatisticsData = map.get(strMo29552d);
                        if (domainRequestsStatisticsData == null) {
                            DomainRequestsStatisticsData domainRequestsStatisticsData2 = new DomainRequestsStatisticsData(strMo29552d, 0L, 0L, 0L);
                            map.put(strMo29552d, domainRequestsStatisticsData2);
                            domainRequestsStatisticsData = domainRequestsStatisticsData2;
                        }
                        domainRequestsStatisticsData.m16054e(jLongValue2, jLongValue3, jLongValue4);
                    }
                    HashMap<String, AppRequestsStatisticsData> map2 = this.f26637q;
                    AppRequestsStatisticsData appRequestsStatisticsData = map2.get(strMo29552d2);
                    if (appRequestsStatisticsData == null) {
                        appRequestsStatisticsData = new AppRequestsStatisticsData(strMo29552d2, 0L, 0L, 0L);
                        map2.put(strMo29552d2, appRequestsStatisticsData);
                    }
                    appRequestsStatisticsData.m16031d(jLongValue2, jLongValue3, jLongValue4);
                    Ref3 ref3 = this.f26638r;
                    long j10 = jLongValue;
                    if (j10 < ref3.f36706e) {
                        ref3.f36706e = j10;
                    }
                }
            } catch (Throwable th) {
                DomainStatisticsAssistant.f26626c.error("An error occurred while accessing the cursor's row", th);
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Row2 row2) {
            m26362a(row2);
            return Unit.f31232a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DomainStatisticsAssistant(Function2<? super String, ? super Function1<? super Row2, Unit>, Unit> databaseRowAccess) {
        Intrinsics3.m34267g(databaseRowAccess, "databaseRowAccess");
        this.databaseRowAccess = databaseRowAccess;
    }

    /* JADX INFO: renamed from: b */
    public final String m26360b(TimeRangeUnit6 period, String domain) {
        StatisticsTable statisticsTable = StatisticsTable.ColumnServerAddress;
        String key = statisticsTable.getKey();
        b bVar = b.ColumnIsSubdomainOrDomain;
        String key2 = bVar.getKey();
        String key3 = statisticsTable.getKey();
        String key4 = StatisticsTable.ColumnPackageName.getKey();
        StatisticsTable statisticsTable2 = StatisticsTable.ColumnAverageTime;
        return "\n            SELECT\n                IS_SUBDOMAIN_OR_DOMAIN('" + domain + "', " + key + ") as " + key2 + ",\n                " + key3 + ",\n                " + key4 + ",\n                " + statisticsTable2.getKey() + ",\n                " + StatisticsTable.ColumnBlockedAds.getKey() + ",\n                " + StatisticsTable.ColumnBlockedTrackers.getKey() + ",\n                " + StatisticsTable.ColumnTotalRequests.getKey() + ",\n                " + StatisticsTable.ColumnBytesSaved.getKey() + ",\n                " + StatisticsTable.ColumnBytesSent.getKey() + ",\n                " + StatisticsTable.ColumnBytesReceived.getKey() + "\n          FROM " + StatisticsTable.TableName.getKey() + "\n          WHERE " + bVar.getKey() + " = 1 AND " + statisticsTable2.getKey() + " BETWEEN " + period.getFrom() + " AND " + period.getTo() + "\n        ";
    }

    /* JADX INFO: renamed from: c */
    public final DomainStatistics m26361c(TimeRangeUnit6 period, String domain) {
        Intrinsics3.m34267g(period, "period");
        Intrinsics3.m34267g(domain, "domain");
        f26626c.debug("Request 'get domain's statistics for domain " + domain + " from " + period.getFrom() + " to " + period.getTo() + " for period " + period + "' received");
        Ref3 ref3 = new Ref3();
        Ref3 ref4 = new Ref3();
        Ref3 ref5 = new Ref3();
        Ref3 ref6 = new Ref3();
        Ref3 ref7 = new Ref3();
        Ref3 ref8 = new Ref3();
        Ref3 ref9 = new Ref3();
        ref9.f36706e = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        this.databaseRowAccess.mo40893invoke(m26360b(period, domain), new c(ref3, ref4, ref5, ref6, ref7, ref8, arrayList, domain, map, map2, ref9));
        return new DomainStatistics(new Statistics3(ref6.f36706e, ref7.f36706e, ref8.f36706e), arrayList, new Statistics3(ref5.f36706e, ref3.f36706e, ref4.f36706e), arrayList2, map, map2, ref9.f36706e);
    }
}
