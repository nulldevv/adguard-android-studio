package p543y8;

import p098J7.CallableMemberDescriptor;
import p098J7.DeclarationDescriptor;
import p098J7.FunctionDescriptor;
import p098J7.SimpleFunctionDescriptor;
import p098J7.SourceElement;
import p108K7.Annotations3;
import p128M7.FunctionDescriptorImpl;
import p128M7.SimpleFunctionDescriptorImpl;
import p313d8.C7965i;
import p335f8.NameResolver;
import p335f8.TypeTable;
import p335f8.VersionRequirement;
import p368i8.Name2;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: y8.k, reason: use source file name */
/* JADX INFO: compiled from: DeserializedMemberDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class DeserializedMemberDescriptor5 extends SimpleFunctionDescriptorImpl implements DeserializedMemberDescriptor {

    /* JADX INFO: renamed from: L */
    public final C7965i f42221L;

    /* JADX INFO: renamed from: M */
    public final NameResolver f42222M;

    /* JADX INFO: renamed from: N */
    public final TypeTable f42223N;

    /* JADX INFO: renamed from: O */
    public final VersionRequirement f42224O;

    /* JADX INFO: renamed from: P */
    public final DeserializedContainerSource2 f42225P;

    public /* synthetic */ DeserializedMemberDescriptor5(DeclarationDescriptor declarationDescriptor, SimpleFunctionDescriptor simpleFunctionDescriptor, Annotations3 annotations3, Name2 name2, CallableMemberDescriptor.a aVar, C7965i c7965i, NameResolver nameResolver, TypeTable typeTable, VersionRequirement versionRequirement, DeserializedContainerSource2 deserializedContainerSource2, SourceElement sourceElement, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(declarationDescriptor, simpleFunctionDescriptor, annotations3, name2, aVar, c7965i, nameResolver, typeTable, versionRequirement, deserializedContainerSource2, (i10 & 1024) != 0 ? null : sourceElement);
    }

    @Override // p128M7.SimpleFunctionDescriptorImpl, p128M7.FunctionDescriptorImpl
    /* JADX INFO: renamed from: I0 */
    public FunctionDescriptorImpl mo1398I0(DeclarationDescriptor newOwner, FunctionDescriptor functionDescriptor, CallableMemberDescriptor.a kind, Name2 name2, Annotations3 annotations, SourceElement source) {
        Name2 name3;
        Intrinsics3.m34267g(newOwner, "newOwner");
        Intrinsics3.m34267g(kind, "kind");
        Intrinsics3.m34267g(annotations, "annotations");
        Intrinsics3.m34267g(source, "source");
        SimpleFunctionDescriptor simpleFunctionDescriptor = (SimpleFunctionDescriptor) functionDescriptor;
        if (name2 == null) {
            Name2 name = getName();
            Intrinsics3.m34266f(name, "getName(...)");
            name3 = name;
        } else {
            name3 = name2;
        }
        DeserializedMemberDescriptor5 deserializedMemberDescriptor5 = new DeserializedMemberDescriptor5(newOwner, simpleFunctionDescriptor, annotations, name3, kind, mo40451C(), mo40453V(), mo40452P(), m40580n1(), mo40454X(), source);
        deserializedMemberDescriptor5.mo8070V0(mo8063N0());
        return deserializedMemberDescriptor5;
    }

    @Override // p543y8.DeserializedMemberDescriptor3
    /* JADX INFO: renamed from: P */
    public TypeTable mo40452P() {
        return this.f42223N;
    }

    @Override // p543y8.DeserializedMemberDescriptor3
    /* JADX INFO: renamed from: V */
    public NameResolver mo40453V() {
        return this.f42222M;
    }

    @Override // p543y8.DeserializedMemberDescriptor3
    /* JADX INFO: renamed from: X */
    public DeserializedContainerSource2 mo40454X() {
        return this.f42225P;
    }

    @Override // p543y8.DeserializedMemberDescriptor3
    /* JADX INFO: renamed from: m1, reason: merged with bridge method [inline-methods] */
    public C7965i mo40451C() {
        return this.f42221L;
    }

    /* JADX INFO: renamed from: n1 */
    public VersionRequirement m40580n1() {
        return this.f42224O;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeserializedMemberDescriptor5(DeclarationDescriptor containingDeclaration, SimpleFunctionDescriptor simpleFunctionDescriptor, Annotations3 annotations, Name2 name, CallableMemberDescriptor.a kind, C7965i proto, NameResolver nameResolver, TypeTable typeTable, VersionRequirement versionRequirementTable, DeserializedContainerSource2 deserializedContainerSource2, SourceElement sourceElement) {
        super(containingDeclaration, simpleFunctionDescriptor, annotations, name, kind, sourceElement == null ? SourceElement.f5860a : sourceElement);
        Intrinsics3.m34267g(containingDeclaration, "containingDeclaration");
        Intrinsics3.m34267g(annotations, "annotations");
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(kind, "kind");
        Intrinsics3.m34267g(proto, "proto");
        Intrinsics3.m34267g(nameResolver, "nameResolver");
        Intrinsics3.m34267g(typeTable, "typeTable");
        Intrinsics3.m34267g(versionRequirementTable, "versionRequirementTable");
        this.f42221L = proto;
        this.f42222M = nameResolver;
        this.f42223N = typeTable;
        this.f42224O = versionRequirementTable;
        this.f42225P = deserializedContainerSource2;
    }
}
