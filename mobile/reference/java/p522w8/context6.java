package p522w8;

import java.util.List;
import p098J7.DeclarationDescriptor;
import p313d8.C7975s;
import p335f8.BinaryVersion;
import p335f8.NameResolver;
import p335f8.TypeTable;
import p335f8.VersionRequirement;
import p335f8.versionSpecificBehavior;
import p543y8.DeserializedContainerSource2;
import p553z8.StorageManager;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: w8.m, reason: use source file name */
/* JADX INFO: compiled from: context.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class context6 {

    /* JADX INFO: renamed from: a */
    public final context5 f41622a;

    /* JADX INFO: renamed from: b */
    public final NameResolver f41623b;

    /* JADX INFO: renamed from: c */
    public final DeclarationDescriptor f41624c;

    /* JADX INFO: renamed from: d */
    public final TypeTable f41625d;

    /* JADX INFO: renamed from: e */
    public final VersionRequirement f41626e;

    /* JADX INFO: renamed from: f */
    public final BinaryVersion f41627f;

    /* JADX INFO: renamed from: g */
    public final DeserializedContainerSource2 f41628g;

    /* JADX INFO: renamed from: h */
    public final TypeDeserializer2 f41629h;

    /* JADX INFO: renamed from: i */
    public final MemberDeserializer f41630i;

    public context6(context5 components, NameResolver nameResolver, DeclarationDescriptor containingDeclaration, TypeTable typeTable, VersionRequirement versionRequirementTable, BinaryVersion metadataVersion, DeserializedContainerSource2 deserializedContainerSource2, TypeDeserializer2 typeDeserializer2, List<C7975s> typeParameters) {
        String strMo15818c;
        Intrinsics3.m34267g(components, "components");
        Intrinsics3.m34267g(nameResolver, "nameResolver");
        Intrinsics3.m34267g(containingDeclaration, "containingDeclaration");
        Intrinsics3.m34267g(typeTable, "typeTable");
        Intrinsics3.m34267g(versionRequirementTable, "versionRequirementTable");
        Intrinsics3.m34267g(metadataVersion, "metadataVersion");
        Intrinsics3.m34267g(typeParameters, "typeParameters");
        this.f41622a = components;
        this.f41623b = nameResolver;
        this.f41624c = containingDeclaration;
        this.f41625d = typeTable;
        this.f41626e = versionRequirementTable;
        this.f41627f = metadataVersion;
        this.f41628g = deserializedContainerSource2;
        this.f41629h = new TypeDeserializer2(this, typeDeserializer2, typeParameters, "Deserializer for \"" + containingDeclaration.getName() + '\"', (deserializedContainerSource2 == null || (strMo15818c = deserializedContainerSource2.mo15818c()) == null) ? "[container not found]" : strMo15818c);
        this.f41630i = new MemberDeserializer(this);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ context6 m39675b(context6 context6Var, DeclarationDescriptor declarationDescriptor, List list, NameResolver nameResolver, TypeTable typeTable, VersionRequirement versionRequirement, BinaryVersion binaryVersion, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            nameResolver = context6Var.f41623b;
        }
        NameResolver nameResolver2 = nameResolver;
        if ((i10 & 8) != 0) {
            typeTable = context6Var.f41625d;
        }
        TypeTable typeTable2 = typeTable;
        if ((i10 & 16) != 0) {
            versionRequirement = context6Var.f41626e;
        }
        VersionRequirement versionRequirement2 = versionRequirement;
        if ((i10 & 32) != 0) {
            binaryVersion = context6Var.f41627f;
        }
        return context6Var.m39676a(declarationDescriptor, list, nameResolver2, typeTable2, versionRequirement2, binaryVersion);
    }

    /* JADX INFO: renamed from: a */
    public final context6 m39676a(DeclarationDescriptor descriptor, List<C7975s> typeParameterProtos, NameResolver nameResolver, TypeTable typeTable, VersionRequirement versionRequirement, BinaryVersion metadataVersion) {
        Intrinsics3.m34267g(descriptor, "descriptor");
        Intrinsics3.m34267g(typeParameterProtos, "typeParameterProtos");
        Intrinsics3.m34267g(nameResolver, "nameResolver");
        Intrinsics3.m34267g(typeTable, "typeTable");
        VersionRequirement versionRequirementTable = versionRequirement;
        Intrinsics3.m34267g(versionRequirementTable, "versionRequirementTable");
        Intrinsics3.m34267g(metadataVersion, "metadataVersion");
        context5 context5Var = this.f41622a;
        if (!versionSpecificBehavior.m28712b(metadataVersion)) {
            versionRequirementTable = this.f41626e;
        }
        return new context6(context5Var, nameResolver, descriptor, typeTable, versionRequirementTable, metadataVersion, this.f41628g, this.f41629h, typeParameterProtos);
    }

    /* JADX INFO: renamed from: c */
    public final context5 m39677c() {
        return this.f41622a;
    }

    /* JADX INFO: renamed from: d */
    public final DeserializedContainerSource2 m39678d() {
        return this.f41628g;
    }

    /* JADX INFO: renamed from: e */
    public final DeclarationDescriptor m39679e() {
        return this.f41624c;
    }

    /* JADX INFO: renamed from: f */
    public final MemberDeserializer m39680f() {
        return this.f41630i;
    }

    /* JADX INFO: renamed from: g */
    public final NameResolver m39681g() {
        return this.f41623b;
    }

    /* JADX INFO: renamed from: h */
    public final StorageManager m39682h() {
        return this.f41622a.m39666u();
    }

    /* JADX INFO: renamed from: i */
    public final TypeDeserializer2 m39683i() {
        return this.f41629h;
    }

    /* JADX INFO: renamed from: j */
    public final TypeTable m39684j() {
        return this.f41625d;
    }

    /* JADX INFO: renamed from: k */
    public final VersionRequirement m39685k() {
        return this.f41626e;
    }
}
