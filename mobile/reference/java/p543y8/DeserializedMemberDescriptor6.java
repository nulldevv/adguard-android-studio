package p543y8;

import java.util.List;
import p009A8.KotlinType2;
import p009A8.KotlinType3;
import p009A8.KotlinType4;
import p009A8.TypeSubstitution4;
import p009A8.TypeSubstitutor;
import p009A8.Variance;
import p098J7.ClassDescriptor;
import p098J7.ClassifierDescriptor;
import p098J7.DeclarationDescriptor;
import p098J7.DescriptorVisibility2;
import p098J7.SourceElement;
import p098J7.TypeAliasDescriptor;
import p098J7.TypeParameterDescriptor;
import p098J7.typeParameterUtils3;
import p108K7.Annotations3;
import p128M7.AbstractTypeAliasDescriptor;
import p313d8.C7974r;
import p335f8.NameResolver;
import p335f8.TypeTable;
import p335f8.VersionRequirement;
import p368i8.Name2;
import p553z8.StorageManager;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: y8.l, reason: use source file name */
/* JADX INFO: compiled from: DeserializedMemberDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class DeserializedMemberDescriptor6 extends AbstractTypeAliasDescriptor implements DeserializedMemberDescriptor3 {

    /* JADX INFO: renamed from: r */
    public final C7974r f42226r;

    /* JADX INFO: renamed from: s */
    public final NameResolver f42227s;

    /* JADX INFO: renamed from: t */
    public final TypeTable f42228t;

    /* JADX INFO: renamed from: u */
    public final VersionRequirement f42229u;

    /* JADX INFO: renamed from: v */
    public final DeserializedContainerSource2 f42230v;

    /* JADX INFO: renamed from: w */
    public KotlinType4 f42231w;

    /* JADX INFO: renamed from: x */
    public KotlinType4 f42232x;

    /* JADX INFO: renamed from: y */
    public List<? extends TypeParameterDescriptor> f42233y;

    /* JADX INFO: renamed from: z */
    public KotlinType4 f42234z;

    /* JADX WARN: Illegal instructions before constructor call */
    public DeserializedMemberDescriptor6(StorageManager storageManager, DeclarationDescriptor containingDeclaration, Annotations3 annotations, Name2 name, DescriptorVisibility2 visibility, C7974r proto, NameResolver nameResolver, TypeTable typeTable, VersionRequirement versionRequirementTable, DeserializedContainerSource2 deserializedContainerSource2) {
        Intrinsics3.m34267g(storageManager, "storageManager");
        Intrinsics3.m34267g(containingDeclaration, "containingDeclaration");
        Intrinsics3.m34267g(annotations, "annotations");
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(visibility, "visibility");
        Intrinsics3.m34267g(proto, "proto");
        Intrinsics3.m34267g(nameResolver, "nameResolver");
        Intrinsics3.m34267g(typeTable, "typeTable");
        Intrinsics3.m34267g(versionRequirementTable, "versionRequirementTable");
        SourceElement NO_SOURCE = SourceElement.f5860a;
        Intrinsics3.m34266f(NO_SOURCE, "NO_SOURCE");
        super(storageManager, containingDeclaration, annotations, name, NO_SOURCE, visibility);
        this.f42226r = proto;
        this.f42227s = nameResolver;
        this.f42228t = typeTable;
        this.f42229u = versionRequirementTable;
        this.f42230v = deserializedContainerSource2;
    }

    @Override // p128M7.AbstractTypeAliasDescriptor
    /* JADX INFO: renamed from: J0 */
    public List<TypeParameterDescriptor> mo8008J0() {
        List list = this.f42233y;
        if (list != null) {
            return list;
        }
        Intrinsics3.m34284x("typeConstructorParameters");
        return null;
    }

    /* JADX INFO: renamed from: L0 */
    public C7974r m40581L0() {
        return this.f42226r;
    }

    /* JADX INFO: renamed from: M0 */
    public VersionRequirement m40582M0() {
        return this.f42229u;
    }

    /* JADX INFO: renamed from: N0 */
    public final void m40583N0(List<? extends TypeParameterDescriptor> declaredTypeParameters, KotlinType4 underlyingType, KotlinType4 expandedType) {
        Intrinsics3.m34267g(declaredTypeParameters, "declaredTypeParameters");
        Intrinsics3.m34267g(underlyingType, "underlyingType");
        Intrinsics3.m34267g(expandedType, "expandedType");
        m8009K0(declaredTypeParameters);
        this.f42231w = underlyingType;
        this.f42232x = expandedType;
        this.f42233y = typeParameterUtils3.m6925d(this);
        this.f42234z = m8005G0();
    }

    @Override // p098J7.Substitutable
    /* JADX INFO: renamed from: O0, reason: merged with bridge method [inline-methods] */
    public TypeAliasDescriptor mo1395c(TypeSubstitutor substitutor) {
        Intrinsics3.m34267g(substitutor, "substitutor");
        if (substitutor.m546k()) {
            return this;
        }
        StorageManager storageManagerM8010b0 = m8010b0();
        DeclarationDescriptor declarationDescriptorMo1427b = mo1427b();
        Intrinsics3.m34266f(declarationDescriptorMo1427b, "getContainingDeclaration(...)");
        Annotations3 annotations = getAnnotations();
        Intrinsics3.m34266f(annotations, "<get-annotations>(...)");
        Name2 name = getName();
        Intrinsics3.m34266f(name, "getName(...)");
        DeserializedMemberDescriptor6 deserializedMemberDescriptor6 = new DeserializedMemberDescriptor6(storageManagerM8010b0, declarationDescriptorMo1427b, annotations, name, getVisibility(), m40581L0(), mo40453V(), mo40452P(), m40582M0(), mo40454X());
        List<TypeParameterDescriptor> listMo4440t = mo4440t();
        KotlinType4 kotlinType4Mo6920a0 = mo6920a0();
        Variance variance = Variance.INVARIANT;
        KotlinType2 kotlinType2M548n = substitutor.m548n(kotlinType4Mo6920a0, variance);
        Intrinsics3.m34266f(kotlinType2M548n, "safeSubstitute(...)");
        KotlinType4 kotlinType4M528a = TypeSubstitution4.m528a(kotlinType2M548n);
        KotlinType2 kotlinType2M548n2 = substitutor.m548n(mo6919S(), variance);
        Intrinsics3.m34266f(kotlinType2M548n2, "safeSubstitute(...)");
        deserializedMemberDescriptor6.m40583N0(listMo4440t, kotlinType4M528a, TypeSubstitution4.m528a(kotlinType2M548n2));
        return deserializedMemberDescriptor6;
    }

    @Override // p543y8.DeserializedMemberDescriptor3
    /* JADX INFO: renamed from: P */
    public TypeTable mo40452P() {
        return this.f42228t;
    }

    @Override // p098J7.TypeAliasDescriptor
    /* JADX INFO: renamed from: S */
    public KotlinType4 mo6919S() {
        KotlinType4 kotlinType4 = this.f42232x;
        if (kotlinType4 != null) {
            return kotlinType4;
        }
        Intrinsics3.m34284x("expandedType");
        return null;
    }

    @Override // p543y8.DeserializedMemberDescriptor3
    /* JADX INFO: renamed from: V */
    public NameResolver mo40453V() {
        return this.f42227s;
    }

    @Override // p543y8.DeserializedMemberDescriptor3
    /* JADX INFO: renamed from: X */
    public DeserializedContainerSource2 mo40454X() {
        return this.f42230v;
    }

    @Override // p098J7.TypeAliasDescriptor
    /* JADX INFO: renamed from: a0 */
    public KotlinType4 mo6920a0() {
        KotlinType4 kotlinType4 = this.f42231w;
        if (kotlinType4 != null) {
            return kotlinType4;
        }
        Intrinsics3.m34284x("underlyingType");
        return null;
    }

    @Override // p098J7.TypeAliasDescriptor
    /* JADX INFO: renamed from: q */
    public ClassDescriptor mo6921q() {
        if (KotlinType3.m314a(mo6919S())) {
            return null;
        }
        ClassifierDescriptor classifierDescriptorMo290r = mo6919S().mo253J0().mo290r();
        if (classifierDescriptorMo290r instanceof ClassDescriptor) {
            return (ClassDescriptor) classifierDescriptorMo290r;
        }
        return null;
    }

    @Override // p098J7.ClassifierDescriptor
    /* JADX INFO: renamed from: r */
    public KotlinType4 mo6912r() {
        KotlinType4 kotlinType4 = this.f42234z;
        if (kotlinType4 != null) {
            return kotlinType4;
        }
        Intrinsics3.m34284x("defaultTypeImpl");
        return null;
    }
}
