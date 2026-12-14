package W0;

/** StatisticsDataResolverImpl.kt */
public final class c implements W0.b {
    public c() {}

    public com.adguard.mobile.multikit.common.management.connectivity.NetworkType a(int value) {
        com.adguard.mobile.multikit.common.management.connectivity.NetworkType.Companion companion = com.adguard.mobile.multikit.common.management.connectivity.NetworkType.Companion;
        t4.e item = t4.e$a.ofOrNull$default((t4.e$a) companion, value, (String) null, 2, (Object) null);
        com.adguard.mobile.multikit.common.management.connectivity.NetworkType networkType = (com.adguard.mobile.multikit.common.management.connectivity.NetworkType) item;
        if (networkType != null) {
            return networkType;
        }
        W0.c$a item2 = W0.c$a.a;
        return item2.b();
    }

    public com.adguard.android.model.statistics.generated.CompanyCategory b(int value) {
        com.adguard.android.model.statistics.generated.CompanyCategory.Companion companion = com.adguard.android.model.statistics.generated.CompanyCategory.Companion;
        t4.e item = t4.e$a.ofOrNull$default((t4.e$a) companion, value, (String) null, 2, (Object) null);
        com.adguard.android.model.statistics.generated.CompanyCategory companyCategory = (com.adguard.android.model.statistics.generated.CompanyCategory) item;
        if (companyCategory != null) {
            return companyCategory;
        }
        W0.c$a item2 = W0.c$a.a;
        return item2.a();
    }
}
