package c1;

/** StatisticsDataResolverImpl.kt */
public final class m implements c1.l {
    public m() {}

    public com.adguard.mobile.multikit.common.management.connectivity.NetworkType a(int value) {
        com.adguard.mobile.multikit.common.management.connectivity.NetworkType.Companion companion = com.adguard.mobile.multikit.common.management.connectivity.NetworkType.Companion;
        x5.e item = x5.e$a.ofOrNull$default((x5.e$a) companion, value, (String) null, 2, (Object) null);
        com.adguard.mobile.multikit.common.management.connectivity.NetworkType networkType = (com.adguard.mobile.multikit.common.management.connectivity.NetworkType) item;
        if (networkType != null) {
            return networkType;
        }
        c1.m$a item2 = c1.m$a.a;
        return item2.b();
    }

    public com.adguard.android.model.statistics.generated.CompanyCategory b(int value) {
        com.adguard.android.model.statistics.generated.CompanyCategory.Companion companion = com.adguard.android.model.statistics.generated.CompanyCategory.Companion;
        x5.e item = x5.e$a.ofOrNull$default((x5.e$a) companion, value, (String) null, 2, (Object) null);
        com.adguard.android.model.statistics.generated.CompanyCategory companyCategory = (com.adguard.android.model.statistics.generated.CompanyCategory) item;
        if (companyCategory != null) {
            return companyCategory;
        }
        c1.m$a item2 = c1.m$a.a;
        return item2.a();
    }
}
