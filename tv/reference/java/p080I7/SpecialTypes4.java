package p080I7;

import p089J7.NewCapturedType;
import p089J7.NewKotlinTypeChecker3;
import p089J7.utils;
import p116M7.InterfaceC0996e;
import p160R6.ClassifierDescriptor;
import p160R6.TypeParameterDescriptor;
import p187U6.TypeParameterDescriptorImpl;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: I7.p, reason: use source file name */
/* JADX INFO: compiled from: SpecialTypes.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class SpecialTypes4 extends SpecialTypes5 implements TypeCapabilities3, InterfaceC0996e {

    /* JADX INFO: renamed from: k */
    public static final a f2328k = new a(null);

    /* JADX INFO: renamed from: i */
    public final KotlinType4 f2329i;

    /* JADX INFO: renamed from: j */
    public final boolean f2330j;

    /* JADX INFO: renamed from: I7.p$a */
    /* JADX INFO: compiled from: SpecialTypes.kt */
    public static final class a {
        public a() {
        }

        /* JADX INFO: renamed from: c */
        public static /* synthetic */ SpecialTypes4 m2751c(a aVar, KotlinType5 kotlinType5, boolean z9, boolean z10, int i9, Object obj) {
            if ((i9 & 2) != 0) {
                z9 = false;
            }
            if ((i9 & 4) != 0) {
                z10 = false;
            }
            return aVar.m2753b(kotlinType5, z9, z10);
        }

        /* JADX INFO: renamed from: a */
        public final boolean m2752a(KotlinType5 kotlinType5) {
            return (kotlinType5.mo2485J0() instanceof utils) || (kotlinType5.mo2485J0().mo1839w() instanceof TypeParameterDescriptor) || (kotlinType5 instanceof NewCapturedType) || (kotlinType5 instanceof StubTypes);
        }

        /* JADX INFO: renamed from: b */
        public final SpecialTypes4 m2753b(KotlinType5 type, boolean z9, boolean z10) {
            Intrinsics.m19859f(type, "type");
            if (type instanceof SpecialTypes4) {
                return (SpecialTypes4) type;
            }
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (!z10 && !m2754d(type, z9)) {
                return null;
            }
            if (type instanceof KotlinType) {
                KotlinType kotlinType = (KotlinType) type;
                Intrinsics.m19854a(kotlinType.m2488R0().mo2485J0(), kotlinType.m2489S0().mo2485J0());
            }
            return new SpecialTypes4(flexibleTypes2.m2505c(type).mo2493N0(false), z9, defaultConstructorMarker);
        }

        /* JADX INFO: renamed from: d */
        public final boolean m2754d(KotlinType5 kotlinType5, boolean z9) {
            if (!m2752a(kotlinType5)) {
                return false;
            }
            if (kotlinType5 instanceof StubTypes) {
                return TypeUtils.m2807l(kotlinType5);
            }
            ClassifierDescriptor classifierDescriptorMo1837q = kotlinType5.mo2485J0().mo1839w();
            TypeParameterDescriptorImpl typeParameterDescriptorImpl = classifierDescriptorMo1837q instanceof TypeParameterDescriptorImpl ? (TypeParameterDescriptorImpl) classifierDescriptorMo1837q : null;
            if (typeParameterDescriptorImpl == null || typeParameterDescriptorImpl.m6680Q0()) {
                return (z9 && (kotlinType5.mo2485J0().mo1839w() instanceof TypeParameterDescriptor)) ? TypeUtils.m2807l(kotlinType5) : !NewKotlinTypeChecker3.f2484a.m3082a(kotlinType5);
            }
            return true;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ SpecialTypes4(KotlinType4 kotlinType4, boolean z9, DefaultConstructorMarker defaultConstructorMarker) {
        this(kotlinType4, z9);
    }

    @Override // p080I7.SpecialTypes5, p080I7.KotlinType2
    /* JADX INFO: renamed from: K0 */
    public boolean mo2486K0() {
        return false;
    }

    @Override // p080I7.KotlinType5
    /* JADX INFO: renamed from: Q0 */
    public KotlinType4 mo2493N0(boolean z9) {
        return z9 ? mo2558S0().mo2493N0(z9) : this;
    }

    @Override // p080I7.KotlinType5
    /* JADX INFO: renamed from: R0 */
    public KotlinType4 mo2495P0(TypeAttributes2 newAttributes) {
        Intrinsics.m19859f(newAttributes, "newAttributes");
        return new SpecialTypes4(mo2558S0().mo2495P0(newAttributes), this.f2330j);
    }

    @Override // p080I7.SpecialTypes5
    /* JADX INFO: renamed from: S0 */
    public KotlinType4 mo2558S0() {
        return this.f2329i;
    }

    /* JADX INFO: renamed from: V0 */
    public final KotlinType4 m2749V0() {
        return this.f2329i;
    }

    @Override // p080I7.SpecialTypes5
    /* JADX INFO: renamed from: W0, reason: merged with bridge method [inline-methods] */
    public SpecialTypes4 mo2551U0(KotlinType4 delegate) {
        Intrinsics.m19859f(delegate, "delegate");
        return new SpecialTypes4(delegate, this.f2330j);
    }

    @Override // p080I7.TypeCapabilities3
    /* JADX INFO: renamed from: n0 */
    public KotlinType2 mo2498n0(KotlinType2 replacement) {
        Intrinsics.m19859f(replacement, "replacement");
        return SpecialTypes2.m2567e(replacement.mo2526M0(), this.f2330j);
    }

    @Override // p080I7.KotlinType4
    public String toString() {
        return mo2558S0() + " & Any";
    }

    @Override // p080I7.TypeCapabilities3
    /* JADX INFO: renamed from: y0 */
    public boolean mo2499y0() {
        return (mo2558S0().mo2485J0() instanceof utils) || (mo2558S0().mo2485J0().mo1839w() instanceof TypeParameterDescriptor);
    }

    public SpecialTypes4(KotlinType4 kotlinType4, boolean z9) {
        this.f2329i = kotlinType4;
        this.f2330j = z9;
    }
}
