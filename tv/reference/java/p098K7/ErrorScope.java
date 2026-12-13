package p098K7;

import ch.qos.logback.core.CoreConstants;
import java.util.Arrays;
import java.util.Collection;
import java.util.Set;
import p017B7.MemberScope2;
import p017B7.MemberScope3;
import p160R6.ClassifierDescriptor;
import p160R6.DeclarationDescriptor;
import p160R6.PropertyDescriptor2;
import p160R6.SimpleFunctionDescriptor;
import p232Z6.LookupLocation2;
import p386n6.Collections5;
import p386n6.Sets2;
import p386n6.SetsJVM;
import p417q7.Name2;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: K7.f, reason: use source file name */
/* JADX INFO: compiled from: ErrorScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public class ErrorScope implements MemberScope3 {

    /* JADX INFO: renamed from: b */
    public final ErrorScopeKind f2791b;

    /* JADX INFO: renamed from: c */
    public final String f2792c;

    public ErrorScope(ErrorScopeKind kind, String... formatParams) {
        Intrinsics.m19859f(kind, "kind");
        Intrinsics.m19859f(formatParams, "formatParams");
        this.f2791b = kind;
        String debugMessage = kind.getDebugMessage();
        Object[] objArrCopyOf = Arrays.copyOf(formatParams, formatParams.length);
        String str = String.format(debugMessage, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        Intrinsics.m19858e(str, "format(...)");
        this.f2792c = str;
    }

    @Override // p017B7.MemberScope3
    /* JADX INFO: renamed from: b */
    public Set<Name2> mo383b() {
        return Sets2.m22029d();
    }

    @Override // p017B7.MemberScope3
    /* JADX INFO: renamed from: d */
    public Set<Name2> mo385d() {
        return Sets2.m22029d();
    }

    @Override // p017B7.ResolutionScope
    /* JADX INFO: renamed from: e */
    public ClassifierDescriptor mo386e(Name2 name, LookupLocation2 location) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(location, "location");
        String str = String.format(ErrorEntity.ERROR_CLASS.getDebugText(), Arrays.copyOf(new Object[]{name}, 1));
        Intrinsics.m19858e(str, "format(...)");
        Name2 name2M23596m = Name2.m23596m(str);
        Intrinsics.m19858e(name2M23596m, "special(...)");
        return new ErrorClassDescriptor(name2M23596m);
    }

    @Override // p017B7.MemberScope3
    /* JADX INFO: renamed from: f */
    public Set<Name2> mo387f() {
        return Sets2.m22029d();
    }

    @Override // p017B7.ResolutionScope
    /* JADX INFO: renamed from: g */
    public Collection<DeclarationDescriptor> mo388g(MemberScope2 kindFilter, Function1<? super Name2, Boolean> nameFilter) {
        Intrinsics.m19859f(kindFilter, "kindFilter");
        Intrinsics.m19859f(nameFilter, "nameFilter");
        return Collections5.m22325m();
    }

    @Override // p017B7.MemberScope3
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public Set<SimpleFunctionDescriptor> mo382a(Name2 name, LookupLocation2 location) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(location, "location");
        return SetsJVM.m22028c(new ErrorFunctionDescriptor(ErrorUtils.f2803a.m3462h()));
    }

    @Override // p017B7.MemberScope3
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public Set<PropertyDescriptor2> mo384c(Name2 name, LookupLocation2 location) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(location, "location");
        return ErrorUtils.f2803a.m3464j();
    }

    /* JADX INFO: renamed from: j */
    public final String m3446j() {
        return this.f2792c;
    }

    public String toString() {
        return "ErrorScope{" + this.f2792c + CoreConstants.CURLY_RIGHT;
    }
}
