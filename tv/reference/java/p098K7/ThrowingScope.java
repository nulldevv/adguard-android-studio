package p098K7;

import ch.qos.logback.core.CoreConstants;
import java.util.Arrays;
import java.util.Collection;
import java.util.Set;
import p017B7.MemberScope2;
import p160R6.ClassifierDescriptor;
import p160R6.DeclarationDescriptor;
import p160R6.PropertyDescriptor2;
import p160R6.SimpleFunctionDescriptor;
import p232Z6.LookupLocation2;
import p417q7.Name2;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: K7.l, reason: use source file name */
/* JADX INFO: compiled from: ThrowingScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ThrowingScope extends ErrorScope {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThrowingScope(ErrorScopeKind kind, String... formatParams) {
        super(kind, (String[]) Arrays.copyOf(formatParams, formatParams.length));
        Intrinsics.m19859f(kind, "kind");
        Intrinsics.m19859f(formatParams, "formatParams");
    }

    @Override // p098K7.ErrorScope, p017B7.MemberScope3
    /* JADX INFO: renamed from: b */
    public Set<Name2> mo383b() {
        throw new IllegalStateException();
    }

    @Override // p098K7.ErrorScope, p017B7.MemberScope3
    /* JADX INFO: renamed from: d */
    public Set<Name2> mo385d() {
        throw new IllegalStateException();
    }

    @Override // p098K7.ErrorScope, p017B7.ResolutionScope
    /* JADX INFO: renamed from: e */
    public ClassifierDescriptor mo386e(Name2 name, LookupLocation2 location) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(location, "location");
        throw new IllegalStateException(m3446j() + ", required name: " + name);
    }

    @Override // p098K7.ErrorScope, p017B7.MemberScope3
    /* JADX INFO: renamed from: f */
    public Set<Name2> mo387f() {
        throw new IllegalStateException();
    }

    @Override // p098K7.ErrorScope, p017B7.ResolutionScope
    /* JADX INFO: renamed from: g */
    public Collection<DeclarationDescriptor> mo388g(MemberScope2 kindFilter, Function1<? super Name2, Boolean> nameFilter) {
        Intrinsics.m19859f(kindFilter, "kindFilter");
        Intrinsics.m19859f(nameFilter, "nameFilter");
        throw new IllegalStateException(m3446j());
    }

    @Override // p098K7.ErrorScope, p017B7.MemberScope3
    /* JADX INFO: renamed from: h */
    public Set<SimpleFunctionDescriptor> mo382a(Name2 name, LookupLocation2 location) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(location, "location");
        throw new IllegalStateException(m3446j() + ", required name: " + name);
    }

    @Override // p098K7.ErrorScope, p017B7.MemberScope3
    /* JADX INFO: renamed from: i */
    public Set<PropertyDescriptor2> mo384c(Name2 name, LookupLocation2 location) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(location, "location");
        throw new IllegalStateException(m3446j() + ", required name: " + name);
    }

    @Override // p098K7.ErrorScope
    public String toString() {
        return "ThrowingScope{" + m3446j() + CoreConstants.CURLY_RIGHT;
    }
}
