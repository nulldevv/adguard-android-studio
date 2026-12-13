package p194T3;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p139N8.StringNumberConversions;
import p323e7.Tuples;
import p334f7.Iterables2;
import p334f7.Maps2;
import p334f7.MapsJVM;
import p334f7.MutableCollections;
import p530x5.ReservedApps;
import p552z7._Ranges;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: T3.a, reason: use source file name */
/* JADX INFO: compiled from: ExcludedApps.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR#\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\r0\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0015"}, m34209d2 = {"LT3/a;", "", "", "", "list", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Ljava/util/List;Landroid/content/Context;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "a", "Ljava/util/Map;", "()Ljava/util/Map;", "appsMap", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ExcludedApps {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Map<String, Integer> appsMap;

    public ExcludedApps(List<String> list, Context context) {
        Tuples tuples;
        Tuples tuples2;
        Intrinsics3.m34267g(list, "list");
        Intrinsics3.m34267g(context, "context");
        ArrayList arrayList = new ArrayList();
        ArrayList<String> arrayList2 = new ArrayList();
        for (String str : list) {
            Integer numM8974m = StringNumberConversions.m8974m(str);
            if (numM8974m != null) {
                arrayList.add(Integer.valueOf(numM8974m.intValue()));
            } else {
                arrayList2.add(str);
            }
        }
        ArrayList<Tuples> arrayList3 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            List<PackageInfo> listM11487i = PackageManagerWrapper.f9981a.m11487i(context, iIntValue);
            ArrayList arrayList4 = new ArrayList(Iterables2.m28635x(listM11487i, 10));
            Iterator<T> it2 = listM11487i.iterator();
            while (it2.hasNext()) {
                arrayList4.add(new Tuples(((PackageInfo) it2.next()).packageName, Integer.valueOf(iIntValue)));
            }
            MutableCollections.m28640C(arrayList3, arrayList4);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(_Ranges.m40819c(MapsJVM.m28274d(Iterables2.m28635x(arrayList3, 10)), 16));
        for (Tuples tuples3 : arrayList3) {
            linkedHashMap.put(tuples3.m27666c(), tuples3.m27667d());
        }
        ArrayList arrayList5 = new ArrayList();
        for (String str2 : arrayList2) {
            if (linkedHashMap.containsKey(str2)) {
                tuples2 = null;
            } else {
                ReservedApps reservedApps = ReservedApps.f41794a;
                if (reservedApps.m39924a(str2)) {
                    tuples = new Tuples(str2, Integer.valueOf(reservedApps.m39927d(str2)));
                } else {
                    ApplicationInfo applicationInfoM11480a = PackageManagerWrapper.f9981a.m11480a(context, str2);
                    tuples = new Tuples(str2, Integer.valueOf(applicationInfoM11480a != null ? applicationInfoM11480a.uid : -1));
                }
                tuples2 = tuples;
            }
            if (tuples2 != null) {
                arrayList5.add(tuples2);
            }
        }
        this.appsMap = Maps2.m28285o(linkedHashMap, arrayList5);
    }

    /* JADX INFO: renamed from: a */
    public final Map<String, Integer> m11477a() {
        return this.appsMap;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics3.m34262b(ExcludedApps.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics3.m34265e(other, "null cannot be cast to non-null type com.adguard.mobile.multikit.common.packagemanagement.ExcludedApps");
        return Intrinsics3.m34262b(this.appsMap, ((ExcludedApps) other).appsMap);
    }

    public int hashCode() {
        return this.appsMap.hashCode();
    }
}
