package p080I7;

import p160R6.TypeParameterDescriptor;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: I7.x, reason: use source file name */
/* JADX INFO: compiled from: ErasureProjectionComputer.kt */
/* JADX INFO: loaded from: classes3.dex */
public class ErasureProjectionComputer {
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ TypeProjection m2831b(ErasureProjectionComputer erasureProjectionComputer, TypeParameterDescriptor typeParameterDescriptor, ErasureTypeAttributes erasureTypeAttributes, TypeParameterUpperBoundEraser typeParameterUpperBoundEraser, KotlinType2 kotlinType2, int i9, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: computeProjection");
        }
        if ((i9 & 8) != 0) {
            kotlinType2 = typeParameterUpperBoundEraser.m2731c(typeParameterDescriptor, erasureTypeAttributes);
        }
        return erasureProjectionComputer.mo2832a(typeParameterDescriptor, erasureTypeAttributes, typeParameterUpperBoundEraser, kotlinType2);
    }

    /* JADX INFO: renamed from: a */
    public TypeProjection mo2832a(TypeParameterDescriptor parameter, ErasureTypeAttributes typeAttr, TypeParameterUpperBoundEraser typeParameterUpperBoundEraser, KotlinType2 erasedUpperBound) {
        Intrinsics.m19859f(parameter, "parameter");
        Intrinsics.m19859f(typeAttr, "typeAttr");
        Intrinsics.m19859f(typeParameterUpperBoundEraser, "typeParameterUpperBoundEraser");
        Intrinsics.m19859f(erasedUpperBound, "erasedUpperBound");
        return new TypeProjectionImpl(Variance.OUT_VARIANCE, erasedUpperBound);
    }
}
