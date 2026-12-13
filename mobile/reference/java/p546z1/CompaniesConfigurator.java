package p546z1;

import com.adguard.android.model.statistics.generated.CompanyCategory;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import p288c1.StatisticsDataResolver;
import p334f7.Maps2;
import p334f7._Collections;
import p482t1.CompaniesJson;
import p482t1.Company;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: z1.c, reason: use source file name */
/* JADX INFO: compiled from: CompaniesConfigurator.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\t0\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010¨\u0006\u0011"}, m34209d2 = {"Lz1/c;", "", "Lc1/l;", "statisticsDataResolver", "<init>", "(Lc1/l;)V", "Lt1/b;", "companiesJson", "", "Lt1/c;", "b", "(Lt1/b;)Ljava/util/List;", "", "", "a", "(Lt1/b;)Ljava/util/Map;", "Lc1/l;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class CompaniesConfigurator {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final StatisticsDataResolver statisticsDataResolver;

    public CompaniesConfigurator(StatisticsDataResolver statisticsDataResolver) {
        Intrinsics3.m34267g(statisticsDataResolver, "statisticsDataResolver");
        this.statisticsDataResolver = statisticsDataResolver;
    }

    /* JADX INFO: renamed from: a */
    public final Map<String, Company> m40616a(CompaniesJson companiesJson) {
        HashMap map;
        Map<String, CompaniesJson.TrackerJson> mapM38019b;
        Map<String, String> mapM38018a;
        if (companiesJson == null || (mapM38018a = companiesJson.m38018a()) == null) {
            map = null;
        } else {
            map = new HashMap();
            for (Map.Entry<String, String> entry : mapM38018a.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                Object hashSet = map.get(value);
                if (hashSet == null) {
                    hashSet = new HashSet();
                    map.put(value, hashSet);
                }
                ((HashSet) hashSet).add(key);
            }
        }
        if (companiesJson == null || (mapM38019b = companiesJson.m38019b()) == null) {
            return Maps2.m28278h();
        }
        HashMap map2 = new HashMap();
        for (Map.Entry<String, CompaniesJson.TrackerJson> entry2 : mapM38019b.entrySet()) {
            String key2 = entry2.getKey();
            CompaniesJson.TrackerJson value2 = entry2.getValue();
            String name = value2.getName();
            String url = value2.getUrl();
            if (url == null) {
                url = "";
            }
            String str = url;
            CompanyCategory companyCategoryMo16090b = this.statisticsDataResolver.mo16090b(value2.getCategoryId());
            HashSet hashSet2 = map != null ? (HashSet) map.get(key2) : null;
            if (hashSet2 == null) {
                hashSet2 = new HashSet();
            }
            map2.put(key2, new Company(key2, name, str, companyCategoryMo16090b, hashSet2, value2.getCompanyId()));
        }
        return map2;
    }

    /* JADX INFO: renamed from: b */
    public final List<Company> m40617b(CompaniesJson companiesJson) {
        return _Collections.m28194Z0(m40616a(companiesJson).values());
    }
}
