package p098J7;

import java.util.Collection;
import java.util.List;
import p009A8.KotlinType4;
import p009A8.TypeSubstitution3;
import p489t8.MemberScope3;

/* JADX INFO: renamed from: J7.e, reason: use source file name */
/* JADX INFO: compiled from: ClassDescriptor.java */
/* JADX INFO: loaded from: classes3.dex */
public interface ClassDescriptor extends ClassOrPackageFragmentDescriptor, ClassifierDescriptorWithTypeParameters {
    /* JADX INFO: renamed from: B */
    boolean mo4420B();

    /* JADX INFO: renamed from: D0 */
    List<ReceiverParameterDescriptor> mo6913D0();

    /* JADX INFO: renamed from: E0 */
    boolean mo4421E0();

    /* JADX INFO: renamed from: F0 */
    ReceiverParameterDescriptor mo6914F0();

    /* JADX INFO: renamed from: I */
    boolean mo4422I();

    /* JADX INFO: renamed from: N */
    ClassConstructorDescriptor mo4424N();

    /* JADX INFO: renamed from: O */
    MemberScope3 mo4426O();

    /* JADX INFO: renamed from: Q */
    ClassDescriptor mo4429Q();

    @Override // p098J7.DeclarationDescriptor
    /* JADX INFO: renamed from: a */
    ClassDescriptor mo1426a();

    @Override // p098J7.DeclarationDescriptorNonRoot, p098J7.DeclarationDescriptor
    /* JADX INFO: renamed from: b */
    DeclarationDescriptor mo1427b();

    /* JADX INFO: renamed from: g */
    Collection<ClassConstructorDescriptor> mo4436g();

    DescriptorVisibility2 getVisibility();

    boolean isInline();

    /* JADX INFO: renamed from: j */
    ClassKind mo4438j();

    /* JADX INFO: renamed from: k */
    Modality mo1448k();

    /* JADX INFO: renamed from: m */
    Collection<ClassDescriptor> mo4439m();

    @Override // p098J7.ClassifierDescriptor
    /* JADX INFO: renamed from: r */
    KotlinType4 mo6912r();

    /* JADX INFO: renamed from: s0 */
    MemberScope3 mo6915s0();

    /* JADX INFO: renamed from: t */
    List<TypeParameterDescriptor> mo4440t();

    /* JADX INFO: renamed from: t0 */
    ValueClassRepresentation<KotlinType4> mo4441t0();

    /* JADX INFO: renamed from: w */
    boolean mo4443w();

    /* JADX INFO: renamed from: x */
    MemberScope3 mo6916x(TypeSubstitution3 typeSubstitution3);

    /* JADX INFO: renamed from: x0 */
    MemberScope3 mo6917x0();
}
