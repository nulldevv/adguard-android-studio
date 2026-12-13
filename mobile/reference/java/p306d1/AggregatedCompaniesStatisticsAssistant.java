package p306d1;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p022C1.StatisticsTable;
import p116L5.TimeRangeUnit6;
import p139N8.Indent;
import p223W2.AppsAndCompaniesStatisticsAssistant;
import p288c1.AggregatedCompanyStatistics;
import p323e7.Tuples;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7._Collections;
import p353h4.Row2;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p482t1.Company;
import p488t7.InterfaceC10177a;
import p528x3.MutableMapExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: d1.b, reason: use source file name */
/* JADX INFO: compiled from: AggregatedCompaniesStatisticsAssistant.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00172\u00020\u0001:\u0002\u0019\u001bB5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012$\u0010\t\u001a \u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0004\u0012\u00020\b0\u0004¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00142\u0006\u0010\u0013\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0017\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR2\u0010\t\u001a \u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0004\u0012\u00020\b0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m34209d2 = {"Ld1/b;", "", "LW2/c;", "appsAndCompaniesStatisticsAssistant", "Lkotlin/Function2;", "", "Lkotlin/Function1;", "Lh4/e;", "Le7/E;", "databaseCursorAccess", "<init>", "(LW2/c;Lkotlin/jvm/functions/Function2;)V", "LL5/l;", TypedValues.Cycle.S_WAVE_PERIOD, "packageName", "", "Lc1/b;", "e", "(LL5/l;Ljava/lang/String;)Ljava/util/List;", "row", "Le7/n;", DateTokenConverter.CONVERTER_KEY, "(Lh4/e;)Le7/n;", "c", "(LL5/l;Ljava/lang/String;)Ljava/lang/String;", "a", "LW2/c;", "b", "Lkotlin/jvm/functions/Function2;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AggregatedCompaniesStatisticsAssistant {

    /* JADX INFO: renamed from: d */
    public static final Logger2 f26582d = LoggerFactory.f756a.m1215b(Reflection.m34216b(AggregatedCompaniesStatisticsAssistant.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final AppsAndCompaniesStatisticsAssistant appsAndCompaniesStatisticsAssistant;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Function2<String, Function1<? super Row2, Unit>, Unit> databaseCursorAccess;

    /* JADX INFO: renamed from: d1.b$b */
    /* JADX INFO: compiled from: AggregatedCompaniesStatisticsAssistant.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, m34209d2 = {"Ld1/b$b;", "", "", "", Action.KEY_ATTRIBUTE, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getKey", "()Ljava/lang/String;", "ColumnCompany", "ColumnBlockedAds", "ColumnBlockedTrackers", "ColumnTotalRequests", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum b {
        ColumnCompany("company"),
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

    /* JADX INFO: renamed from: d1.b$c */
    /* JADX INFO: compiled from: AggregatedCompaniesStatisticsAssistant.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lh4/e;", "row", "Le7/E;", "a", "(Lh4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<Row2, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ HashMap<String, AggregatedCompanyStatistics> f26586i;

        /* JADX INFO: renamed from: d1.b$c$a */
        /* JADX INFO: compiled from: AggregatedCompaniesStatisticsAssistant.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lc1/b;", "a", "()Lc1/b;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<AggregatedCompanyStatistics> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AggregatedCompanyStatistics f26587e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AggregatedCompanyStatistics aggregatedCompanyStatistics) {
                super(0);
                this.f26587e = aggregatedCompanyStatistics;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AggregatedCompanyStatistics invoke() {
                return this.f26587e;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(HashMap<String, AggregatedCompanyStatistics> map) {
            super(1);
            this.f26586i = map;
        }

        /* JADX INFO: renamed from: a */
        public final void m26344a(Row2 row) {
            Intrinsics3.m34267g(row, "row");
            try {
                Tuples tuplesM26342d = AggregatedCompaniesStatisticsAssistant.this.m26342d(row);
                if (tuplesM26342d != null) {
                    MutableMapExtensions.m39829a(this.f26586i, (String) tuplesM26342d.m27664a(), new a((AggregatedCompanyStatistics) tuplesM26342d.m27665b()));
                }
            } catch (Throwable th) {
                AggregatedCompaniesStatisticsAssistant.f26582d.error("An error occurred while accessing the cursor's row", th);
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Row2 row2) {
            m26344a(row2);
            return Unit.f31232a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AggregatedCompaniesStatisticsAssistant(AppsAndCompaniesStatisticsAssistant appsAndCompaniesStatisticsAssistant, Function2<? super String, ? super Function1<? super Row2, Unit>, Unit> databaseCursorAccess) {
        Intrinsics3.m34267g(appsAndCompaniesStatisticsAssistant, "appsAndCompaniesStatisticsAssistant");
        Intrinsics3.m34267g(databaseCursorAccess, "databaseCursorAccess");
        this.appsAndCompaniesStatisticsAssistant = appsAndCompaniesStatisticsAssistant;
        this.databaseCursorAccess = databaseCursorAccess;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0040  */
    /* JADX INFO: renamed from: c */
    public final String m26341c(TimeRangeUnit6 period, String packageName) {
        String str;
        String key = StatisticsTable.ColumnAverageTime.getKey();
        long from = period.getFrom();
        long to = period.getTo();
        b bVar = b.ColumnCompany;
        String key2 = bVar.getKey();
        String key3 = bVar.getKey();
        if (packageName != null) {
            str = "\nAND " + StatisticsTable.ColumnPackageName.getKey() + " = '" + packageName + "'";
            if (str == null) {
                str = "";
            }
        } else {
            str = "";
        }
        String str2 = "WHERE " + key + " BETWEEN " + from + " AND " + to + " AND " + key2 + " IS NOT NULL AND " + key3 + " != ''" + str;
        return Indent.m8965g("\n            SELECT\n                GET_COMPANY_ID(" + StatisticsTable.ColumnServerAddress.getKey() + ") as " + bVar.getKey() + ",\n                SUM(" + StatisticsTable.ColumnBlockedAds.getKey() + ") as " + b.ColumnBlockedAds.getKey() + ",\n                SUM(" + StatisticsTable.ColumnBlockedTrackers.getKey() + ") as " + b.ColumnBlockedTrackers.getKey() + ",\n                SUM(" + StatisticsTable.ColumnTotalRequests.getKey() + ") as " + b.ColumnTotalRequests.getKey() + "\n              FROM " + StatisticsTable.TableName.getKey() + "\n              " + str2 + "\n              GROUP BY " + bVar.getKey() + "\n        ");
    }

    /* JADX INFO: renamed from: d */
    public final Tuples<String, AggregatedCompanyStatistics> m26342d(Row2 row) {
        String strMo29552d = row.mo29552d(b.ColumnCompany.getKey());
        if (strMo29552d == null) {
            return null;
        }
        Company companyM12864e = this.appsAndCompaniesStatisticsAssistant.m12864e(strMo29552d);
        Long lMo29549a = row.mo29549a(b.ColumnBlockedAds.getKey());
        long jLongValue = lMo29549a != null ? lMo29549a.longValue() : 0L;
        Long lMo29549a2 = row.mo29549a(b.ColumnBlockedTrackers.getKey());
        long jLongValue2 = lMo29549a2 != null ? lMo29549a2.longValue() : 0L;
        Long lMo29549a3 = row.mo29549a(b.ColumnTotalRequests.getKey());
        long jLongValue3 = lMo29549a3 != null ? lMo29549a3.longValue() : 0L;
        if (companyM12864e == null) {
            AggregatedCompanyStatistics aggregatedCompanyStatistics = new AggregatedCompanyStatistics(strMo29552d, strMo29552d, strMo29552d, 0L, 0L, 0L);
            aggregatedCompanyStatistics.m16027g(jLongValue, jLongValue2, jLongValue3);
            return Tuples3.m27680a(strMo29552d, aggregatedCompanyStatistics);
        }
        String name = companyM12864e.getName();
        AggregatedCompanyStatistics aggregatedCompanyStatistics2 = new AggregatedCompanyStatistics(companyM12864e.getName(), companyM12864e.getDisplayName(), companyM12864e.getUrl(), 0L, 0L, 0L);
        aggregatedCompanyStatistics2.m16027g(jLongValue, jLongValue2, jLongValue3);
        return Tuples3.m27680a(name, aggregatedCompanyStatistics2);
    }

    /* JADX INFO: renamed from: e */
    public final List<AggregatedCompanyStatistics> m26343e(TimeRangeUnit6 period, String packageName) {
        Intrinsics3.m34267g(period, "period");
        f26582d.debug("Request 'get aggregated companies statistics for app " + packageName + " from " + period.getFrom() + " to " + period.getTo() + " for range " + period + "' received");
        HashMap map = new HashMap();
        this.databaseCursorAccess.mo40893invoke(m26341c(period, packageName), new c(map));
        Collection collectionValues = map.values();
        Intrinsics3.m34266f(collectionValues, "<get-values>(...)");
        return _Collections.m28194Z0(collectionValues);
    }
}
