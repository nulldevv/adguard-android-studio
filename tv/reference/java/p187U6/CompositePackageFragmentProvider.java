package p187U6;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import p160R6.PackageFragmentDescriptor;
import p160R6.PackageFragmentProvider;
import p160R6.PackageFragmentProvider2;
import p160R6.PackageFragmentProvider3;
import p386n6._Collections;
import p417q7.FqName;
import p417q7.Name2;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: U6.i, reason: use source file name */
/* JADX INFO: compiled from: CompositePackageFragmentProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class CompositePackageFragmentProvider implements PackageFragmentProvider3 {

    /* JADX INFO: renamed from: a */
    public final List<PackageFragmentProvider> f5741a;

    /* JADX INFO: renamed from: b */
    public final String f5742b;

    /* JADX WARN: Multi-variable type inference failed */
    public CompositePackageFragmentProvider(List<? extends PackageFragmentProvider> providers, String debugName) {
        Intrinsics.m19859f(providers, "providers");
        Intrinsics.m19859f(debugName, "debugName");
        this.f5741a = providers;
        this.f5742b = debugName;
        providers.size();
        _Collections.m21910d1(providers).size();
    }

    @Override // p160R6.PackageFragmentProvider3
    /* JADX INFO: renamed from: a */
    public void mo1235a(FqName fqName, Collection<PackageFragmentDescriptor> packageFragments) {
        Intrinsics.m19859f(fqName, "fqName");
        Intrinsics.m19859f(packageFragments, "packageFragments");
        Iterator<PackageFragmentProvider> it = this.f5741a.iterator();
        while (it.hasNext()) {
            PackageFragmentProvider2.m5770a(it.next(), fqName, packageFragments);
        }
    }

    @Override // p160R6.PackageFragmentProvider
    /* JADX INFO: renamed from: b */
    public List<PackageFragmentDescriptor> mo1236b(FqName fqName) {
        Intrinsics.m19859f(fqName, "fqName");
        ArrayList arrayList = new ArrayList();
        Iterator<PackageFragmentProvider> it = this.f5741a.iterator();
        while (it.hasNext()) {
            PackageFragmentProvider2.m5770a(it.next(), fqName, arrayList);
        }
        return _Collections.m21902Z0(arrayList);
    }

    @Override // p160R6.PackageFragmentProvider3
    /* JADX INFO: renamed from: c */
    public boolean mo1237c(FqName fqName) {
        Intrinsics.m19859f(fqName, "fqName");
        List<PackageFragmentProvider> list = this.f5741a;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (!PackageFragmentProvider2.m5771b((PackageFragmentProvider) it.next(), fqName)) {
                return false;
            }
        }
        return true;
    }

    @Override // p160R6.PackageFragmentProvider
    /* JADX INFO: renamed from: q */
    public Collection<FqName> mo1244q(FqName fqName, Function1<? super Name2, Boolean> nameFilter) {
        Intrinsics.m19859f(fqName, "fqName");
        Intrinsics.m19859f(nameFilter, "nameFilter");
        HashSet hashSet = new HashSet();
        Iterator<PackageFragmentProvider> it = this.f5741a.iterator();
        while (it.hasNext()) {
            hashSet.addAll(it.next().mo1244q(fqName, nameFilter));
        }
        return hashSet;
    }

    public String toString() {
        return this.f5742b;
    }
}
