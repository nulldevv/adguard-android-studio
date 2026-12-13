package p307f7;

import java.util.List;
import p080I7.ErasureProjectionComputer;
import p080I7.ErasureTypeAttributes;
import p080I7.KotlinType2;
import p080I7.TypeParameterUpperBoundEraser;
import p080I7.TypeProjection;
import p080I7.TypeProjectionImpl;
import p080I7.TypeUtils;
import p080I7.Variance;
import p160R6.TypeParameterDescriptor;
import p376m6.NoWhenBranchMatchedException;
import p497y7.DescriptorUtils2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: f7.f, reason: use source file name */
/* JADX INFO: compiled from: RawProjectionComputer.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class RawProjectionComputer extends ErasureProjectionComputer {

    /* JADX INFO: renamed from: f7.f$a */
    /* JADX INFO: compiled from: RawProjectionComputer.kt */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f13246a;

        static {
            int[] iArr = new int[JavaTypeFlexibility.values().length];
            try {
                iArr[JavaTypeFlexibility.FLEXIBLE_LOWER_BOUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[JavaTypeFlexibility.FLEXIBLE_UPPER_BOUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[JavaTypeFlexibility.INFLEXIBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f13246a = iArr;
        }
    }

    @Override // p080I7.ErasureProjectionComputer
    /* JADX INFO: renamed from: a */
    public TypeProjection mo2832a(TypeParameterDescriptor parameter, ErasureTypeAttributes typeAttr, TypeParameterUpperBoundEraser typeParameterUpperBoundEraser, KotlinType2 erasedUpperBound) {
        TypeProjection typeProjectionImpl;
        Intrinsics.m19859f(parameter, "parameter");
        Intrinsics.m19859f(typeAttr, "typeAttr");
        Intrinsics.m19859f(typeParameterUpperBoundEraser, "typeParameterUpperBoundEraser");
        Intrinsics.m19859f(erasedUpperBound, "erasedUpperBound");
        if (!(typeAttr instanceof JavaTypeAttributes)) {
            return super.mo2832a(parameter, typeAttr, typeParameterUpperBoundEraser, erasedUpperBound);
        }
        JavaTypeAttributes javaTypeAttributesM14941l = (JavaTypeAttributes) typeAttr;
        if (!javaTypeAttributesM14941l.m14938i()) {
            javaTypeAttributesM14941l = javaTypeAttributesM14941l.m14941l(JavaTypeFlexibility.INFLEXIBLE);
        }
        int i9 = a.f13246a[javaTypeAttributesM14941l.m14936g().ordinal()];
        if (i9 == 1) {
            return new TypeProjectionImpl(Variance.INVARIANT, erasedUpperBound);
        }
        if (i9 != 2 && i9 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        if (parameter.mo5795m().getAllowsOutPosition()) {
            List<TypeParameterDescriptor> parameters = erasedUpperBound.mo2485J0().getParameters();
            Intrinsics.m19858e(parameters, "getParameters(...)");
            typeProjectionImpl = parameters.isEmpty() ^ true ? new TypeProjectionImpl(Variance.OUT_VARIANCE, erasedUpperBound) : TypeUtils.m2815t(parameter, javaTypeAttributesM14941l);
        } else {
            typeProjectionImpl = new TypeProjectionImpl(Variance.INVARIANT, DescriptorUtils2.m26262j(parameter).m4907H());
        }
        Intrinsics.m19856c(typeProjectionImpl);
        return typeProjectionImpl;
    }
}
