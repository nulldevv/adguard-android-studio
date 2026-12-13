package p098J7;

import java.util.Collection;
import java.util.List;
import p009A8.KotlinType2;

/* JADX INFO: renamed from: J7.a, reason: use source file name */
/* JADX INFO: compiled from: CallableDescriptor.java */
/* JADX INFO: loaded from: classes3.dex */
public interface CallableDescriptor extends DeclarationDescriptorNonRoot, DeclarationDescriptorWithVisibility, Substitutable<CallableDescriptor> {

    /* JADX INFO: renamed from: J7.a$a */
    /* JADX INFO: compiled from: CallableDescriptor.java */
    public interface a<V> {
    }

    /* JADX INFO: renamed from: E */
    boolean mo1435E();

    /* JADX INFO: renamed from: Z */
    ReceiverParameterDescriptor mo1439Z();

    @Override // p098J7.DeclarationDescriptor
    /* JADX INFO: renamed from: a */
    CallableDescriptor mo1426a();

    /* JADX INFO: renamed from: e */
    Collection<? extends CallableDescriptor> mo1441e();

    /* JADX INFO: renamed from: e0 */
    ReceiverParameterDescriptor mo1442e0();

    KotlinType2 getReturnType();

    List<TypeParameterDescriptor> getTypeParameters();

    /* JADX INFO: renamed from: i */
    List<ValueParameterDescriptor> mo1444i();

    /* JADX INFO: renamed from: j0 */
    List<ReceiverParameterDescriptor> mo1447j0();

    /* JADX INFO: renamed from: v */
    <V> V mo1402v(a<V> aVar);
}
