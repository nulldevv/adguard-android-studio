package p284b8;

import p098J7.ClassDescriptor;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: b8.x, reason: use source file name */
/* JADX INFO: compiled from: methodSignatureBuildingUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class methodSignatureBuildingUtils {
    /* JADX INFO: renamed from: a */
    public static final String m15867a(SignatureBuildingComponents signatureBuildingComponents, ClassDescriptor classDescriptor, String jvmDescriptor) {
        Intrinsics3.m34267g(signatureBuildingComponents, "<this>");
        Intrinsics3.m34267g(classDescriptor, "classDescriptor");
        Intrinsics3.m34267g(jvmDescriptor, "jvmDescriptor");
        return signatureBuildingComponents.m15701k(methodSignatureMapping4.m15873f(classDescriptor), jvmDescriptor);
    }
}
