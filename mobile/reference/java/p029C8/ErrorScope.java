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
import p334f7.Collections4;
import p334f7.Sets2;
import p334f7.SetsJVM;
import p368i8.Name2;
import p489t8.MemberScope2;
import p489t8.MemberScope3;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: C8.f, reason: use source file name */
/* JADX INFO: compiled from: ErrorScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public class ErrorScope implements MemberScope3 {

    /* JADX INFO: renamed from: b */
    public final ErrorScopeKind f878b;

    /* JADX INFO: renamed from: c */
    public final String f879c;

    public ErrorScope(ErrorScopeKind kind, String... formatParams) {
        Intrinsics3.m34267g(kind, "kind");
        Intrinsics3.m34267g(formatParams, "formatParams");
        this.f878b = kind;
        String debugMessage = kind.getDebugMessage();
        Object[] objArrCopyOf = Arrays.copyOf(formatParams, formatParams.length);
        String str = String.format(debugMessage, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        Intrinsics3.m34266f(str, "format(...)");
        this.f879c = str;
    }

    @Override // p489t8.MemberScope3
    /* JADX INFO: renamed from: b */
    public Set<Name2> mo1453b() {
        return Sets2.m28321d();
    }

    @Override // p489t8.MemberScope3
    /* JADX INFO: renamed from: d */
    public Set<Name2> mo1455d() {
        return Sets2.m28321d();
    }

    @Override // p489t8.ResolutionScope
    /* JADX INFO: renamed from: e */
    public ClassifierDescriptor mo1456e(Name2 name, LookupLocation2 location) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(location, "location");
        String str = String.format(ErrorEntity.ERROR_CLASS.getDebugText(), Arrays.copyOf(new Object[]{name}, 1));
        Intrinsics3.m34266f(str, "format(...)");
        Name2 name2M29899m = Name2.m29899m(str);
        Intrinsics3.m34266f(name2M29899m, "special(...)");
        return new ErrorClassDescriptor(name2M29899m);
    }

    @Override // p489t8.MemberScope3
    /* JADX INFO: renamed from: f */
    public Set<Name2> mo1457f() {
        return Sets2.m28321d();
    }

    @Override // p489t8.ResolutionScope
    /* JADX INFO: renamed from: g */
    public Collection<DeclarationDescriptor> mo1458g(MemberScope2 kindFilter, Function1<? super Name2, Boolean> nameFilter) {
        Intrinsics3.m34267g(kindFilter, "kindFilter");
        Intrinsics3.m34267g(nameFilter, "nameFilter");
        return Collections4.m28624m();
    }

    @Override // p489t8.MemberScope3
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public Set<SimpleFunctionDescriptor> mo1454c(Name2 name, LookupLocation2 location) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(location, "location");
        return SetsJVM.m28320c(new ErrorFunctionDescriptor(ErrorUtils.f890a.m1477h()));
    }

    @Override // p489t8.MemberScope3
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public Set<PropertyDescriptor2> mo1452a(Name2 name, LookupLocation2 location) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(location, "location");
        return ErrorUtils.f890a.m1479j();
    }

    /* JADX INFO: renamed from: j */
    public final String m1461j() {
        return this.f879c;
    }

    public String toString() {
        return "ErrorScope{" + this.f879c + CoreConstants.CURLY_RIGHT;
    }
}
