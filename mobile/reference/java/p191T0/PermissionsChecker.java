package p191T0;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p050F.FilteringPermissionsBundle;
import p081I0.OutboundProxyPermissionBundle;
import p090J.HttpsFilteringChecker;
import p334f7.Collections4;
import p348h.AppsProvider;
import p458r.BrowsersManager;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: T0.f, reason: use source file name */
/* JADX INFO: compiled from: PermissionsChecker.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001BU\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\u0005\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u001a\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\r2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001f\u0010 R \u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010!R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\"R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010#R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010$R0\u0010)\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070%j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007`&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006*"}, m34209d2 = {"LT0/f;", "", "", "Lh/d$d;", "installedApps", "", "", "LF/a;", "filteringPermissions", "LI0/g;", "outboundProxyPermissions", "Lr/a;", "browsersManager", "", "filterAllAppsTraffic", "LJ/h;", "httpsFilteringChecker", "<init>", "(Ljava/util/List;Ljava/util/Map;Ljava/util/Map;Lr/a;ZLJ/h;)V", "uid", "", "packageName", "a", "(ILjava/lang/String;)Z", "c", "(I)Z", "b", DateTokenConverter.CONVERTER_KEY, "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Ljava/util/Map;", "Lr/a;", "Z", "LJ/h;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "e", "Ljava/util/HashMap;", "permissions", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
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
        Intrinsics3.m34267g(installedApps, "installedApps");
        Intrinsics3.m34267g(filteringPermissions, "filteringPermissions");
        Intrinsics3.m34267g(outboundProxyPermissions, "outboundProxyPermissions");
        Intrinsics3.m34267g(browsersManager, "browsersManager");
        Intrinsics3.m34267g(httpsFilteringChecker, "httpsFilteringChecker");
        this.outboundProxyPermissions = outboundProxyPermissions;
        this.browsersManager = browsersManager;
        this.filterAllAppsTraffic = z9;
        this.httpsFilteringChecker = httpsFilteringChecker;
        HashMap<Integer, FilteringPermissionsBundle> map = new HashMap<>();
        for (AppsProvider.d dVar : installedApps) {
            if (!map.containsKey(Integer.valueOf(dVar.getUid()))) {
                FilteringPermissionsBundle filteringPermissionsBundle = filteringPermissions.get(Integer.valueOf(dVar.getUid()));
                if (filteringPermissionsBundle != null) {
                    map.put(Integer.valueOf(dVar.getUid()), new FilteringPermissionsBundle(filteringPermissionsBundle.getUid(), Collections4.m28624m(), filteringPermissionsBundle.getFilterTraffic(), filteringPermissionsBundle.getBlockAds(), null));
                } else {
                    map.put(Integer.valueOf(dVar.getUid()), new FilteringPermissionsBundle(dVar.getUid(), Collections4.m28624m(), null, null, null));
                }
            }
        }
        this.permissions = map;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m11217a(int uid, String packageName) {
        Intrinsics3.m34267g(packageName, "packageName");
        if (!this.filterAllAppsTraffic && !this.browsersManager.m37695a(packageName)) {
            return true;
        }
        FilteringPermissionsBundle filteringPermissionsBundle = this.permissions.get(Integer.valueOf(uid));
        if (filteringPermissionsBundle != null) {
            return !filteringPermissionsBundle.m3061i();
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m11218b(int uid) {
        return HttpsFilteringChecker.m6540d(this.httpsFilteringChecker, uid, false, false, 6, null);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m11219c(int uid) {
        FilteringPermissionsBundle filteringPermissionsBundle = this.permissions.get(Integer.valueOf(uid));
        if (filteringPermissionsBundle != null) {
            return !filteringPermissionsBundle.m3062j();
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m11220d(int uid) {
        OutboundProxyPermissionBundle outboundProxyPermissionBundle = this.outboundProxyPermissions.get(Integer.valueOf(uid));
        if (outboundProxyPermissionBundle != null) {
            return outboundProxyPermissionBundle.m4637g();
        }
        return true;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics3.m34262b(PermissionsChecker.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics3.m34265e(other, "null cannot be cast to non-null type com.adguard.android.management.protection.PermissionsChecker");
        PermissionsChecker permissionsChecker = (PermissionsChecker) other;
        return Intrinsics3.m34262b(this.httpsFilteringChecker, permissionsChecker.httpsFilteringChecker) && Intrinsics3.m34262b(this.permissions, permissionsChecker.permissions) && Intrinsics3.m34262b(this.outboundProxyPermissions, permissionsChecker.outboundProxyPermissions);
    }

    public int hashCode() {
        return (((this.httpsFilteringChecker.hashCode() * 31) + this.permissions.hashCode()) * 31) + this.outboundProxyPermissions.hashCode();
    }
}
