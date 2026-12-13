package p160R6;

import java.util.Collection;
import java.util.List;
import p017B7.MemberScope3;
import p080I7.KotlinType4;
import p080I7.TypeSubstitution3;

/* JADX INFO: renamed from: R6.e, reason: use source file name */
/* JADX INFO: compiled from: ClassDescriptor.java */
/* JADX INFO: loaded from: classes3.dex */
public interface ClassDescriptor extends ClassOrPackageFragmentDescriptor, ClassifierDescriptorWithTypeParameters {
    /* JADX INFO: renamed from: B0 */
    MemberScope3 mo5796B0();

    /* JADX INFO: renamed from: D */
    MemberScope3 mo5797D(TypeSubstitution3 typeSubstitution3);

    /* JADX INFO: renamed from: D0 */
    List<ReceiverParameterDescriptor> mo1787D0();

    /* JADX INFO: renamed from: E0 */
    boolean mo1788E0();

    /* JADX INFO: renamed from: F0 */
    ReceiverParameterDescriptor mo5798F0();

    /* JADX INFO: renamed from: G */
    boolean mo1789G();

    /* JADX INFO: renamed from: O */
    ClassConstructorDescriptor mo1792O();

    /* JADX INFO: renamed from: P */
    MemberScope3 mo1793P();

    /* JADX INFO: renamed from: R */
    ClassDescriptor mo1795R();

    @Override // p160R6.DeclarationDescriptor
    /* JADX INFO: renamed from: a */
    ClassDescriptor mo3423a();

    @Override // p160R6.DeclarationDescriptorNonRoot, p160R6.DeclarationDescriptor
    /* JADX INFO: renamed from: b */
    DeclarationDescriptor mo1806b();

    /* JADX INFO: renamed from: g */
    Collection<ClassConstructorDescriptor> mo1810g();

    DescriptorVisibility2 getVisibility();

    boolean isInline();

    /* JADX INFO: renamed from: j */
    ClassKind mo1812j();

    /* JADX INFO: renamed from: k */
    Modality mo1813k();

    /* JADX INFO: renamed from: l */
    Collection<ClassDescriptor> mo1814l();

    @Override // p160R6.ClassifierDescriptor
    /* JADX INFO: renamed from: r */
    KotlinType4 mo1936r();

    /* JADX INFO: renamed from: t */
    List<TypeParameterDescriptor> mo1816t();

    /* JADX INFO: renamed from: v */
    boolean mo1817v();

    /* JADX INFO: renamed from: w0 */
    MemberScope3 mo5799w0();

    /* JADX INFO: renamed from: x0 */
    ValueClassRepresentation<KotlinType4> mo1818x0();

    /* JADX INFO: renamed from: z */
    boolean mo1819z();
}
