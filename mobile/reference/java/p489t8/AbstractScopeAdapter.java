package p489t8;

import java.util.Collection;
import java.util.Set;
import p098J7.ClassifierDescriptor;
import p098J7.DeclarationDescriptor;
import p098J7.PropertyDescriptor2;
import p098J7.SimpleFunctionDescriptor;
import p178R7.LookupLocation2;
import p368i8.Name2;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: t8.a, reason: use source file name */
/* JADX INFO: compiled from: AbstractScopeAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractScopeAdapter implements MemberScope3 {
    @Override // p489t8.MemberScope3
    /* JADX INFO: renamed from: a */
    public Collection<PropertyDescriptor2> mo1452a(Name2 name, LookupLocation2 location) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(location, "location");
        return mo38181i().mo1452a(name, location);
    }

    @Override // p489t8.MemberScope3
    /* JADX INFO: renamed from: b */
    public Set<Name2> mo1453b() {
        return mo38181i().mo1453b();
    }

    @Override // p489t8.MemberScope3
    /* JADX INFO: renamed from: c */
    public Collection<SimpleFunctionDescriptor> mo1454c(Name2 name, LookupLocation2 location) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(location, "location");
        return mo38181i().mo1454c(name, location);
    }

    @Override // p489t8.MemberScope3
    /* JADX INFO: renamed from: d */
    public Set<Name2> mo1455d() {
        return mo38181i().mo1455d();
    }

    @Override // p489t8.ResolutionScope
    /* JADX INFO: renamed from: e */
    public ClassifierDescriptor mo1456e(Name2 name, LookupLocation2 location) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(location, "location");
        return mo38181i().mo1456e(name, location);
    }

    @Override // p489t8.MemberScope3
    /* JADX INFO: renamed from: f */
    public Set<Name2> mo1457f() {
        return mo38181i().mo1457f();
    }

    @Override // p489t8.ResolutionScope
    /* JADX INFO: renamed from: g */
    public Collection<DeclarationDescriptor> mo1458g(MemberScope2 kindFilter, Function1<? super Name2, Boolean> nameFilter) {
        Intrinsics3.m34267g(kindFilter, "kindFilter");
        Intrinsics3.m34267g(nameFilter, "nameFilter");
        return mo38181i().mo1458g(kindFilter, nameFilter);
    }

    /* JADX INFO: renamed from: h */
    public final MemberScope3 m38180h() {
        if (!(mo38181i() instanceof AbstractScopeAdapter)) {
            return mo38181i();
        }
        MemberScope3 memberScope3Mo38181i = mo38181i();
        Intrinsics3.m34265e(memberScope3Mo38181i, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.AbstractScopeAdapter");
        return ((AbstractScopeAdapter) memberScope3Mo38181i).m38180h();
    }

    /* JADX INFO: renamed from: i */
    public abstract MemberScope3 mo38181i();
}
