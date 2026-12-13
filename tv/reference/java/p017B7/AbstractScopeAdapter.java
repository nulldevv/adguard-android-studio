package p017B7;

import java.util.Collection;
import java.util.Set;
import p160R6.ClassifierDescriptor;
import p160R6.DeclarationDescriptor;
import p160R6.PropertyDescriptor2;
import p160R6.SimpleFunctionDescriptor;
import p232Z6.LookupLocation2;
import p417q7.Name2;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: B7.a, reason: use source file name */
/* JADX INFO: compiled from: AbstractScopeAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractScopeAdapter implements MemberScope3 {
    @Override // p017B7.MemberScope3
    /* JADX INFO: renamed from: a */
    public Collection<SimpleFunctionDescriptor> mo382a(Name2 name, LookupLocation2 location) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(location, "location");
        return mo390i().mo382a(name, location);
    }

    @Override // p017B7.MemberScope3
    /* JADX INFO: renamed from: b */
    public Set<Name2> mo383b() {
        return mo390i().mo383b();
    }

    @Override // p017B7.MemberScope3
    /* JADX INFO: renamed from: c */
    public Collection<PropertyDescriptor2> mo384c(Name2 name, LookupLocation2 location) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(location, "location");
        return mo390i().mo384c(name, location);
    }

    @Override // p017B7.MemberScope3
    /* JADX INFO: renamed from: d */
    public Set<Name2> mo385d() {
        return mo390i().mo385d();
    }

    @Override // p017B7.ResolutionScope
    /* JADX INFO: renamed from: e */
    public ClassifierDescriptor mo386e(Name2 name, LookupLocation2 location) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(location, "location");
        return mo390i().mo386e(name, location);
    }

    @Override // p017B7.MemberScope3
    /* JADX INFO: renamed from: f */
    public Set<Name2> mo387f() {
        return mo390i().mo387f();
    }

    @Override // p017B7.ResolutionScope
    /* JADX INFO: renamed from: g */
    public Collection<DeclarationDescriptor> mo388g(MemberScope2 kindFilter, Function1<? super Name2, Boolean> nameFilter) {
        Intrinsics.m19859f(kindFilter, "kindFilter");
        Intrinsics.m19859f(nameFilter, "nameFilter");
        return mo390i().mo388g(kindFilter, nameFilter);
    }

    /* JADX INFO: renamed from: h */
    public final MemberScope3 m389h() {
        if (!(mo390i() instanceof AbstractScopeAdapter)) {
            return mo390i();
        }
        MemberScope3 memberScope3Mo390i = mo390i();
        Intrinsics.m19857d(memberScope3Mo390i, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.AbstractScopeAdapter");
        return ((AbstractScopeAdapter) memberScope3Mo390i).m389h();
    }

    /* JADX INFO: renamed from: i */
    public abstract MemberScope3 mo390i();
}
