package p160R6;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import p417q7.FqName;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: R6.O, reason: use source file name */
/* JADX INFO: compiled from: PackageFragmentProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class PackageFragmentProvider2 {
    /* JADX INFO: renamed from: a */
    public static final void m5770a(PackageFragmentProvider packageFragmentProvider, FqName fqName, Collection<PackageFragmentDescriptor> packageFragments) {
        Intrinsics.m19859f(packageFragmentProvider, "<this>");
        Intrinsics.m19859f(fqName, "fqName");
        Intrinsics.m19859f(packageFragments, "packageFragments");
        if (packageFragmentProvider instanceof PackageFragmentProvider3) {
            ((PackageFragmentProvider3) packageFragmentProvider).mo1235a(fqName, packageFragments);
        } else {
            packageFragments.addAll(packageFragmentProvider.mo1236b(fqName));
        }
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m5771b(PackageFragmentProvider packageFragmentProvider, FqName fqName) {
        Intrinsics.m19859f(packageFragmentProvider, "<this>");
        Intrinsics.m19859f(fqName, "fqName");
        return packageFragmentProvider instanceof PackageFragmentProvider3 ? ((PackageFragmentProvider3) packageFragmentProvider).mo1237c(fqName) : m5772c(packageFragmentProvider, fqName).isEmpty();
    }

    /* JADX INFO: renamed from: c */
    public static final List<PackageFragmentDescriptor> m5772c(PackageFragmentProvider packageFragmentProvider, FqName fqName) {
        Intrinsics.m19859f(packageFragmentProvider, "<this>");
        Intrinsics.m19859f(fqName, "fqName");
        ArrayList arrayList = new ArrayList();
        m5770a(packageFragmentProvider, fqName, arrayList);
        return arrayList;
    }
}
