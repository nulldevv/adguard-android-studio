package p489t8;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import p098J7.ClassifierDescriptor;
import p098J7.DeclarationDescriptor;
import p098J7.PropertyDescriptor2;
import p098J7.SimpleFunctionDescriptor;
import p109K8.functions;
import p178R7.LookupLocation2;
import p334f7.Collections4;
import p368i8.Name2;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: t8.i, reason: use source file name */
/* JADX INFO: compiled from: MemberScopeImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class MemberScopeImpl implements MemberScope3 {
    @Override // p489t8.MemberScope3
    /* JADX INFO: renamed from: a */
    public Collection<? extends PropertyDescriptor2> mo1452a(Name2 name, LookupLocation2 location) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(location, "location");
        return Collections4.m28624m();
    }

    @Override // p489t8.MemberScope3
    /* JADX INFO: renamed from: b */
    public Set<Name2> mo1453b() {
        Collection<DeclarationDescriptor> collectionMo1458g = mo1458g(MemberScope2.f40031v, functions.m7247a());
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : collectionMo1458g) {
            if (obj instanceof SimpleFunctionDescriptor) {
                Name2 name = ((SimpleFunctionDescriptor) obj).getName();
                Intrinsics3.m34266f(name, "getName(...)");
                linkedHashSet.add(name);
            }
        }
        return linkedHashSet;
    }

    @Override // p489t8.MemberScope3
    /* JADX INFO: renamed from: c */
    public Collection<? extends SimpleFunctionDescriptor> mo1454c(Name2 name, LookupLocation2 location) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(location, "location");
        return Collections4.m28624m();
    }

    @Override // p489t8.MemberScope3
    /* JADX INFO: renamed from: d */
    public Set<Name2> mo1455d() {
        Collection<DeclarationDescriptor> collectionMo1458g = mo1458g(MemberScope2.f40032w, functions.m7247a());
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : collectionMo1458g) {
            if (obj instanceof SimpleFunctionDescriptor) {
                Name2 name = ((SimpleFunctionDescriptor) obj).getName();
                Intrinsics3.m34266f(name, "getName(...)");
                linkedHashSet.add(name);
            }
        }
        return linkedHashSet;
    }

    @Override // p489t8.ResolutionScope
    /* JADX INFO: renamed from: e */
    public ClassifierDescriptor mo1456e(Name2 name, LookupLocation2 location) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(location, "location");
        return null;
    }

    @Override // p489t8.MemberScope3
    /* JADX INFO: renamed from: f */
    public Set<Name2> mo1457f() {
        return null;
    }

    @Override // p489t8.ResolutionScope
    /* JADX INFO: renamed from: g */
    public Collection<DeclarationDescriptor> mo1458g(MemberScope2 kindFilter, Function1<? super Name2, Boolean> nameFilter) {
        Intrinsics3.m34267g(kindFilter, "kindFilter");
        Intrinsics3.m34267g(nameFilter, "nameFilter");
        return Collections4.m28624m();
    }
}
