package p160R6;

import java.util.Collection;
import p080I7.KotlinType2;
import p417q7.Name2;

/* JADX INFO: renamed from: R6.k0, reason: use source file name */
/* JADX INFO: compiled from: ValueParameterDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface ValueParameterDescriptor extends ParameterDescriptor, VariableDescriptor {
    /* JADX INFO: renamed from: V */
    boolean mo5811V();

    /* JADX INFO: renamed from: Y */
    boolean mo5812Y();

    @Override // p160R6.CallableDescriptor, p160R6.DeclarationDescriptor
    /* JADX INFO: renamed from: a */
    ValueParameterDescriptor mo3423a();

    @Override // p160R6.ValueDescriptor, p160R6.DeclarationDescriptorNonRoot, p160R6.DeclarationDescriptor
    /* JADX INFO: renamed from: b */
    CallableDescriptor mo1806b();

    /* JADX INFO: renamed from: c0 */
    ValueParameterDescriptor mo5813c0(CallableDescriptor callableDescriptor, Name2 name2, int i9);

    @Override // p160R6.CallableDescriptor
    /* JADX INFO: renamed from: e */
    Collection<ValueParameterDescriptor> mo3434e();

    /* JADX INFO: renamed from: f */
    int mo5814f();

    /* JADX INFO: renamed from: g0 */
    KotlinType2 mo5815g0();

    /* JADX INFO: renamed from: q0 */
    boolean mo5816q0();
}
