package p063H;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.List;
import java.util.Map;
import p027D.FilteringPermissionsBundle;
import p340j0.ProcessInfoProvider;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: H.f, reason: use source file name */
/* JADX INFO: compiled from: HttpsFilteringChecker.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0015\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\"\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001eR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0011\u0010\"\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u001c\u0010!R\u0018\u0010$\u001a\u00020\u0010*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010#¨\u0006%"}, m19802d2 = {"LH/f;", "", "LH/i;", "httpsFilteringState", "", "", "LD/a;", "filteringPermissionsList", "", "", "defaultInclusions", "Lj0/a;", "processInfoProvider", "<init>", "(LH/i;Ljava/util/Map;Ljava/util/List;Lj0/a;)V", "uid", "", "checkFilterTraffic", "checkBlockAds", "c", "(IZZ)Z", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "a", "LH/i;", "b", "Ljava/util/Map;", "Ljava/util/List;", DateTokenConverter.CONVERTER_KEY, "Lj0/a;", "()Z", "isCertificateInSystemStore", "(LH/i;)Z", "httpsFilteringIsDisabledOrNotAvailable", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class HttpsFilteringChecker {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final HttpsFilteringState httpsFilteringState;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public Map<Integer, FilteringPermissionsBundle> filteringPermissionsList;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final List<String> defaultInclusions;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final ProcessInfoProvider processInfoProvider;

    public HttpsFilteringChecker(HttpsFilteringState httpsFilteringState, Map<Integer, FilteringPermissionsBundle> filteringPermissionsList, List<String> defaultInclusions, ProcessInfoProvider processInfoProvider) {
        Intrinsics.m19859f(httpsFilteringState, "httpsFilteringState");
        Intrinsics.m19859f(filteringPermissionsList, "filteringPermissionsList");
        Intrinsics.m19859f(defaultInclusions, "defaultInclusions");
        Intrinsics.m19859f(processInfoProvider, "processInfoProvider");
        this.httpsFilteringState = httpsFilteringState;
        this.filteringPermissionsList = filteringPermissionsList;
        this.defaultInclusions = defaultInclusions;
        this.processInfoProvider = processInfoProvider;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ boolean m1980d(HttpsFilteringChecker httpsFilteringChecker, int i9, boolean z9, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z9 = true;
        }
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        return httpsFilteringChecker.m1983c(i9, z9, z10);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m1981a(HttpsFilteringState httpsFilteringState) {
        return (httpsFilteringState.m2053c() && httpsFilteringState.getHttpsFilteringEnabled()) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m1982b() {
        return this.httpsFilteringState.m2051a();
    }

    /* JADX INFO: renamed from: c */
    public final boolean m1983c(int uid, boolean checkFilterTraffic, boolean checkBlockAds) {
        FilteringPermissionsBundle filteringPermissionsBundle = this.filteringPermissionsList.get(Integer.valueOf(uid));
        if (filteringPermissionsBundle != null) {
            if (checkFilterTraffic && Intrinsics.m19854a(filteringPermissionsBundle.getFilterTraffic(), Boolean.FALSE)) {
                return false;
            }
            if (checkBlockAds && Intrinsics.m19854a(filteringPermissionsBundle.getBlockAds(), Boolean.FALSE)) {
                return false;
            }
            Boolean filterHttpsTraffic = filteringPermissionsBundle.getFilterHttpsTraffic();
            if (Intrinsics.m19854a(filterHttpsTraffic, Boolean.TRUE)) {
                return true;
            }
            if (Intrinsics.m19854a(filterHttpsTraffic, Boolean.FALSE)) {
                return false;
            }
        }
        if (m1982b()) {
            return true;
        }
        return !this.processInfoProvider.m18740a(uid);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.m19854a(HttpsFilteringChecker.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.m19857d(other, "null cannot be cast to non-null type com.adguard.android.management.https.HttpsFilteringChecker");
        HttpsFilteringChecker httpsFilteringChecker = (HttpsFilteringChecker) other;
        if (m1981a(this.httpsFilteringState) && m1981a(httpsFilteringChecker.httpsFilteringState)) {
            return true;
        }
        return Intrinsics.m19854a(this.httpsFilteringState, httpsFilteringChecker.httpsFilteringState) && Intrinsics.m19854a(this.filteringPermissionsList, httpsFilteringChecker.filteringPermissionsList) && Intrinsics.m19854a(this.defaultInclusions, httpsFilteringChecker.defaultInclusions);
    }

    public int hashCode() {
        if (m1981a(this.httpsFilteringState)) {
            return 0;
        }
        return (((this.httpsFilteringState.hashCode() * 31) + this.filteringPermissionsList.hashCode()) * 31) + this.defaultInclusions.hashCode();
    }
}
