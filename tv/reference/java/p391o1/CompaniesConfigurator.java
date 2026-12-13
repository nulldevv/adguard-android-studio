package p391o1;

import com.adguard.android.model.statistics.generated.CompanyCategory;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import p199W0.StatisticsDataResolver;
import p351k1.CompaniesJson;
import p351k1.Company;
import p386n6.Maps2;
import p386n6._Collections;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: o1.c, reason: use source file name */
/* JADX INFO: compiled from: CompaniesConfigurator.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\t0\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010¨\u0006\u0011"}, m19802d2 = {"Lo1/c;", "", "LW0/b;", "statisticsDataResolver", "<init>", "(LW0/b;)V", "Lk1/b;", "companiesJson", "", "Lk1/c;", "b", "(Lk1/b;)Ljava/util/List;", "", "", "a", "(Lk1/b;)Ljava/util/Map;", "LW0/b;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class CompaniesConfigurator {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final StatisticsDataResolver statisticsDataResolver;

    public CompaniesConfigurator(StatisticsDataResolver statisticsDataResolver) {
        Intrinsics.m19859f(statisticsDataResolver, "statisticsDataResolver");
        this.statisticsDataResolver = statisticsDataResolver;
    }

    /* JADX INFO: renamed from: a */
    public final Map<String, Company> m22445a(CompaniesJson companiesJson) {
        HashMap map;
        Map<String, CompaniesJson.TrackerJson> mapM19205b;
        Map<String, String> mapM19204a;
        if (companiesJson == null || (mapM19204a = companiesJson.m19204a()) == null) {
            map = null;
        } else {
            map = new HashMap();
            for (Map.Entry<String, String> entry : mapM19204a.entrySet()) {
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
        if (companiesJson == null || (mapM19205b = companiesJson.m19205b()) == null) {
            return Maps2.m21986h();
        }
        HashMap map2 = new HashMap();
        for (Map.Entry<String, CompaniesJson.TrackerJson> entry2 : mapM19205b.entrySet()) {
            String key2 = entry2.getKey();
            CompaniesJson.TrackerJson value2 = entry2.getValue();
            String name = value2.getName();
            String url = value2.getUrl();
            if (url == null) {
                url = "";
            }
            String str = url;
            CompanyCategory companyCategoryMo7252b = this.statisticsDataResolver.mo7252b(value2.getCategoryId());
            HashSet hashSet2 = map != null ? (HashSet) map.get(key2) : null;
            if (hashSet2 == null) {
                hashSet2 = new HashSet();
            }
            map2.put(key2, new Company(key2, name, str, companyCategoryMo7252b, hashSet2, value2.getCompanyId()));
        }
        return map2;
    }

    /* JADX INFO: renamed from: b */
    public final List<Company> m22446b(CompaniesJson companiesJson) {
        return _Collections.m21902Z0(m22445a(companiesJson).values());
    }
}
