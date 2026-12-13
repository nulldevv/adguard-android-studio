package p098J7;

import java.util.Collection;

/* JADX INFO: renamed from: J7.b, reason: use source file name */
/* JADX INFO: compiled from: CallableMemberDescriptor.java */
/* JADX INFO: loaded from: classes3.dex */
public interface CallableMemberDescriptor extends CallableDescriptor, MemberDescriptor {

    /* JADX INFO: renamed from: J7.b$a */
    /* JADX INFO: compiled from: CallableMemberDescriptor.java */
    public enum a {
        DECLARATION,
        FAKE_OVERRIDE,
        DELEGATION,
        SYNTHESIZED;

        public boolean isReal() {
            return this != FAKE_OVERRIDE;
        }
    }

    /* JADX INFO: renamed from: C0 */
    CallableMemberDescriptor mo1396C0(DeclarationDescriptor declarationDescriptor, Modality modality, DescriptorVisibility2 descriptorVisibility2, a aVar, boolean z9);

    @Override // p098J7.CallableDescriptor, p098J7.DeclarationDescriptor
    /* JADX INFO: renamed from: a */
    CallableMemberDescriptor mo1426a();

    @Override // p098J7.CallableDescriptor
    /* JADX INFO: renamed from: e */
    Collection<? extends CallableMemberDescriptor> mo1441e();

    /* JADX INFO: renamed from: j */
    a mo1446j();

    /* JADX INFO: renamed from: r0 */
    void mo1400r0(Collection<? extends CallableMemberDescriptor> collection);
}
