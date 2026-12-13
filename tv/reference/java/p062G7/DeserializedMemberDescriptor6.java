package p062G7;

import java.util.List;
import p071H7.StorageManager;
import p080I7.KotlinType2;
import p080I7.KotlinType3;
import p080I7.KotlinType4;
import p080I7.TypeSubstitution4;
import p080I7.TypeSubstitutor;
import p080I7.Variance;
import p160R6.ClassDescriptor;
import p160R6.ClassifierDescriptor;
import p160R6.DeclarationDescriptor;
import p160R6.DescriptorVisibility2;
import p160R6.SourceElement;
import p160R6.TypeAliasDescriptor;
import p160R6.TypeParameterDescriptor;
import p160R6.typeParameterUtils3;
import p169S6.Annotations3;
import p187U6.AbstractTypeAliasDescriptor;
import p367l7.C6544r;
import p387n7.NameResolver;
import p387n7.TypeTable;
import p387n7.VersionRequirement;
import p417q7.Name2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: G7.l, reason: use source file name */
/* JADX INFO: compiled from: DeserializedMemberDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class DeserializedMemberDescriptor6 extends AbstractTypeAliasDescriptor implements DeserializedMemberDescriptor3 {

    /* JADX INFO: renamed from: r */
    public final C6544r f1627r;

    /* JADX INFO: renamed from: s */
    public final NameResolver f1628s;

    /* JADX INFO: renamed from: t */
    public final TypeTable f1629t;

    /* JADX INFO: renamed from: u */
    public final VersionRequirement f1630u;

    /* JADX INFO: renamed from: v */
    public final DeserializedContainerSource2 f1631v;

    /* JADX INFO: renamed from: w */
    public KotlinType4 f1632w;

    /* JADX INFO: renamed from: x */
    public KotlinType4 f1633x;

    /* JADX INFO: renamed from: y */
    public List<? extends TypeParameterDescriptor> f1634y;

    /* JADX INFO: renamed from: z */
    public KotlinType4 f1635z;

    /* JADX WARN: Illegal instructions before constructor call */
    public DeserializedMemberDescriptor6(StorageManager storageManager, DeclarationDescriptor containingDeclaration, Annotations3 annotations, Name2 name, DescriptorVisibility2 visibility, C6544r proto, NameResolver nameResolver, TypeTable typeTable, VersionRequirement versionRequirementTable, DeserializedContainerSource2 deserializedContainerSource2) {
        Intrinsics.m19859f(storageManager, "storageManager");
        Intrinsics.m19859f(containingDeclaration, "containingDeclaration");
        Intrinsics.m19859f(annotations, "annotations");
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(visibility, "visibility");
        Intrinsics.m19859f(proto, "proto");
        Intrinsics.m19859f(nameResolver, "nameResolver");
        Intrinsics.m19859f(typeTable, "typeTable");
        Intrinsics.m19859f(versionRequirementTable, "versionRequirementTable");
        SourceElement NO_SOURCE = SourceElement.f5097a;
        Intrinsics.m19858e(NO_SOURCE, "NO_SOURCE");
        super(storageManager, containingDeclaration, annotations, name, NO_SOURCE, visibility);
        this.f1627r = proto;
        this.f1628s = nameResolver;
        this.f1629t = typeTable;
        this.f1630u = versionRequirementTable;
        this.f1631v = deserializedContainerSource2;
    }

    @Override // p187U6.AbstractTypeAliasDescriptor
    /* JADX INFO: renamed from: J0 */
    public List<TypeParameterDescriptor> mo1927J0() {
        List list = this.f1634y;
        if (list != null) {
            return list;
        }
        Intrinsics.m19876w("typeConstructorParameters");
        return null;
    }

    /* JADX INFO: renamed from: L0 */
    public C6544r m1928L0() {
        return this.f1627r;
    }

    /* JADX INFO: renamed from: M0 */
    public VersionRequirement m1929M0() {
        return this.f1630u;
    }

    /* JADX INFO: renamed from: N0 */
    public final void m1930N0(List<? extends TypeParameterDescriptor> declaredTypeParameters, KotlinType4 underlyingType, KotlinType4 expandedType) {
        Intrinsics.m19859f(declaredTypeParameters, "declaredTypeParameters");
        Intrinsics.m19859f(underlyingType, "underlyingType");
        Intrinsics.m19859f(expandedType, "expandedType");
        m6704K0(declaredTypeParameters);
        this.f1632w = underlyingType;
        this.f1633x = expandedType;
        this.f1634y = typeParameterUtils3.m5804d(this);
        this.f1635z = m6701G0();
    }

    @Override // p160R6.Substitutable
    /* JADX INFO: renamed from: O0, reason: merged with bridge method [inline-methods] */
    public TypeAliasDescriptor mo1933c(TypeSubstitutor substitutor) {
        Intrinsics.m19859f(substitutor, "substitutor");
        if (substitutor.m2773k()) {
            return this;
        }
        StorageManager storageManagerM6705e0 = m6705e0();
        DeclarationDescriptor declarationDescriptorMo1806b = mo1806b();
        Intrinsics.m19858e(declarationDescriptorMo1806b, "getContainingDeclaration(...)");
        Annotations3 annotations = getAnnotations();
        Intrinsics.m19858e(annotations, "<get-annotations>(...)");
        Name2 name = getName();
        Intrinsics.m19858e(name, "getName(...)");
        DeserializedMemberDescriptor6 deserializedMemberDescriptor6 = new DeserializedMemberDescriptor6(storageManagerM6705e0, declarationDescriptorMo1806b, annotations, name, getVisibility(), m1928L0(), mo1771X(), mo1770Q(), m1929M0(), mo1772Z());
        List<TypeParameterDescriptor> listMo1816t = mo1816t();
        KotlinType4 kotlinType4Mo1934d0 = mo1934d0();
        Variance variance = Variance.INVARIANT;
        KotlinType2 kotlinType2M2775n = substitutor.m2775n(kotlinType4Mo1934d0, variance);
        Intrinsics.m19858e(kotlinType2M2775n, "safeSubstitute(...)");
        KotlinType4 kotlinType4M2755a = TypeSubstitution4.m2755a(kotlinType2M2775n);
        KotlinType2 kotlinType2M2775n2 = substitutor.m2775n(mo1932T(), variance);
        Intrinsics.m19858e(kotlinType2M2775n2, "safeSubstitute(...)");
        deserializedMemberDescriptor6.m1930N0(listMo1816t, kotlinType4M2755a, TypeSubstitution4.m2755a(kotlinType2M2775n2));
        return deserializedMemberDescriptor6;
    }

    @Override // p062G7.DeserializedMemberDescriptor3
    /* JADX INFO: renamed from: Q */
    public TypeTable mo1770Q() {
        return this.f1629t;
    }

    @Override // p160R6.TypeAliasDescriptor
    /* JADX INFO: renamed from: T */
    public KotlinType4 mo1932T() {
        KotlinType4 kotlinType4 = this.f1633x;
        if (kotlinType4 != null) {
            return kotlinType4;
        }
        Intrinsics.m19876w("expandedType");
        return null;
    }

    @Override // p062G7.DeserializedMemberDescriptor3
    /* JADX INFO: renamed from: X */
    public NameResolver mo1771X() {
        return this.f1628s;
    }

    @Override // p062G7.DeserializedMemberDescriptor3
    /* JADX INFO: renamed from: Z */
    public DeserializedContainerSource2 mo1772Z() {
        return this.f1631v;
    }

    @Override // p160R6.TypeAliasDescriptor
    /* JADX INFO: renamed from: d0 */
    public KotlinType4 mo1934d0() {
        KotlinType4 kotlinType4 = this.f1632w;
        if (kotlinType4 != null) {
            return kotlinType4;
        }
        Intrinsics.m19876w("underlyingType");
        return null;
    }

    @Override // p160R6.TypeAliasDescriptor
    /* JADX INFO: renamed from: p */
    public ClassDescriptor mo1935p() {
        if (KotlinType3.m2544a(mo1932T())) {
            return null;
        }
        ClassifierDescriptor classifierDescriptorMo1839w = mo1932T().mo2485J0().mo1839w();
        if (classifierDescriptorMo1839w instanceof ClassDescriptor) {
            return (ClassDescriptor) classifierDescriptorMo1839w;
        }
        return null;
    }

    @Override // p160R6.ClassifierDescriptor
    /* JADX INFO: renamed from: r */
    public KotlinType4 mo1936r() {
        KotlinType4 kotlinType4 = this.f1635z;
        if (kotlinType4 != null) {
            return kotlinType4;
        }
        Intrinsics.m19876w("defaultTypeImpl");
        return null;
    }
}
