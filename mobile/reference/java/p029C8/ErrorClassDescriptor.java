package p029C8;

import java.util.List;
import p009A8.TypeSubstitution3;
import p009A8.TypeSubstitutor;
import p019B8.KotlinTypeRefiner;
import p098J7.ClassDescriptor;
import p098J7.ClassKind;
import p098J7.DescriptorVisibilities;
import p098J7.Modality;
import p098J7.ModuleDescriptor;
import p098J7.SourceElement;
import p108K7.Annotations3;
import p128M7.ClassConstructorDescriptorImpl;
import p128M7.ClassDescriptorImpl;
import p334f7.Collections4;
import p334f7.SetsJVM;
import p368i8.Name2;
import p489t8.MemberScope3;
import p553z8.LockBasedStorageManager;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: C8.a, reason: use source file name */
/* JADX INFO: compiled from: ErrorClassDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ErrorClassDescriptor extends ClassDescriptorImpl {
    /* JADX WARN: Illegal instructions before constructor call */
    public ErrorClassDescriptor(Name2 name) {
        Intrinsics3.m34267g(name, "name");
        ErrorUtils errorUtils = ErrorUtils.f890a;
        ModuleDescriptor moduleDescriptorM1478i = errorUtils.m1478i();
        Modality modality = Modality.OPEN;
        ClassKind classKind = ClassKind.CLASS;
        List listM28624m = Collections4.m28624m();
        SourceElement sourceElement = SourceElement.f5860a;
        super(moduleDescriptorM1478i, name, modality, classKind, listM28624m, sourceElement, false, LockBasedStorageManager.f42524e);
        ClassConstructorDescriptorImpl classConstructorDescriptorImplM8022k1 = ClassConstructorDescriptorImpl.m8022k1(this, Annotations3.f6132a.m7218b(), true, sourceElement);
        classConstructorDescriptorImplM8022k1.m8028n1(Collections4.m28624m(), DescriptorVisibilities.f5888d);
        Intrinsics3.m34266f(classConstructorDescriptorImplM8022k1, "apply(...)");
        ErrorScopeKind errorScopeKind = ErrorScopeKind.SCOPE_FOR_ERROR_CLASS;
        String string = classConstructorDescriptorImplM8022k1.getName().toString();
        Intrinsics3.m34266f(string, "toString(...)");
        MemberScope3 memberScope3M1469b = ErrorUtils.m1469b(errorScopeKind, string, "");
        ErrorTypeKind errorTypeKind = ErrorTypeKind.ERROR_CLASS;
        classConstructorDescriptorImplM8022k1.m8077d1(new ErrorType(errorUtils.m1474e(errorTypeKind, new String[0]), memberScope3M1469b, errorTypeKind, null, false, new String[0], 24, null));
        m8032H0(memberScope3M1469b, SetsJVM.m28320c(classConstructorDescriptorImplM8022k1), classConstructorDescriptorImplM8022k1);
    }

    @Override // p128M7.AbstractClassDescriptor, p128M7.ModuleAwareClassDescriptor
    /* JADX INFO: renamed from: G */
    public MemberScope3 mo1393G(TypeSubstitution3 typeSubstitution, KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics3.m34267g(typeSubstitution, "typeSubstitution");
        Intrinsics3.m34267g(kotlinTypeRefiner, "kotlinTypeRefiner");
        ErrorScopeKind errorScopeKind = ErrorScopeKind.SCOPE_FOR_ERROR_CLASS;
        String string = getName().toString();
        Intrinsics3.m34266f(string, "toString(...)");
        return ErrorUtils.m1469b(errorScopeKind, string, typeSubstitution.toString());
    }

    @Override // p128M7.AbstractClassDescriptor, p098J7.Substitutable
    /* JADX INFO: renamed from: G0 */
    public ClassDescriptor mo1395c(TypeSubstitutor substitutor) {
        Intrinsics3.m34267g(substitutor, "substitutor");
        return this;
    }

    @Override // p128M7.ClassDescriptorImpl
    public String toString() {
        String strM29900d = getName().m29900d();
        Intrinsics3.m34266f(strM29900d, "asString(...)");
        return strM29900d;
    }
}
