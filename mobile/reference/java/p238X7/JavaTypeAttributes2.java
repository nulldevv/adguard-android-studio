package p238X7;

import p009A8.TypeUsage;
import p098J7.TypeParameterDescriptor;
import p334f7.SetsJVM;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: X7.b, reason: use source file name */
/* JADX INFO: compiled from: JavaTypeAttributes.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JavaTypeAttributes2 {
    /* JADX INFO: renamed from: a */
    public static final JavaTypeAttributes m13584a(TypeUsage typeUsage, boolean z9, boolean z10, TypeParameterDescriptor typeParameterDescriptor) {
        Intrinsics3.m34267g(typeUsage, "<this>");
        return new JavaTypeAttributes(typeUsage, null, z10, z9, typeParameterDescriptor != null ? SetsJVM.m28320c(typeParameterDescriptor) : null, null, 34, null);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ JavaTypeAttributes m13585b(TypeUsage typeUsage, boolean z9, boolean z10, TypeParameterDescriptor typeParameterDescriptor, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z9 = false;
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        if ((i10 & 4) != 0) {
            typeParameterDescriptor = null;
        }
        return m13584a(typeUsage, z9, z10, typeParameterDescriptor);
    }
}
