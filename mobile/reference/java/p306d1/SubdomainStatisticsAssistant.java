package p306d1;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p022C1.StatisticsTable;
import p116L5.TimeRangeUnit6;
import p139N8.Indent;
import p288c1.AppRequestsStatisticsData;
import p288c1.LongPoints3;
import p288c1.Statistics3;
import p288c1.SubdomainStatistics;
import p323e7.Unit;
import p353h4.Row2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Ref3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: d1.j, reason: use source file name */
/* JADX INFO: compiled from: SubdomainStatisticsAssistant.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0012B-\u0012$\u0010\u0007\u001a \u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0004\u0012\u00020\u00060\u0002¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0010\u0010\u0011R2\u0010\u0007\u001a \u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0004\u0012\u00020\u00060\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m34209d2 = {"Ld1/j;", "", "Lkotlin/Function2;", "", "Lkotlin/Function1;", "Lh4/e;", "Le7/E;", "databaseRowAccess", "<init>", "(Lkotlin/jvm/functions/Function2;)V", "LL5/l;", TypedValues.Cycle.S_WAVE_PERIOD, "subdomain", "Lc1/q;", "c", "(LL5/l;Ljava/lang/String;)Lc1/q;", "b", "(LL5/l;Ljava/lang/String;)Ljava/lang/String;", "a", "Lkotlin/jvm/functions/Function2;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class SubdomainStatisticsAssistant {

    /* JADX INFO: renamed from: c */
    public static final Logger2 f26654c = LoggerFactory.f756a.m1215b(Reflection.m34216b(SubdomainStatisticsAssistant.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Function2<String, Function1<? super Row2, Unit>, Unit> databaseRowAccess;

    /* JADX INFO: renamed from: d1.j$b */
    /* JADX INFO: compiled from: SubdomainStatisticsAssistant.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lh4/e;", "row", "Le7/E;", "a", "(Lh4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<Row2, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Ref3 f26656e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Ref3 f26657i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Ref3 f26658j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Ref3 f26659k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ Ref3 f26660l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ Ref3 f26661m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ Ref3 f26662n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ ArrayList<LongPoints3> f26663o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ ArrayList<LongPoints3> f26664p;

        /* JADX INFO: renamed from: q */
        public final /* synthetic */ HashMap<String, AppRequestsStatisticsData> f26665q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Ref3 ref3, Ref3 ref4, Ref3 ref5, Ref3 ref6, Ref3 ref7, Ref3 ref8, Ref3 ref9, ArrayList<LongPoints3> arrayList, ArrayList<LongPoints3> arrayList2, HashMap<String, AppRequestsStatisticsData> map) {
            super(1);
            this.f26656e = ref3;
            this.f26657i = ref4;
            this.f26658j = ref5;
            this.f26659k = ref6;
            this.f26660l = ref7;
            this.f26661m = ref8;
            this.f26662n = ref9;
            this.f26663o = arrayList;
            this.f26664p = arrayList2;
            this.f26665q = map;
        }

        /* JADX INFO: renamed from: a */
        public final void m26374a(Row2 row) {
            Intrinsics3.m34267g(row, "row");
            try {
                String strMo29552d = row.mo29552d(StatisticsTable.ColumnPackageName.getKey());
                if (strMo29552d == null) {
                    return;
                }
                Long lMo29549a = row.mo29549a(StatisticsTable.ColumnBytesSaved.getKey());
                if (lMo29549a == null) {
                    SubdomainStatisticsAssistant.f26654c.error("Failed to get bytes saved");
                    return;
                }
                long jLongValue = lMo29549a.longValue();
                Long lMo29549a2 = row.mo29549a(StatisticsTable.ColumnBytesSent.getKey());
                if (lMo29549a2 == null) {
                    SubdomainStatisticsAssistant.f26654c.error("Failed to get bytes sent");
                    return;
                }
                long jLongValue2 = lMo29549a2.longValue();
                Long lMo29549a3 = row.mo29549a(StatisticsTable.ColumnBytesReceived.getKey());
                if (lMo29549a3 == null) {
                    SubdomainStatisticsAssistant.f26654c.error("Failed to get bytes received");
                    return;
                }
                long jLongValue3 = lMo29549a3.longValue();
                Long lMo29549a4 = row.mo29549a(StatisticsTable.ColumnTotalRequests.getKey());
                if (lMo29549a4 == null) {
                    SubdomainStatisticsAssistant.f26654c.error("Failed to get total requests");
                    return;
                }
                long jLongValue4 = lMo29549a4.longValue();
                Long lMo29549a5 = row.mo29549a(StatisticsTable.ColumnBlockedAds.getKey());
                if (lMo29549a5 == null) {
                    SubdomainStatisticsAssistant.f26654c.error("Failed to get blocked ads");
                    return;
                }
                long jLongValue5 = lMo29549a5.longValue();
                Long lMo29549a6 = row.mo29549a(StatisticsTable.ColumnBlockedTrackers.getKey());
                if (lMo29549a6 == null) {
                    SubdomainStatisticsAssistant.f26654c.error("Failed to get blocked trackers");
                    return;
                }
                long jLongValue6 = lMo29549a6.longValue();
                Long lMo29549a7 = row.mo29549a(StatisticsTable.ColumnAverageTime.getKey());
                if (lMo29549a7 == null) {
                    SubdomainStatisticsAssistant.f26654c.error("Failed to get average time");
                    return;
                }
                long jLongValue7 = lMo29549a7.longValue();
                this.f26656e.f36706e += jLongValue2;
                this.f26657i.f36706e += jLongValue3;
                this.f26658j.f36706e += jLongValue;
                this.f26659k.f36706e += jLongValue5;
                this.f26660l.f36706e += jLongValue6;
                this.f26661m.f36706e += jLongValue4;
                Ref3 ref3 = this.f26662n;
                if (jLongValue7 < ref3.f36706e) {
                    ref3.f36706e = jLongValue7;
                }
                this.f26663o.add(new LongPoints3(jLongValue7, jLongValue5, jLongValue6, jLongValue4));
                this.f26664p.add(new LongPoints3(jLongValue7, jLongValue, jLongValue3, jLongValue2));
                HashMap<String, AppRequestsStatisticsData> map = this.f26665q;
                AppRequestsStatisticsData appRequestsStatisticsData = map.get(strMo29552d);
                if (appRequestsStatisticsData == null) {
                    AppRequestsStatisticsData appRequestsStatisticsData2 = new AppRequestsStatisticsData(strMo29552d, 0L, 0L, 0L);
                    map.put(strMo29552d, appRequestsStatisticsData2);
                    appRequestsStatisticsData = appRequestsStatisticsData2;
                }
                appRequestsStatisticsData.m16031d(jLongValue5, jLongValue6, jLongValue4);
            } catch (Throwable th) {
                SubdomainStatisticsAssistant.f26654c.error("An error occurred while accessing the cursor's row", th);
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Row2 row2) {
            m26374a(row2);
            return Unit.f31232a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SubdomainStatisticsAssistant(Function2<? super String, ? super Function1<? super Row2, Unit>, Unit> databaseRowAccess) {
        Intrinsics3.m34267g(databaseRowAccess, "databaseRowAccess");
        this.databaseRowAccess = databaseRowAccess;
    }

    /* JADX INFO: renamed from: b */
    public final String m26372b(TimeRangeUnit6 period, String subdomain) {
        return Indent.m8965g("\n            SELECT * FROM " + StatisticsTable.TableName.getKey() + "\n            WHERE " + StatisticsTable.ColumnServerAddress.getKey() + " = '" + subdomain + "'\n            AND " + StatisticsTable.ColumnAverageTime.getKey() + " BETWEEN " + period.getFrom() + " AND " + period.getTo() + "\n        ");
    }

    /* JADX INFO: renamed from: c */
    public final SubdomainStatistics m26373c(TimeRangeUnit6 period, String subdomain) {
        Intrinsics3.m34267g(period, "period");
        Intrinsics3.m34267g(subdomain, "subdomain");
        f26654c.debug("Request 'get statistics for subdomain " + subdomain + " from " + period.getFrom() + " to " + period.getTo() + " for period " + period + "' received");
        String strM26372b = m26372b(period, subdomain);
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
        this.databaseRowAccess.mo40893invoke(strM26372b, new b(ref3, ref4, ref5, ref6, ref7, ref8, ref9, arrayList, arrayList2, map));
        return new SubdomainStatistics(new Statistics3(ref6.f36706e, ref7.f36706e, ref8.f36706e), arrayList, new Statistics3(ref5.f36706e, ref3.f36706e, ref4.f36706e), arrayList2, map, ref9.f36706e);
    }
}
