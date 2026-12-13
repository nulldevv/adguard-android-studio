package p009A8;

import p098J7.TypeParameterDescriptor;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: A8.x, reason: use source file name */
/* JADX INFO: compiled from: ErasureProjectionComputer.kt */
/* JADX INFO: loaded from: classes3.dex */
public class ErasureProjectionComputer {
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ TypeProjection m604b(ErasureProjectionComputer erasureProjectionComputer, TypeParameterDescriptor typeParameterDescriptor, ErasureTypeAttributes erasureTypeAttributes, TypeParameterUpperBoundEraser typeParameterUpperBoundEraser, KotlinType2 kotlinType2, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: computeProjection");
        }
        if ((i10 & 8) != 0) {
            kotlinType2 = typeParameterUpperBoundEraser.m504c(typeParameterDescriptor, erasureTypeAttributes);
        }
        return erasureProjectionComputer.mo605a(typeParameterDescriptor, erasureTypeAttributes, typeParameterUpperBoundEraser, kotlinType2);
    }

    /* JADX INFO: renamed from: a */
    public TypeProjection mo605a(TypeParameterDescriptor parameter, ErasureTypeAttributes typeAttr, TypeParameterUpperBoundEraser typeParameterUpperBoundEraser, KotlinType2 erasedUpperBound) {
        Intrinsics3.m34267g(parameter, "parameter");
        Intrinsics3.m34267g(typeAttr, "typeAttr");
        Intrinsics3.m34267g(typeParameterUpperBoundEraser, "typeParameterUpperBoundEraser");
        Intrinsics3.m34267g(erasedUpperBound, "erasedUpperBound");
        return new TypeProjectionImpl(Variance.OUT_VARIANCE, erasedUpperBound);
    }
}
