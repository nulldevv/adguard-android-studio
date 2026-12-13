package p098J7;

import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: J7.F, reason: use source file name */
/* JADX INFO: compiled from: ModalityUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ModalityUtils {
    /* JADX INFO: renamed from: a */
    public static final boolean m6863a(ClassDescriptor classDescriptor) {
        Intrinsics3.m34267g(classDescriptor, "<this>");
        return classDescriptor.mo1448k() == Modality.FINAL && classDescriptor.mo4438j() != ClassKind.ENUM_CLASS;
    }
}
