package p250b1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.management.connectivity.NetworkType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p068H4.TimeRangeUnit6;
import p376m6.Tuples;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: b1.b, reason: use source file name */
/* JADX INFO: compiled from: SimplifiedConnectionsStatisticsBundle.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\u0003J)\u0010\u000e\u001a\u00020\n*\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJA\u0010\u0014\u001a\u00020\n*\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011\u0012\u0004\u0012\u00020\u00070\u00102\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0019\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u001b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u0017\u0010\u001d\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018RK\u0010#\u001a6\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011\u0012\u0004\u0012\u00020\u00070\u001ej\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011\u0012\u0004\u0012\u00020\u0007`\u001f8\u0006¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b!\u0010\"RK\u0010%\u001a6\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011\u0012\u0004\u0012\u00020\u00070\u001ej\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011\u0012\u0004\u0012\u00020\u0007`\u001f8\u0006¢\u0006\f\n\u0004\b$\u0010 \u001a\u0004\b$\u0010\"RK\u0010'\u001a6\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011\u0012\u0004\u0012\u00020\u00070\u001ej\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011\u0012\u0004\u0012\u00020\u0007`\u001f8\u0006¢\u0006\f\n\u0004\b&\u0010 \u001a\u0004\b&\u0010\"RK\u0010)\u001a6\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011\u0012\u0004\u0012\u00020\u00070\u001ej\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011\u0012\u0004\u0012\u00020\u0007`\u001f8\u0006¢\u0006\f\n\u0004\b!\u0010 \u001a\u0004\b(\u0010\"¨\u0006*"}, m19802d2 = {"Lb1/b;", "", "<init>", "()V", "LH4/l;", "timeRangeUnit", "", "Lb1/a;", DateTokenConverter.CONVERTER_KEY, "(LH4/l;)Ljava/util/List;", "Lm6/E;", "c", "", "allStatistics", "a", "(Lb1/a;LH4/l;Ljava/util/List;)V", "", "Lm6/n;", "", "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "b", "(Ljava/util/Map;LH4/l;Ljava/util/List;)V", "Lb1/a;", "j", "()Lb1/a;", "tempCellularStatistics", "k", "tempWiFiStatistics", IntegerTokenConverter.CONVERTER_KEY, "tempAnyStatistics", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "g", "()Ljava/util/HashMap;", "statisticsPerHours", "e", "statisticsPer6Hours", "f", "statisticsPerDays", "h", "statisticsPerMonths", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class SimplifiedConnectionsStatisticsBundle {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final SimplifiedConnectionStatistics tempCellularStatistics = new SimplifiedConnectionStatistics(System.currentTimeMillis(), NetworkType.Cellular, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 32764, null);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final SimplifiedConnectionStatistics tempWiFiStatistics;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final SimplifiedConnectionStatistics tempAnyStatistics;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final HashMap<Tuples<Long, NetworkType>, SimplifiedConnectionStatistics> statisticsPerHours;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final HashMap<Tuples<Long, NetworkType>, SimplifiedConnectionStatistics> statisticsPer6Hours;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final HashMap<Tuples<Long, NetworkType>, SimplifiedConnectionStatistics> statisticsPerDays;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final HashMap<Tuples<Long, NetworkType>, SimplifiedConnectionStatistics> statisticsPerMonths;

    public SimplifiedConnectionsStatisticsBundle() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        NetworkType networkType = NetworkType.WiFi;
        this.tempWiFiStatistics = new SimplifiedConnectionStatistics(jCurrentTimeMillis, networkType, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 32764, null);
        this.tempAnyStatistics = new SimplifiedConnectionStatistics(System.currentTimeMillis(), networkType, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 32764, null);
        this.statisticsPerHours = new HashMap<>();
        this.statisticsPer6Hours = new HashMap<>();
        this.statisticsPerDays = new HashMap<>();
        this.statisticsPerMonths = new HashMap<>();
    }

    /* JADX INFO: renamed from: a */
    public final void m9594a(SimplifiedConnectionStatistics simplifiedConnectionStatistics, TimeRangeUnit6 timeRangeUnit6, List<SimplifiedConnectionStatistics> list) {
        if (timeRangeUnit6.m2202b(simplifiedConnectionStatistics.getTime())) {
            list.add(simplifiedConnectionStatistics);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m9595b(Map<Tuples<Long, NetworkType>, SimplifiedConnectionStatistics> map, TimeRangeUnit6 timeRangeUnit6, List<SimplifiedConnectionStatistics> list) {
        for (Map.Entry<Tuples<Long, NetworkType>, SimplifiedConnectionStatistics> entry : map.entrySet()) {
            Tuples<Long, NetworkType> key = entry.getKey();
            SimplifiedConnectionStatistics value = entry.getValue();
            if (timeRangeUnit6.m2202b(key.m21610c().longValue())) {
                list.add(value);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m9596c() {
        this.tempCellularStatistics.m9583a();
        this.tempWiFiStatistics.m9583a();
        this.tempAnyStatistics.m9583a();
        this.statisticsPerHours.clear();
        this.statisticsPer6Hours.clear();
        this.statisticsPerDays.clear();
        this.statisticsPerMonths.clear();
    }

    /* JADX INFO: renamed from: d */
    public final List<SimplifiedConnectionStatistics> m9597d(TimeRangeUnit6 timeRangeUnit) {
        Intrinsics.m19859f(timeRangeUnit, "timeRangeUnit");
        ArrayList arrayList = new ArrayList();
        m9594a(this.tempCellularStatistics, timeRangeUnit, arrayList);
        m9594a(this.tempWiFiStatistics, timeRangeUnit, arrayList);
        m9594a(this.tempAnyStatistics, timeRangeUnit, arrayList);
        m9595b(this.statisticsPerHours, timeRangeUnit, arrayList);
        m9595b(this.statisticsPer6Hours, timeRangeUnit, arrayList);
        m9595b(this.statisticsPerDays, timeRangeUnit, arrayList);
        m9595b(this.statisticsPerMonths, timeRangeUnit, arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public final HashMap<Tuples<Long, NetworkType>, SimplifiedConnectionStatistics> m9598e() {
        return this.statisticsPer6Hours;
    }

    /* JADX INFO: renamed from: f */
    public final HashMap<Tuples<Long, NetworkType>, SimplifiedConnectionStatistics> m9599f() {
        return this.statisticsPerDays;
    }

    /* JADX INFO: renamed from: g */
    public final HashMap<Tuples<Long, NetworkType>, SimplifiedConnectionStatistics> m9600g() {
        return this.statisticsPerHours;
    }

    /* JADX INFO: renamed from: h */
    public final HashMap<Tuples<Long, NetworkType>, SimplifiedConnectionStatistics> m9601h() {
        return this.statisticsPerMonths;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final SimplifiedConnectionStatistics getTempAnyStatistics() {
        return this.tempAnyStatistics;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final SimplifiedConnectionStatistics getTempCellularStatistics() {
        return this.tempCellularStatistics;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final SimplifiedConnectionStatistics getTempWiFiStatistics() {
        return this.tempWiFiStatistics;
    }
}
