package p306d1;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.mobile.multikit.common.management.connectivity.NetworkType;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p022C1.StatisticsTable;
import p116L5.TimeRangeUnit6;
import p288c1.AppRequestsStatisticsData;
import p288c1.CompanyStatistics;
import p288c1.DomainRequestsStatisticsData;
import p288c1.LongPoints3;
import p288c1.Statistics3;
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
import p568kotlin.jvm.internal.Ref3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: d1.e, reason: use source file name */
/* JADX INFO: compiled from: CompanyStatisticsAssistant.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00142\u00020\u0001:\u0002\u0016\u0018B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012$\u0010\t\u001a \u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0004\u0012\u00020\b0\u0004¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R2\u0010\t\u001a \u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0004\u0012\u00020\b0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m34209d2 = {"Ld1/e;", "", "Lc1/l;", "statisticsDataResolver", "Lkotlin/Function2;", "", "Lkotlin/Function1;", "Lh4/e;", "Le7/E;", "databaseRowAccess", "<init>", "(Lc1/l;Lkotlin/jvm/functions/Function2;)V", "LL5/l;", TypedValues.Cycle.S_WAVE_PERIOD, "company", "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "networkTypeForDataUsage", "Lc1/f;", DateTokenConverter.CONVERTER_KEY, "(LL5/l;Ljava/lang/String;Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)Lc1/f;", "c", "(LL5/l;Ljava/lang/String;)Ljava/lang/String;", "a", "Lc1/l;", "b", "Lkotlin/jvm/functions/Function2;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class CompanyStatisticsAssistant {

    /* JADX INFO: renamed from: d */
    public static final Logger2 f26609d = LoggerFactory.f756a.m1215b(Reflection.m34216b(CompanyStatisticsAssistant.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final StatisticsDataResolver statisticsDataResolver;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Function2<String, Function1<? super Row2, Unit>, Unit> databaseRowAccess;

    /* JADX INFO: renamed from: d1.e$b */
    /* JADX INFO: compiled from: CompanyStatisticsAssistant.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m34209d2 = {"Ld1/e$b;", "", "", "", Action.KEY_ATTRIBUTE, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getKey", "()Ljava/lang/String;", "ColumnCompany", "ColumnDomain", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum b {
        ColumnCompany("company"),
        ColumnDomain("domain");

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

    /* JADX INFO: renamed from: d1.e$c */
    /* JADX INFO: compiled from: CompanyStatisticsAssistant.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lh4/e;", "row", "Le7/E;", "a", "(Lh4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<Row2, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ NetworkType f26612e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Ref3 f26613i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Ref3 f26614j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Ref3 f26615k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ ArrayList<LongPoints3> f26616l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ Ref3 f26617m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ Ref3 f26618n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ Ref3 f26619o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ ArrayList<LongPoints3> f26620p;

        /* JADX INFO: renamed from: q */
        public final /* synthetic */ HashMap<String, DomainRequestsStatisticsData> f26621q;

        /* JADX INFO: renamed from: r */
        public final /* synthetic */ HashMap<String, AppRequestsStatisticsData> f26622r;

        /* JADX INFO: renamed from: s */
        public final /* synthetic */ Ref3 f26623s;

        /* JADX INFO: renamed from: t */
        public final /* synthetic */ CompanyStatisticsAssistant f26624t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(NetworkType networkType, Ref3 ref3, Ref3 ref4, Ref3 ref5, ArrayList<LongPoints3> arrayList, Ref3 ref6, Ref3 ref7, Ref3 ref8, ArrayList<LongPoints3> arrayList2, HashMap<String, DomainRequestsStatisticsData> map, HashMap<String, AppRequestsStatisticsData> map2, Ref3 ref9, CompanyStatisticsAssistant companyStatisticsAssistant) {
            super(1);
            this.f26612e = networkType;
            this.f26613i = ref3;
            this.f26614j = ref4;
            this.f26615k = ref5;
            this.f26616l = arrayList;
            this.f26617m = ref6;
            this.f26618n = ref7;
            this.f26619o = ref8;
            this.f26620p = arrayList2;
            this.f26621q = map;
            this.f26622r = map2;
            this.f26623s = ref9;
            this.f26624t = companyStatisticsAssistant;
        }

        /* JADX INFO: renamed from: a */
        public final void m26358a(Row2 row) {
            NetworkType networkTypeMo16089a;
            Intrinsics3.m34267g(row, "row");
            try {
                String strMo29552d = row.mo29552d(b.ColumnDomain.getKey());
                String strMo29552d2 = row.mo29552d(StatisticsTable.ColumnPackageName.getKey());
                if (strMo29552d != null && strMo29552d2 != null) {
                    Long lMo29549a = row.mo29549a(StatisticsTable.ColumnAverageTime.getKey());
                    if (lMo29549a == null) {
                        CompanyStatisticsAssistant.f26609d.error("Failed to get average time");
                        return;
                    }
                    long jLongValue = lMo29549a.longValue();
                    Long lMo29549a2 = row.mo29549a(StatisticsTable.ColumnBlockedAds.getKey());
                    if (lMo29549a2 == null) {
                        CompanyStatisticsAssistant.f26609d.error("Failed to get blocked ads");
                        return;
                    }
                    long jLongValue2 = lMo29549a2.longValue();
                    Long lMo29549a3 = row.mo29549a(StatisticsTable.ColumnBlockedTrackers.getKey());
                    if (lMo29549a3 == null) {
                        CompanyStatisticsAssistant.f26609d.error("Failed to get blocked trackers");
                        return;
                    }
                    long jLongValue3 = lMo29549a3.longValue();
                    Long lMo29549a4 = row.mo29549a(StatisticsTable.ColumnTotalRequests.getKey());
                    if (lMo29549a4 == null) {
                        CompanyStatisticsAssistant.f26609d.error("Failed to get total requests");
                        return;
                    }
                    long jLongValue4 = lMo29549a4.longValue();
                    Long lMo29549a5 = row.mo29549a(StatisticsTable.ColumnBytesSaved.getKey());
                    if (lMo29549a5 == null) {
                        CompanyStatisticsAssistant.f26609d.error("Failed to get bytes saved");
                        return;
                    }
                    long jLongValue5 = lMo29549a5.longValue();
                    Long lMo29549a6 = row.mo29549a(StatisticsTable.ColumnBytesSent.getKey());
                    if (lMo29549a6 == null) {
                        CompanyStatisticsAssistant.f26609d.error("Failed to get bytes sent");
                        return;
                    }
                    long jLongValue6 = lMo29549a6.longValue();
                    Long lMo29549a7 = row.mo29549a(StatisticsTable.ColumnBytesReceived.getKey());
                    if (lMo29549a7 == null) {
                        CompanyStatisticsAssistant.f26609d.error("Failed to get bytes received");
                        return;
                    }
                    long jLongValue7 = lMo29549a7.longValue();
                    Integer numMo29550b = row.mo29550b(StatisticsTable.ColumnNetworkType.getKey());
                    if (numMo29550b != null) {
                        networkTypeMo16089a = this.f26624t.statisticsDataResolver.mo16089a(numMo29550b.intValue());
                        if (networkTypeMo16089a == null) {
                            networkTypeMo16089a = NetworkType.Any;
                        }
                    } else {
                        networkTypeMo16089a = NetworkType.Any;
                    }
                    NetworkType networkType = this.f26612e;
                    boolean z9 = networkType == null || networkTypeMo16089a == networkType;
                    this.f26613i.f36706e += jLongValue2;
                    this.f26614j.f36706e += jLongValue3;
                    this.f26615k.f36706e += jLongValue4;
                    this.f26616l.add(new LongPoints3(jLongValue, jLongValue2, jLongValue3, jLongValue4));
                    if (z9) {
                        this.f26617m.f36706e += jLongValue6;
                        this.f26618n.f36706e += jLongValue7;
                        this.f26619o.f36706e += jLongValue5;
                        this.f26620p.add(new LongPoints3(jLongValue, jLongValue5, jLongValue6, jLongValue7));
                    }
                    HashMap<String, DomainRequestsStatisticsData> map = this.f26621q;
                    DomainRequestsStatisticsData domainRequestsStatisticsData = map.get(strMo29552d);
                    if (domainRequestsStatisticsData == null) {
                        DomainRequestsStatisticsData domainRequestsStatisticsData2 = new DomainRequestsStatisticsData(strMo29552d, 0L, 0L, 0L);
                        map.put(strMo29552d, domainRequestsStatisticsData2);
                        domainRequestsStatisticsData = domainRequestsStatisticsData2;
                    }
                    domainRequestsStatisticsData.m16054e(jLongValue2, jLongValue3, jLongValue4);
                    HashMap<String, AppRequestsStatisticsData> map2 = this.f26622r;
                    AppRequestsStatisticsData appRequestsStatisticsData = map2.get(strMo29552d2);
                    if (appRequestsStatisticsData == null) {
                        AppRequestsStatisticsData appRequestsStatisticsData2 = new AppRequestsStatisticsData(strMo29552d2, 0L, 0L, 0L);
                        map2.put(strMo29552d2, appRequestsStatisticsData2);
                        appRequestsStatisticsData = appRequestsStatisticsData2;
                    }
                    appRequestsStatisticsData.m16031d(jLongValue2, jLongValue3, jLongValue4);
                    Ref3 ref3 = this.f26623s;
                    if (jLongValue < ref3.f36706e) {
                        ref3.f36706e = jLongValue;
                    }
                }
            } catch (Throwable th) {
                CompanyStatisticsAssistant.f26609d.error("An error occurred while accessing the cursor's row", th);
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Row2 row2) {
            m26358a(row2);
            return Unit.f31232a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CompanyStatisticsAssistant(StatisticsDataResolver statisticsDataResolver, Function2<? super String, ? super Function1<? super Row2, Unit>, Unit> databaseRowAccess) {
        Intrinsics3.m34267g(statisticsDataResolver, "statisticsDataResolver");
        Intrinsics3.m34267g(databaseRowAccess, "databaseRowAccess");
        this.statisticsDataResolver = statisticsDataResolver;
        this.databaseRowAccess = databaseRowAccess;
    }

    /* JADX INFO: renamed from: c */
    public final String m26356c(TimeRangeUnit6 period, String company) {
        StatisticsTable statisticsTable = StatisticsTable.ColumnServerAddress;
        String key = statisticsTable.getKey();
        b bVar = b.ColumnCompany;
        String key2 = bVar.getKey();
        String key3 = statisticsTable.getKey();
        String key4 = b.ColumnDomain.getKey();
        String key5 = StatisticsTable.ColumnPackageName.getKey();
        StatisticsTable statisticsTable2 = StatisticsTable.ColumnAverageTime;
        return "\n          SELECT\n                GET_COMPANY_ID(" + key + ") AS " + key2 + ",\n                GET_COMPANY_DOMAIN(" + key3 + ") as " + key4 + ",\n                " + key5 + ",\n                " + statisticsTable2.getKey() + ",\n                " + StatisticsTable.ColumnBlockedAds.getKey() + ",\n                " + StatisticsTable.ColumnBlockedTrackers.getKey() + ",\n                " + StatisticsTable.ColumnTotalRequests.getKey() + ",\n                " + StatisticsTable.ColumnBytesSaved.getKey() + ",\n                " + StatisticsTable.ColumnBytesSent.getKey() + ",\n                " + StatisticsTable.ColumnBytesReceived.getKey() + ",\n                " + StatisticsTable.ColumnNetworkType.getKey() + "\n          FROM " + StatisticsTable.TableName.getKey() + "\n          WHERE " + bVar.getKey() + " = '" + company + "' AND " + statisticsTable2.getKey() + " BETWEEN " + period.getFrom() + " AND " + period.getTo() + "\n        ";
    }

    /* JADX INFO: renamed from: d */
    public final CompanyStatistics m26357d(TimeRangeUnit6 period, String company, NetworkType networkTypeForDataUsage) {
        Intrinsics3.m34267g(period, "period");
        Intrinsics3.m34267g(company, "company");
        f26609d.debug("Request 'get statistics for company " + company + " from " + period.getFrom() + " to " + period.getTo() + " for period " + period + "' received");
        Ref3 ref3 = new Ref3();
        Ref3 ref4 = new Ref3();
        Ref3 ref5 = new Ref3();
        Ref3 ref6 = new Ref3();
        Ref3 ref7 = new Ref3();
        Ref3 ref8 = new Ref3();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        Ref3 ref9 = new Ref3();
        ref9.f36706e = System.currentTimeMillis();
        this.databaseRowAccess.mo40893invoke(m26356c(period, company), new c(networkTypeForDataUsage, ref6, ref7, ref8, arrayList, ref3, ref4, ref5, arrayList2, map, map2, ref9, this));
        return new CompanyStatistics(new Statistics3(ref6.f36706e, ref7.f36706e, ref8.f36706e), arrayList, new Statistics3(ref5.f36706e, ref3.f36706e, ref4.f36706e), arrayList2, map, map2, ref9.f36706e);
    }
}
