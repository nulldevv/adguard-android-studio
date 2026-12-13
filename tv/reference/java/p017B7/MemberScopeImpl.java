package p017B7;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import p160R6.ClassifierDescriptor;
import p160R6.DeclarationDescriptor;
import p160R6.PropertyDescriptor2;
import p160R6.SimpleFunctionDescriptor;
import p170S7.functions;
import p232Z6.LookupLocation2;
import p386n6.Collections5;
import p417q7.Name2;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: B7.i, reason: use source file name */
/* JADX INFO: compiled from: MemberScopeImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class MemberScopeImpl implements MemberScope3 {
    @Override // p017B7.MemberScope3
    /* JADX INFO: renamed from: a */
    public Collection<? extends SimpleFunctionDescriptor> mo382a(Name2 name, LookupLocation2 location) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(location, "location");
        return Collections5.m22325m();
    }

    @Override // p017B7.MemberScope3
    /* JADX INFO: renamed from: b */
    public Set<Name2> mo383b() {
        Collection<DeclarationDescriptor> collectionMo388g = mo388g(MemberScope2.f314v, functions.m6173a());
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : collectionMo388g) {
            if (obj instanceof SimpleFunctionDescriptor) {
                Name2 name = ((SimpleFunctionDescriptor) obj).getName();
                Intrinsics.m19858e(name, "getName(...)");
                linkedHashSet.add(name);
            }
        }
        return linkedHashSet;
    }

    @Override // p017B7.MemberScope3
    /* JADX INFO: renamed from: c */
    public Collection<? extends PropertyDescriptor2> mo384c(Name2 name, LookupLocation2 location) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(location, "location");
        return Collections5.m22325m();
    }

    @Override // p017B7.MemberScope3
    /* JADX INFO: renamed from: d */
    public Set<Name2> mo385d() {
        Collection<DeclarationDescriptor> collectionMo388g = mo388g(MemberScope2.f315w, functions.m6173a());
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : collectionMo388g) {
            if (obj instanceof SimpleFunctionDescriptor) {
                Name2 name = ((SimpleFunctionDescriptor) obj).getName();
                Intrinsics.m19858e(name, "getName(...)");
                linkedHashSet.add(name);
            }
        }
        return linkedHashSet;
    }

    @Override // p017B7.ResolutionScope
    /* JADX INFO: renamed from: e */
    public ClassifierDescriptor mo386e(Name2 name, LookupLocation2 location) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(location, "location");
        return null;
    }

    @Override // p017B7.MemberScope3
    /* JADX INFO: renamed from: f */
    public Set<Name2> mo387f() {
        return null;
    }

    @Override // p017B7.ResolutionScope
    /* JADX INFO: renamed from: g */
    public Collection<DeclarationDescriptor> mo388g(MemberScope2 kindFilter, Function1<? super Name2, Boolean> nameFilter) {
        Intrinsics.m19859f(kindFilter, "kindFilter");
        Intrinsics.m19859f(nameFilter, "nameFilter");
        return Collections5.m22325m();
    }
}
