package p213V2;

import android.graphics.drawable.Drawable;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.p298ui.viewmodel.statistics.support.GroupedStatisticsSortedBy;
import com.adguard.android.p298ui.viewmodel.statistics.support.NetworkTypeForUI;
import com.adguard.android.storage.DatePeriod;
import com.adguard.mobile.multikit.common.management.connectivity.NetworkType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p026C5.Holder;
import p026C5.OptionalHolder;
import p032D1.Links;
import p060G.FilteringLogManager;
import p094J3.EventsManager;
import p100K.IconsProvider;
import p116L5.TimeRangeUnit3;
import p126M5.TelemetryViewModel;
import p223W2.AppStatisticsData;
import p223W2.AppStatisticsToShow;
import p223W2.AppsAndCompaniesStatisticsAssistant;
import p223W2.ChartPoints;
import p223W2.CompanyStatisticsToShow;
import p223W2.SimplifiedCompanyStatisticsData;
import p288c1.AggregatedAppStatistics;
import p288c1.AggregatedCompanyStatistics;
import p288c1.StatisticsManager;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Tuples;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.Iterables2;
import p334f7.MapsJVM;
import p334f7._Collections;
import p337g.DatePeriodExtensions;
import p343g5.RealTimeLiveData;
import p348h.AppsProvider;
import p350h1.SimplifiedConnectionStatistics;
import p372j1.UiSettingsManager;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p409m5.Points4;
import p436p.BatteryManager;
import p436p.BatteryUsage;
import p488t7.InterfaceC10177a;
import p552z7.PrimitiveRanges3;
import p552z7._Ranges;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: V2.m, reason: use source file name */
/* JADX INFO: compiled from: StatisticsViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000è\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\n}acegikot/BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J+\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00192\u0014\u0010\u001d\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0012\u0004\u0012\u00020\u00160\u001b¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010\"\u001a\u00020\u00162\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\u0015\u0010&\u001a\u00020\u00162\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'J\u0015\u0010(\u001a\u00020\u00162\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b(\u0010'J\u0015\u0010)\u001a\u00020\u00162\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b)\u0010'J\u0015\u0010,\u001a\u00020\u00162\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b,\u0010-J\u0015\u0010.\u001a\u00020\u00162\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b.\u0010-J\r\u0010/\u001a\u00020\u0016¢\u0006\u0004\b/\u0010\u0018Jq\u0010@\u001a\u00020?2\f\u00102\u001a\b\u0012\u0004\u0012\u000201002\f\u00104\u001a\b\u0012\u0004\u0012\u000203002\f\u00106\u001a\b\u0012\u0004\u0012\u000205002\u0006\u00107\u001a\u00020 2\u0006\u00108\u001a\u00020$2\u0006\u00109\u001a\u00020$2\u0006\u0010:\u001a\u00020*2\u0006\u0010;\u001a\u00020*2\u0006\u0010<\u001a\u00020$2\u0006\u0010>\u001a\u00020=H\u0002¢\u0006\u0004\b@\u0010AJ-\u0010E\u001a\b\u0012\u0004\u0012\u00020\u0019002\u0006\u00107\u001a\u00020 2\u0006\u0010C\u001a\u00020B2\u0006\u0010D\u001a\u00020*H\u0002¢\u0006\u0004\bE\u0010FJ'\u0010J\u001a\u00020\u00162\u0006\u0010G\u001a\u0002012\u0006\u00108\u001a\u00020$2\u0006\u0010I\u001a\u00020HH\u0002¢\u0006\u0004\bJ\u0010KJ'\u0010L\u001a\u00020\u00162\u0006\u0010G\u001a\u0002012\u0006\u00109\u001a\u00020$2\u0006\u0010I\u001a\u00020HH\u0002¢\u0006\u0004\bL\u0010KJ'\u0010M\u001a\u00020\u00162\u0006\u0010G\u001a\u0002012\u0006\u0010<\u001a\u00020$2\u0006\u0010I\u001a\u00020HH\u0002¢\u0006\u0004\bM\u0010KJ3\u0010R\u001a\u00020\u00162\u0006\u0010G\u001a\u0002012\f\u0010P\u001a\b\u0012\u0004\u0012\u00020O0N2\f\u0010Q\u001a\b\u0012\u0004\u0012\u00020O0NH\u0002¢\u0006\u0004\bR\u0010SJ'\u0010T\u001a\u00020\u00162\u0006\u0010G\u001a\u0002012\u0006\u0010<\u001a\u00020$2\u0006\u0010I\u001a\u00020HH\u0002¢\u0006\u0004\bT\u0010KJ\u001f\u0010W\u001a\u00020V2\u0006\u00107\u001a\u00020 2\u0006\u0010U\u001a\u00020OH\u0002¢\u0006\u0004\bW\u0010XJ?\u0010\\\u001a\u00020\u0016*\u0002012\u0016\b\u0002\u0010Z\u001a\u0010\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020Y\u0018\u00010\u001b2\u0012\u0010[\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\u00160\u001bH\u0002¢\u0006\u0004\b\\\u0010]J\u001b\u0010_\u001a\u00020Y*\u00020$2\u0006\u0010%\u001a\u00020^H\u0002¢\u0006\u0004\b_\u0010`R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010dR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010fR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010hR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010jR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010lR#\u0010s\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020?0n0m8\u0006¢\u0006\f\n\u0004\bo\u0010p\u001a\u0004\bq\u0010rR\u001a\u0010v\u001a\b\u0012\u0004\u0012\u00020?0n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010uR\u0014\u0010y\u001a\u00020w8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010xR\u0014\u0010|\u001a\u00020z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010{¨\u0006~"}, m34209d2 = {"LV2/m;", "LM5/a;", "Lc1/n;", "statisticsManager", "LD1/h;", "links", "Lj1/c;", "uiSettingsManager", "Lh/d;", "appsProvider", "LK/a;", "iconsProvider", "Lp/a;", "batteryManager", "LG/n;", "filteringLogManager", "LJ3/t;", "eventsManager", "Lm3/N;", "threading", "<init>", "(Lc1/n;LD1/h;Lj1/c;Lh/d;LK/a;Lp/a;LG/n;LJ3/t;Lm3/N;)V", "Le7/E;", "u", "()V", "LW2/e;", "companyStatistic", "Lkotlin/Function1;", "Landroid/graphics/drawable/Drawable;", "block", "v", "(LW2/e;Lkotlin/jvm/functions/Function1;)V", "Lcom/adguard/android/storage/DatePeriod;", "datePeriod", "z", "(Lcom/adguard/android/storage/DatePeriod;)V", "Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;", "networkType", "y", "(Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;)V", "w", "x", "Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "statisticsSortedBy", "A", "(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)V", "B", "j", "", "Lh1/a;", "simplifiedStatistics", "Lc1/a;", "simplifiedAppStatistics", "Lc1/b;", "simplifiedCompanyStatistics", "selectedDatePeriod", "selectedNetworkTypeForRequests", "selectedNetworkTypeForDataUsage", "selectedStatisticsSortedByForApplications", "selectedStatisticsSortedByForCompanies", "selectedNetworkTypeForDns", "", "batteryUsageMah", "LV2/m$j;", "k", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/adguard/android/storage/DatePeriod;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;D)LV2/m$j;", "", "packageName", "selected", "n", "(Lcom/adguard/android/storage/DatePeriod;Ljava/lang/String;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)Ljava/util/List;", "data", "LV2/m$a;", "bundleForConfiguration", "s", "(Lh1/a;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;LV2/m$a;)V", "p", "q", "LC5/a;", "", "startTimeForRequests", "startTimeForDnsRequests", "t", "(Lh1/a;LC5/a;LC5/a;)V", "r", "startTimeForAllRequests", "Lz7/k;", "m", "(Lcom/adguard/android/storage/DatePeriod;J)Lz7/k;", "", "filter", "containerize", "C", "(Lh1/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "o", "(Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)Z", "b", "Lc1/n;", "c", "Lj1/c;", DateTokenConverter.CONVERTER_KEY, "Lh/d;", "e", "LK/a;", "f", "Lp/a;", "g", "LG/n;", "Lg5/l;", "LC5/b;", "h", "Lg5/l;", "l", "()Lg5/l;", "configurationLiveData", IntegerTokenConverter.CONVERTER_KEY, "LC5/b;", "configurationHolder", "LW2/c;", "LW2/c;", "assistant", "Lm3/L;", "Lm3/L;", "singleThread", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class StatisticsViewModel extends TelemetryViewModel {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final StatisticsManager statisticsManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final UiSettingsManager uiSettingsManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final AppsProvider appsProvider;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final IconsProvider iconsProvider;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final BatteryManager batteryManager;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final FilteringLogManager filteringLogManager;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final RealTimeLiveData<OptionalHolder<j>> configurationLiveData;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final OptionalHolder<j> configurationHolder;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final AppsAndCompaniesStatisticsAssistant assistant;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: V2.m$A */
    /* JADX INFO: compiled from: StatisticsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class A extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ GroupedStatisticsSortedBy f11097i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public A(GroupedStatisticsSortedBy groupedStatisticsSortedBy) {
            super(0);
            this.f11097i = groupedStatisticsSortedBy;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            StatisticsViewModel.this.uiSettingsManager.mo32957D1(this.f11097i);
            StatisticsViewModel.this.m12541u();
        }
    }

    /* JADX INFO: renamed from: V2.m$a, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: StatisticsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0085\u0001\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0018\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00140\u0017¢\u0006\u0004\b\u001c\u0010\u001dJ;\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0013\u001a\u00020\u00122\u0016\u0010!\u001a\u0012\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u001f0\u001ej\u0002` 2\u0006\u0010\"\u001a\u00020\f¢\u0006\u0004\b#\u0010$J=\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00190\u00142\u0006\u0010\u0013\u001a\u00020\u00122\u0016\u0010'\u001a\u0012\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020%0\u001ej\u0002`&2\u0006\u0010\"\u001a\u00020\fH\u0002¢\u0006\u0004\b(\u0010$R\u0017\u0010-\u001a\u00020)8\u0006¢\u0006\f\n\u0004\b\u001c\u0010*\u001a\u0004\b+\u0010,R+\u00105\u001a\u0016\u0012\b\u0012\u00060.j\u0002`/\u0012\u0004\u0012\u0002000\u001ej\u0002`18\u0006¢\u0006\f\n\u0004\b#\u00102\u001a\u0004\b3\u00104R+\u00108\u001a\u0016\u0012\b\u0012\u00060.j\u0002`/\u0012\u0004\u0012\u0002000\u001ej\u0002`18\u0006¢\u0006\f\n\u0004\b6\u00102\u001a\u0004\b7\u00104R+\u0010;\u001a\u0016\u0012\b\u0012\u00060.j\u0002`/\u0012\u0004\u0012\u0002000\u001ej\u0002`18\u0006¢\u0006\f\n\u0004\b9\u00102\u001a\u0004\b:\u00104R\u0017\u0010@\u001a\u00020<8\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b=\u0010?R+\u0010C\u001a\u0016\u0012\b\u0012\u00060.j\u0002`/\u0012\u0004\u0012\u0002000\u001ej\u0002`18\u0006¢\u0006\f\n\u0004\bA\u00102\u001a\u0004\bB\u00104R+\u0010F\u001a\u0016\u0012\b\u0012\u00060.j\u0002`/\u0012\u0004\u0012\u0002000\u001ej\u0002`18\u0006¢\u0006\f\n\u0004\bD\u00102\u001a\u0004\bE\u00104R+\u0010H\u001a\u0016\u0012\b\u0012\u00060.j\u0002`/\u0012\u0004\u0012\u0002000\u001ej\u0002`18\u0006¢\u0006\f\n\u0004\b+\u00102\u001a\u0004\bG\u00104R\u0017\u0010L\u001a\u00020I8\u0006¢\u0006\f\n\u0004\bG\u0010J\u001a\u0004\bA\u0010KR+\u0010N\u001a\u0016\u0012\b\u0012\u00060.j\u0002`/\u0012\u0004\u0012\u0002000\u001ej\u0002`18\u0006¢\u0006\f\n\u0004\bB\u00102\u001a\u0004\bM\u00104R+\u0010P\u001a\u0016\u0012\b\u0012\u00060.j\u0002`/\u0012\u0004\u0012\u0002000\u001ej\u0002`18\u0006¢\u0006\f\n\u0004\bE\u00102\u001a\u0004\bO\u00104R\u0017\u0010T\u001a\u00020Q8\u0006¢\u0006\f\n\u0004\bM\u0010R\u001a\u0004\bD\u0010SR+\u0010V\u001a\u0016\u0012\b\u0012\u00060.j\u0002`/\u0012\u0004\u0012\u0002000\u001ej\u0002`18\u0006¢\u0006\f\n\u0004\bO\u00102\u001a\u0004\bU\u00104R+\u0010Y\u001a\u0016\u0012\b\u0012\u00060.j\u0002`/\u0012\u0004\u0012\u0002000\u001ej\u0002`18\u0006¢\u0006\f\n\u0004\bW\u00102\u001a\u0004\bX\u00104R+\u0010Z\u001a\u0016\u0012\b\u0012\u00060.j\u0002`/\u0012\u0004\u0012\u0002000\u001ej\u0002`18\u0006¢\u0006\f\n\u0004\bU\u00102\u001a\u0004\bW\u00104R'\u0010!\u001a\u0012\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u001f0\u001ej\u0002` 8\u0006¢\u0006\f\n\u0004\bX\u00102\u001a\u0004\b6\u00104R'\u0010'\u001a\u0012\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020%0\u001ej\u0002`&8\u0006¢\u0006\f\n\u0004\b3\u00102\u001a\u0004\b9\u00104¨\u0006["}, m34209d2 = {"LV2/m$a;", "", "<init>", "()V", "Lcom/adguard/android/storage/DatePeriod;", "selectedDatePeriod", "Lz7/k;", "chartTimeRangeForRequests", "chartTimeRangeForDnsRequests", "Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;", "selectedNetworkTypeForRequests", "selectedNetworkTypeForDataUsage", "Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "selectedStatisticsSortedByForApplications", "selectedStatisticsSortedByForCompanies", "selectedNetworkTypeForDns", "", "batteryUsageMah", "LW2/c;", "assistant", "", "LW2/b;", "appStats", "", "", "LW2/e;", "appCompanyStats", "LV2/m$j;", "a", "(Lcom/adguard/android/storage/DatePeriod;Lz7/k;Lz7/k;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;DLW2/c;Ljava/util/List;Ljava/util/Map;)LV2/m$j;", "Ljava/util/HashMap;", "LW2/a;", "Lcom/adguard/android/ui/viewmodel/statistics/support/PackageNamesWithData;", "bundleForAppStatisticsData", "selected", "b", "(LW2/c;Ljava/util/HashMap;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)Ljava/util/List;", "LW2/g;", "Lcom/adguard/android/ui/viewmodel/statistics/support/SimplifiedCompaniesData;", "bundleForCompanyStatisticsData", "t", "LV2/m$h;", "LV2/m$h;", "h", "()LV2/m$h;", "bundleForRequests", "", "Lcom/adguard/android/ui/viewmodel/statistics/support/TimeInMs;", "Lm5/k;", "Lcom/adguard/android/ui/viewmodel/statistics/support/ChartPoints;", "Ljava/util/HashMap;", "q", "()Ljava/util/HashMap;", "chartPointsForRequestsBlockedAds", "c", "r", "chartPointsForRequestsBlockedTrackers", DateTokenConverter.CONVERTER_KEY, "s", "chartPointsForRequestsTotalRequests", "LV2/m$b;", "e", "LV2/m$b;", "()LV2/m$b;", "bundleForDataUsage", "f", "j", "chartPointsForDataUsageSaved", "g", "k", "chartPointsForDataUsageSent", IntegerTokenConverter.CONVERTER_KEY, "chartPointsForDataUsageReceived", "LV2/m$d;", "LV2/m$d;", "()LV2/m$d;", "bundleForDnsDataUsage", "l", "chartPointsForDnsDataUsageBlocked", "m", "chartPointsForDnsDataUsageTotalRequests", "LV2/m$f;", "LV2/m$f;", "()LV2/m$f;", "bundleForDnsRequests", "o", "chartPointsForDnsRequestsSaved", "n", "p", "chartPointsForDnsRequestsSent", "chartPointsForDnsRequestsReceived", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C11863a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final BundleForRequests bundleForRequests = new BundleForRequests(0, 0, 0);

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final HashMap<Long, Points4> chartPointsForRequestsBlockedAds = new HashMap<>();

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final HashMap<Long, Points4> chartPointsForRequestsBlockedTrackers = new HashMap<>();

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final HashMap<Long, Points4> chartPointsForRequestsTotalRequests = new HashMap<>();

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final BundleForDataUsage bundleForDataUsage = new BundleForDataUsage(0, 0, 0);

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public final HashMap<Long, Points4> chartPointsForDataUsageSaved = new HashMap<>();

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final HashMap<Long, Points4> chartPointsForDataUsageSent = new HashMap<>();

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final HashMap<Long, Points4> chartPointsForDataUsageReceived = new HashMap<>();

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final BundleForDnsDataUsage bundleForDnsDataUsage = new BundleForDnsDataUsage(0, 0);

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final HashMap<Long, Points4> chartPointsForDnsDataUsageBlocked = new HashMap<>();

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public final HashMap<Long, Points4> chartPointsForDnsDataUsageTotalRequests = new HashMap<>();

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        public final BundleForDnsRequests bundleForDnsRequests = new BundleForDnsRequests(0, 0, 0);

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        public final HashMap<Long, Points4> chartPointsForDnsRequestsSaved = new HashMap<>();

        /* JADX INFO: renamed from: n, reason: from kotlin metadata */
        public final HashMap<Long, Points4> chartPointsForDnsRequestsSent = new HashMap<>();

        /* JADX INFO: renamed from: o, reason: from kotlin metadata */
        public final HashMap<Long, Points4> chartPointsForDnsRequestsReceived = new HashMap<>();

        /* JADX INFO: renamed from: p, reason: from kotlin metadata */
        public final HashMap<String, AppStatisticsData> bundleForAppStatisticsData = new HashMap<>();

        /* JADX INFO: renamed from: q, reason: from kotlin metadata */
        public final HashMap<String, SimplifiedCompanyStatisticsData> bundleForCompanyStatisticsData = new HashMap<>();

        /* JADX INFO: renamed from: a */
        public final j m12547a(DatePeriod selectedDatePeriod, PrimitiveRanges3 chartTimeRangeForRequests, PrimitiveRanges3 chartTimeRangeForDnsRequests, NetworkTypeForUI selectedNetworkTypeForRequests, NetworkTypeForUI selectedNetworkTypeForDataUsage, GroupedStatisticsSortedBy selectedStatisticsSortedByForApplications, GroupedStatisticsSortedBy selectedStatisticsSortedByForCompanies, NetworkTypeForUI selectedNetworkTypeForDns, double batteryUsageMah, AppsAndCompaniesStatisticsAssistant assistant, List<AppStatisticsToShow> appStats, Map<String, ? extends List<CompanyStatisticsToShow>> appCompanyStats) {
            Intrinsics3.m34267g(selectedDatePeriod, "selectedDatePeriod");
            Intrinsics3.m34267g(chartTimeRangeForRequests, "chartTimeRangeForRequests");
            Intrinsics3.m34267g(chartTimeRangeForDnsRequests, "chartTimeRangeForDnsRequests");
            Intrinsics3.m34267g(selectedNetworkTypeForRequests, "selectedNetworkTypeForRequests");
            Intrinsics3.m34267g(selectedNetworkTypeForDataUsage, "selectedNetworkTypeForDataUsage");
            Intrinsics3.m34267g(selectedStatisticsSortedByForApplications, "selectedStatisticsSortedByForApplications");
            Intrinsics3.m34267g(selectedStatisticsSortedByForCompanies, "selectedStatisticsSortedByForCompanies");
            Intrinsics3.m34267g(selectedNetworkTypeForDns, "selectedNetworkTypeForDns");
            Intrinsics3.m34267g(assistant, "assistant");
            Intrinsics3.m34267g(appStats, "appStats");
            Intrinsics3.m34267g(appCompanyStats, "appCompanyStats");
            BundleForRequests bundleForRequests = this.bundleForRequests;
            Collection<Points4> collectionValues = this.chartPointsForRequestsBlockedAds.values();
            Intrinsics3.m34266f(collectionValues, "<get-values>(...)");
            Collection<Points4> collectionValues2 = this.chartPointsForRequestsBlockedTrackers.values();
            Intrinsics3.m34266f(collectionValues2, "<get-values>(...)");
            Collection<Points4> collectionValues3 = this.chartPointsForRequestsTotalRequests.values();
            Intrinsics3.m34266f(collectionValues3, "<get-values>(...)");
            BundleForRequestsCharts bundleForRequestsCharts = new BundleForRequestsCharts(collectionValues, collectionValues2, collectionValues3, chartTimeRangeForRequests);
            BundleForDataUsage bundleForDataUsage = this.bundleForDataUsage;
            Collection<Points4> collectionValues4 = this.chartPointsForDataUsageSaved.values();
            Intrinsics3.m34266f(collectionValues4, "<get-values>(...)");
            Collection<Points4> collectionValues5 = this.chartPointsForDataUsageSent.values();
            Intrinsics3.m34266f(collectionValues5, "<get-values>(...)");
            Collection<Points4> collectionValues6 = this.chartPointsForDataUsageReceived.values();
            Intrinsics3.m34266f(collectionValues6, "<get-values>(...)");
            BundleForDataUsageCharts bundleForDataUsageCharts = new BundleForDataUsageCharts(collectionValues4, collectionValues5, collectionValues6, chartTimeRangeForRequests);
            BundleForDnsDataUsage bundleForDnsDataUsage = this.bundleForDnsDataUsage;
            Collection<Points4> collectionValues7 = this.chartPointsForDnsDataUsageBlocked.values();
            Intrinsics3.m34266f(collectionValues7, "<get-values>(...)");
            Collection<Points4> collectionValues8 = this.chartPointsForDnsDataUsageTotalRequests.values();
            Intrinsics3.m34266f(collectionValues8, "<get-values>(...)");
            BundleForDnsDataUsageCharts bundleForDnsDataUsageCharts = new BundleForDnsDataUsageCharts(collectionValues7, collectionValues8, chartTimeRangeForDnsRequests);
            BundleForDnsRequests bundleForDnsRequests = this.bundleForDnsRequests;
            Collection<Points4> collectionValues9 = this.chartPointsForDnsRequestsSaved.values();
            Intrinsics3.m34266f(collectionValues9, "<get-values>(...)");
            Collection<Points4> collectionValues10 = this.chartPointsForDnsRequestsSent.values();
            Intrinsics3.m34266f(collectionValues10, "<get-values>(...)");
            Collection<Points4> collectionValues11 = this.chartPointsForDnsRequestsReceived.values();
            Intrinsics3.m34266f(collectionValues11, "<get-values>(...)");
            return new j(selectedDatePeriod, selectedNetworkTypeForRequests, selectedNetworkTypeForDataUsage, selectedStatisticsSortedByForApplications, selectedStatisticsSortedByForCompanies, selectedNetworkTypeForDns, bundleForRequests, bundleForRequestsCharts, bundleForDataUsage, bundleForDataUsageCharts, bundleForDnsDataUsage, bundleForDnsDataUsageCharts, bundleForDnsRequests, new BundleForDnsRequestsCharts(collectionValues9, collectionValues10, collectionValues11, chartTimeRangeForDnsRequests), appStats, appCompanyStats, this.bundleForAppStatisticsData.size() > 3, m12566t(assistant, this.bundleForCompanyStatisticsData, selectedStatisticsSortedByForCompanies), this.bundleForCompanyStatisticsData.size() > 3, batteryUsageMah);
        }

        /* JADX INFO: renamed from: b */
        public final List<AppStatisticsToShow> m12548b(AppsAndCompaniesStatisticsAssistant assistant, HashMap<String, AppStatisticsData> bundleForAppStatisticsData, GroupedStatisticsSortedBy selected) {
            Intrinsics3.m34267g(assistant, "assistant");
            Intrinsics3.m34267g(bundleForAppStatisticsData, "bundleForAppStatisticsData");
            Intrinsics3.m34267g(selected, "selected");
            Collection<AppStatisticsData> collectionValues = bundleForAppStatisticsData.values();
            Intrinsics3.m34266f(collectionValues, "<get-values>(...)");
            List<AppStatisticsData> listM28187U0 = _Collections.m28187U0(assistant.m12868i(collectionValues, selected), 3);
            ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM28187U0, 10));
            for (AppStatisticsData appStatisticsData : listM28187U0) {
                arrayList.add(new AppStatisticsToShow(appStatisticsData.getApp().getPackageName(), appStatisticsData.getApp().getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String(), appStatisticsData.getAds(), appStatisticsData.getTrackers(), appStatisticsData.getRequests()));
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: c */
        public final HashMap<String, AppStatisticsData> m12549c() {
            return this.bundleForAppStatisticsData;
        }

        /* JADX INFO: renamed from: d */
        public final HashMap<String, SimplifiedCompanyStatisticsData> m12550d() {
            return this.bundleForCompanyStatisticsData;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final BundleForDataUsage getBundleForDataUsage() {
            return this.bundleForDataUsage;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final BundleForDnsDataUsage getBundleForDnsDataUsage() {
            return this.bundleForDnsDataUsage;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final BundleForDnsRequests getBundleForDnsRequests() {
            return this.bundleForDnsRequests;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final BundleForRequests getBundleForRequests() {
            return this.bundleForRequests;
        }

        /* JADX INFO: renamed from: i */
        public final HashMap<Long, Points4> m12555i() {
            return this.chartPointsForDataUsageReceived;
        }

        /* JADX INFO: renamed from: j */
        public final HashMap<Long, Points4> m12556j() {
            return this.chartPointsForDataUsageSaved;
        }

        /* JADX INFO: renamed from: k */
        public final HashMap<Long, Points4> m12557k() {
            return this.chartPointsForDataUsageSent;
        }

        /* JADX INFO: renamed from: l */
        public final HashMap<Long, Points4> m12558l() {
            return this.chartPointsForDnsDataUsageBlocked;
        }

        /* JADX INFO: renamed from: m */
        public final HashMap<Long, Points4> m12559m() {
            return this.chartPointsForDnsDataUsageTotalRequests;
        }

        /* JADX INFO: renamed from: n */
        public final HashMap<Long, Points4> m12560n() {
            return this.chartPointsForDnsRequestsReceived;
        }

        /* JADX INFO: renamed from: o */
        public final HashMap<Long, Points4> m12561o() {
            return this.chartPointsForDnsRequestsSaved;
        }

        /* JADX INFO: renamed from: p */
        public final HashMap<Long, Points4> m12562p() {
            return this.chartPointsForDnsRequestsSent;
        }

        /* JADX INFO: renamed from: q */
        public final HashMap<Long, Points4> m12563q() {
            return this.chartPointsForRequestsBlockedAds;
        }

        /* JADX INFO: renamed from: r */
        public final HashMap<Long, Points4> m12564r() {
            return this.chartPointsForRequestsBlockedTrackers;
        }

        /* JADX INFO: renamed from: s */
        public final HashMap<Long, Points4> m12565s() {
            return this.chartPointsForRequestsTotalRequests;
        }

        /* JADX INFO: renamed from: t */
        public final List<CompanyStatisticsToShow> m12566t(AppsAndCompaniesStatisticsAssistant assistant, HashMap<String, SimplifiedCompanyStatisticsData> bundleForCompanyStatisticsData, GroupedStatisticsSortedBy selected) {
            Collection<SimplifiedCompanyStatisticsData> collectionValues = bundleForCompanyStatisticsData.values();
            Intrinsics3.m34266f(collectionValues, "<get-values>(...)");
            List<SimplifiedCompanyStatisticsData> listM28187U0 = _Collections.m28187U0(assistant.m12869j(collectionValues, selected), 3);
            ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM28187U0, 10));
            for (SimplifiedCompanyStatisticsData simplifiedCompanyStatisticsData : listM28187U0) {
                arrayList.add(new CompanyStatisticsToShow(simplifiedCompanyStatisticsData.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String(), simplifiedCompanyStatisticsData.getDisplayName(), simplifiedCompanyStatisticsData.getIconUrl(), simplifiedCompanyStatisticsData.getBlockedAds(), simplifiedCompanyStatisticsData.getBlockedTrackers(), simplifiedCompanyStatisticsData.getTotalRequests()));
            }
            return arrayList;
        }
    }

    /* JADX INFO: renamed from: V2.m$b, reason: from toString */
    /* JADX INFO: compiled from: StatisticsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0012\u0010\u0015\"\u0004\b\u001a\u0010\u0017¨\u0006\u001b"}, m34209d2 = {"LV2/m$b;", "", "", "saved", "uploaded", "downloaded", "<init>", "(JJJ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "b", "()J", "e", "(J)V", "c", "f", DateTokenConverter.CONVERTER_KEY, "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class BundleForDataUsage {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public long saved;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public long uploaded;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public long downloaded;

        public BundleForDataUsage(long j10, long j11, long j12) {
            this.saved = j10;
            this.uploaded = j11;
            this.downloaded = j12;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getDownloaded() {
            return this.downloaded;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final long getSaved() {
            return this.saved;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final long getUploaded() {
            return this.uploaded;
        }

        /* JADX INFO: renamed from: d */
        public final void m12570d(long j10) {
            this.downloaded = j10;
        }

        /* JADX INFO: renamed from: e */
        public final void m12571e(long j10) {
            this.saved = j10;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BundleForDataUsage)) {
                return false;
            }
            BundleForDataUsage bundleForDataUsage = (BundleForDataUsage) other;
            return this.saved == bundleForDataUsage.saved && this.uploaded == bundleForDataUsage.uploaded && this.downloaded == bundleForDataUsage.downloaded;
        }

        /* JADX INFO: renamed from: f */
        public final void m12572f(long j10) {
            this.uploaded = j10;
        }

        public int hashCode() {
            return (((Long.hashCode(this.saved) * 31) + Long.hashCode(this.uploaded)) * 31) + Long.hashCode(this.downloaded);
        }

        public String toString() {
            return "BundleForDataUsage(saved=" + this.saved + ", uploaded=" + this.uploaded + ", downloaded=" + this.downloaded + ")";
        }
    }

    /* JADX INFO: renamed from: V2.m$c, reason: from toString */
    /* JADX INFO: compiled from: StatisticsViewModel.kt */
    @Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0015\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0019\u0010\u001c¨\u0006\u001d"}, m34209d2 = {"LV2/m$c;", "", "", "Lm5/k;", "savedPoints", "uploadedPoints", "downloadedPoints", "Lz7/k;", "range", "<init>", "(Ljava/util/Collection;Ljava/util/Collection;Ljava/util/Collection;Lz7/k;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Collection;", "c", "()Ljava/util/Collection;", "b", DateTokenConverter.CONVERTER_KEY, "Lz7/k;", "()Lz7/k;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class BundleForDataUsageCharts {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final Collection<Points4> savedPoints;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final Collection<Points4> uploadedPoints;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final Collection<Points4> downloadedPoints;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final PrimitiveRanges3 range;

        public BundleForDataUsageCharts(Collection<Points4> savedPoints, Collection<Points4> uploadedPoints, Collection<Points4> downloadedPoints, PrimitiveRanges3 range) {
            Intrinsics3.m34267g(savedPoints, "savedPoints");
            Intrinsics3.m34267g(uploadedPoints, "uploadedPoints");
            Intrinsics3.m34267g(downloadedPoints, "downloadedPoints");
            Intrinsics3.m34267g(range, "range");
            this.savedPoints = savedPoints;
            this.uploadedPoints = uploadedPoints;
            this.downloadedPoints = downloadedPoints;
            this.range = range;
        }

        /* JADX INFO: renamed from: a */
        public final Collection<Points4> m12573a() {
            return this.downloadedPoints;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final PrimitiveRanges3 getRange() {
            return this.range;
        }

        /* JADX INFO: renamed from: c */
        public final Collection<Points4> m12575c() {
            return this.savedPoints;
        }

        /* JADX INFO: renamed from: d */
        public final Collection<Points4> m12576d() {
            return this.uploadedPoints;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BundleForDataUsageCharts)) {
                return false;
            }
            BundleForDataUsageCharts bundleForDataUsageCharts = (BundleForDataUsageCharts) other;
            return Intrinsics3.m34262b(this.savedPoints, bundleForDataUsageCharts.savedPoints) && Intrinsics3.m34262b(this.uploadedPoints, bundleForDataUsageCharts.uploadedPoints) && Intrinsics3.m34262b(this.downloadedPoints, bundleForDataUsageCharts.downloadedPoints) && Intrinsics3.m34262b(this.range, bundleForDataUsageCharts.range);
        }

        public int hashCode() {
            return (((((this.savedPoints.hashCode() * 31) + this.uploadedPoints.hashCode()) * 31) + this.downloadedPoints.hashCode()) * 31) + this.range.hashCode();
        }

        public String toString() {
            return "BundleForDataUsageCharts(savedPoints=" + this.savedPoints + ", uploadedPoints=" + this.uploadedPoints + ", downloadedPoints=" + this.downloadedPoints + ", range=" + this.range + ")";
        }
    }

    /* JADX INFO: renamed from: V2.m$d, reason: from toString */
    /* JADX INFO: compiled from: StatisticsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\u0015¨\u0006\u0018"}, m34209d2 = {"LV2/m$d;", "", "", "blockedDnsRequests", "totalDnsRequests", "<init>", "(JJ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "()J", "c", "(J)V", "b", DateTokenConverter.CONVERTER_KEY, "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class BundleForDnsDataUsage {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public long blockedDnsRequests;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public long totalDnsRequests;

        public BundleForDnsDataUsage(long j10, long j11) {
            this.blockedDnsRequests = j10;
            this.totalDnsRequests = j11;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getBlockedDnsRequests() {
            return this.blockedDnsRequests;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final long getTotalDnsRequests() {
            return this.totalDnsRequests;
        }

        /* JADX INFO: renamed from: c */
        public final void m12579c(long j10) {
            this.blockedDnsRequests = j10;
        }

        /* JADX INFO: renamed from: d */
        public final void m12580d(long j10) {
            this.totalDnsRequests = j10;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BundleForDnsDataUsage)) {
                return false;
            }
            BundleForDnsDataUsage bundleForDnsDataUsage = (BundleForDnsDataUsage) other;
            return this.blockedDnsRequests == bundleForDnsDataUsage.blockedDnsRequests && this.totalDnsRequests == bundleForDnsDataUsage.totalDnsRequests;
        }

        public int hashCode() {
            return (Long.hashCode(this.blockedDnsRequests) * 31) + Long.hashCode(this.totalDnsRequests);
        }

        public String toString() {
            return "BundleForDnsDataUsage(blockedDnsRequests=" + this.blockedDnsRequests + ", totalDnsRequests=" + this.totalDnsRequests + ")";
        }
    }

    /* JADX INFO: renamed from: V2.m$e, reason: from toString */
    /* JADX INFO: compiled from: StatisticsViewModel.kt */
    @Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0017\u0010\u001a¨\u0006\u001b"}, m34209d2 = {"LV2/m$e;", "", "", "Lm5/k;", "blockedDnsPoints", "totalRequestsDnsPoints", "Lz7/k;", "range", "<init>", "(Ljava/util/Collection;Ljava/util/Collection;Lz7/k;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Collection;", "()Ljava/util/Collection;", "b", "c", "Lz7/k;", "()Lz7/k;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class BundleForDnsDataUsageCharts {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final Collection<Points4> blockedDnsPoints;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final Collection<Points4> totalRequestsDnsPoints;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final PrimitiveRanges3 range;

        public BundleForDnsDataUsageCharts(Collection<Points4> blockedDnsPoints, Collection<Points4> totalRequestsDnsPoints, PrimitiveRanges3 range) {
            Intrinsics3.m34267g(blockedDnsPoints, "blockedDnsPoints");
            Intrinsics3.m34267g(totalRequestsDnsPoints, "totalRequestsDnsPoints");
            Intrinsics3.m34267g(range, "range");
            this.blockedDnsPoints = blockedDnsPoints;
            this.totalRequestsDnsPoints = totalRequestsDnsPoints;
            this.range = range;
        }

        /* JADX INFO: renamed from: a */
        public final Collection<Points4> m12581a() {
            return this.blockedDnsPoints;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final PrimitiveRanges3 getRange() {
            return this.range;
        }

        /* JADX INFO: renamed from: c */
        public final Collection<Points4> m12583c() {
            return this.totalRequestsDnsPoints;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BundleForDnsDataUsageCharts)) {
                return false;
            }
            BundleForDnsDataUsageCharts bundleForDnsDataUsageCharts = (BundleForDnsDataUsageCharts) other;
            return Intrinsics3.m34262b(this.blockedDnsPoints, bundleForDnsDataUsageCharts.blockedDnsPoints) && Intrinsics3.m34262b(this.totalRequestsDnsPoints, bundleForDnsDataUsageCharts.totalRequestsDnsPoints) && Intrinsics3.m34262b(this.range, bundleForDnsDataUsageCharts.range);
        }

        public int hashCode() {
            return (((this.blockedDnsPoints.hashCode() * 31) + this.totalRequestsDnsPoints.hashCode()) * 31) + this.range.hashCode();
        }

        public String toString() {
            return "BundleForDnsDataUsageCharts(blockedDnsPoints=" + this.blockedDnsPoints + ", totalRequestsDnsPoints=" + this.totalRequestsDnsPoints + ", range=" + this.range + ")";
        }
    }

    /* JADX INFO: renamed from: V2.m$f, reason: from toString */
    /* JADX INFO: compiled from: StatisticsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0012\u0010\u0015\"\u0004\b\u001a\u0010\u0017¨\u0006\u001b"}, m34209d2 = {"LV2/m$f;", "", "", "savedForDnsRequests", "uploadedForDnsRequests", "downloadedForDnsRequests", "<init>", "(JJJ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "b", "()J", "e", "(J)V", "c", "f", DateTokenConverter.CONVERTER_KEY, "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class BundleForDnsRequests {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public long savedForDnsRequests;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public long uploadedForDnsRequests;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public long downloadedForDnsRequests;

        public BundleForDnsRequests(long j10, long j11, long j12) {
            this.savedForDnsRequests = j10;
            this.uploadedForDnsRequests = j11;
            this.downloadedForDnsRequests = j12;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getDownloadedForDnsRequests() {
            return this.downloadedForDnsRequests;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final long getSavedForDnsRequests() {
            return this.savedForDnsRequests;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final long getUploadedForDnsRequests() {
            return this.uploadedForDnsRequests;
        }

        /* JADX INFO: renamed from: d */
        public final void m12587d(long j10) {
            this.downloadedForDnsRequests = j10;
        }

        /* JADX INFO: renamed from: e */
        public final void m12588e(long j10) {
            this.savedForDnsRequests = j10;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BundleForDnsRequests)) {
                return false;
            }
            BundleForDnsRequests bundleForDnsRequests = (BundleForDnsRequests) other;
            return this.savedForDnsRequests == bundleForDnsRequests.savedForDnsRequests && this.uploadedForDnsRequests == bundleForDnsRequests.uploadedForDnsRequests && this.downloadedForDnsRequests == bundleForDnsRequests.downloadedForDnsRequests;
        }

        /* JADX INFO: renamed from: f */
        public final void m12589f(long j10) {
            this.uploadedForDnsRequests = j10;
        }

        public int hashCode() {
            return (((Long.hashCode(this.savedForDnsRequests) * 31) + Long.hashCode(this.uploadedForDnsRequests)) * 31) + Long.hashCode(this.downloadedForDnsRequests);
        }

        public String toString() {
            return "BundleForDnsRequests(savedForDnsRequests=" + this.savedForDnsRequests + ", uploadedForDnsRequests=" + this.uploadedForDnsRequests + ", downloadedForDnsRequests=" + this.downloadedForDnsRequests + ")";
        }
    }

    /* JADX INFO: renamed from: V2.m$g, reason: from toString */
    /* JADX INFO: compiled from: StatisticsViewModel.kt */
    @Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0015\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0019\u0010\u001c¨\u0006\u001d"}, m34209d2 = {"LV2/m$g;", "", "", "Lm5/k;", "savedDnsPoints", "uploadedDnsPoints", "downloadedDnsPoints", "Lz7/k;", "range", "<init>", "(Ljava/util/Collection;Ljava/util/Collection;Ljava/util/Collection;Lz7/k;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Collection;", "c", "()Ljava/util/Collection;", "b", DateTokenConverter.CONVERTER_KEY, "Lz7/k;", "()Lz7/k;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class BundleForDnsRequestsCharts {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final Collection<Points4> savedDnsPoints;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final Collection<Points4> uploadedDnsPoints;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final Collection<Points4> downloadedDnsPoints;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final PrimitiveRanges3 range;

        public BundleForDnsRequestsCharts(Collection<Points4> savedDnsPoints, Collection<Points4> uploadedDnsPoints, Collection<Points4> downloadedDnsPoints, PrimitiveRanges3 range) {
            Intrinsics3.m34267g(savedDnsPoints, "savedDnsPoints");
            Intrinsics3.m34267g(uploadedDnsPoints, "uploadedDnsPoints");
            Intrinsics3.m34267g(downloadedDnsPoints, "downloadedDnsPoints");
            Intrinsics3.m34267g(range, "range");
            this.savedDnsPoints = savedDnsPoints;
            this.uploadedDnsPoints = uploadedDnsPoints;
            this.downloadedDnsPoints = downloadedDnsPoints;
            this.range = range;
        }

        /* JADX INFO: renamed from: a */
        public final Collection<Points4> m12590a() {
            return this.downloadedDnsPoints;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final PrimitiveRanges3 getRange() {
            return this.range;
        }

        /* JADX INFO: renamed from: c */
        public final Collection<Points4> m12592c() {
            return this.savedDnsPoints;
        }

        /* JADX INFO: renamed from: d */
        public final Collection<Points4> m12593d() {
            return this.uploadedDnsPoints;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BundleForDnsRequestsCharts)) {
                return false;
            }
            BundleForDnsRequestsCharts bundleForDnsRequestsCharts = (BundleForDnsRequestsCharts) other;
            return Intrinsics3.m34262b(this.savedDnsPoints, bundleForDnsRequestsCharts.savedDnsPoints) && Intrinsics3.m34262b(this.uploadedDnsPoints, bundleForDnsRequestsCharts.uploadedDnsPoints) && Intrinsics3.m34262b(this.downloadedDnsPoints, bundleForDnsRequestsCharts.downloadedDnsPoints) && Intrinsics3.m34262b(this.range, bundleForDnsRequestsCharts.range);
        }

        public int hashCode() {
            return (((((this.savedDnsPoints.hashCode() * 31) + this.uploadedDnsPoints.hashCode()) * 31) + this.downloadedDnsPoints.hashCode()) * 31) + this.range.hashCode();
        }

        public String toString() {
            return "BundleForDnsRequestsCharts(savedDnsPoints=" + this.savedDnsPoints + ", uploadedDnsPoints=" + this.uploadedDnsPoints + ", downloadedDnsPoints=" + this.downloadedDnsPoints + ", range=" + this.range + ")";
        }
    }

    /* JADX INFO: renamed from: V2.m$h, reason: from toString */
    /* JADX INFO: compiled from: StatisticsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0013\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001a\u0010\u0016¨\u0006\u001b"}, m34209d2 = {"LV2/m$h;", "", "", "blockedAds", "blockedTrackers", "totalRequests", "<init>", "(JJJ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "()J", DateTokenConverter.CONVERTER_KEY, "(J)V", "b", "e", "c", "f", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class BundleForRequests {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public long blockedAds;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public long blockedTrackers;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public long totalRequests;

        public BundleForRequests(long j10, long j11, long j12) {
            this.blockedAds = j10;
            this.blockedTrackers = j11;
            this.totalRequests = j12;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getBlockedAds() {
            return this.blockedAds;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final long getBlockedTrackers() {
            return this.blockedTrackers;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final long getTotalRequests() {
            return this.totalRequests;
        }

        /* JADX INFO: renamed from: d */
        public final void m12597d(long j10) {
            this.blockedAds = j10;
        }

        /* JADX INFO: renamed from: e */
        public final void m12598e(long j10) {
            this.blockedTrackers = j10;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BundleForRequests)) {
                return false;
            }
            BundleForRequests bundleForRequests = (BundleForRequests) other;
            return this.blockedAds == bundleForRequests.blockedAds && this.blockedTrackers == bundleForRequests.blockedTrackers && this.totalRequests == bundleForRequests.totalRequests;
        }

        /* JADX INFO: renamed from: f */
        public final void m12599f(long j10) {
            this.totalRequests = j10;
        }

        public int hashCode() {
            return (((Long.hashCode(this.blockedAds) * 31) + Long.hashCode(this.blockedTrackers)) * 31) + Long.hashCode(this.totalRequests);
        }

        public String toString() {
            return "BundleForRequests(blockedAds=" + this.blockedAds + ", blockedTrackers=" + this.blockedTrackers + ", totalRequests=" + this.totalRequests + ")";
        }
    }

    /* JADX INFO: renamed from: V2.m$i, reason: from toString */
    /* JADX INFO: compiled from: StatisticsViewModel.kt */
    @Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0018\u0010\u0017R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\u0017R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0019\u0010\u001c¨\u0006\u001d"}, m34209d2 = {"LV2/m$i;", "", "", "Lm5/k;", "blockedAdsPoints", "blockedTrackersPoints", "totalRequestsPoints", "Lz7/k;", "range", "<init>", "(Ljava/util/Collection;Ljava/util/Collection;Ljava/util/Collection;Lz7/k;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Collection;", "()Ljava/util/Collection;", "b", "c", DateTokenConverter.CONVERTER_KEY, "Lz7/k;", "()Lz7/k;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class BundleForRequestsCharts {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final Collection<Points4> blockedAdsPoints;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final Collection<Points4> blockedTrackersPoints;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final Collection<Points4> totalRequestsPoints;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final PrimitiveRanges3 range;

        public BundleForRequestsCharts(Collection<Points4> blockedAdsPoints, Collection<Points4> blockedTrackersPoints, Collection<Points4> totalRequestsPoints, PrimitiveRanges3 range) {
            Intrinsics3.m34267g(blockedAdsPoints, "blockedAdsPoints");
            Intrinsics3.m34267g(blockedTrackersPoints, "blockedTrackersPoints");
            Intrinsics3.m34267g(totalRequestsPoints, "totalRequestsPoints");
            Intrinsics3.m34267g(range, "range");
            this.blockedAdsPoints = blockedAdsPoints;
            this.blockedTrackersPoints = blockedTrackersPoints;
            this.totalRequestsPoints = totalRequestsPoints;
            this.range = range;
        }

        /* JADX INFO: renamed from: a */
        public final Collection<Points4> m12600a() {
            return this.blockedAdsPoints;
        }

        /* JADX INFO: renamed from: b */
        public final Collection<Points4> m12601b() {
            return this.blockedTrackersPoints;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final PrimitiveRanges3 getRange() {
            return this.range;
        }

        /* JADX INFO: renamed from: d */
        public final Collection<Points4> m12603d() {
            return this.totalRequestsPoints;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BundleForRequestsCharts)) {
                return false;
            }
            BundleForRequestsCharts bundleForRequestsCharts = (BundleForRequestsCharts) other;
            return Intrinsics3.m34262b(this.blockedAdsPoints, bundleForRequestsCharts.blockedAdsPoints) && Intrinsics3.m34262b(this.blockedTrackersPoints, bundleForRequestsCharts.blockedTrackersPoints) && Intrinsics3.m34262b(this.totalRequestsPoints, bundleForRequestsCharts.totalRequestsPoints) && Intrinsics3.m34262b(this.range, bundleForRequestsCharts.range);
        }

        public int hashCode() {
            return (((((this.blockedAdsPoints.hashCode() * 31) + this.blockedTrackersPoints.hashCode()) * 31) + this.totalRequestsPoints.hashCode()) * 31) + this.range.hashCode();
        }

        public String toString() {
            return "BundleForRequestsCharts(blockedAdsPoints=" + this.blockedAdsPoints + ", blockedTrackersPoints=" + this.blockedTrackersPoints + ", totalRequestsPoints=" + this.totalRequestsPoints + ", range=" + this.range + ")";
        }
    }

    /* JADX INFO: renamed from: V2.m$j */
    /* JADX INFO: compiled from: StatisticsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b6\b\u0016\u0018\u00002\u00020\u0001BÉ\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001b\u0012\u0018\u0010!\u001a\u0014\u0012\u0004\u0012\u00020\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001b0\u001e\u0012\u0006\u0010#\u001a\u00020\"\u0012\u000e\u0010$\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001b\u0012\u0006\u0010%\u001a\u00020\"\u0012\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b2\u0010/\u001a\u0004\b3\u00101R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b8\u00105\u001a\u0004\b9\u00107R\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b:\u0010/\u001a\u0004\b;\u00101R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\b4\u0010FR\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b>\u0010G\u001a\u0004\b8\u0010HR\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\bB\u0010I\u001a\u0004\b:\u0010JR\u0017\u0010\u0016\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\b<\u0010MR\u0017\u0010\u0018\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b,\u0010N\u001a\u0004\b@\u0010OR\u0017\u0010\u001a\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b3\u0010P\u001a\u0004\bD\u0010QR\u001f\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001b8\u0006¢\u0006\f\n\u0004\b;\u0010R\u001a\u0004\b.\u0010SR)\u0010!\u001a\u0014\u0012\u0004\u0012\u00020\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001b0\u001e8\u0006¢\u0006\f\n\u0004\b0\u0010T\u001a\u0004\b*\u0010UR\u0017\u0010#\u001a\u00020\"8\u0006¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bV\u0010XR\u001f\u0010$\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001b8\u0006¢\u0006\f\n\u0004\bY\u0010R\u001a\u0004\bK\u0010SR\u0017\u0010%\u001a\u00020\"8\u0006¢\u0006\f\n\u0004\b6\u0010W\u001a\u0004\bY\u0010XR\u0017\u0010'\u001a\u00020&8\u0006¢\u0006\f\n\u0004\b9\u0010Z\u001a\u0004\b2\u0010[¨\u0006\\"}, m34209d2 = {"LV2/m$j;", "", "Lcom/adguard/android/storage/DatePeriod;", "datePeriod", "Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;", "networkTypeForRequests", "networkTypeForDataUsage", "Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "statisticsSortedByForApplications", "statisticsSortedByForCompanies", "networkTypeForDns", "LV2/m$h;", "bundleForRequests", "LV2/m$i;", "bundleForRequestsCharts", "LV2/m$b;", "bundleForDataUsage", "LV2/m$c;", "bundleForDataUsageCharts", "LV2/m$d;", "bundleForDnsDataUsage", "LV2/m$e;", "bundleForDnsDataUsageCharts", "LV2/m$f;", "bundleForDnsRequests", "LV2/m$g;", "bundleForDnsRequestsCharts", "", "LW2/b;", "applicationStatisticsToShow", "", "", "LW2/e;", "appCompanyStatistics", "", "showSeeMoreApplications", "companyStatisticsToShow", "showSeeMoreCompanies", "", "batteryUsageMah", "<init>", "(Lcom/adguard/android/storage/DatePeriod;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;LV2/m$h;LV2/m$i;LV2/m$b;LV2/m$c;LV2/m$d;LV2/m$e;LV2/m$f;LV2/m$g;Ljava/util/List;Ljava/util/Map;ZLjava/util/List;ZD)V", "a", "Lcom/adguard/android/storage/DatePeriod;", "m", "()Lcom/adguard/android/storage/DatePeriod;", "b", "Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;", "p", "()Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;", "c", "n", DateTokenConverter.CONVERTER_KEY, "Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "s", "()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "e", "t", "f", "o", "g", "LV2/m$h;", "j", "()LV2/m$h;", "h", "LV2/m$i;", "k", "()LV2/m$i;", IntegerTokenConverter.CONVERTER_KEY, "LV2/m$b;", "()LV2/m$b;", "LV2/m$c;", "()LV2/m$c;", "LV2/m$d;", "()LV2/m$d;", "l", "LV2/m$e;", "()LV2/m$e;", "LV2/m$f;", "()LV2/m$f;", "LV2/m$g;", "()LV2/m$g;", "Ljava/util/List;", "()Ljava/util/List;", "Ljava/util/Map;", "()Ljava/util/Map;", "q", "Z", "()Z", "r", "D", "()D", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static class j {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final DatePeriod datePeriod;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final NetworkTypeForUI networkTypeForRequests;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final NetworkTypeForUI networkTypeForDataUsage;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final GroupedStatisticsSortedBy statisticsSortedByForApplications;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final GroupedStatisticsSortedBy statisticsSortedByForCompanies;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public final NetworkTypeForUI networkTypeForDns;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final BundleForRequests bundleForRequests;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final BundleForRequestsCharts bundleForRequestsCharts;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final BundleForDataUsage bundleForDataUsage;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final BundleForDataUsageCharts bundleForDataUsageCharts;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public final BundleForDnsDataUsage bundleForDnsDataUsage;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        public final BundleForDnsDataUsageCharts bundleForDnsDataUsageCharts;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        public final BundleForDnsRequests bundleForDnsRequests;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata */
        public final BundleForDnsRequestsCharts bundleForDnsRequestsCharts;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata */
        public final List<AppStatisticsToShow> applicationStatisticsToShow;

        /* JADX INFO: renamed from: p, reason: from kotlin metadata */
        public final Map<String, List<CompanyStatisticsToShow>> appCompanyStatistics;

        /* JADX INFO: renamed from: q, reason: from kotlin metadata */
        public final boolean showSeeMoreApplications;

        /* JADX INFO: renamed from: r, reason: from kotlin metadata */
        public final List<CompanyStatisticsToShow> companyStatisticsToShow;

        /* JADX INFO: renamed from: s, reason: from kotlin metadata */
        public final boolean showSeeMoreCompanies;

        /* JADX INFO: renamed from: t, reason: from kotlin metadata */
        public final double batteryUsageMah;

        /* JADX WARN: Multi-variable type inference failed */
        public j(DatePeriod datePeriod, NetworkTypeForUI networkTypeForRequests, NetworkTypeForUI networkTypeForDataUsage, GroupedStatisticsSortedBy statisticsSortedByForApplications, GroupedStatisticsSortedBy statisticsSortedByForCompanies, NetworkTypeForUI networkTypeForDns, BundleForRequests bundleForRequests, BundleForRequestsCharts bundleForRequestsCharts, BundleForDataUsage bundleForDataUsage, BundleForDataUsageCharts bundleForDataUsageCharts, BundleForDnsDataUsage bundleForDnsDataUsage, BundleForDnsDataUsageCharts bundleForDnsDataUsageCharts, BundleForDnsRequests bundleForDnsRequests, BundleForDnsRequestsCharts bundleForDnsRequestsCharts, List<AppStatisticsToShow> list, Map<String, ? extends List<CompanyStatisticsToShow>> appCompanyStatistics, boolean z9, List<CompanyStatisticsToShow> list2, boolean z10, double d10) {
            Intrinsics3.m34267g(datePeriod, "datePeriod");
            Intrinsics3.m34267g(networkTypeForRequests, "networkTypeForRequests");
            Intrinsics3.m34267g(networkTypeForDataUsage, "networkTypeForDataUsage");
            Intrinsics3.m34267g(statisticsSortedByForApplications, "statisticsSortedByForApplications");
            Intrinsics3.m34267g(statisticsSortedByForCompanies, "statisticsSortedByForCompanies");
            Intrinsics3.m34267g(networkTypeForDns, "networkTypeForDns");
            Intrinsics3.m34267g(bundleForRequests, "bundleForRequests");
            Intrinsics3.m34267g(bundleForRequestsCharts, "bundleForRequestsCharts");
            Intrinsics3.m34267g(bundleForDataUsage, "bundleForDataUsage");
            Intrinsics3.m34267g(bundleForDataUsageCharts, "bundleForDataUsageCharts");
            Intrinsics3.m34267g(bundleForDnsDataUsage, "bundleForDnsDataUsage");
            Intrinsics3.m34267g(bundleForDnsDataUsageCharts, "bundleForDnsDataUsageCharts");
            Intrinsics3.m34267g(bundleForDnsRequests, "bundleForDnsRequests");
            Intrinsics3.m34267g(bundleForDnsRequestsCharts, "bundleForDnsRequestsCharts");
            Intrinsics3.m34267g(appCompanyStatistics, "appCompanyStatistics");
            this.datePeriod = datePeriod;
            this.networkTypeForRequests = networkTypeForRequests;
            this.networkTypeForDataUsage = networkTypeForDataUsage;
            this.statisticsSortedByForApplications = statisticsSortedByForApplications;
            this.statisticsSortedByForCompanies = statisticsSortedByForCompanies;
            this.networkTypeForDns = networkTypeForDns;
            this.bundleForRequests = bundleForRequests;
            this.bundleForRequestsCharts = bundleForRequestsCharts;
            this.bundleForDataUsage = bundleForDataUsage;
            this.bundleForDataUsageCharts = bundleForDataUsageCharts;
            this.bundleForDnsDataUsage = bundleForDnsDataUsage;
            this.bundleForDnsDataUsageCharts = bundleForDnsDataUsageCharts;
            this.bundleForDnsRequests = bundleForDnsRequests;
            this.bundleForDnsRequestsCharts = bundleForDnsRequestsCharts;
            this.applicationStatisticsToShow = list;
            this.appCompanyStatistics = appCompanyStatistics;
            this.showSeeMoreApplications = z9;
            this.companyStatisticsToShow = list2;
            this.showSeeMoreCompanies = z10;
            this.batteryUsageMah = d10;
        }

        /* JADX INFO: renamed from: a */
        public final Map<String, List<CompanyStatisticsToShow>> m12604a() {
            return this.appCompanyStatistics;
        }

        /* JADX INFO: renamed from: b */
        public final List<AppStatisticsToShow> m12605b() {
            return this.applicationStatisticsToShow;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final double getBatteryUsageMah() {
            return this.batteryUsageMah;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final BundleForDataUsage getBundleForDataUsage() {
            return this.bundleForDataUsage;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final BundleForDataUsageCharts getBundleForDataUsageCharts() {
            return this.bundleForDataUsageCharts;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final BundleForDnsDataUsage getBundleForDnsDataUsage() {
            return this.bundleForDnsDataUsage;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final BundleForDnsDataUsageCharts getBundleForDnsDataUsageCharts() {
            return this.bundleForDnsDataUsageCharts;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final BundleForDnsRequests getBundleForDnsRequests() {
            return this.bundleForDnsRequests;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final BundleForDnsRequestsCharts getBundleForDnsRequestsCharts() {
            return this.bundleForDnsRequestsCharts;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final BundleForRequests getBundleForRequests() {
            return this.bundleForRequests;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final BundleForRequestsCharts getBundleForRequestsCharts() {
            return this.bundleForRequestsCharts;
        }

        /* JADX INFO: renamed from: l */
        public final List<CompanyStatisticsToShow> m12615l() {
            return this.companyStatisticsToShow;
        }

        /* JADX INFO: renamed from: m, reason: from getter */
        public final DatePeriod getDatePeriod() {
            return this.datePeriod;
        }

        /* JADX INFO: renamed from: n, reason: from getter */
        public final NetworkTypeForUI getNetworkTypeForDataUsage() {
            return this.networkTypeForDataUsage;
        }

        /* JADX INFO: renamed from: o, reason: from getter */
        public final NetworkTypeForUI getNetworkTypeForDns() {
            return this.networkTypeForDns;
        }

        /* JADX INFO: renamed from: p, reason: from getter */
        public final NetworkTypeForUI getNetworkTypeForRequests() {
            return this.networkTypeForRequests;
        }

        /* JADX INFO: renamed from: q, reason: from getter */
        public final boolean getShowSeeMoreApplications() {
            return this.showSeeMoreApplications;
        }

        /* JADX INFO: renamed from: r, reason: from getter */
        public final boolean getShowSeeMoreCompanies() {
            return this.showSeeMoreCompanies;
        }

        /* JADX INFO: renamed from: s, reason: from getter */
        public final GroupedStatisticsSortedBy getStatisticsSortedByForApplications() {
            return this.statisticsSortedByForApplications;
        }

        /* JADX INFO: renamed from: t, reason: from getter */
        public final GroupedStatisticsSortedBy getStatisticsSortedByForCompanies() {
            return this.statisticsSortedByForCompanies;
        }
    }

    /* JADX INFO: renamed from: V2.m$k */
    /* JADX INFO: compiled from: StatisticsViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class k {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f11161a;

        static {
            int[] iArr = new int[DatePeriod.values().length];
            try {
                iArr[DatePeriod.Today.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DatePeriod.LastWeek.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DatePeriod.LastMonth.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DatePeriod.AllTime.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f11161a = iArr;
        }
    }

    /* JADX INFO: renamed from: V2.m$l */
    /* JADX INFO: compiled from: StatisticsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class l extends Lambda implements InterfaceC10177a<Unit> {
        public l() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            StatisticsViewModel.this.batteryManager.m37117k();
            StatisticsViewModel.this.statisticsManager.m16122B();
            StatisticsViewModel.this.filteringLogManager.m3578Nb();
            StatisticsViewModel.this.m12541u();
        }
    }

    /* JADX INFO: renamed from: V2.m$m */
    /* JADX INFO: compiled from: StatisticsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lh1/a;", "it", "", "a", "(Lh1/a;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class m extends Lambda implements Function1<SimplifiedConnectionStatistics, Boolean> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ NetworkTypeForUI f11164i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(NetworkTypeForUI networkTypeForUI) {
            super(1);
            this.f11164i = networkTypeForUI;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(SimplifiedConnectionStatistics it) {
            Intrinsics3.m34267g(it, "it");
            return Boolean.valueOf(StatisticsViewModel.this.m12535o(this.f11164i, it.getNetworkType()));
        }
    }

    /* JADX INFO: renamed from: V2.m$n */
    /* JADX INFO: compiled from: StatisticsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lh1/a;", "it", "Le7/E;", "a", "(Lh1/a;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class n extends Lambda implements Function1<SimplifiedConnectionStatistics, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C11863a f11165e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(C11863a c11863a) {
            super(1);
            this.f11165e = c11863a;
        }

        /* JADX INFO: renamed from: a */
        public final void m12625a(SimplifiedConnectionStatistics it) {
            Intrinsics3.m34267g(it, "it");
            BundleForDataUsage bundleForDataUsage = this.f11165e.getBundleForDataUsage();
            bundleForDataUsage.m12571e(bundleForDataUsage.getSaved() + it.getBytesSaved());
            BundleForDataUsage bundleForDataUsage2 = this.f11165e.getBundleForDataUsage();
            bundleForDataUsage2.m12572f(bundleForDataUsage2.getUploaded() + it.getBytesSent());
            BundleForDataUsage bundleForDataUsage3 = this.f11165e.getBundleForDataUsage();
            bundleForDataUsage3.m12570d(bundleForDataUsage3.getDownloaded() + it.getBytesReceived());
            ChartPoints.m12870a(this.f11165e.m12556j(), it.getTime(), it.getBytesSaved());
            ChartPoints.m12870a(this.f11165e.m12557k(), it.getTime(), it.getBytesSent());
            ChartPoints.m12870a(this.f11165e.m12555i(), it.getTime(), it.getBytesReceived());
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SimplifiedConnectionStatistics simplifiedConnectionStatistics) {
            m12625a(simplifiedConnectionStatistics);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: V2.m$o */
    /* JADX INFO: compiled from: StatisticsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lh1/a;", "it", "", "a", "(Lh1/a;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class o extends Lambda implements Function1<SimplifiedConnectionStatistics, Boolean> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ NetworkTypeForUI f11167i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(NetworkTypeForUI networkTypeForUI) {
            super(1);
            this.f11167i = networkTypeForUI;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(SimplifiedConnectionStatistics it) {
            Intrinsics3.m34267g(it, "it");
            return Boolean.valueOf(StatisticsViewModel.this.m12535o(this.f11167i, it.getNetworkType()));
        }
    }

    /* JADX INFO: renamed from: V2.m$p */
    /* JADX INFO: compiled from: StatisticsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lh1/a;", "it", "Le7/E;", "a", "(Lh1/a;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class p extends Lambda implements Function1<SimplifiedConnectionStatistics, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C11863a f11168e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(C11863a c11863a) {
            super(1);
            this.f11168e = c11863a;
        }

        /* JADX INFO: renamed from: a */
        public final void m12627a(SimplifiedConnectionStatistics it) {
            Intrinsics3.m34267g(it, "it");
            long dnsBlockedRequests = it.getDnsBlockedRequests() + it.getDnsBlockedTrackers();
            BundleForDnsDataUsage bundleForDnsDataUsage = this.f11168e.getBundleForDnsDataUsage();
            bundleForDnsDataUsage.m12579c(bundleForDnsDataUsage.getBlockedDnsRequests() + dnsBlockedRequests);
            BundleForDnsDataUsage bundleForDnsDataUsage2 = this.f11168e.getBundleForDnsDataUsage();
            bundleForDnsDataUsage2.m12580d(bundleForDnsDataUsage2.getTotalDnsRequests() + it.getDnsTotalRequests());
            ChartPoints.m12870a(this.f11168e.m12558l(), it.getTime(), dnsBlockedRequests);
            ChartPoints.m12870a(this.f11168e.m12559m(), it.getTime(), it.getDnsTotalRequests());
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SimplifiedConnectionStatistics simplifiedConnectionStatistics) {
            m12627a(simplifiedConnectionStatistics);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: V2.m$q */
    /* JADX INFO: compiled from: StatisticsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lh1/a;", "it", "", "a", "(Lh1/a;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class q extends Lambda implements Function1<SimplifiedConnectionStatistics, Boolean> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ NetworkTypeForUI f11170i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(NetworkTypeForUI networkTypeForUI) {
            super(1);
            this.f11170i = networkTypeForUI;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(SimplifiedConnectionStatistics it) {
            Intrinsics3.m34267g(it, "it");
            return Boolean.valueOf(StatisticsViewModel.this.m12535o(this.f11170i, it.getNetworkType()));
        }
    }

    /* JADX INFO: renamed from: V2.m$r */
    /* JADX INFO: compiled from: StatisticsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lh1/a;", "it", "Le7/E;", "a", "(Lh1/a;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class r extends Lambda implements Function1<SimplifiedConnectionStatistics, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C11863a f11171e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(C11863a c11863a) {
            super(1);
            this.f11171e = c11863a;
        }

        /* JADX INFO: renamed from: a */
        public final void m12629a(SimplifiedConnectionStatistics it) {
            Intrinsics3.m34267g(it, "it");
            BundleForDnsRequests bundleForDnsRequests = this.f11171e.getBundleForDnsRequests();
            bundleForDnsRequests.m12588e(bundleForDnsRequests.getSavedForDnsRequests() + it.getDnsDataSaved());
            BundleForDnsRequests bundleForDnsRequests2 = this.f11171e.getBundleForDnsRequests();
            bundleForDnsRequests2.m12589f(bundleForDnsRequests2.getUploadedForDnsRequests() + it.getDnsDataUploaded());
            BundleForDnsRequests bundleForDnsRequests3 = this.f11171e.getBundleForDnsRequests();
            bundleForDnsRequests3.m12587d(bundleForDnsRequests3.getDownloadedForDnsRequests() + it.getDnsDataDownloaded());
            ChartPoints.m12870a(this.f11171e.m12561o(), it.getTime(), it.getDnsDataSaved());
            ChartPoints.m12870a(this.f11171e.m12562p(), it.getTime(), it.getDnsDataUploaded());
            ChartPoints.m12870a(this.f11171e.m12560n(), it.getTime(), it.getDnsDataDownloaded());
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SimplifiedConnectionStatistics simplifiedConnectionStatistics) {
            m12629a(simplifiedConnectionStatistics);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: V2.m$s */
    /* JADX INFO: compiled from: StatisticsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lh1/a;", "it", "", "a", "(Lh1/a;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class s extends Lambda implements Function1<SimplifiedConnectionStatistics, Boolean> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ NetworkTypeForUI f11173i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(NetworkTypeForUI networkTypeForUI) {
            super(1);
            this.f11173i = networkTypeForUI;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(SimplifiedConnectionStatistics it) {
            Intrinsics3.m34267g(it, "it");
            return Boolean.valueOf(StatisticsViewModel.this.m12535o(this.f11173i, it.getNetworkType()));
        }
    }

    /* JADX INFO: renamed from: V2.m$t */
    /* JADX INFO: compiled from: StatisticsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lh1/a;", "it", "Le7/E;", "a", "(Lh1/a;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class t extends Lambda implements Function1<SimplifiedConnectionStatistics, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C11863a f11174e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t(C11863a c11863a) {
            super(1);
            this.f11174e = c11863a;
        }

        /* JADX INFO: renamed from: a */
        public final void m12631a(SimplifiedConnectionStatistics it) {
            Intrinsics3.m34267g(it, "it");
            BundleForRequests bundleForRequests = this.f11174e.getBundleForRequests();
            bundleForRequests.m12597d(bundleForRequests.getBlockedAds() + it.getBlockedAds());
            BundleForRequests bundleForRequests2 = this.f11174e.getBundleForRequests();
            bundleForRequests2.m12598e(bundleForRequests2.getBlockedTrackers() + it.getBlockedTrackers());
            BundleForRequests bundleForRequests3 = this.f11174e.getBundleForRequests();
            bundleForRequests3.m12599f(bundleForRequests3.getTotalRequests() + it.getTotalRequests());
            ChartPoints.m12870a(this.f11174e.m12563q(), it.getTime(), it.getBlockedAds());
            ChartPoints.m12870a(this.f11174e.m12564r(), it.getTime(), it.getBlockedTrackers());
            ChartPoints.m12870a(this.f11174e.m12565s(), it.getTime(), it.getTotalRequests());
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SimplifiedConnectionStatistics simplifiedConnectionStatistics) {
            m12631a(simplifiedConnectionStatistics);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: V2.m$u */
    /* JADX INFO: compiled from: StatisticsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class u extends Lambda implements InterfaceC10177a<Unit> {
        public u() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DatePeriod datePeriodMo32960F2 = StatisticsViewModel.this.uiSettingsManager.mo32960F2();
            BatteryUsage batteryUsageM37126t = StatisticsViewModel.this.batteryManager.m37126t(new TimeRangeUnit3());
            double processBatteryUsage = batteryUsageM37126t.getProcessBatteryUsage() + batteryUsageM37126t.getChildBatteryUsage();
            List<AggregatedAppStatistics> listM16124D = StatisticsViewModel.this.statisticsManager.m16124D(DatePeriodExtensions.m28734b(datePeriodMo32960F2));
            List listM16093F = StatisticsManager.m16093F(StatisticsViewModel.this.statisticsManager, DatePeriodExtensions.m28734b(datePeriodMo32960F2), null, 2, null);
            List<SimplifiedConnectionStatistics> listM16128I = StatisticsViewModel.this.statisticsManager.m16128I(DatePeriodExtensions.m28734b(datePeriodMo32960F2));
            OptionalHolder optionalHolder = StatisticsViewModel.this.configurationHolder;
            StatisticsViewModel statisticsViewModel = StatisticsViewModel.this;
            optionalHolder.m1367e(statisticsViewModel.m12532k(listM16128I, listM16124D, listM16093F, datePeriodMo32960F2, statisticsViewModel.uiSettingsManager.mo33008n3(), StatisticsViewModel.this.uiSettingsManager.mo32982V1(), StatisticsViewModel.this.uiSettingsManager.mo33015s(), StatisticsViewModel.this.uiSettingsManager.mo32995d1(), StatisticsViewModel.this.uiSettingsManager.mo33011q0(), processBatteryUsage));
            StatisticsViewModel.this.m12533l().postValue(StatisticsViewModel.this.configurationHolder);
        }
    }

    /* JADX INFO: renamed from: V2.m$v */
    /* JADX INFO: compiled from: StatisticsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class v extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ NetworkTypeForUI f11177i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public v(NetworkTypeForUI networkTypeForUI) {
            super(0);
            this.f11177i = networkTypeForUI;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            StatisticsViewModel.this.uiSettingsManager.mo32964H3(this.f11177i);
            StatisticsViewModel.this.m12541u();
        }
    }

    /* JADX INFO: renamed from: V2.m$w */
    /* JADX INFO: compiled from: StatisticsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class w extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ NetworkTypeForUI f11179i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public w(NetworkTypeForUI networkTypeForUI) {
            super(0);
            this.f11179i = networkTypeForUI;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            StatisticsViewModel.this.uiSettingsManager.mo32971L0(this.f11179i);
            StatisticsViewModel.this.m12541u();
        }
    }

    /* JADX INFO: renamed from: V2.m$x */
    /* JADX INFO: compiled from: StatisticsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class x extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ NetworkTypeForUI f11181i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public x(NetworkTypeForUI networkTypeForUI) {
            super(0);
            this.f11181i = networkTypeForUI;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            StatisticsViewModel.this.uiSettingsManager.mo32990Z(this.f11181i);
            StatisticsViewModel.this.m12541u();
        }
    }

    /* JADX INFO: renamed from: V2.m$y */
    /* JADX INFO: compiled from: StatisticsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class y extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DatePeriod f11183i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public y(DatePeriod datePeriod) {
            super(0);
            this.f11183i = datePeriod;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            StatisticsViewModel.this.uiSettingsManager.mo32979T(this.f11183i);
            StatisticsViewModel.this.m12541u();
        }
    }

    /* JADX INFO: renamed from: V2.m$z */
    /* JADX INFO: compiled from: StatisticsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class z extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ GroupedStatisticsSortedBy f11185i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public z(GroupedStatisticsSortedBy groupedStatisticsSortedBy) {
            super(0);
            this.f11185i = groupedStatisticsSortedBy;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            StatisticsViewModel.this.uiSettingsManager.mo32980U1(this.f11185i);
            StatisticsViewModel.this.m12541u();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StatisticsViewModel(StatisticsManager statisticsManager, Links links, UiSettingsManager uiSettingsManager, AppsProvider appsProvider, IconsProvider iconsProvider, BatteryManager batteryManager, FilteringLogManager filteringLogManager, EventsManager eventsManager, Threading threading) {
        super(eventsManager);
        Intrinsics3.m34267g(statisticsManager, "statisticsManager");
        Intrinsics3.m34267g(links, "links");
        Intrinsics3.m34267g(uiSettingsManager, "uiSettingsManager");
        Intrinsics3.m34267g(appsProvider, "appsProvider");
        Intrinsics3.m34267g(iconsProvider, "iconsProvider");
        Intrinsics3.m34267g(batteryManager, "batteryManager");
        Intrinsics3.m34267g(filteringLogManager, "filteringLogManager");
        Intrinsics3.m34267g(eventsManager, "eventsManager");
        Intrinsics3.m34267g(threading, "threading");
        this.statisticsManager = statisticsManager;
        this.uiSettingsManager = uiSettingsManager;
        this.appsProvider = appsProvider;
        this.iconsProvider = iconsProvider;
        this.batteryManager = batteryManager;
        this.filteringLogManager = filteringLogManager;
        this.configurationLiveData = new RealTimeLiveData<>();
        this.configurationHolder = new OptionalHolder<>(null, 1, null);
        this.assistant = new AppsAndCompaniesStatisticsAssistant(links.mo1619I(), statisticsManager.m16126G());
        this.singleThread = threading.mo34954b("statistics");
    }

    /* JADX INFO: renamed from: m */
    private final PrimitiveRanges3 m12527m(DatePeriod selectedDatePeriod, long startTimeForAllRequests) {
        int i10 = k.f11161a[selectedDatePeriod.ordinal()];
        if (i10 == 1 || i10 == 2 || i10 == 3) {
            return DatePeriodExtensions.m28734b(selectedDatePeriod).m7719d();
        }
        if (i10 == 4) {
            return new PrimitiveRanges3(startTimeForAllRequests, System.currentTimeMillis());
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: A */
    public final void m12528A(GroupedStatisticsSortedBy statisticsSortedBy) {
        Intrinsics3.m34267g(statisticsSortedBy, "statisticsSortedBy");
        this.singleThread.mo34931d(new z(statisticsSortedBy));
    }

    /* JADX INFO: renamed from: B */
    public final void m12529B(GroupedStatisticsSortedBy statisticsSortedBy) {
        Intrinsics3.m34267g(statisticsSortedBy, "statisticsSortedBy");
        this.singleThread.mo34931d(new A(statisticsSortedBy));
    }

    /* JADX INFO: renamed from: C */
    public final void m12530C(SimplifiedConnectionStatistics simplifiedConnectionStatistics, Function1<? super SimplifiedConnectionStatistics, Boolean> function1, Function1<? super SimplifiedConnectionStatistics, Unit> function2) {
        if (function1 == null || function1.invoke(simplifiedConnectionStatistics).booleanValue()) {
            function2.invoke(simplifiedConnectionStatistics);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m12531j() {
        this.singleThread.mo34931d(new l());
    }

    /* JADX INFO: renamed from: k */
    public final j m12532k(List<SimplifiedConnectionStatistics> simplifiedStatistics, List<AggregatedAppStatistics> simplifiedAppStatistics, List<AggregatedCompanyStatistics> simplifiedCompanyStatistics, DatePeriod selectedDatePeriod, NetworkTypeForUI selectedNetworkTypeForRequests, NetworkTypeForUI selectedNetworkTypeForDataUsage, GroupedStatisticsSortedBy selectedStatisticsSortedByForApplications, GroupedStatisticsSortedBy selectedStatisticsSortedByForCompanies, NetworkTypeForUI selectedNetworkTypeForDns, double batteryUsageMah) {
        C11863a c11863a = new C11863a();
        List<AppsProvider.d> listMo29372a = this.appsProvider.mo29372a(false);
        Holder<Long> holder = new Holder<>(Long.valueOf(System.currentTimeMillis()));
        Holder<Long> holder2 = new Holder<>(Long.valueOf(System.currentTimeMillis()));
        for (SimplifiedConnectionStatistics simplifiedConnectionStatistics : simplifiedStatistics) {
            m12539s(simplifiedConnectionStatistics, selectedNetworkTypeForRequests, c11863a);
            m12536p(simplifiedConnectionStatistics, selectedNetworkTypeForDataUsage, c11863a);
            m12537q(simplifiedConnectionStatistics, selectedNetworkTypeForDns, c11863a);
            m12538r(simplifiedConnectionStatistics, selectedNetworkTypeForDns, c11863a);
            m12540t(simplifiedConnectionStatistics, holder, holder2);
        }
        Iterator<T> it = simplifiedAppStatistics.iterator();
        while (it.hasNext()) {
            this.assistant.m12861b(c11863a.m12549c(), (AggregatedAppStatistics) it.next(), listMo29372a);
        }
        Iterator<T> it2 = simplifiedCompanyStatistics.iterator();
        while (it2.hasNext()) {
            this.assistant.m12862c(c11863a.m12550d(), (AggregatedCompanyStatistics) it2.next());
        }
        PrimitiveRanges3 primitiveRanges3M12527m = m12527m(selectedDatePeriod, holder.m1361a().longValue());
        PrimitiveRanges3 primitiveRanges3M12527m2 = m12527m(selectedDatePeriod, holder2.m1361a().longValue());
        List<AppStatisticsToShow> listM12548b = c11863a.m12548b(this.assistant, c11863a.m12549c(), selectedStatisticsSortedByForApplications);
        LinkedHashMap linkedHashMap = new LinkedHashMap(_Ranges.m40819c(MapsJVM.m28274d(Iterables2.m28635x(listM12548b, 10)), 16));
        for (AppStatisticsToShow appStatisticsToShow : listM12548b) {
            Tuples tuplesM27680a = Tuples3.m27680a(appStatisticsToShow.getPackageName(), m12534n(selectedDatePeriod, appStatisticsToShow.getPackageName(), selectedStatisticsSortedByForCompanies));
            linkedHashMap.put(tuplesM27680a.m27666c(), tuplesM27680a.m27667d());
        }
        return c11863a.m12547a(selectedDatePeriod, primitiveRanges3M12527m, primitiveRanges3M12527m2, selectedNetworkTypeForRequests, selectedNetworkTypeForDataUsage, selectedStatisticsSortedByForApplications, selectedStatisticsSortedByForCompanies, selectedNetworkTypeForDns, batteryUsageMah, this.assistant, listM12548b, linkedHashMap);
    }

    /* JADX INFO: renamed from: l */
    public final RealTimeLiveData<OptionalHolder<j>> m12533l() {
        return this.configurationLiveData;
    }

    /* JADX INFO: renamed from: n */
    public final List<CompanyStatisticsToShow> m12534n(DatePeriod selectedDatePeriod, String packageName, GroupedStatisticsSortedBy selected) {
        List<AggregatedCompanyStatistics> listM16125E = this.statisticsManager.m16125E(DatePeriodExtensions.m28734b(selectedDatePeriod), packageName);
        HashMap<String, SimplifiedCompanyStatisticsData> map = new HashMap<>();
        Iterator<T> it = listM16125E.iterator();
        while (it.hasNext()) {
            this.assistant.m12862c(map, (AggregatedCompanyStatistics) it.next());
        }
        AppsAndCompaniesStatisticsAssistant appsAndCompaniesStatisticsAssistant = this.assistant;
        Collection<SimplifiedCompanyStatisticsData> collectionValues = map.values();
        Intrinsics3.m34266f(collectionValues, "<get-values>(...)");
        List<SimplifiedCompanyStatisticsData> listM12869j = appsAndCompaniesStatisticsAssistant.m12869j(collectionValues, selected);
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM12869j, 10));
        for (SimplifiedCompanyStatisticsData simplifiedCompanyStatisticsData : listM12869j) {
            arrayList.add(new CompanyStatisticsToShow(simplifiedCompanyStatisticsData.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String(), simplifiedCompanyStatisticsData.getDisplayName(), simplifiedCompanyStatisticsData.getIconUrl(), simplifiedCompanyStatisticsData.getBlockedAds(), simplifiedCompanyStatisticsData.getBlockedTrackers(), simplifiedCompanyStatisticsData.getTotalRequests()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: o */
    public final boolean m12535o(NetworkTypeForUI networkTypeForUI, NetworkType networkType) {
        return networkTypeForUI == NetworkTypeForUI.Any || (networkTypeForUI == NetworkTypeForUI.Cellular && networkType == NetworkType.Cellular) || (networkTypeForUI == NetworkTypeForUI.WiFi && networkType == NetworkType.WiFi);
    }

    /* JADX INFO: renamed from: p */
    public final void m12536p(SimplifiedConnectionStatistics data, NetworkTypeForUI selectedNetworkTypeForDataUsage, C11863a bundleForConfiguration) {
        m12530C(data, new m(selectedNetworkTypeForDataUsage), new n(bundleForConfiguration));
    }

    /* JADX INFO: renamed from: q */
    public final void m12537q(SimplifiedConnectionStatistics data, NetworkTypeForUI selectedNetworkTypeForDns, C11863a bundleForConfiguration) {
        m12530C(data, new o(selectedNetworkTypeForDns), new p(bundleForConfiguration));
    }

    /* JADX INFO: renamed from: r */
    public final void m12538r(SimplifiedConnectionStatistics data, NetworkTypeForUI selectedNetworkTypeForDns, C11863a bundleForConfiguration) {
        m12530C(data, new q(selectedNetworkTypeForDns), new r(bundleForConfiguration));
    }

    /* JADX INFO: renamed from: s */
    public final void m12539s(SimplifiedConnectionStatistics data, NetworkTypeForUI selectedNetworkTypeForRequests, C11863a bundleForConfiguration) {
        m12530C(data, new s(selectedNetworkTypeForRequests), new t(bundleForConfiguration));
    }

    /* JADX INFO: renamed from: t */
    public final void m12540t(SimplifiedConnectionStatistics data, Holder<Long> startTimeForRequests, Holder<Long> startTimeForDnsRequests) {
        if (data.getDnsTotalRequests() > 0 && data.getTime() < startTimeForDnsRequests.m1361a().longValue()) {
            startTimeForDnsRequests.m1362b(Long.valueOf(data.getTime()));
        } else if (data.getTime() < startTimeForRequests.m1361a().longValue()) {
            startTimeForRequests.m1362b(Long.valueOf(data.getTime()));
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m12541u() {
        this.singleThread.mo34931d(new u());
    }

    /* JADX INFO: renamed from: v */
    public final void m12542v(CompanyStatisticsToShow companyStatistic, Function1<? super Drawable, Unit> block) {
        Intrinsics3.m34267g(companyStatistic, "companyStatistic");
        Intrinsics3.m34267g(block, "block");
        this.iconsProvider.m7005f(companyStatistic.getName(), this.assistant.m12863d(companyStatistic.getIconUrl()), block);
    }

    /* JADX INFO: renamed from: w */
    public final void m12543w(NetworkTypeForUI networkType) {
        Intrinsics3.m34267g(networkType, "networkType");
        this.singleThread.mo34931d(new v(networkType));
    }

    /* JADX INFO: renamed from: x */
    public final void m12544x(NetworkTypeForUI networkType) {
        Intrinsics3.m34267g(networkType, "networkType");
        this.singleThread.mo34931d(new w(networkType));
    }

    /* JADX INFO: renamed from: y */
    public final void m12545y(NetworkTypeForUI networkType) {
        Intrinsics3.m34267g(networkType, "networkType");
        this.singleThread.mo34931d(new x(networkType));
    }

    /* JADX INFO: renamed from: z */
    public final void m12546z(DatePeriod datePeriod) {
        Intrinsics3.m34267g(datePeriod, "datePeriod");
        this.singleThread.mo34931d(new y(datePeriod));
    }
}
