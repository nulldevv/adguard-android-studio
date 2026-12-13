package p160R6;

import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: R6.F, reason: use source file name */
/* JADX INFO: compiled from: ModalityUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ModalityUtils {
    /* JADX INFO: renamed from: a */
    public static final boolean m5751a(ClassDescriptor classDescriptor) {
        Intrinsics.m19859f(classDescriptor, "<this>");
        return classDescriptor.mo1813k() == Modality.FINAL && classDescriptor.mo1812j() != ClassKind.ENUM_CLASS;
    }
}
