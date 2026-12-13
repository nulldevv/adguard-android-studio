package p543y8;

import p098J7.CallableMemberDescriptor;
import p098J7.DeclarationDescriptor;
import p098J7.DescriptorVisibility2;
import p098J7.Modality;
import p098J7.PropertyDescriptor2;
import p098J7.SourceElement;
import p108K7.Annotations3;
import p128M7.PropertyDescriptorImpl;
import p313d8.C7970n;
import p335f8.Flags2;
import p335f8.NameResolver;
import p335f8.TypeTable;
import p335f8.VersionRequirement;
import p368i8.Name2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: y8.j, reason: use source file name */
/* JADX INFO: compiled from: DeserializedMemberDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class DeserializedMemberDescriptor4 extends PropertyDescriptorImpl implements DeserializedMemberDescriptor {

    /* JADX INFO: renamed from: J */
    public final C7970n f42216J;

    /* JADX INFO: renamed from: K */
    public final NameResolver f42217K;

    /* JADX INFO: renamed from: L */
    public final TypeTable f42218L;

    /* JADX INFO: renamed from: M */
    public final VersionRequirement f42219M;

    /* JADX INFO: renamed from: N */
    public final DeserializedContainerSource2 f42220N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeserializedMemberDescriptor4(DeclarationDescriptor containingDeclaration, PropertyDescriptor2 propertyDescriptor2, Annotations3 annotations, Modality modality, DescriptorVisibility2 visibility, boolean z9, Name2 name, CallableMemberDescriptor.a kind, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, C7970n proto, NameResolver nameResolver, TypeTable typeTable, VersionRequirement versionRequirementTable, DeserializedContainerSource2 deserializedContainerSource2) {
        super(containingDeclaration, propertyDescriptor2, annotations, modality, visibility, z9, name, kind, SourceElement.f5860a, z10, z11, z14, false, z12, z13);
        Intrinsics3.m34267g(containingDeclaration, "containingDeclaration");
        Intrinsics3.m34267g(annotations, "annotations");
        Intrinsics3.m34267g(modality, "modality");
        Intrinsics3.m34267g(visibility, "visibility");
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(kind, "kind");
        Intrinsics3.m34267g(proto, "proto");
        Intrinsics3.m34267g(nameResolver, "nameResolver");
        Intrinsics3.m34267g(typeTable, "typeTable");
        Intrinsics3.m34267g(versionRequirementTable, "versionRequirementTable");
        this.f42216J = proto;
        this.f42217K = nameResolver;
        this.f42218L = typeTable;
        this.f42219M = versionRequirementTable;
        this.f42220N = deserializedContainerSource2;
    }

    @Override // p128M7.PropertyDescriptorImpl
    /* JADX INFO: renamed from: M0 */
    public PropertyDescriptorImpl mo7912M0(DeclarationDescriptor newOwner, Modality newModality, DescriptorVisibility2 newVisibility, PropertyDescriptor2 propertyDescriptor2, CallableMemberDescriptor.a kind, Name2 newName, SourceElement source) {
        Intrinsics3.m34267g(newOwner, "newOwner");
        Intrinsics3.m34267g(newModality, "newModality");
        Intrinsics3.m34267g(newVisibility, "newVisibility");
        Intrinsics3.m34267g(kind, "kind");
        Intrinsics3.m34267g(newName, "newName");
        Intrinsics3.m34267g(source, "source");
        return new DeserializedMemberDescriptor4(newOwner, propertyDescriptor2, getAnnotations(), newModality, newVisibility, mo1440c0(), newName, kind, mo1449k0(), isConst(), isExternal(), mo1437L(), mo1436J(), mo40451C(), mo40453V(), mo40452P(), m40578d1(), mo40454X());
    }

    @Override // p543y8.DeserializedMemberDescriptor3
    /* JADX INFO: renamed from: P */
    public TypeTable mo40452P() {
        return this.f42218L;
    }

    @Override // p543y8.DeserializedMemberDescriptor3
    /* JADX INFO: renamed from: V */
    public NameResolver mo40453V() {
        return this.f42217K;
    }

    @Override // p543y8.DeserializedMemberDescriptor3
    /* JADX INFO: renamed from: X */
    public DeserializedContainerSource2 mo40454X() {
        return this.f42220N;
    }

    @Override // p543y8.DeserializedMemberDescriptor3
    /* JADX INFO: renamed from: c1, reason: merged with bridge method [inline-methods] */
    public C7970n mo40451C() {
        return this.f42216J;
    }

    /* JADX INFO: renamed from: d1 */
    public VersionRequirement m40578d1() {
        return this.f42219M;
    }

    @Override // p128M7.PropertyDescriptorImpl, p098J7.MemberDescriptor
    public boolean isExternal() {
        Boolean boolMo28671d = Flags2.f31950E.mo28671d(mo40451C().m27058b0());
        Intrinsics3.m34266f(boolMo28671d, "get(...)");
        return boolMo28671d.booleanValue();
    }
}
