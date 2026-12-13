package p288c1;

import com.adguard.android.model.statistics.generated.CompanyCategory;
import com.adguard.mobile.multikit.common.management.connectivity.NetworkType;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: c1.l, reason: use source file name */
/* JADX INFO: compiled from: StatisticsDataResolver.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"Lc1/l;", "", "", "code", "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "a", "(I)Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "Lcom/adguard/android/model/statistics/generated/CompanyCategory;", "b", "(I)Lcom/adguard/android/model/statistics/generated/CompanyCategory;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface StatisticsDataResolver {
    /* JADX INFO: renamed from: a */
    NetworkType mo16089a(int code);

    /* JADX INFO: renamed from: b */
    CompanyCategory mo16090b(int code);
}
