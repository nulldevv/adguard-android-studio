package p347j7;

import p160R6.ClassDescriptor;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: j7.x, reason: use source file name */
/* JADX INFO: compiled from: methodSignatureBuildingUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class methodSignatureBuildingUtils {
    /* JADX INFO: renamed from: a */
    public static final String m19024a(SignatureBuildingComponents signatureBuildingComponents, ClassDescriptor classDescriptor, String jvmDescriptor) {
        Intrinsics.m19859f(signatureBuildingComponents, "<this>");
        Intrinsics.m19859f(classDescriptor, "classDescriptor");
        Intrinsics.m19859f(jvmDescriptor, "jvmDescriptor");
        return signatureBuildingComponents.m18872k(methodSignatureMapping4.m19030f(classDescriptor), jvmDescriptor);
    }
}
