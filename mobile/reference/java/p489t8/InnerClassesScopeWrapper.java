package p489t8;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import p098J7.ClassDescriptor;
import p098J7.ClassifierDescriptor;
import p098J7.ClassifierDescriptorWithTypeParameters;
import p098J7.DeclarationDescriptor;
import p098J7.TypeAliasDescriptor;
import p178R7.LookupLocation2;
import p334f7.Collections4;
import p368i8.Name2;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: t8.f, reason: use source file name */
/* JADX INFO: compiled from: InnerClassesScopeWrapper.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class InnerClassesScopeWrapper extends MemberScopeImpl {

    /* JADX INFO: renamed from: b */
    public final MemberScope3 f40046b;

    public InnerClassesScopeWrapper(MemberScope3 workerScope) {
        Intrinsics3.m34267g(workerScope, "workerScope");
        this.f40046b = workerScope;
    }

    @Override // p489t8.MemberScopeImpl, p489t8.MemberScope3
    /* JADX INFO: renamed from: b */
    public Set<Name2> mo1453b() {
        return this.f40046b.mo1453b();
    }

    @Override // p489t8.MemberScopeImpl, p489t8.MemberScope3
    /* JADX INFO: renamed from: d */
    public Set<Name2> mo1455d() {
        return this.f40046b.mo1455d();
    }

    @Override // p489t8.MemberScopeImpl, p489t8.ResolutionScope
    /* JADX INFO: renamed from: e */
    public ClassifierDescriptor mo1456e(Name2 name, LookupLocation2 location) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(location, "location");
        ClassifierDescriptor classifierDescriptorMo1456e = this.f40046b.mo1456e(name, location);
        if (classifierDescriptorMo1456e == null) {
            return null;
        }
        ClassDescriptor classDescriptor = classifierDescriptorMo1456e instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo1456e : null;
        if (classDescriptor != null) {
            return classDescriptor;
        }
        if (classifierDescriptorMo1456e instanceof TypeAliasDescriptor) {
            return (TypeAliasDescriptor) classifierDescriptorMo1456e;
        }
        return null;
    }

    @Override // p489t8.MemberScopeImpl, p489t8.MemberScope3
    /* JADX INFO: renamed from: f */
    public Set<Name2> mo1457f() {
        return this.f40046b.mo1457f();
    }

    @Override // p489t8.MemberScopeImpl, p489t8.ResolutionScope
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public List<ClassifierDescriptor> mo1458g(MemberScope2 kindFilter, Function1<? super Name2, Boolean> nameFilter) {
        Intrinsics3.m34267g(kindFilter, "kindFilter");
        Intrinsics3.m34267g(nameFilter, "nameFilter");
        MemberScope2 memberScope2M38199n = kindFilter.m38199n(MemberScope2.f40012c.m38202c());
        if (memberScope2M38199n == null) {
            return Collections4.m28624m();
        }
        Collection<DeclarationDescriptor> collectionMo1458g = this.f40046b.mo1458g(memberScope2M38199n, nameFilter);
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionMo1458g) {
            if (obj instanceof ClassifierDescriptorWithTypeParameters) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public String toString() {
        return "Classes from " + this.f40046b;
    }
}
