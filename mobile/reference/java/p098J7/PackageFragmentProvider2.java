package p098J7;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import p368i8.FqName;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: J7.O, reason: use source file name */
/* JADX INFO: compiled from: PackageFragmentProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class PackageFragmentProvider2 {
    /* JADX INFO: renamed from: a */
    public static final void m6886a(PackageFragmentProvider packageFragmentProvider, FqName fqName, Collection<PackageFragmentDescriptor> packageFragments) {
        Intrinsics3.m34267g(packageFragmentProvider, "<this>");
        Intrinsics3.m34267g(fqName, "fqName");
        Intrinsics3.m34267g(packageFragments, "packageFragments");
        if (packageFragmentProvider instanceof PackageFragmentProvider3) {
            ((PackageFragmentProvider3) packageFragmentProvider).mo6882b(fqName, packageFragments);
        } else {
            packageFragments.addAll(packageFragmentProvider.mo6880a(fqName));
        }
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m6887b(PackageFragmentProvider packageFragmentProvider, FqName fqName) {
        Intrinsics3.m34267g(packageFragmentProvider, "<this>");
        Intrinsics3.m34267g(fqName, "fqName");
        return packageFragmentProvider instanceof PackageFragmentProvider3 ? ((PackageFragmentProvider3) packageFragmentProvider).mo6883c(fqName) : m6888c(packageFragmentProvider, fqName).isEmpty();
    }

    /* JADX INFO: renamed from: c */
    public static final List<PackageFragmentDescriptor> m6888c(PackageFragmentProvider packageFragmentProvider, FqName fqName) {
        Intrinsics3.m34267g(packageFragmentProvider, "<this>");
        Intrinsics3.m34267g(fqName, "fqName");
        ArrayList arrayList = new ArrayList();
        m6886a(packageFragmentProvider, fqName, arrayList);
        return arrayList;
    }
}
