package p238X7;

import java.util.List;
import p009A8.ErasureProjectionComputer;
import p009A8.ErasureTypeAttributes;
import p009A8.KotlinType2;
import p009A8.TypeParameterUpperBoundEraser;
import p009A8.TypeProjection;
import p009A8.TypeProjectionImpl;
import p009A8.TypeUtils;
import p009A8.Variance;
import p098J7.TypeParameterDescriptor;
import p323e7.NoWhenBranchMatchedException;
import p456q8.DescriptorUtils2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: X7.f, reason: use source file name */
/* JADX INFO: compiled from: RawProjectionComputer.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class RawProjectionComputer extends ErasureProjectionComputer {

    /* JADX INFO: renamed from: X7.f$a */
    /* JADX INFO: compiled from: RawProjectionComputer.kt */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f12238a;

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
            f12238a = iArr;
        }
    }

    @Override // p009A8.ErasureProjectionComputer
    /* JADX INFO: renamed from: a */
    public TypeProjection mo605a(TypeParameterDescriptor parameter, ErasureTypeAttributes typeAttr, TypeParameterUpperBoundEraser typeParameterUpperBoundEraser, KotlinType2 erasedUpperBound) {
        TypeProjection typeProjectionImpl;
        Intrinsics3.m34267g(parameter, "parameter");
        Intrinsics3.m34267g(typeAttr, "typeAttr");
        Intrinsics3.m34267g(typeParameterUpperBoundEraser, "typeParameterUpperBoundEraser");
        Intrinsics3.m34267g(erasedUpperBound, "erasedUpperBound");
        if (!(typeAttr instanceof JavaTypeAttributes)) {
            return super.mo605a(parameter, typeAttr, typeParameterUpperBoundEraser, erasedUpperBound);
        }
        JavaTypeAttributes javaTypeAttributesM13582l = (JavaTypeAttributes) typeAttr;
        if (!javaTypeAttributesM13582l.m13579i()) {
            javaTypeAttributesM13582l = javaTypeAttributesM13582l.m13582l(JavaTypeFlexibility.INFLEXIBLE);
        }
        int i10 = a.f12238a[javaTypeAttributesM13582l.m13577g().ordinal()];
        if (i10 == 1) {
            return new TypeProjectionImpl(Variance.INVARIANT, erasedUpperBound);
        }
        if (i10 != 2 && i10 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        if (parameter.mo6911n().getAllowsOutPosition()) {
            List<TypeParameterDescriptor> parameters = erasedUpperBound.mo253J0().getParameters();
            Intrinsics3.m34266f(parameters, "getParameters(...)");
            typeProjectionImpl = parameters.isEmpty() ^ true ? new TypeProjectionImpl(Variance.OUT_VARIANCE, erasedUpperBound) : TypeUtils.m588t(parameter, javaTypeAttributesM13582l);
        } else {
            typeProjectionImpl = new TypeProjectionImpl(Variance.INVARIANT, DescriptorUtils2.m37637j(parameter).m3966H());
        }
        Intrinsics3.m34264d(typeProjectionImpl);
        return typeProjectionImpl;
    }
}
