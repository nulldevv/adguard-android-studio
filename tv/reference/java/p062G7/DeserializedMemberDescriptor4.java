package p062G7;

import p160R6.CallableMemberDescriptor;
import p160R6.DeclarationDescriptor;
import p160R6.DescriptorVisibility2;
import p160R6.Modality;
import p160R6.PropertyDescriptor2;
import p160R6.SourceElement;
import p169S6.Annotations3;
import p187U6.PropertyDescriptorImpl;
import p367l7.C6540n;
import p387n7.Flags2;
import p387n7.NameResolver;
import p387n7.TypeTable;
import p387n7.VersionRequirement;
import p417q7.Name2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: G7.j, reason: use source file name */
/* JADX INFO: compiled from: DeserializedMemberDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class DeserializedMemberDescriptor4 extends PropertyDescriptorImpl implements DeserializedMemberDescriptor {

    /* JADX INFO: renamed from: J */
    public final C6540n f1617J;

    /* JADX INFO: renamed from: K */
    public final NameResolver f1618K;

    /* JADX INFO: renamed from: L */
    public final TypeTable f1619L;

    /* JADX INFO: renamed from: M */
    public final VersionRequirement f1620M;

    /* JADX INFO: renamed from: N */
    public final DeserializedContainerSource2 f1621N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeserializedMemberDescriptor4(DeclarationDescriptor containingDeclaration, PropertyDescriptor2 propertyDescriptor2, Annotations3 annotations, Modality modality, DescriptorVisibility2 visibility, boolean z9, Name2 name, CallableMemberDescriptor.a kind, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, C6540n proto, NameResolver nameResolver, TypeTable typeTable, VersionRequirement versionRequirementTable, DeserializedContainerSource2 deserializedContainerSource2) {
        super(containingDeclaration, propertyDescriptor2, annotations, modality, visibility, z9, name, kind, SourceElement.f5097a, z10, z11, z14, false, z12, z13);
        Intrinsics.m19859f(containingDeclaration, "containingDeclaration");
        Intrinsics.m19859f(annotations, "annotations");
        Intrinsics.m19859f(modality, "modality");
        Intrinsics.m19859f(visibility, "visibility");
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(kind, "kind");
        Intrinsics.m19859f(proto, "proto");
        Intrinsics.m19859f(nameResolver, "nameResolver");
        Intrinsics.m19859f(typeTable, "typeTable");
        Intrinsics.m19859f(versionRequirementTable, "versionRequirementTable");
        this.f1617J = proto;
        this.f1618K = nameResolver;
        this.f1619L = typeTable;
        this.f1620M = versionRequirementTable;
        this.f1621N = deserializedContainerSource2;
    }

    @Override // p187U6.PropertyDescriptorImpl
    /* JADX INFO: renamed from: M0 */
    public PropertyDescriptorImpl mo1922M0(DeclarationDescriptor newOwner, Modality newModality, DescriptorVisibility2 newVisibility, PropertyDescriptor2 propertyDescriptor2, CallableMemberDescriptor.a kind, Name2 newName, SourceElement source) {
        Intrinsics.m19859f(newOwner, "newOwner");
        Intrinsics.m19859f(newModality, "newModality");
        Intrinsics.m19859f(newVisibility, "newVisibility");
        Intrinsics.m19859f(kind, "kind");
        Intrinsics.m19859f(newName, "newName");
        Intrinsics.m19859f(source, "source");
        return new DeserializedMemberDescriptor4(newOwner, propertyDescriptor2, getAnnotations(), newModality, newVisibility, mo3435f0(), newName, kind, mo3442o0(), isConst(), isExternal(), mo3431L(), mo1790I(), mo1767A(), mo1771X(), mo1770Q(), m1924d1(), mo1772Z());
    }

    @Override // p062G7.DeserializedMemberDescriptor3
    /* JADX INFO: renamed from: Q */
    public TypeTable mo1770Q() {
        return this.f1619L;
    }

    @Override // p062G7.DeserializedMemberDescriptor3
    /* JADX INFO: renamed from: X */
    public NameResolver mo1771X() {
        return this.f1618K;
    }

    @Override // p062G7.DeserializedMemberDescriptor3
    /* JADX INFO: renamed from: Z */
    public DeserializedContainerSource2 mo1772Z() {
        return this.f1621N;
    }

    @Override // p062G7.DeserializedMemberDescriptor3
    /* JADX INFO: renamed from: c1, reason: merged with bridge method [inline-methods] */
    public C6540n mo1767A() {
        return this.f1617J;
    }

    /* JADX INFO: renamed from: d1 */
    public VersionRequirement m1924d1() {
        return this.f1620M;
    }

    @Override // p187U6.PropertyDescriptorImpl, p160R6.MemberDescriptor
    public boolean isExternal() {
        Boolean boolMo22372d = Flags2.f18840E.mo22372d(mo1767A().m20671b0());
        Intrinsics.m19858e(boolMo22372d, "get(...)");
        return boolMo22372d.booleanValue();
    }
}
