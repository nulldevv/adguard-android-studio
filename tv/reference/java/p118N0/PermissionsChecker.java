package p118N0;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p019C0.OutboundProxyPermissionBundle;
import p027D.FilteringPermissionsBundle;
import p063H.HttpsFilteringChecker;
import p319h.AppsProvider;
import p386n6.Collections5;
import p399p.BrowsersManager;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: N0.f, reason: use source file name */
/* JADX INFO: compiled from: PermissionsChecker.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001BU\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\u0005\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u001a\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\r2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001f\u0010 R \u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010!R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\"R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010#R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010$R0\u0010)\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070%j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007`&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006*"}, m19802d2 = {"LN0/f;", "", "", "Lh/d$d;", "installedApps", "", "", "LD/a;", "filteringPermissions", "LC0/f;", "outboundProxyPermissions", "Lp/a;", "browsersManager", "", "filterAllAppsTraffic", "LH/f;", "httpsFilteringChecker", "<init>", "(Ljava/util/List;Ljava/util/Map;Ljava/util/Map;Lp/a;ZLH/f;)V", "uid", "", "packageName", "a", "(ILjava/lang/String;)Z", "c", "(I)Z", "b", DateTokenConverter.CONVERTER_KEY, "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Ljava/util/Map;", "Lp/a;", "Z", "LH/f;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "e", "Ljava/util/HashMap;", "permissions", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class PermissionsChecker {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Map<Integer, OutboundProxyPermissionBundle> outboundProxyPermissions;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final BrowsersManager browsersManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final boolean filterAllAppsTraffic;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final HttpsFilteringChecker httpsFilteringChecker;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final HashMap<Integer, FilteringPermissionsBundle> permissions;

    public PermissionsChecker(List<AppsProvider.d> installedApps, Map<Integer, FilteringPermissionsBundle> filteringPermissions, Map<Integer, OutboundProxyPermissionBundle> outboundProxyPermissions, BrowsersManager browsersManager, boolean z9, HttpsFilteringChecker httpsFilteringChecker) {
        Intrinsics.m19859f(installedApps, "installedApps");
        Intrinsics.m19859f(filteringPermissions, "filteringPermissions");
        Intrinsics.m19859f(outboundProxyPermissions, "outboundProxyPermissions");
        Intrinsics.m19859f(browsersManager, "browsersManager");
        Intrinsics.m19859f(httpsFilteringChecker, "httpsFilteringChecker");
        this.outboundProxyPermissions = outboundProxyPermissions;
        this.browsersManager = browsersManager;
        this.filterAllAppsTraffic = z9;
        this.httpsFilteringChecker = httpsFilteringChecker;
        HashMap<Integer, FilteringPermissionsBundle> map = new HashMap<>();
        for (AppsProvider.d dVar : installedApps) {
            if (!map.containsKey(Integer.valueOf(dVar.getUid()))) {
                FilteringPermissionsBundle filteringPermissionsBundle = filteringPermissions.get(Integer.valueOf(dVar.getUid()));
                if (filteringPermissionsBundle != null) {
                    map.put(Integer.valueOf(dVar.getUid()), new FilteringPermissionsBundle(filteringPermissionsBundle.getUid(), Collections5.m22325m(), filteringPermissionsBundle.getFilterTraffic(), filteringPermissionsBundle.getBlockAds(), null));
                } else {
                    map.put(Integer.valueOf(dVar.getUid()), new FilteringPermissionsBundle(dVar.getUid(), Collections5.m22325m(), null, null, null));
                }
            }
        }
        this.permissions = map;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m4313a(int uid, String packageName) {
        Intrinsics.m19859f(packageName, "packageName");
        if (!this.filterAllAppsTraffic && !this.browsersManager.m22897a(packageName)) {
            return true;
        }
        FilteringPermissionsBundle filteringPermissionsBundle = this.permissions.get(Integer.valueOf(uid));
        if (filteringPermissionsBundle != null) {
            return !filteringPermissionsBundle.m680i();
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m4314b(int uid) {
        return HttpsFilteringChecker.m1980d(this.httpsFilteringChecker, uid, false, false, 6, null);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m4315c(int uid) {
        FilteringPermissionsBundle filteringPermissionsBundle = this.permissions.get(Integer.valueOf(uid));
        if (filteringPermissionsBundle != null) {
            return !filteringPermissionsBundle.m681j();
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m4316d(int uid) {
        OutboundProxyPermissionBundle outboundProxyPermissionBundle = this.outboundProxyPermissions.get(Integer.valueOf(uid));
        if (outboundProxyPermissionBundle != null) {
            return outboundProxyPermissionBundle.m576g();
        }
        return true;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.m19854a(PermissionsChecker.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.m19857d(other, "null cannot be cast to non-null type com.adguard.android.management.protection.PermissionsChecker");
        PermissionsChecker permissionsChecker = (PermissionsChecker) other;
        return Intrinsics.m19854a(this.httpsFilteringChecker, permissionsChecker.httpsFilteringChecker) && Intrinsics.m19854a(this.permissions, permissionsChecker.permissions) && Intrinsics.m19854a(this.outboundProxyPermissions, permissionsChecker.outboundProxyPermissions);
    }

    public int hashCode() {
        return (((this.httpsFilteringChecker.hashCode() * 31) + this.permissions.hashCode()) * 31) + this.outboundProxyPermissions.hashCode();
    }
}
