package p288c1;

import com.adguard.android.model.statistics.generated.CompanyCategory;
import com.adguard.mobile.multikit.common.management.connectivity.NetworkType;
import p530x5.Countable;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: c1.m, reason: use source file name */
/* JADX INFO: compiled from: StatisticsDataResolverImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m34209d2 = {"Lc1/m;", "Lc1/l;", "<init>", "()V", "", "code", "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "a", "(I)Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "Lcom/adguard/android/model/statistics/generated/CompanyCategory;", "b", "(I)Lcom/adguard/android/model/statistics/generated/CompanyCategory;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class StatisticsDataResolverImpl implements StatisticsDataResolver {

    /* JADX INFO: renamed from: c1.m$a */
    /* JADX INFO: compiled from: StatisticsDataResolverImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007R\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m34209d2 = {"Lc1/m$a;", "", "<init>", "()V", "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "b", "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "()Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "UNDECODABLE_NETWORK_TYPE", "Lcom/adguard/android/model/statistics/generated/CompanyCategory;", "c", "Lcom/adguard/android/model/statistics/generated/CompanyCategory;", "a", "()Lcom/adguard/android/model/statistics/generated/CompanyCategory;", "UNDECODABLE_COMPANY_CATEGORY", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final a f14614a = new a();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public static final NetworkType UNDECODABLE_NETWORK_TYPE = NetworkType.None;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public static final CompanyCategory UNDECODABLE_COMPANY_CATEGORY = CompanyCategory.OTHER;

        /* JADX INFO: renamed from: a */
        public final CompanyCategory m16091a() {
            return UNDECODABLE_COMPANY_CATEGORY;
        }

        /* JADX INFO: renamed from: b */
        public final NetworkType m16092b() {
            return UNDECODABLE_NETWORK_TYPE;
        }
    }

    @Override // p288c1.StatisticsDataResolver
    /* JADX INFO: renamed from: a */
    public NetworkType mo16089a(int code) {
        NetworkType networkType = (NetworkType) Countable.a.ofOrNull$default(NetworkType.INSTANCE, code, null, 2, null);
        return networkType == null ? a.f14614a.m16092b() : networkType;
    }

    @Override // p288c1.StatisticsDataResolver
    /* JADX INFO: renamed from: b */
    public CompanyCategory mo16090b(int code) {
        CompanyCategory companyCategory = (CompanyCategory) Countable.a.ofOrNull$default(CompanyCategory.INSTANCE, code, null, 2, null);
        return companyCategory == null ? a.f14614a.m16091a() : companyCategory;
    }
}
