package p098J7;

import java.util.Collection;
import p009A8.KotlinType2;
import p368i8.Name2;

/* JADX INFO: renamed from: J7.k0, reason: use source file name */
/* JADX INFO: compiled from: ValueParameterDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface ValueParameterDescriptor extends ParameterDescriptor, VariableDescriptor {
    /* JADX INFO: renamed from: B0 */
    ValueParameterDescriptor mo6932B0(CallableDescriptor callableDescriptor, Name2 name2, int i10);

    /* JADX INFO: renamed from: U */
    boolean mo6933U();

    /* JADX INFO: renamed from: W */
    boolean mo6934W();

    @Override // p098J7.CallableDescriptor, p098J7.DeclarationDescriptor
    /* JADX INFO: renamed from: a */
    ValueParameterDescriptor mo1426a();

    @Override // p098J7.ValueDescriptor, p098J7.DeclarationDescriptorNonRoot, p098J7.DeclarationDescriptor
    /* JADX INFO: renamed from: b */
    CallableDescriptor mo1427b();

    /* JADX INFO: renamed from: d0 */
    KotlinType2 mo6935d0();

    @Override // p098J7.CallableDescriptor
    /* JADX INFO: renamed from: e */
    Collection<ValueParameterDescriptor> mo1441e();

    /* JADX INFO: renamed from: f */
    int mo6936f();

    /* JADX INFO: renamed from: m0 */
    boolean mo6937m0();
}
