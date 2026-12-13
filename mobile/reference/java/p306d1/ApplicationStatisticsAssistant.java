package p306d1;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p022C1.StatisticsTable;
import p116L5.TimeRangeUnit6;
import p223W2.AppsAndCompaniesStatisticsAssistant;
import p288c1.ApplicationStatistics;
import p288c1.CompanyRequestsStatisticsData;
import p288c1.LongPoints3;
import p288c1.Statistics3;
import p323e7.Unit;
import p353h4.Row2;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p482t1.Company;
import p528x3.StringExtensions3;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Ref3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: d1.c, reason: use source file name */
/* JADX INFO: compiled from: ApplicationStatisticsAssistant.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00122\u00020\u0001:\u0002\u0014\u0016B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012$\u0010\t\u001a \u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0004\u0012\u00020\b0\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0005¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R2\u0010\t\u001a \u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0004\u0012\u00020\b0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m34209d2 = {"Ld1/c;", "", "LW2/c;", "appsAndCompaniesStatisticsAssistant", "Lkotlin/Function2;", "", "Lkotlin/Function1;", "Lh4/e;", "Le7/E;", "databaseRowAccess", "<init>", "(LW2/c;Lkotlin/jvm/functions/Function2;)V", "LL5/l;", "timeRangeUnit", "packageName", "Lc1/d;", DateTokenConverter.CONVERTER_KEY, "(LL5/l;Ljava/lang/String;)Lc1/d;", "c", "(LL5/l;Ljava/lang/String;)Ljava/lang/String;", "a", "LW2/c;", "b", "Lkotlin/jvm/functions/Function2;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ApplicationStatisticsAssistant {

    /* JADX INFO: renamed from: d */
    public static final Logger2 f26589d = LoggerFactory.f756a.m1215b(Reflection.m34216b(ApplicationStatisticsAssistant.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final AppsAndCompaniesStatisticsAssistant appsAndCompaniesStatisticsAssistant;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Function2<String, Function1<? super Row2, Unit>, Unit> databaseRowAccess;

    /* JADX INFO: renamed from: d1.c$b */
    /* JADX INFO: compiled from: ApplicationStatisticsAssistant.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\n¨\u0006\u000b"}, m34209d2 = {"Ld1/c$b;", "", "", "", Action.KEY_ATTRIBUTE, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getKey", "()Ljava/lang/String;", "ColumnCompanyId", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum b {
        ColumnCompanyId("company_id");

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

    /* JADX INFO: renamed from: d1.c$c */
    /* JADX INFO: compiled from: ApplicationStatisticsAssistant.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lh4/e;", "row", "Le7/E;", "a", "(Lh4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<Row2, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Ref3 f26592e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Ref3 f26593i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Ref3 f26594j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Ref3 f26595k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ Ref3 f26596l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ Ref3 f26597m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ ArrayList<LongPoints3> f26598n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ ArrayList<LongPoints3> f26599o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ Ref3 f26600p;

        /* JADX INFO: renamed from: q */
        public final /* synthetic */ ApplicationStatisticsAssistant f26601q;

        /* JADX INFO: renamed from: r */
        public final /* synthetic */ HashMap<String, CompanyRequestsStatisticsData> f26602r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Ref3 ref3, Ref3 ref4, Ref3 ref5, Ref3 ref6, Ref3 ref7, Ref3 ref8, ArrayList<LongPoints3> arrayList, ArrayList<LongPoints3> arrayList2, Ref3 ref9, ApplicationStatisticsAssistant applicationStatisticsAssistant, HashMap<String, CompanyRequestsStatisticsData> map) {
            super(1);
            this.f26592e = ref3;
            this.f26593i = ref4;
            this.f26594j = ref5;
            this.f26595k = ref6;
            this.f26596l = ref7;
            this.f26597m = ref8;
            this.f26598n = arrayList;
            this.f26599o = arrayList2;
            this.f26600p = ref9;
            this.f26601q = applicationStatisticsAssistant;
            this.f26602r = map;
        }

        /* JADX INFO: renamed from: a */
        public final void m26350a(Row2 row) {
            Company companyM12864e;
            Intrinsics3.m34267g(row, "row");
            try {
                Long lMo29549a = row.mo29549a(StatisticsTable.ColumnBytesSent.getKey());
                if (lMo29549a == null) {
                    ApplicationStatisticsAssistant.f26589d.error("Failed to get bytes sent");
                    return;
                }
                long jLongValue = lMo29549a.longValue();
                Long lMo29549a2 = row.mo29549a(StatisticsTable.ColumnBytesReceived.getKey());
                if (lMo29549a2 == null) {
                    ApplicationStatisticsAssistant.f26589d.error("Failed to get bytes received");
                    return;
                }
                long jLongValue2 = lMo29549a2.longValue();
                Long lMo29549a3 = row.mo29549a(StatisticsTable.ColumnBytesSaved.getKey());
                if (lMo29549a3 == null) {
                    ApplicationStatisticsAssistant.f26589d.error("Failed to get bytes saved");
                    return;
                }
                long jLongValue3 = lMo29549a3.longValue();
                Long lMo29549a4 = row.mo29549a(StatisticsTable.ColumnBlockedAds.getKey());
                if (lMo29549a4 == null) {
                    ApplicationStatisticsAssistant.f26589d.error("Failed to get blocked ads");
                    return;
                }
                long jLongValue4 = lMo29549a4.longValue();
                Long lMo29549a5 = row.mo29549a(StatisticsTable.ColumnBlockedTrackers.getKey());
                if (lMo29549a5 == null) {
                    ApplicationStatisticsAssistant.f26589d.error("Failed to get blocked trackers");
                    return;
                }
                long jLongValue5 = lMo29549a5.longValue();
                Long lMo29549a6 = row.mo29549a(StatisticsTable.ColumnTotalRequests.getKey());
                if (lMo29549a6 == null) {
                    ApplicationStatisticsAssistant.f26589d.error("Failed to get total requests");
                    return;
                }
                long jLongValue6 = lMo29549a6.longValue();
                Long lMo29549a7 = row.mo29549a(StatisticsTable.ColumnAverageTime.getKey());
                if (lMo29549a7 == null) {
                    ApplicationStatisticsAssistant.f26589d.error("Failed to get average time");
                    return;
                }
                long jLongValue7 = lMo29549a7.longValue();
                this.f26592e.f36706e += jLongValue;
                this.f26593i.f36706e += jLongValue2;
                this.f26594j.f36706e += jLongValue3;
                this.f26595k.f36706e += jLongValue4;
                this.f26596l.f36706e += jLongValue5;
                this.f26597m.f36706e += jLongValue6;
                this.f26598n.add(new LongPoints3(System.currentTimeMillis(), jLongValue4, jLongValue5, jLongValue6));
                this.f26599o.add(new LongPoints3(System.currentTimeMillis(), jLongValue, jLongValue2, jLongValue3));
                Ref3 ref3 = this.f26600p;
                long j10 = ref3.f36706e;
                if (j10 > jLongValue7) {
                    j10 = jLongValue7;
                }
                ref3.f36706e = j10;
                String strMo29552d = row.mo29552d(b.ColumnCompanyId.getKey());
                String str = strMo29552d != null ? (String) StringExtensions3.m39841e(strMo29552d) : null;
                if (str == null || (companyM12864e = this.f26601q.appsAndCompaniesStatisticsAssistant.m12864e(str)) == null) {
                    return;
                }
                HashMap<String, CompanyRequestsStatisticsData> map = this.f26602r;
                ApplicationStatisticsAssistant applicationStatisticsAssistant = this.f26601q;
                String name = companyM12864e.getName();
                CompanyRequestsStatisticsData companyRequestsStatisticsData = map.get(name);
                if (companyRequestsStatisticsData == null) {
                    companyRequestsStatisticsData = new CompanyRequestsStatisticsData(companyM12864e, applicationStatisticsAssistant.appsAndCompaniesStatisticsAssistant.m12866g(companyM12864e.getUrl()), jLongValue4, jLongValue5, jLongValue6);
                    map.put(name, companyRequestsStatisticsData);
                }
            } catch (Throwable th) {
                ApplicationStatisticsAssistant.f26589d.error("An error occurred while accessing the cursor's row", th);
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Row2 row2) {
            m26350a(row2);
            return Unit.f31232a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ApplicationStatisticsAssistant(AppsAndCompaniesStatisticsAssistant appsAndCompaniesStatisticsAssistant, Function2<? super String, ? super Function1<? super Row2, Unit>, Unit> databaseRowAccess) {
        Intrinsics3.m34267g(appsAndCompaniesStatisticsAssistant, "appsAndCompaniesStatisticsAssistant");
        Intrinsics3.m34267g(databaseRowAccess, "databaseRowAccess");
        this.appsAndCompaniesStatisticsAssistant = appsAndCompaniesStatisticsAssistant;
        this.databaseRowAccess = databaseRowAccess;
    }

    /* JADX INFO: renamed from: c */
    public final String m26348c(TimeRangeUnit6 timeRangeUnit, String packageName) {
        String key = b.ColumnCompanyId.getKey();
        String key2 = StatisticsTable.ColumnBytesSent.getKey();
        String key3 = StatisticsTable.ColumnBytesReceived.getKey();
        String key4 = StatisticsTable.ColumnBytesSaved.getKey();
        String key5 = StatisticsTable.ColumnBlockedAds.getKey();
        String key6 = StatisticsTable.ColumnBlockedTrackers.getKey();
        String key7 = StatisticsTable.ColumnTotalRequests.getKey();
        StatisticsTable statisticsTable = StatisticsTable.ColumnAverageTime;
        String key8 = statisticsTable.getKey();
        String key9 = StatisticsTable.ColumnNetworkType.getKey();
        StatisticsTable statisticsTable2 = StatisticsTable.ColumnPackageName;
        return "\n            SELECT\n                GET_COMPANY_ID(server_address) AS " + key + ",\n                " + key2 + ",\n                " + key3 + ",\n                " + key4 + ",\n                " + key5 + ",\n                " + key6 + ",\n                " + key7 + ",\n                " + key8 + ",\n                " + key9 + ",\n                " + statisticsTable2.getKey() + "\n            FROM " + StatisticsTable.TableName.getKey() + "\n            WHERE " + statisticsTable2.getKey() + " = '" + packageName + "'\n            AND " + statisticsTable.getKey() + " BETWEEN " + timeRangeUnit.getFrom() + " AND " + timeRangeUnit.getTo() + "\n        ";
    }

    /* JADX INFO: renamed from: d */
    public final ApplicationStatistics m26349d(TimeRangeUnit6 timeRangeUnit, String packageName) {
        Intrinsics3.m34267g(timeRangeUnit, "timeRangeUnit");
        Intrinsics3.m34267g(packageName, "packageName");
        f26589d.debug("Request 'get application statistics for app " + packageName + " from " + timeRangeUnit.getFrom() + " to " + timeRangeUnit.getTo() + " for range " + timeRangeUnit + "' received");
        Ref3 ref3 = new Ref3();
        Ref3 ref4 = new Ref3();
        Ref3 ref5 = new Ref3();
        Ref3 ref6 = new Ref3();
        Ref3 ref7 = new Ref3();
        Ref3 ref8 = new Ref3();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        HashMap map = new HashMap();
        Ref3 ref9 = new Ref3();
        ref9.f36706e = System.currentTimeMillis();
        this.databaseRowAccess.mo40893invoke(m26348c(timeRangeUnit, packageName), new c(ref3, ref4, ref5, ref6, ref7, ref8, arrayList, arrayList2, ref9, this, map));
        return new ApplicationStatistics(packageName, new Statistics3(ref6.f36706e, ref7.f36706e, ref8.f36706e), arrayList, new Statistics3(ref5.f36706e, ref3.f36706e, ref4.f36706e), arrayList2, map, ref9.f36706e);
    }
}
