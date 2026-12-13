package p160R6;

import java.util.Collection;
import java.util.List;
import p080I7.KotlinType2;

/* JADX INFO: renamed from: R6.a, reason: use source file name */
/* JADX INFO: compiled from: CallableDescriptor.java */
/* JADX INFO: loaded from: classes3.dex */
public interface CallableDescriptor extends DeclarationDescriptorNonRoot, DeclarationDescriptorWithVisibility, Substitutable<CallableDescriptor> {

    /* JADX INFO: renamed from: R6.a$a */
    /* JADX INFO: compiled from: CallableDescriptor.java */
    public interface a<V> {
    }

    /* JADX INFO: renamed from: C */
    boolean mo3430C();

    /* JADX INFO: renamed from: W */
    <V> V mo3394W(a<V> aVar);

    @Override // p160R6.DeclarationDescriptor
    /* JADX INFO: renamed from: a */
    CallableDescriptor mo3423a();

    /* JADX INFO: renamed from: b0 */
    ReceiverParameterDescriptor mo3433b0();

    /* JADX INFO: renamed from: e */
    Collection<? extends CallableDescriptor> mo3434e();

    KotlinType2 getReturnType();

    List<TypeParameterDescriptor> getTypeParameters();

    /* JADX INFO: renamed from: h0 */
    ReceiverParameterDescriptor mo3436h0();

    /* JADX INFO: renamed from: i */
    List<ValueParameterDescriptor> mo3437i();

    /* JADX INFO: renamed from: m0 */
    List<ReceiverParameterDescriptor> mo3441m0();
}
