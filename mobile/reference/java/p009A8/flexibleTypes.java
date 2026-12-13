package p009A8;

import ch.qos.logback.classic.pattern.CallerDataConverter;
import ch.qos.logback.core.CoreConstants;
import p019B8.KotlinTypeChecker;
import p019B8.KotlinTypeRefiner;
import p059F8.TypeUtils2;
import p098J7.TypeParameterDescriptor;
import p323e7.NoWhenBranchMatchedException;
import p401l8.DescriptorRenderer2;
import p401l8.DescriptorRenderer4;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: A8.B, reason: use source file name */
/* JADX INFO: compiled from: flexibleTypes.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class flexibleTypes extends KotlinType implements TypeCapabilities3 {

    /* JADX INFO: renamed from: l */
    public static final a f271l = new a(null);

    /* JADX INFO: renamed from: m */
    public static boolean f272m;

    /* JADX INFO: renamed from: k */
    public boolean f273k;

    /* JADX INFO: renamed from: A8.B$a */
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
        Intrinsics3.m34267g(lowerBound, "lowerBound");
        Intrinsics3.m34267g(upperBound, "upperBound");
    }

    @Override // p009A8.TypeCapabilities3
    /* JADX INFO: renamed from: A0 */
    public KotlinType2 mo260A0(KotlinType2 replacement) {
        KotlinType5 kotlinType5M299d;
        Intrinsics3.m34267g(replacement, "replacement");
        KotlinType5 kotlinType5Mo296M0 = replacement.mo296M0();
        if (kotlinType5Mo296M0 instanceof KotlinType) {
            kotlinType5M299d = kotlinType5Mo296M0;
        } else {
            if (!(kotlinType5Mo296M0 instanceof KotlinType4)) {
                throw new NoWhenBranchMatchedException();
            }
            KotlinType4 kotlinType4 = (KotlinType4) kotlinType5Mo296M0;
            kotlinType5M299d = KotlinTypeFactory.m299d(kotlinType4, kotlinType4.mo262N0(true));
        }
        return TypeWithEnhancement4.m600b(kotlinType5M299d, kotlinType5Mo296M0);
    }

    @Override // p009A8.KotlinType5
    /* JADX INFO: renamed from: N0 */
    public KotlinType5 mo262N0(boolean z9) {
        return KotlinTypeFactory.m299d(m256R0().mo262N0(z9), m257S0().mo262N0(z9));
    }

    @Override // p009A8.KotlinType5
    /* JADX INFO: renamed from: P0 */
    public KotlinType5 mo264P0(TypeAttributes2 newAttributes) {
        Intrinsics3.m34267g(newAttributes, "newAttributes");
        return KotlinTypeFactory.m299d(m256R0().mo264P0(newAttributes), m257S0().mo264P0(newAttributes));
    }

    @Override // p009A8.KotlinType
    /* JADX INFO: renamed from: Q0 */
    public KotlinType4 mo255Q0() {
        m266V0();
        return m256R0();
    }

    @Override // p009A8.KotlinType
    /* JADX INFO: renamed from: T0 */
    public String mo258T0(DescriptorRenderer2 renderer, DescriptorRenderer4 options) {
        Intrinsics3.m34267g(renderer, "renderer");
        Intrinsics3.m34267g(options, "options");
        if (!options.mo34543n()) {
            return renderer.mo34405t(renderer.mo34408w(m256R0()), renderer.mo34408w(m257S0()), TypeUtils2.m3302i(this));
        }
        return CoreConstants.LEFT_PARENTHESIS_CHAR + renderer.mo34408w(m256R0()) + CallerDataConverter.DEFAULT_RANGE_DELIMITER + renderer.mo34408w(m257S0()) + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    @Override // p009A8.KotlinType5
    /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
    public KotlinType mo329T0(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics3.m34267g(kotlinTypeRefiner, "kotlinTypeRefiner");
        KotlinType2 kotlinType2Mo486a = kotlinTypeRefiner.mo486a(m256R0());
        Intrinsics3.m34265e(kotlinType2Mo486a, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        KotlinType2 kotlinType2Mo486a2 = kotlinTypeRefiner.mo486a(m257S0());
        Intrinsics3.m34265e(kotlinType2Mo486a2, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return new flexibleTypes((KotlinType4) kotlinType2Mo486a, (KotlinType4) kotlinType2Mo486a2);
    }

    /* JADX INFO: renamed from: V0 */
    public final void m266V0() {
        if (!f272m || this.f273k) {
            return;
        }
        this.f273k = true;
        flexibleTypes2.m272b(m256R0());
        flexibleTypes2.m272b(m257S0());
        Intrinsics3.m34262b(m256R0(), m257S0());
        KotlinTypeChecker.f560a.mo858b(m256R0(), m257S0());
    }

    @Override // p009A8.KotlinType
    public String toString() {
        return CoreConstants.LEFT_PARENTHESIS_CHAR + m256R0() + CallerDataConverter.DEFAULT_RANGE_DELIMITER + m257S0() + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    @Override // p009A8.TypeCapabilities3
    /* JADX INFO: renamed from: u0 */
    public boolean mo267u0() {
        return (m256R0().mo253J0().mo290r() instanceof TypeParameterDescriptor) && Intrinsics3.m34262b(m256R0().mo253J0(), m257S0().mo253J0());
    }
}
