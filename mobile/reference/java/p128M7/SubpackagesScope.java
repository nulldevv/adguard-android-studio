package p128M7;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import p098J7.DeclarationDescriptor;
import p098J7.ModuleDescriptor;
import p098J7.PackageViewDescriptor;
import p109K8.collections;
import p334f7.Collections4;
import p334f7.Sets2;
import p368i8.FqName;
import p368i8.Name2;
import p489t8.MemberScope;
import p489t8.MemberScope2;
import p489t8.MemberScopeImpl;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: M7.H, reason: use source file name */
/* JADX INFO: compiled from: SubpackagesScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public class SubpackagesScope extends MemberScopeImpl {

    /* JADX INFO: renamed from: b */
    public final ModuleDescriptor f6870b;

    /* JADX INFO: renamed from: c */
    public final FqName f6871c;

    public SubpackagesScope(ModuleDescriptor moduleDescriptor, FqName fqName) {
        Intrinsics3.m34267g(moduleDescriptor, "moduleDescriptor");
        Intrinsics3.m34267g(fqName, "fqName");
        this.f6870b = moduleDescriptor;
        this.f6871c = fqName;
    }

    @Override // p489t8.MemberScopeImpl, p489t8.MemberScope3
    /* JADX INFO: renamed from: f */
    public Set<Name2> mo1457f() {
        return Sets2.m28321d();
    }

    @Override // p489t8.MemberScopeImpl, p489t8.ResolutionScope
    /* JADX INFO: renamed from: g */
    public Collection<DeclarationDescriptor> mo1458g(MemberScope2 kindFilter, Function1<? super Name2, Boolean> nameFilter) {
        Intrinsics3.m34267g(kindFilter, "kindFilter");
        Intrinsics3.m34267g(nameFilter, "nameFilter");
        if (!kindFilter.m38196a(MemberScope2.f40012c.m38205f())) {
            return Collections4.m28624m();
        }
        if (this.f6871c.m29867d() && kindFilter.m38197l().contains(MemberScope.b.f40011a)) {
            return Collections4.m28624m();
        }
        Collection<FqName> collectionMo1428l = this.f6870b.mo1428l(this.f6871c, nameFilter);
        ArrayList arrayList = new ArrayList(collectionMo1428l.size());
        Iterator<FqName> it = collectionMo1428l.iterator();
        while (it.hasNext()) {
            Name2 name2M29870g = it.next().m29870g();
            Intrinsics3.m34266f(name2M29870g, "shortName(...)");
            if (nameFilter.invoke(name2M29870g).booleanValue()) {
                collections.m7228a(arrayList, m7961h(name2M29870g));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    public final PackageViewDescriptor m7961h(Name2 name) {
        Intrinsics3.m34267g(name, "name");
        if (name.m29903k()) {
            return null;
        }
        ModuleDescriptor moduleDescriptor = this.f6870b;
        FqName fqNameM29866c = this.f6871c.m29866c(name);
        Intrinsics3.m34266f(fqNameM29866c, "child(...)");
        PackageViewDescriptor packageViewDescriptorMo1430n0 = moduleDescriptor.mo1430n0(fqNameM29866c);
        if (packageViewDescriptorMo1430n0.isEmpty()) {
            return null;
        }
        return packageViewDescriptorMo1430n0;
    }

    public String toString() {
        return "subpackages of " + this.f6871c + " from " + this.f6870b;
    }
}
