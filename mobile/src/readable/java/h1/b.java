package h1;

import L5.l;
import com.adguard.mobile.multikit.common.management.connectivity.NetworkType;
import e7.n;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import kotlin.jvm.internal.p;

/** SimplifiedConnectionsStatisticsBundle.kt */
@kotlin.Metadata(
    d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\b\u000b\u0010\u0003J)\u0010\u000e\u001a\u00020\n*\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\fH\u0002\u00a2\u0006\u0004\b\u000e\u0010\u000fJA\u0010\u0014\u001a\u00020\n*\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011\u0012\u0004\u0012\u00020\u00070\u00102\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\fH\u0002\u00a2\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0019\u001a\u00020\u00078\u0006\u00a2\u0006\f\n\u0004\b\u000e\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u001b\u001a\u00020\u00078\u0006\u00a2\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u0017\u0010\u001d\u001a\u00020\u00078\u0006\u00a2\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018RK\u0010#\u001a6\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011\u0012\u0004\u0012\u00020\u00070\u001ej\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011\u0012\u0004\u0012\u00020\u0007`\u001f8\u0006\u00a2\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b!\u0010\"RK\u0010%\u001a6\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011\u0012\u0004\u0012\u00020\u00070\u001ej\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011\u0012\u0004\u0012\u00020\u0007`\u001f8\u0006\u00a2\u0006\f\n\u0004\b$\u0010 \u001a\u0004\b$\u0010\"RK\u0010'\u001a6\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011\u0012\u0004\u0012\u00020\u00070\u001ej\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011\u0012\u0004\u0012\u00020\u0007`\u001f8\u0006\u00a2\u0006\f\n\u0004\b&\u0010 \u001a\u0004\b&\u0010\"RK\u0010)\u001a6\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011\u0012\u0004\u0012\u00020\u00070\u001ej\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011\u0012\u0004\u0012\u00020\u0007`\u001f8\u0006\u00a2\u0006\f\n\u0004\b!\u0010 \u001a\u0004\b(\u0010\"\u00a8\u0006*"},
    d2 = {"Lh1/b;", "", "<init>", "()V", "LL5/l;", "timeRangeUnit", "", "Lh1/a;", "d", "(LL5/l;)Ljava/util/List;", "Le7/E;", "c", "", "allStatistics", "a", "(Lh1/a;LL5/l;Ljava/util/List;)V", "", "Le7/n;", "", "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "b", "(Ljava/util/Map;LL5/l;Ljava/util/List;)V", "Lh1/a;", "j", "()Lh1/a;", "tempCellularStatistics", "k", "tempWiFiStatistics", "i", "tempAnyStatistics", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "g", "()Ljava/util/HashMap;", "statisticsPerHours", "e", "statisticsPer6Hours", "f", "statisticsPerDays", "h", "statisticsPerMonths", "base_mobileRelease"},
    k = 1,
    mv = {1, 9, 0}
)
public final class b {
    public final a a = new a(System.currentTimeMillis(), NetworkType.Cellular, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 32764, null);
    public final a b;
    public final a c;
    public final HashMap d;
    public final HashMap e;
    public final HashMap f;
    public final HashMap g;

    public b() {
        long number = System.currentTimeMillis();
        NetworkType networkType = NetworkType.WiFi;
        this.b = new a(number, networkType, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 32764, null);
        this.c = new a(System.currentTimeMillis(), networkType, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 32764, null);
        this.d = new HashMap();
        this.e = new HashMap();
        this.f = new HashMap();
        this.g = new HashMap();
    }

    public final void a(a value, l value2, List list) {
        if (value2.b(value.o())) {
            list.add(value);
        }
    }

    public final void b(Map map, l value, List list) {
        for (Object elementOfvar5 : map.entrySet()) {
            Entry entry = (Entry) elementOfvar5;
            n value2 = (n)entry.getKey();
            a value3 = (a)entry.getValue();
            if (value.b(((Number)value2.c()).longValue())) {
                list.add(value3);
            }
        }
    }

    public final void c() {
        this.a.a();
        this.b.a();
        this.c.a();
        this.d.clear();
        this.e.clear();
        this.f.clear();
        this.g.clear();
    }

    public final List d(l timeRangeUnit) {
        p.g(timeRangeUnit, "timeRangeUnit");
        ArrayList arrayList = new ArrayList();
        this.a(this.a, timeRangeUnit, arrayList);
        this.a(this.b, timeRangeUnit, arrayList);
        this.a(this.c, timeRangeUnit, arrayList);
        this.b(this.d, timeRangeUnit, arrayList);
        this.b(this.e, timeRangeUnit, arrayList);
        this.b(this.f, timeRangeUnit, arrayList);
        this.b(this.g, timeRangeUnit, arrayList);
        return arrayList;
    }

    public final HashMap e() {
        return this.e;
    }

    public final HashMap f() {
        return this.f;
    }

    public final HashMap g() {
        return this.d;
    }

    public final HashMap h() {
        return this.g;
    }

    public final a i() {
        return this.c;
    }

    public final a j() {
        return this.a;
    }

    public final a k() {
        return this.b;
    }
}
