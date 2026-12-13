package p044E7;

import java.util.List;
import p062G7.DeserializedContainerSource2;
import p071H7.StorageManager;
import p160R6.DeclarationDescriptor;
import p367l7.C6545s;
import p387n7.BinaryVersion;
import p387n7.NameResolver;
import p387n7.TypeTable;
import p387n7.VersionRequirement;
import p387n7.versionSpecificBehavior;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: E7.m, reason: use source file name */
/* JADX INFO: compiled from: context.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class context2 {

    /* JADX INFO: renamed from: a */
    public final context f1080a;

    /* JADX INFO: renamed from: b */
    public final NameResolver f1081b;

    /* JADX INFO: renamed from: c */
    public final DeclarationDescriptor f1082c;

    /* JADX INFO: renamed from: d */
    public final TypeTable f1083d;

    /* JADX INFO: renamed from: e */
    public final VersionRequirement f1084e;

    /* JADX INFO: renamed from: f */
    public final BinaryVersion f1085f;

    /* JADX INFO: renamed from: g */
    public final DeserializedContainerSource2 f1086g;

    /* JADX INFO: renamed from: h */
    public final TypeDeserializer2 f1087h;

    /* JADX INFO: renamed from: i */
    public final MemberDeserializer f1088i;

    public context2(context components, NameResolver nameResolver, DeclarationDescriptor containingDeclaration, TypeTable typeTable, VersionRequirement versionRequirementTable, BinaryVersion metadataVersion, DeserializedContainerSource2 deserializedContainerSource2, TypeDeserializer2 typeDeserializer2, List<C6545s> typeParameters) {
        String strMo1857c;
        Intrinsics.m19859f(components, "components");
        Intrinsics.m19859f(nameResolver, "nameResolver");
        Intrinsics.m19859f(containingDeclaration, "containingDeclaration");
        Intrinsics.m19859f(typeTable, "typeTable");
        Intrinsics.m19859f(versionRequirementTable, "versionRequirementTable");
        Intrinsics.m19859f(metadataVersion, "metadataVersion");
        Intrinsics.m19859f(typeParameters, "typeParameters");
        this.f1080a = components;
        this.f1081b = nameResolver;
        this.f1082c = containingDeclaration;
        this.f1083d = typeTable;
        this.f1084e = versionRequirementTable;
        this.f1085f = metadataVersion;
        this.f1086g = deserializedContainerSource2;
        this.f1087h = new TypeDeserializer2(this, typeDeserializer2, typeParameters, "Deserializer for \"" + containingDeclaration.getName() + '\"', (deserializedContainerSource2 == null || (strMo1857c = deserializedContainerSource2.mo1857c()) == null) ? "[container not found]" : strMo1857c);
        this.f1088i = new MemberDeserializer(this);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ context2 m1311b(context2 context2Var, DeclarationDescriptor declarationDescriptor, List list, NameResolver nameResolver, TypeTable typeTable, VersionRequirement versionRequirement, BinaryVersion binaryVersion, int i9, Object obj) {
        if ((i9 & 4) != 0) {
            nameResolver = context2Var.f1081b;
        }
        NameResolver nameResolver2 = nameResolver;
        if ((i9 & 8) != 0) {
            typeTable = context2Var.f1083d;
        }
        TypeTable typeTable2 = typeTable;
        if ((i9 & 16) != 0) {
            versionRequirement = context2Var.f1084e;
        }
        VersionRequirement versionRequirement2 = versionRequirement;
        if ((i9 & 32) != 0) {
            binaryVersion = context2Var.f1085f;
        }
        return context2Var.m1312a(declarationDescriptor, list, nameResolver2, typeTable2, versionRequirement2, binaryVersion);
    }

    /* JADX INFO: renamed from: a */
    public final context2 m1312a(DeclarationDescriptor descriptor, List<C6545s> typeParameterProtos, NameResolver nameResolver, TypeTable typeTable, VersionRequirement versionRequirement, BinaryVersion metadataVersion) {
        Intrinsics.m19859f(descriptor, "descriptor");
        Intrinsics.m19859f(typeParameterProtos, "typeParameterProtos");
        Intrinsics.m19859f(nameResolver, "nameResolver");
        Intrinsics.m19859f(typeTable, "typeTable");
        VersionRequirement versionRequirementTable = versionRequirement;
        Intrinsics.m19859f(versionRequirementTable, "versionRequirementTable");
        Intrinsics.m19859f(metadataVersion, "metadataVersion");
        context contextVar = this.f1080a;
        if (!versionSpecificBehavior.m22413b(metadataVersion)) {
            versionRequirementTable = this.f1084e;
        }
        return new context2(contextVar, nameResolver, descriptor, typeTable, versionRequirementTable, metadataVersion, this.f1086g, this.f1087h, typeParameterProtos);
    }

    /* JADX INFO: renamed from: c */
    public final context m1313c() {
        return this.f1080a;
    }

    /* JADX INFO: renamed from: d */
    public final DeserializedContainerSource2 m1314d() {
        return this.f1086g;
    }

    /* JADX INFO: renamed from: e */
    public final DeclarationDescriptor m1315e() {
        return this.f1082c;
    }

    /* JADX INFO: renamed from: f */
    public final MemberDeserializer m1316f() {
        return this.f1088i;
    }

    /* JADX INFO: renamed from: g */
    public final NameResolver m1317g() {
        return this.f1081b;
    }

    /* JADX INFO: renamed from: h */
    public final StorageManager m1318h() {
        return this.f1080a.m1302u();
    }

    /* JADX INFO: renamed from: i */
    public final TypeDeserializer2 m1319i() {
        return this.f1087h;
    }

    /* JADX INFO: renamed from: j */
    public final TypeTable m1320j() {
        return this.f1083d;
    }

    /* JADX INFO: renamed from: k */
    public final VersionRequirement m1321k() {
        return this.f1084e;
    }
}
