package p029C8;

import ch.qos.logback.core.CoreConstants;
import java.util.Arrays;
import java.util.Collection;
import java.util.Set;
import p098J7.ClassifierDescriptor;
import p098J7.DeclarationDescriptor;
import p098J7.PropertyDescriptor2;
import p098J7.SimpleFunctionDescriptor;
import p178R7.LookupLocation2;
import p368i8.Name2;
import p489t8.MemberScope2;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: C8.l, reason: use source file name */
/* JADX INFO: compiled from: ThrowingScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ThrowingScope extends ErrorScope {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThrowingScope(ErrorScopeKind kind, String... formatParams) {
        super(kind, (String[]) Arrays.copyOf(formatParams, formatParams.length));
        Intrinsics3.m34267g(kind, "kind");
        Intrinsics3.m34267g(formatParams, "formatParams");
    }

    @Override // p029C8.ErrorScope, p489t8.MemberScope3
    /* JADX INFO: renamed from: b */
    public Set<Name2> mo1453b() {
        throw new IllegalStateException();
    }

    @Override // p029C8.ErrorScope, p489t8.MemberScope3
    /* JADX INFO: renamed from: d */
    public Set<Name2> mo1455d() {
        throw new IllegalStateException();
    }

    @Override // p029C8.ErrorScope, p489t8.ResolutionScope
    /* JADX INFO: renamed from: e */
    public ClassifierDescriptor mo1456e(Name2 name, LookupLocation2 location) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(location, "location");
        throw new IllegalStateException(m1461j() + ", required name: " + name);
    }

    @Override // p029C8.ErrorScope, p489t8.MemberScope3
    /* JADX INFO: renamed from: f */
    public Set<Name2> mo1457f() {
        throw new IllegalStateException();
    }

    @Override // p029C8.ErrorScope, p489t8.ResolutionScope
    /* JADX INFO: renamed from: g */
    public Collection<DeclarationDescriptor> mo1458g(MemberScope2 kindFilter, Function1<? super Name2, Boolean> nameFilter) {
        Intrinsics3.m34267g(kindFilter, "kindFilter");
        Intrinsics3.m34267g(nameFilter, "nameFilter");
        throw new IllegalStateException(m1461j());
    }

    @Override // p029C8.ErrorScope, p489t8.MemberScope3
    /* JADX INFO: renamed from: h */
    public Set<SimpleFunctionDescriptor> mo1454c(Name2 name, LookupLocation2 location) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(location, "location");
        throw new IllegalStateException(m1461j() + ", required name: " + name);
    }

    @Override // p029C8.ErrorScope, p489t8.MemberScope3
    /* JADX INFO: renamed from: i */
    public Set<PropertyDescriptor2> mo1452a(Name2 name, LookupLocation2 location) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(location, "location");
        throw new IllegalStateException(m1461j() + ", required name: " + name);
    }

    @Override // p029C8.ErrorScope
    public String toString() {
        return "ThrowingScope{" + m1461j() + CoreConstants.CURLY_RIGHT;
    }
}
