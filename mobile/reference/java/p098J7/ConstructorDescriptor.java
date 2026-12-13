package p098J7;

import java.util.List;
import p009A8.KotlinType2;
import p009A8.TypeSubstitutor;

/* JADX INFO: renamed from: J7.l, reason: use source file name */
/* JADX INFO: compiled from: ConstructorDescriptor.java */
/* JADX INFO: loaded from: classes3.dex */
public interface ConstructorDescriptor extends FunctionDescriptor {
    @Override // p098J7.FunctionDescriptor, p098J7.DeclarationDescriptorNonRoot, p098J7.DeclarationDescriptor
    /* JADX INFO: renamed from: b */
    ClassifierDescriptorWithTypeParameters mo1427b();

    @Override // p098J7.FunctionDescriptor, p098J7.Substitutable
    /* JADX INFO: renamed from: c */
    ConstructorDescriptor mo1395c(TypeSubstitutor typeSubstitutor);

    @Override // p098J7.CallableDescriptor
    KotlinType2 getReturnType();

    @Override // p098J7.CallableDescriptor
    List<TypeParameterDescriptor> getTypeParameters();

    /* JADX INFO: renamed from: y */
    boolean mo6938y();

    /* JADX INFO: renamed from: z */
    ClassDescriptor mo6939z();
}
