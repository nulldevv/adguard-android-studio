package p284b8;

import p258Z7.InterfaceC2681g;
import p357h8.JvmMetadataVersion;
import p368i8.ClassId;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: b8.s, reason: use source file name */
/* JADX INFO: compiled from: KotlinClassFinder.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class KotlinClassFinder2 {
    /* JADX INFO: renamed from: a */
    public static final KotlinJvmBinaryClass m15858a(KotlinClassFinder kotlinClassFinder, InterfaceC2681g javaClass, JvmMetadataVersion jvmMetadataVersion) {
        Intrinsics3.m34267g(kotlinClassFinder, "<this>");
        Intrinsics3.m34267g(javaClass, "javaClass");
        Intrinsics3.m34267g(jvmMetadataVersion, "jvmMetadataVersion");
        KotlinClassFinder.a aVarMo9311a = kotlinClassFinder.mo9311a(javaClass, jvmMetadataVersion);
        if (aVarMo9311a != null) {
            return aVarMo9311a.m15855a();
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final KotlinJvmBinaryClass m15859b(KotlinClassFinder kotlinClassFinder, ClassId classId, JvmMetadataVersion jvmMetadataVersion) {
        Intrinsics3.m34267g(kotlinClassFinder, "<this>");
        Intrinsics3.m34267g(classId, "classId");
        Intrinsics3.m34267g(jvmMetadataVersion, "jvmMetadataVersion");
        KotlinClassFinder.a aVarMo9312b = kotlinClassFinder.mo9312b(classId, jvmMetadataVersion);
        if (aVarMo9312b != null) {
            return aVarMo9312b.m15855a();
        }
        return null;
    }
}
