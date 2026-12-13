package p187U6;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import p017B7.MemberScope;
import p017B7.MemberScope2;
import p017B7.MemberScopeImpl;
import p160R6.DeclarationDescriptor;
import p160R6.ModuleDescriptor;
import p160R6.PackageViewDescriptor;
import p170S7.collections;
import p386n6.Collections5;
import p386n6.Sets2;
import p417q7.FqName;
import p417q7.Name2;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: U6.H, reason: use source file name */
/* JADX INFO: compiled from: SubpackagesScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public class SubpackagesScope extends MemberScopeImpl {

    /* JADX INFO: renamed from: b */
    public final ModuleDescriptor f5673b;

    /* JADX INFO: renamed from: c */
    public final FqName f5674c;

    public SubpackagesScope(ModuleDescriptor moduleDescriptor, FqName fqName) {
        Intrinsics.m19859f(moduleDescriptor, "moduleDescriptor");
        Intrinsics.m19859f(fqName, "fqName");
        this.f5673b = moduleDescriptor;
        this.f5674c = fqName;
    }

    @Override // p017B7.MemberScopeImpl, p017B7.MemberScope3
    /* JADX INFO: renamed from: f */
    public Set<Name2> mo387f() {
        return Sets2.m22029d();
    }

    @Override // p017B7.MemberScopeImpl, p017B7.ResolutionScope
    /* JADX INFO: renamed from: g */
    public Collection<DeclarationDescriptor> mo388g(MemberScope2 kindFilter, Function1<? super Name2, Boolean> nameFilter) {
        Intrinsics.m19859f(kindFilter, "kindFilter");
        Intrinsics.m19859f(nameFilter, "nameFilter");
        if (!kindFilter.m405a(MemberScope2.f295c.m414f())) {
            return Collections5.m22325m();
        }
        if (this.f5674c.m23564d() && kindFilter.m406l().contains(MemberScope.b.f294a)) {
            return Collections5.m22325m();
        }
        Collection<FqName> collectionMo3426q = this.f5673b.mo3426q(this.f5674c, nameFilter);
        ArrayList arrayList = new ArrayList(collectionMo3426q.size());
        Iterator<FqName> it = collectionMo3426q.iterator();
        while (it.hasNext()) {
            Name2 name2M23567g = it.next().m23567g();
            Intrinsics.m19858e(name2M23567g, "shortName(...)");
            if (nameFilter.invoke(name2M23567g).booleanValue()) {
                collections.m6154a(arrayList, m6659h(name2M23567g));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    public final PackageViewDescriptor m6659h(Name2 name) {
        Intrinsics.m19859f(name, "name");
        if (name.m23600k()) {
            return null;
        }
        ModuleDescriptor moduleDescriptor = this.f5673b;
        FqName fqNameM23563c = this.f5674c.m23563c(name);
        Intrinsics.m19858e(fqNameM23563c, "child(...)");
        PackageViewDescriptor packageViewDescriptorMo3427r0 = moduleDescriptor.mo3427r0(fqNameM23563c);
        if (packageViewDescriptorMo3427r0.isEmpty()) {
            return null;
        }
        return packageViewDescriptorMo3427r0;
    }

    public String toString() {
        return "subpackages of " + this.f5674c + " from " + this.f5673b;
    }
}
