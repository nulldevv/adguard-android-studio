package p307f7;

import p080I7.TypeUsage;
import p160R6.TypeParameterDescriptor;
import p386n6.SetsJVM;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: f7.b, reason: use source file name */
/* JADX INFO: compiled from: JavaTypeAttributes.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JavaTypeAttributes2 {
    /* JADX INFO: renamed from: a */
    public static final JavaTypeAttributes m14943a(TypeUsage typeUsage, boolean z9, boolean z10, TypeParameterDescriptor typeParameterDescriptor) {
        Intrinsics.m19859f(typeUsage, "<this>");
        return new JavaTypeAttributes(typeUsage, null, z10, z9, typeParameterDescriptor != null ? SetsJVM.m22028c(typeParameterDescriptor) : null, null, 34, null);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ JavaTypeAttributes m14944b(TypeUsage typeUsage, boolean z9, boolean z10, TypeParameterDescriptor typeParameterDescriptor, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            z9 = false;
        }
        if ((i9 & 2) != 0) {
            z10 = false;
        }
        if ((i9 & 4) != 0) {
            typeParameterDescriptor = null;
        }
        return m14943a(typeUsage, z9, z10, typeParameterDescriptor);
    }
}
