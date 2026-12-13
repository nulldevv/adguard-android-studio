package p160R6;

import java.util.List;
import p080I7.KotlinType2;
import p080I7.TypeSubstitutor;

/* JADX INFO: renamed from: R6.l, reason: use source file name */
/* JADX INFO: compiled from: ConstructorDescriptor.java */
/* JADX INFO: loaded from: classes3.dex */
public interface ConstructorDescriptor extends FunctionDescriptor {
    @Override // p160R6.FunctionDescriptor, p160R6.DeclarationDescriptorNonRoot, p160R6.DeclarationDescriptor
    /* JADX INFO: renamed from: b */
    ClassifierDescriptorWithTypeParameters mo1806b();

    @Override // p160R6.FunctionDescriptor, p160R6.Substitutable
    /* JADX INFO: renamed from: c */
    ConstructorDescriptor mo1933c(TypeSubstitutor typeSubstitutor);

    @Override // p160R6.CallableDescriptor
    KotlinType2 getReturnType();

    @Override // p160R6.CallableDescriptor
    List<TypeParameterDescriptor> getTypeParameters();

    /* JADX INFO: renamed from: x */
    boolean mo5817x();

    /* JADX INFO: renamed from: y */
    ClassDescriptor mo5818y();
}
