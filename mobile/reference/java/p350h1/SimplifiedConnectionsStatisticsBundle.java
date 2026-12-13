package p350h1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.management.connectivity.NetworkType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p116L5.TimeRangeUnit6;
import p323e7.Tuples;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: h1.b, reason: use source file name */
/* JADX INFO: compiled from: SimplifiedConnectionsStatisticsBundle.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\u0003J)\u0010\u000e\u001a\u00020\n*\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJA\u0010\u0014\u001a\u00020\n*\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011\u0012\u0004\u0012\u00020\u00070\u00102\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0019\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u001b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u0017\u0010\u001d\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018RK\u0010#\u001a6\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011\u0012\u0004\u0012\u00020\u00070\u001ej\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011\u0012\u0004\u0012\u00020\u0007`\u001f8\u0006¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b!\u0010\"RK\u0010%\u001a6\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011\u0012\u0004\u0012\u00020\u00070\u001ej\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011\u0012\u0004\u0012\u00020\u0007`\u001f8\u0006¢\u0006\f\n\u0004\b$\u0010 \u001a\u0004\b$\u0010\"RK\u0010'\u001a6\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011\u0012\u0004\u0012\u00020\u00070\u001ej\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011\u0012\u0004\u0012\u00020\u0007`\u001f8\u0006¢\u0006\f\n\u0004\b&\u0010 \u001a\u0004\b&\u0010\"RK\u0010)\u001a6\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011\u0012\u0004\u0012\u00020\u00070\u001ej\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011\u0012\u0004\u0012\u00020\u0007`\u001f8\u0006¢\u0006\f\n\u0004\b!\u0010 \u001a\u0004\b(\u0010\"¨\u0006*"}, m34209d2 = {"Lh1/b;", "", "<init>", "()V", "LL5/l;", "timeRangeUnit", "", "Lh1/a;", DateTokenConverter.CONVERTER_KEY, "(LL5/l;)Ljava/util/List;", "Le7/E;", "c", "", "allStatistics", "a", "(Lh1/a;LL5/l;Ljava/util/List;)V", "", "Le7/n;", "", "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "b", "(Ljava/util/Map;LL5/l;Ljava/util/List;)V", "Lh1/a;", "j", "()Lh1/a;", "tempCellularStatistics", "k", "tempWiFiStatistics", IntegerTokenConverter.CONVERTER_KEY, "tempAnyStatistics", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "g", "()Ljava/util/HashMap;", "statisticsPerHours", "e", "statisticsPer6Hours", "f", "statisticsPerDays", "h", "statisticsPerMonths", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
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
    public final void m29477a(SimplifiedConnectionStatistics simplifiedConnectionStatistics, TimeRangeUnit6 timeRangeUnit6, List<SimplifiedConnectionStatistics> list) {
        if (timeRangeUnit6.m7717b(simplifiedConnectionStatistics.getTime())) {
            list.add(simplifiedConnectionStatistics);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m29478b(Map<Tuples<Long, NetworkType>, SimplifiedConnectionStatistics> map, TimeRangeUnit6 timeRangeUnit6, List<SimplifiedConnectionStatistics> list) {
        for (Map.Entry<Tuples<Long, NetworkType>, SimplifiedConnectionStatistics> entry : map.entrySet()) {
            Tuples<Long, NetworkType> key = entry.getKey();
            SimplifiedConnectionStatistics value = entry.getValue();
            if (timeRangeUnit6.m7717b(key.m27666c().longValue())) {
                list.add(value);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m29479c() {
        this.tempCellularStatistics.m29458a();
        this.tempWiFiStatistics.m29458a();
        this.tempAnyStatistics.m29458a();
        this.statisticsPerHours.clear();
        this.statisticsPer6Hours.clear();
        this.statisticsPerDays.clear();
        this.statisticsPerMonths.clear();
    }

    /* JADX INFO: renamed from: d */
    public final List<SimplifiedConnectionStatistics> m29480d(TimeRangeUnit6 timeRangeUnit) {
        Intrinsics3.m34267g(timeRangeUnit, "timeRangeUnit");
        ArrayList arrayList = new ArrayList();
        m29477a(this.tempCellularStatistics, timeRangeUnit, arrayList);
        m29477a(this.tempWiFiStatistics, timeRangeUnit, arrayList);
        m29477a(this.tempAnyStatistics, timeRangeUnit, arrayList);
        m29478b(this.statisticsPerHours, timeRangeUnit, arrayList);
        m29478b(this.statisticsPer6Hours, timeRangeUnit, arrayList);
        m29478b(this.statisticsPerDays, timeRangeUnit, arrayList);
        m29478b(this.statisticsPerMonths, timeRangeUnit, arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public final HashMap<Tuples<Long, NetworkType>, SimplifiedConnectionStatistics> m29481e() {
        return this.statisticsPer6Hours;
    }

    /* JADX INFO: renamed from: f */
    public final HashMap<Tuples<Long, NetworkType>, SimplifiedConnectionStatistics> m29482f() {
        return this.statisticsPerDays;
    }

    /* JADX INFO: renamed from: g */
    public final HashMap<Tuples<Long, NetworkType>, SimplifiedConnectionStatistics> m29483g() {
        return this.statisticsPerHours;
    }

    /* JADX INFO: renamed from: h */
    public final HashMap<Tuples<Long, NetworkType>, SimplifiedConnectionStatistics> m29484h() {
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
