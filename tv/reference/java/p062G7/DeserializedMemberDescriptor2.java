package p062G7;

import p160R6.CallableMemberDescriptor;
import p160R6.ClassDescriptor;
import p160R6.ConstructorDescriptor;
import p160R6.DeclarationDescriptor;
import p160R6.FunctionDescriptor;
import p160R6.SourceElement;
import p169S6.Annotations3;
import p187U6.ClassConstructorDescriptorImpl;
import p367l7.C6530d;
import p387n7.NameResolver;
import p387n7.TypeTable;
import p387n7.VersionRequirement;
import p417q7.Name2;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: G7.c, reason: use source file name */
/* JADX INFO: compiled from: DeserializedMemberDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class DeserializedMemberDescriptor2 extends ClassConstructorDescriptorImpl implements DeserializedMemberDescriptor {

    /* JADX INFO: renamed from: M */
    public final C6530d f1509M;

    /* JADX INFO: renamed from: N */
    public final NameResolver f1510N;

    /* JADX INFO: renamed from: O */
    public final TypeTable f1511O;

    /* JADX INFO: renamed from: P */
    public final VersionRequirement f1512P;

    /* JADX INFO: renamed from: Q */
    public final DeserializedContainerSource2 f1513Q;

    public /* synthetic */ DeserializedMemberDescriptor2(ClassDescriptor classDescriptor, ConstructorDescriptor constructorDescriptor, Annotations3 annotations3, boolean z9, CallableMemberDescriptor.a aVar, C6530d c6530d, NameResolver nameResolver, TypeTable typeTable, VersionRequirement versionRequirement, DeserializedContainerSource2 deserializedContainerSource2, SourceElement sourceElement, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(classDescriptor, constructorDescriptor, annotations3, z9, aVar, c6530d, nameResolver, typeTable, versionRequirement, deserializedContainerSource2, (i9 & 1024) != 0 ? null : sourceElement);
    }

    @Override // p187U6.FunctionDescriptorImpl, p160R6.FunctionDescriptor
    /* JADX INFO: renamed from: M */
    public boolean mo1769M() {
        return false;
    }

    @Override // p062G7.DeserializedMemberDescriptor3
    /* JADX INFO: renamed from: Q */
    public TypeTable mo1770Q() {
        return this.f1511O;
    }

    @Override // p062G7.DeserializedMemberDescriptor3
    /* JADX INFO: renamed from: X */
    public NameResolver mo1771X() {
        return this.f1510N;
    }

    @Override // p062G7.DeserializedMemberDescriptor3
    /* JADX INFO: renamed from: Z */
    public DeserializedContainerSource2 mo1772Z() {
        return this.f1513Q;
    }

    @Override // p187U6.FunctionDescriptorImpl, p160R6.MemberDescriptor
    public boolean isExternal() {
        return false;
    }

    @Override // p187U6.FunctionDescriptorImpl, p160R6.FunctionDescriptor
    public boolean isInline() {
        return false;
    }

    @Override // p187U6.FunctionDescriptorImpl, p160R6.FunctionDescriptor
    public boolean isSuspend() {
        return false;
    }

    @Override // p187U6.ClassConstructorDescriptorImpl
    /* JADX INFO: renamed from: p1, reason: merged with bridge method [inline-methods] */
    public DeserializedMemberDescriptor2 mo1768I0(DeclarationDescriptor newOwner, FunctionDescriptor functionDescriptor, CallableMemberDescriptor.a kind, Name2 name2, Annotations3 annotations, SourceElement source) {
        Intrinsics.m19859f(newOwner, "newOwner");
        Intrinsics.m19859f(kind, "kind");
        Intrinsics.m19859f(annotations, "annotations");
        Intrinsics.m19859f(source, "source");
        DeserializedMemberDescriptor2 deserializedMemberDescriptor2 = new DeserializedMemberDescriptor2((ClassDescriptor) newOwner, (ConstructorDescriptor) functionDescriptor, annotations, this.f5731L, kind, mo1767A(), mo1771X(), mo1770Q(), m1776r1(), mo1772Z(), source);
        deserializedMemberDescriptor2.mo6762V0(mo6755N0());
        return deserializedMemberDescriptor2;
    }

    @Override // p062G7.DeserializedMemberDescriptor3
    /* JADX INFO: renamed from: q1, reason: merged with bridge method [inline-methods] */
    public C6530d mo1767A() {
        return this.f1509M;
    }

    /* JADX INFO: renamed from: r1 */
    public VersionRequirement m1776r1() {
        return this.f1512P;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeserializedMemberDescriptor2(ClassDescriptor containingDeclaration, ConstructorDescriptor constructorDescriptor, Annotations3 annotations, boolean z9, CallableMemberDescriptor.a kind, C6530d proto, NameResolver nameResolver, TypeTable typeTable, VersionRequirement versionRequirementTable, DeserializedContainerSource2 deserializedContainerSource2, SourceElement sourceElement) {
        super(containingDeclaration, constructorDescriptor, annotations, z9, kind, sourceElement == null ? SourceElement.f5097a : sourceElement);
        Intrinsics.m19859f(containingDeclaration, "containingDeclaration");
        Intrinsics.m19859f(annotations, "annotations");
        Intrinsics.m19859f(kind, "kind");
        Intrinsics.m19859f(proto, "proto");
        Intrinsics.m19859f(nameResolver, "nameResolver");
        Intrinsics.m19859f(typeTable, "typeTable");
        Intrinsics.m19859f(versionRequirementTable, "versionRequirementTable");
        this.f1509M = proto;
        this.f1510N = nameResolver;
        this.f1511O = typeTable;
        this.f1512P = versionRequirementTable;
        this.f1513Q = deserializedContainerSource2;
    }
}
