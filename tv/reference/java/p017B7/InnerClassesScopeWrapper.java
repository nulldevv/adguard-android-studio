package p017B7;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import p160R6.ClassDescriptor;
import p160R6.ClassifierDescriptor;
import p160R6.ClassifierDescriptorWithTypeParameters;
import p160R6.DeclarationDescriptor;
import p160R6.TypeAliasDescriptor;
import p232Z6.LookupLocation2;
import p386n6.Collections5;
import p417q7.Name2;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: B7.f, reason: use source file name */
/* JADX INFO: compiled from: InnerClassesScopeWrapper.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class InnerClassesScopeWrapper extends MemberScopeImpl {

    /* JADX INFO: renamed from: b */
    public final MemberScope3 f329b;

    public InnerClassesScopeWrapper(MemberScope3 workerScope) {
        Intrinsics.m19859f(workerScope, "workerScope");
        this.f329b = workerScope;
    }

    @Override // p017B7.MemberScopeImpl, p017B7.MemberScope3
    /* JADX INFO: renamed from: b */
    public Set<Name2> mo383b() {
        return this.f329b.mo383b();
    }

    @Override // p017B7.MemberScopeImpl, p017B7.MemberScope3
    /* JADX INFO: renamed from: d */
    public Set<Name2> mo385d() {
        return this.f329b.mo385d();
    }

    @Override // p017B7.MemberScopeImpl, p017B7.ResolutionScope
    /* JADX INFO: renamed from: e */
    public ClassifierDescriptor mo386e(Name2 name, LookupLocation2 location) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(location, "location");
        ClassifierDescriptor classifierDescriptorMo386e = this.f329b.mo386e(name, location);
        if (classifierDescriptorMo386e == null) {
            return null;
        }
        ClassDescriptor classDescriptor = classifierDescriptorMo386e instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo386e : null;
        if (classDescriptor != null) {
            return classDescriptor;
        }
        if (classifierDescriptorMo386e instanceof TypeAliasDescriptor) {
            return (TypeAliasDescriptor) classifierDescriptorMo386e;
        }
        return null;
    }

    @Override // p017B7.MemberScopeImpl, p017B7.MemberScope3
    /* JADX INFO: renamed from: f */
    public Set<Name2> mo387f() {
        return this.f329b.mo387f();
    }

    @Override // p017B7.MemberScopeImpl, p017B7.ResolutionScope
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public List<ClassifierDescriptor> mo388g(MemberScope2 kindFilter, Function1<? super Name2, Boolean> nameFilter) {
        Intrinsics.m19859f(kindFilter, "kindFilter");
        Intrinsics.m19859f(nameFilter, "nameFilter");
        MemberScope2 memberScope2M408n = kindFilter.m408n(MemberScope2.f295c.m411c());
        if (memberScope2M408n == null) {
            return Collections5.m22325m();
        }
        Collection<DeclarationDescriptor> collectionMo388g = this.f329b.mo388g(memberScope2M408n, nameFilter);
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionMo388g) {
            if (obj instanceof ClassifierDescriptorWithTypeParameters) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public String toString() {
        return "Classes from " + this.f329b;
    }
}
