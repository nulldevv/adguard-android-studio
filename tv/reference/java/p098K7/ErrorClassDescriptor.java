package p098K7;

import java.util.List;
import p017B7.MemberScope3;
import p071H7.LockBasedStorageManager;
import p080I7.TypeSubstitution3;
import p080I7.TypeSubstitutor;
import p089J7.KotlinTypeRefiner;
import p160R6.ClassDescriptor;
import p160R6.ClassKind;
import p160R6.DescriptorVisibilities;
import p160R6.Modality;
import p160R6.ModuleDescriptor;
import p160R6.SourceElement;
import p169S6.Annotations3;
import p187U6.ClassConstructorDescriptorImpl;
import p187U6.ClassDescriptorImpl;
import p386n6.Collections5;
import p386n6.SetsJVM;
import p417q7.Name2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: K7.a, reason: use source file name */
/* JADX INFO: compiled from: ErrorClassDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ErrorClassDescriptor extends ClassDescriptorImpl {
    /* JADX WARN: Illegal instructions before constructor call */
    public ErrorClassDescriptor(Name2 name) {
        Intrinsics.m19859f(name, "name");
        ErrorUtils errorUtils = ErrorUtils.f2803a;
        ModuleDescriptor moduleDescriptorM3463i = errorUtils.m3463i();
        Modality modality = Modality.OPEN;
        ClassKind classKind = ClassKind.CLASS;
        List listM22325m = Collections5.m22325m();
        SourceElement sourceElement = SourceElement.f5097a;
        super(moduleDescriptorM3463i, name, modality, classKind, listM22325m, sourceElement, false, LockBasedStorageManager.f1949e);
        ClassConstructorDescriptorImpl classConstructorDescriptorImplM6717k1 = ClassConstructorDescriptorImpl.m6717k1(this, Annotations3.f5341b.m6144b(), true, sourceElement);
        classConstructorDescriptorImplM6717k1.m6722n1(Collections5.m22325m(), DescriptorVisibilities.f5125d);
        Intrinsics.m19858e(classConstructorDescriptorImplM6717k1, "apply(...)");
        ErrorScopeKind errorScopeKind = ErrorScopeKind.SCOPE_FOR_ERROR_CLASS;
        String string = classConstructorDescriptorImplM6717k1.getName().toString();
        Intrinsics.m19858e(string, "toString(...)");
        MemberScope3 memberScope3M3454b = ErrorUtils.m3454b(errorScopeKind, string, "");
        ErrorTypeKind errorTypeKind = ErrorTypeKind.ERROR_CLASS;
        classConstructorDescriptorImplM6717k1.m6769d1(new ErrorType(errorUtils.m3459e(errorTypeKind, new String[0]), memberScope3M3454b, errorTypeKind, null, false, new String[0], 24, null));
        m6726H0(memberScope3M3454b, SetsJVM.m22028c(classConstructorDescriptorImplM6717k1), classConstructorDescriptorImplM6717k1);
    }

    @Override // p187U6.AbstractClassDescriptor, p187U6.ModuleAwareClassDescriptor
    /* JADX INFO: renamed from: E */
    public MemberScope3 mo3391E(TypeSubstitution3 typeSubstitution, KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.m19859f(typeSubstitution, "typeSubstitution");
        Intrinsics.m19859f(kotlinTypeRefiner, "kotlinTypeRefiner");
        ErrorScopeKind errorScopeKind = ErrorScopeKind.SCOPE_FOR_ERROR_CLASS;
        String string = getName().toString();
        Intrinsics.m19858e(string, "toString(...)");
        return ErrorUtils.m3454b(errorScopeKind, string, typeSubstitution.toString());
    }

    @Override // p187U6.AbstractClassDescriptor, p160R6.Substitutable
    /* JADX INFO: renamed from: G0 */
    public ClassDescriptor mo1933c(TypeSubstitutor substitutor) {
        Intrinsics.m19859f(substitutor, "substitutor");
        return this;
    }

    @Override // p187U6.ClassDescriptorImpl
    public String toString() {
        String strM23597e = getName().m23597e();
        Intrinsics.m19858e(strM23597e, "asString(...)");
        return strM23597e;
    }
}
