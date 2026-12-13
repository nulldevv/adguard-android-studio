package p543y8;

import p098J7.CallableMemberDescriptor;
import p098J7.ClassDescriptor;
import p098J7.ConstructorDescriptor;
import p098J7.DeclarationDescriptor;
import p098J7.FunctionDescriptor;
import p098J7.SourceElement;
import p108K7.Annotations3;
import p128M7.ClassConstructorDescriptorImpl;
import p313d8.C7960d;
import p335f8.NameResolver;
import p335f8.TypeTable;
import p335f8.VersionRequirement;
import p368i8.Name2;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: y8.c, reason: use source file name */
/* JADX INFO: compiled from: DeserializedMemberDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class DeserializedMemberDescriptor2 extends ClassConstructorDescriptorImpl implements DeserializedMemberDescriptor {

    /* JADX INFO: renamed from: M */
    public final C7960d f42108M;

    /* JADX INFO: renamed from: N */
    public final NameResolver f42109N;

    /* JADX INFO: renamed from: O */
    public final TypeTable f42110O;

    /* JADX INFO: renamed from: P */
    public final VersionRequirement f42111P;

    /* JADX INFO: renamed from: Q */
    public final DeserializedContainerSource2 f42112Q;

    public /* synthetic */ DeserializedMemberDescriptor2(ClassDescriptor classDescriptor, ConstructorDescriptor constructorDescriptor, Annotations3 annotations3, boolean z9, CallableMemberDescriptor.a aVar, C7960d c7960d, NameResolver nameResolver, TypeTable typeTable, VersionRequirement versionRequirement, DeserializedContainerSource2 deserializedContainerSource2, SourceElement sourceElement, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(classDescriptor, constructorDescriptor, annotations3, z9, aVar, c7960d, nameResolver, typeTable, versionRequirement, deserializedContainerSource2, (i10 & 1024) != 0 ? null : sourceElement);
    }

    @Override // p128M7.FunctionDescriptorImpl, p098J7.FunctionDescriptor
    /* JADX INFO: renamed from: M */
    public boolean mo4447M() {
        return false;
    }

    @Override // p543y8.DeserializedMemberDescriptor3
    /* JADX INFO: renamed from: P */
    public TypeTable mo40452P() {
        return this.f42110O;
    }

    @Override // p543y8.DeserializedMemberDescriptor3
    /* JADX INFO: renamed from: V */
    public NameResolver mo40453V() {
        return this.f42109N;
    }

    @Override // p543y8.DeserializedMemberDescriptor3
    /* JADX INFO: renamed from: X */
    public DeserializedContainerSource2 mo40454X() {
        return this.f42112Q;
    }

    @Override // p128M7.FunctionDescriptorImpl, p098J7.MemberDescriptor
    public boolean isExternal() {
        return false;
    }

    @Override // p128M7.FunctionDescriptorImpl, p098J7.FunctionDescriptor
    public boolean isInline() {
        return false;
    }

    @Override // p128M7.FunctionDescriptorImpl, p098J7.FunctionDescriptor
    public boolean isSuspend() {
        return false;
    }

    @Override // p128M7.ClassConstructorDescriptorImpl
    /* JADX INFO: renamed from: p1, reason: merged with bridge method [inline-methods] */
    public DeserializedMemberDescriptor2 mo1398I0(DeclarationDescriptor newOwner, FunctionDescriptor functionDescriptor, CallableMemberDescriptor.a kind, Name2 name2, Annotations3 annotations, SourceElement source) {
        Intrinsics3.m34267g(newOwner, "newOwner");
        Intrinsics3.m34267g(kind, "kind");
        Intrinsics3.m34267g(annotations, "annotations");
        Intrinsics3.m34267g(source, "source");
        DeserializedMemberDescriptor2 deserializedMemberDescriptor2 = new DeserializedMemberDescriptor2((ClassDescriptor) newOwner, (ConstructorDescriptor) functionDescriptor, annotations, this.f6928L, kind, mo40451C(), mo40453V(), mo40452P(), m40457r1(), mo40454X(), source);
        deserializedMemberDescriptor2.mo8070V0(mo8063N0());
        return deserializedMemberDescriptor2;
    }

    @Override // p543y8.DeserializedMemberDescriptor3
    /* JADX INFO: renamed from: q1, reason: merged with bridge method [inline-methods] */
    public C7960d mo40451C() {
        return this.f42108M;
    }

    /* JADX INFO: renamed from: r1 */
    public VersionRequirement m40457r1() {
        return this.f42111P;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeserializedMemberDescriptor2(ClassDescriptor containingDeclaration, ConstructorDescriptor constructorDescriptor, Annotations3 annotations, boolean z9, CallableMemberDescriptor.a kind, C7960d proto, NameResolver nameResolver, TypeTable typeTable, VersionRequirement versionRequirementTable, DeserializedContainerSource2 deserializedContainerSource2, SourceElement sourceElement) {
        super(containingDeclaration, constructorDescriptor, annotations, z9, kind, sourceElement == null ? SourceElement.f5860a : sourceElement);
        Intrinsics3.m34267g(containingDeclaration, "containingDeclaration");
        Intrinsics3.m34267g(annotations, "annotations");
        Intrinsics3.m34267g(kind, "kind");
        Intrinsics3.m34267g(proto, "proto");
        Intrinsics3.m34267g(nameResolver, "nameResolver");
        Intrinsics3.m34267g(typeTable, "typeTable");
        Intrinsics3.m34267g(versionRequirementTable, "versionRequirementTable");
        this.f42108M = proto;
        this.f42109N = nameResolver;
        this.f42110O = typeTable;
        this.f42111P = versionRequirementTable;
        this.f42112Q = deserializedContainerSource2;
    }
}
