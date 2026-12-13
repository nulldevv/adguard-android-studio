package p062G7;

import p160R6.CallableMemberDescriptor;
import p160R6.DeclarationDescriptor;
import p160R6.FunctionDescriptor;
import p160R6.SimpleFunctionDescriptor;
import p160R6.SourceElement;
import p169S6.Annotations3;
import p187U6.FunctionDescriptorImpl;
import p187U6.SimpleFunctionDescriptorImpl;
import p367l7.C6535i;
import p387n7.NameResolver;
import p387n7.TypeTable;
import p387n7.VersionRequirement;
import p417q7.Name2;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: G7.k, reason: use source file name */
/* JADX INFO: compiled from: DeserializedMemberDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class DeserializedMemberDescriptor5 extends SimpleFunctionDescriptorImpl implements DeserializedMemberDescriptor {

    /* JADX INFO: renamed from: L */
    public final C6535i f1622L;

    /* JADX INFO: renamed from: M */
    public final NameResolver f1623M;

    /* JADX INFO: renamed from: N */
    public final TypeTable f1624N;

    /* JADX INFO: renamed from: O */
    public final VersionRequirement f1625O;

    /* JADX INFO: renamed from: P */
    public final DeserializedContainerSource2 f1626P;

    public /* synthetic */ DeserializedMemberDescriptor5(DeclarationDescriptor declarationDescriptor, SimpleFunctionDescriptor simpleFunctionDescriptor, Annotations3 annotations3, Name2 name2, CallableMemberDescriptor.a aVar, C6535i c6535i, NameResolver nameResolver, TypeTable typeTable, VersionRequirement versionRequirement, DeserializedContainerSource2 deserializedContainerSource2, SourceElement sourceElement, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(declarationDescriptor, simpleFunctionDescriptor, annotations3, name2, aVar, c6535i, nameResolver, typeTable, versionRequirement, deserializedContainerSource2, (i9 & 1024) != 0 ? null : sourceElement);
    }

    @Override // p187U6.SimpleFunctionDescriptorImpl, p187U6.FunctionDescriptorImpl
    /* JADX INFO: renamed from: I0 */
    public FunctionDescriptorImpl mo1768I0(DeclarationDescriptor newOwner, FunctionDescriptor functionDescriptor, CallableMemberDescriptor.a kind, Name2 name2, Annotations3 annotations, SourceElement source) {
        Name2 name3;
        Intrinsics.m19859f(newOwner, "newOwner");
        Intrinsics.m19859f(kind, "kind");
        Intrinsics.m19859f(annotations, "annotations");
        Intrinsics.m19859f(source, "source");
        SimpleFunctionDescriptor simpleFunctionDescriptor = (SimpleFunctionDescriptor) functionDescriptor;
        if (name2 == null) {
            Name2 name = getName();
            Intrinsics.m19858e(name, "getName(...)");
            name3 = name;
        } else {
            name3 = name2;
        }
        DeserializedMemberDescriptor5 deserializedMemberDescriptor5 = new DeserializedMemberDescriptor5(newOwner, simpleFunctionDescriptor, annotations, name3, kind, mo1767A(), mo1771X(), mo1770Q(), m1926n1(), mo1772Z(), source);
        deserializedMemberDescriptor5.mo6762V0(mo6755N0());
        return deserializedMemberDescriptor5;
    }

    @Override // p062G7.DeserializedMemberDescriptor3
    /* JADX INFO: renamed from: Q */
    public TypeTable mo1770Q() {
        return this.f1624N;
    }

    @Override // p062G7.DeserializedMemberDescriptor3
    /* JADX INFO: renamed from: X */
    public NameResolver mo1771X() {
        return this.f1623M;
    }

    @Override // p062G7.DeserializedMemberDescriptor3
    /* JADX INFO: renamed from: Z */
    public DeserializedContainerSource2 mo1772Z() {
        return this.f1626P;
    }

    @Override // p062G7.DeserializedMemberDescriptor3
    /* JADX INFO: renamed from: m1, reason: merged with bridge method [inline-methods] */
    public C6535i mo1767A() {
        return this.f1622L;
    }

    /* JADX INFO: renamed from: n1 */
    public VersionRequirement m1926n1() {
        return this.f1625O;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeserializedMemberDescriptor5(DeclarationDescriptor containingDeclaration, SimpleFunctionDescriptor simpleFunctionDescriptor, Annotations3 annotations, Name2 name, CallableMemberDescriptor.a kind, C6535i proto, NameResolver nameResolver, TypeTable typeTable, VersionRequirement versionRequirementTable, DeserializedContainerSource2 deserializedContainerSource2, SourceElement sourceElement) {
        super(containingDeclaration, simpleFunctionDescriptor, annotations, name, kind, sourceElement == null ? SourceElement.f5097a : sourceElement);
        Intrinsics.m19859f(containingDeclaration, "containingDeclaration");
        Intrinsics.m19859f(annotations, "annotations");
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(kind, "kind");
        Intrinsics.m19859f(proto, "proto");
        Intrinsics.m19859f(nameResolver, "nameResolver");
        Intrinsics.m19859f(typeTable, "typeTable");
        Intrinsics.m19859f(versionRequirementTable, "versionRequirementTable");
        this.f1622L = proto;
        this.f1623M = nameResolver;
        this.f1624N = typeTable;
        this.f1625O = versionRequirementTable;
        this.f1626P = deserializedContainerSource2;
    }
}
