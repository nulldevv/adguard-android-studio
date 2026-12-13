package p201W2;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p070H6._Ranges;
import p197V7.StringNumberConversions;
import p376m6.Tuples;
import p386n6.Iterables2;
import p386n6.Maps2;
import p386n6.MapsJVM;
import p386n6.MutableCollections;
import p444t4.ReservedApps;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: W2.a, reason: use source file name */
/* JADX INFO: compiled from: ExcludedApps.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR#\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\r0\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0015"}, m19802d2 = {"LW2/a;", "", "", "", "list", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Ljava/util/List;Landroid/content/Context;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "a", "Ljava/util/Map;", "()Ljava/util/Map;", "appsMap", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ExcludedApps {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Map<String, Integer> appsMap;

    public ExcludedApps(List<String> list, Context context) {
        Tuples tuples;
        Tuples tuples2;
        Intrinsics.m19859f(list, "list");
        Intrinsics.m19859f(context, "context");
        ArrayList arrayList = new ArrayList();
        ArrayList<String> arrayList2 = new ArrayList();
        for (String str : list) {
            Integer numM7120m = StringNumberConversions.m7120m(str);
            if (numM7120m != null) {
                arrayList.add(Integer.valueOf(numM7120m.intValue()));
            } else {
                arrayList2.add(str);
            }
        }
        ArrayList<Tuples> arrayList3 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            List<PackageInfo> listM7316i = PackageManagerWrapper.f6089a.m7316i(context, iIntValue);
            ArrayList arrayList4 = new ArrayList(Iterables2.m22336x(listM7316i, 10));
            Iterator<T> it2 = listM7316i.iterator();
            while (it2.hasNext()) {
                arrayList4.add(new Tuples(((PackageInfo) it2.next()).packageName, Integer.valueOf(iIntValue)));
            }
            MutableCollections.m22341C(arrayList3, arrayList4);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(_Ranges.m2279c(MapsJVM.m21982d(Iterables2.m22336x(arrayList3, 10)), 16));
        for (Tuples tuples3 : arrayList3) {
            linkedHashMap.put(tuples3.m21610c(), tuples3.m21611d());
        }
        ArrayList arrayList5 = new ArrayList();
        for (String str2 : arrayList2) {
            if (linkedHashMap.containsKey(str2)) {
                tuples2 = null;
            } else {
                ReservedApps reservedApps = ReservedApps.f20789a;
                if (reservedApps.m24733a(str2)) {
                    tuples = new Tuples(str2, Integer.valueOf(reservedApps.m24736d(str2)));
                } else {
                    ApplicationInfo applicationInfoM7309a = PackageManagerWrapper.f6089a.m7309a(context, str2);
                    tuples = new Tuples(str2, Integer.valueOf(applicationInfoM7309a != null ? applicationInfoM7309a.uid : -1));
                }
                tuples2 = tuples;
            }
            if (tuples2 != null) {
                arrayList5.add(tuples2);
            }
        }
        this.appsMap = Maps2.m21992n(linkedHashMap, arrayList5);
    }

    /* JADX INFO: renamed from: a */
    public final Map<String, Integer> m7306a() {
        return this.appsMap;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.m19854a(ExcludedApps.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.m19857d(other, "null cannot be cast to non-null type com.adguard.mobile.multikit.common.packagemanagement.ExcludedApps");
        return Intrinsics.m19854a(this.appsMap, ((ExcludedApps) other).appsMap);
    }

    public int hashCode() {
        return this.appsMap.hashCode();
    }
}
