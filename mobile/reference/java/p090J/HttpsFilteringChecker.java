package p090J;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.List;
import java.util.Map;
import p050F.FilteringPermissionsBundle;
import p426o0.ProcessInfoProvider;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: J.h, reason: use source file name */
/* JADX INFO: compiled from: HttpsFilteringChecker.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0015\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0011\u001a\u00020\u00102\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001a\u001a\u00020\u00142\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\"\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\"R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0011\u0010&\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b \u0010%R\u0018\u0010(\u001a\u00020\u0014*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010'¨\u0006)"}, m34209d2 = {"LJ/h;", "", "LJ/l;", "httpsFilteringState", "", "", "LF/a;", "filteringPermissionsList", "", "", "defaultInclusions", "Lo0/a;", "processInfoProvider", "<init>", "(LJ/l;Ljava/util/Map;Ljava/util/List;Lo0/a;)V", "list", "Le7/E;", "e", "(Ljava/util/Map;)V", "uid", "", "checkFilterTraffic", "checkBlockAds", "c", "(IZZ)Z", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "a", "LJ/l;", "b", "Ljava/util/Map;", "Ljava/util/List;", DateTokenConverter.CONVERTER_KEY, "Lo0/a;", "()Z", "isCertificateInSystemStore", "(LJ/l;)Z", "httpsFilteringIsDisabledOrNotAvailable", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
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
        Intrinsics3.m34267g(httpsFilteringState, "httpsFilteringState");
        Intrinsics3.m34267g(filteringPermissionsList, "filteringPermissionsList");
        Intrinsics3.m34267g(defaultInclusions, "defaultInclusions");
        Intrinsics3.m34267g(processInfoProvider, "processInfoProvider");
        this.httpsFilteringState = httpsFilteringState;
        this.filteringPermissionsList = filteringPermissionsList;
        this.defaultInclusions = defaultInclusions;
        this.processInfoProvider = processInfoProvider;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ boolean m6540d(HttpsFilteringChecker httpsFilteringChecker, int i10, boolean z9, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z9 = true;
        }
        if ((i11 & 4) != 0) {
            z10 = true;
        }
        return httpsFilteringChecker.m6543c(i10, z9, z10);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m6541a(HttpsFilteringState httpsFilteringState) {
        return (httpsFilteringState.m6684e() && httpsFilteringState.getHttpsFilteringEnabled()) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m6542b() {
        return this.httpsFilteringState.m6681b();
    }

    /* JADX INFO: renamed from: c */
    public final boolean m6543c(int uid, boolean checkFilterTraffic, boolean checkBlockAds) {
        FilteringPermissionsBundle filteringPermissionsBundle = this.filteringPermissionsList.get(Integer.valueOf(uid));
        if (filteringPermissionsBundle != null) {
            if (checkFilterTraffic && Intrinsics3.m34262b(filteringPermissionsBundle.getFilterTraffic(), Boolean.FALSE)) {
                return false;
            }
            if (checkBlockAds && Intrinsics3.m34262b(filteringPermissionsBundle.getBlockAds(), Boolean.FALSE)) {
                return false;
            }
            Boolean filterHttpsTraffic = filteringPermissionsBundle.getFilterHttpsTraffic();
            if (Intrinsics3.m34262b(filterHttpsTraffic, Boolean.TRUE)) {
                return true;
            }
            if (Intrinsics3.m34262b(filterHttpsTraffic, Boolean.FALSE)) {
                return false;
            }
        }
        if (m6542b()) {
            return true;
        }
        return !this.processInfoProvider.m35465a(uid);
    }

    /* JADX INFO: renamed from: e */
    public final void m6544e(Map<Integer, FilteringPermissionsBundle> list) {
        Intrinsics3.m34267g(list, "list");
        this.filteringPermissionsList = list;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics3.m34262b(HttpsFilteringChecker.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics3.m34265e(other, "null cannot be cast to non-null type com.adguard.android.management.https.HttpsFilteringChecker");
        HttpsFilteringChecker httpsFilteringChecker = (HttpsFilteringChecker) other;
        if (m6541a(this.httpsFilteringState) && m6541a(httpsFilteringChecker.httpsFilteringState)) {
            return true;
        }
        return Intrinsics3.m34262b(this.httpsFilteringState, httpsFilteringChecker.httpsFilteringState) && Intrinsics3.m34262b(this.filteringPermissionsList, httpsFilteringChecker.filteringPermissionsList) && Intrinsics3.m34262b(this.defaultInclusions, httpsFilteringChecker.defaultInclusions);
    }

    public int hashCode() {
        if (m6541a(this.httpsFilteringState)) {
            return 0;
        }
        return (((this.httpsFilteringState.hashCode() * 31) + this.filteringPermissionsList.hashCode()) * 31) + this.defaultInclusions.hashCode();
    }
}
