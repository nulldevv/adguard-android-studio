package p128M7;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import p098J7.PackageFragmentDescriptor;
import p098J7.PackageFragmentProvider;
import p098J7.PackageFragmentProvider2;
import p098J7.PackageFragmentProvider3;
import p334f7._Collections;
import p368i8.FqName;
import p368i8.Name2;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: M7.i, reason: use source file name */
/* JADX INFO: compiled from: CompositePackageFragmentProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class CompositePackageFragmentProvider implements PackageFragmentProvider3 {

    /* JADX INFO: renamed from: a */
    public final List<PackageFragmentProvider> f6938a;

    /* JADX INFO: renamed from: b */
    public final String f6939b;

    /* JADX WARN: Multi-variable type inference failed */
    public CompositePackageFragmentProvider(List<? extends PackageFragmentProvider> providers, String debugName) {
        Intrinsics3.m34267g(providers, "providers");
        Intrinsics3.m34267g(debugName, "debugName");
        this.f6938a = providers;
        this.f6939b = debugName;
        providers.size();
        _Collections.m28202d1(providers).size();
    }

    @Override // p098J7.PackageFragmentProvider
    /* JADX INFO: renamed from: a */
    public List<PackageFragmentDescriptor> mo6880a(FqName fqName) {
        Intrinsics3.m34267g(fqName, "fqName");
        ArrayList arrayList = new ArrayList();
        Iterator<PackageFragmentProvider> it = this.f6938a.iterator();
        while (it.hasNext()) {
            PackageFragmentProvider2.m6886a(it.next(), fqName, arrayList);
        }
        return _Collections.m28194Z0(arrayList);
    }

    @Override // p098J7.PackageFragmentProvider3
    /* JADX INFO: renamed from: b */
    public void mo6882b(FqName fqName, Collection<PackageFragmentDescriptor> packageFragments) {
        Intrinsics3.m34267g(fqName, "fqName");
        Intrinsics3.m34267g(packageFragments, "packageFragments");
        Iterator<PackageFragmentProvider> it = this.f6938a.iterator();
        while (it.hasNext()) {
            PackageFragmentProvider2.m6886a(it.next(), fqName, packageFragments);
        }
    }

    @Override // p098J7.PackageFragmentProvider3
    /* JADX INFO: renamed from: c */
    public boolean mo6883c(FqName fqName) {
        Intrinsics3.m34267g(fqName, "fqName");
        List<PackageFragmentProvider> list = this.f6938a;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (!PackageFragmentProvider2.m6887b((PackageFragmentProvider) it.next(), fqName)) {
                return false;
            }
        }
        return true;
    }

    @Override // p098J7.PackageFragmentProvider
    /* JADX INFO: renamed from: l */
    public Collection<FqName> mo6881l(FqName fqName, Function1<? super Name2, Boolean> nameFilter) {
        Intrinsics3.m34267g(fqName, "fqName");
        Intrinsics3.m34267g(nameFilter, "nameFilter");
        HashSet hashSet = new HashSet();
        Iterator<PackageFragmentProvider> it = this.f6938a.iterator();
        while (it.hasNext()) {
            hashSet.addAll(it.next().mo6881l(fqName, nameFilter));
        }
        return hashSet;
    }

    public String toString() {
        return this.f6939b;
    }
}
