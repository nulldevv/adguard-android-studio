package p080I7;

import ch.qos.logback.classic.pattern.CallerDataConverter;
import ch.qos.logback.core.CoreConstants;
import p089J7.KotlinTypeChecker;
import p089J7.KotlinTypeRefiner;
import p125N7.TypeUtils2;
import p160R6.TypeParameterDescriptor;
import p376m6.NoWhenBranchMatchedException;
import p447t7.DescriptorRenderer2;
import p447t7.DescriptorRenderer4;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: I7.B, reason: use source file name */
/* JADX INFO: compiled from: flexibleTypes.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class flexibleTypes extends KotlinType implements TypeCapabilities3 {

    /* JADX INFO: renamed from: l */
    public static final a f2188l = new a(null);

    /* JADX INFO: renamed from: m */
    public static boolean f2189m;

    /* JADX INFO: renamed from: k */
    public boolean f2190k;

    /* JADX INFO: renamed from: I7.B$a */
    /* JADX INFO: compiled from: flexibleTypes.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public flexibleTypes(KotlinType4 lowerBound, KotlinType4 upperBound) {
        super(lowerBound, upperBound);
        Intrinsics.m19859f(lowerBound, "lowerBound");
        Intrinsics.m19859f(upperBound, "upperBound");
    }

    @Override // p080I7.KotlinType5
    /* JADX INFO: renamed from: N0 */
    public KotlinType5 mo2493N0(boolean z9) {
        return KotlinTypeFactory.m2529d(m2488R0().mo2493N0(z9), m2489S0().mo2493N0(z9));
    }

    @Override // p080I7.KotlinType5
    /* JADX INFO: renamed from: P0 */
    public KotlinType5 mo2495P0(TypeAttributes2 newAttributes) {
        Intrinsics.m19859f(newAttributes, "newAttributes");
        return KotlinTypeFactory.m2529d(m2488R0().mo2495P0(newAttributes), m2489S0().mo2495P0(newAttributes));
    }

    @Override // p080I7.KotlinType
    /* JADX INFO: renamed from: Q0 */
    public KotlinType4 mo2487Q0() {
        m2497V0();
        return m2488R0();
    }

    @Override // p080I7.KotlinType
    /* JADX INFO: renamed from: T0 */
    public String mo2490T0(DescriptorRenderer2 renderer, DescriptorRenderer4 options) {
        Intrinsics.m19859f(renderer, "renderer");
        Intrinsics.m19859f(options, "options");
        if (!options.mo24942n()) {
            return renderer.mo24804t(renderer.mo24807w(m2488R0()), renderer.mo24807w(m2489S0()), TypeUtils2.m4673i(this));
        }
        return CoreConstants.LEFT_PARENTHESIS_CHAR + renderer.mo24807w(m2488R0()) + CallerDataConverter.DEFAULT_RANGE_DELIMITER + renderer.mo24807w(m2489S0()) + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    @Override // p080I7.KotlinType5
    /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
    public KotlinType mo2559T0(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.m19859f(kotlinTypeRefiner, "kotlinTypeRefiner");
        KotlinType2 kotlinType2Mo2713a = kotlinTypeRefiner.mo2713a(m2488R0());
        Intrinsics.m19857d(kotlinType2Mo2713a, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        KotlinType2 kotlinType2Mo2713a2 = kotlinTypeRefiner.mo2713a(m2489S0());
        Intrinsics.m19857d(kotlinType2Mo2713a2, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return new flexibleTypes((KotlinType4) kotlinType2Mo2713a, (KotlinType4) kotlinType2Mo2713a2);
    }

    /* JADX INFO: renamed from: V0 */
    public final void m2497V0() {
        if (!f2189m || this.f2190k) {
            return;
        }
        this.f2190k = true;
        flexibleTypes2.m2504b(m2488R0());
        flexibleTypes2.m2504b(m2489S0());
        Intrinsics.m19854a(m2488R0(), m2489S0());
        KotlinTypeChecker.f2458a.mo3045c(m2488R0(), m2489S0());
    }

    @Override // p080I7.TypeCapabilities3
    /* JADX INFO: renamed from: n0 */
    public KotlinType2 mo2498n0(KotlinType2 replacement) {
        KotlinType5 kotlinType5M2529d;
        Intrinsics.m19859f(replacement, "replacement");
        KotlinType5 kotlinType5Mo2526M0 = replacement.mo2526M0();
        if (kotlinType5Mo2526M0 instanceof KotlinType) {
            kotlinType5M2529d = kotlinType5Mo2526M0;
        } else {
            if (!(kotlinType5Mo2526M0 instanceof KotlinType4)) {
                throw new NoWhenBranchMatchedException();
            }
            KotlinType4 kotlinType4 = (KotlinType4) kotlinType5Mo2526M0;
            kotlinType5M2529d = KotlinTypeFactory.m2529d(kotlinType4, kotlinType4.mo2493N0(true));
        }
        return TypeWithEnhancement4.m2827b(kotlinType5M2529d, kotlinType5Mo2526M0);
    }

    @Override // p080I7.KotlinType
    public String toString() {
        return CoreConstants.LEFT_PARENTHESIS_CHAR + m2488R0() + CallerDataConverter.DEFAULT_RANGE_DELIMITER + m2489S0() + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    @Override // p080I7.TypeCapabilities3
    /* JADX INFO: renamed from: y0 */
    public boolean mo2499y0() {
        return (m2488R0().mo2485J0().mo1839w() instanceof TypeParameterDescriptor) && Intrinsics.m19854a(m2488R0().mo2485J0(), m2489S0().mo2485J0());
    }
}
