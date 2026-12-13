package p160R6;

import java.util.Collection;

/* JADX INFO: renamed from: R6.b, reason: use source file name */
/* JADX INFO: compiled from: CallableMemberDescriptor.java */
/* JADX INFO: loaded from: classes3.dex */
public interface CallableMemberDescriptor extends CallableDescriptor, MemberDescriptor {

    /* JADX INFO: renamed from: R6.b$a */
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

    @Override // p160R6.CallableDescriptor, p160R6.DeclarationDescriptor
    /* JADX INFO: renamed from: a */
    CallableMemberDescriptor mo3423a();

    @Override // p160R6.CallableDescriptor
    /* JADX INFO: renamed from: e */
    Collection<? extends CallableMemberDescriptor> mo3434e();

    /* JADX INFO: renamed from: j */
    a mo3439j();

    /* JADX INFO: renamed from: t0 */
    CallableMemberDescriptor mo3397t0(DeclarationDescriptor declarationDescriptor, Modality modality, DescriptorVisibility2 descriptorVisibility2, a aVar, boolean z9);

    /* JADX INFO: renamed from: v0 */
    void mo3398v0(Collection<? extends CallableMemberDescriptor> collection);
}
