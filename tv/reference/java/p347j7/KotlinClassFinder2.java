package p347j7;

import p327h7.InterfaceC5530g;
import p407p7.JvmMetadataVersion;
import p417q7.ClassId;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: j7.s, reason: use source file name */
/* JADX INFO: compiled from: KotlinClassFinder.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class KotlinClassFinder2 {
    /* JADX INFO: renamed from: a */
    public static final KotlinJvmBinaryClass m19015a(KotlinClassFinder kotlinClassFinder, InterfaceC5530g javaClass, JvmMetadataVersion jvmMetadataVersion) {
        Intrinsics.m19859f(kotlinClassFinder, "<this>");
        Intrinsics.m19859f(javaClass, "javaClass");
        Intrinsics.m19859f(jvmMetadataVersion, "jvmMetadataVersion");
        KotlinClassFinder.a aVarMo7381b = kotlinClassFinder.mo7381b(javaClass, jvmMetadataVersion);
        if (aVarMo7381b != null) {
            return aVarMo7381b.m19012a();
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final KotlinJvmBinaryClass m19016b(KotlinClassFinder kotlinClassFinder, ClassId classId, JvmMetadataVersion jvmMetadataVersion) {
        Intrinsics.m19859f(kotlinClassFinder, "<this>");
        Intrinsics.m19859f(classId, "classId");
        Intrinsics.m19859f(jvmMetadataVersion, "jvmMetadataVersion");
        KotlinClassFinder.a aVarMo7380a = kotlinClassFinder.mo7380a(classId, jvmMetadataVersion);
        if (aVarMo7380a != null) {
            return aVarMo7380a.m19012a();
        }
        return null;
    }
}
