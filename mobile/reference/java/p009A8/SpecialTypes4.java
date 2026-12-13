package p009A8;

import p019B8.NewCapturedType;
import p019B8.NewKotlinTypeChecker3;
import p019B8.utils;
import p049E8.InterfaceC0507e;
import p098J7.ClassifierDescriptor;
import p098J7.TypeParameterDescriptor;
import p128M7.TypeParameterDescriptorImpl;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: A8.p, reason: use source file name */
/* JADX INFO: compiled from: SpecialTypes.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class SpecialTypes4 extends SpecialTypes5 implements TypeCapabilities3, InterfaceC0507e {

    /* JADX INFO: renamed from: k */
    public static final a f411k = new a(null);

    /* JADX INFO: renamed from: i */
    public final KotlinType4 f412i;

    /* JADX INFO: renamed from: j */
    public final boolean f413j;

    /* JADX INFO: renamed from: A8.p$a */
    /* JADX INFO: compiled from: SpecialTypes.kt */
    public static final class a {
        public a() {
        }

        /* JADX INFO: renamed from: c */
        public static /* synthetic */ SpecialTypes4 m524c(a aVar, KotlinType5 kotlinType5, boolean z9, boolean z10, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                z9 = false;
            }
            if ((i10 & 4) != 0) {
                z10 = false;
            }
            return aVar.m526b(kotlinType5, z9, z10);
        }

        /* JADX INFO: renamed from: a */
        public final boolean m525a(KotlinType5 kotlinType5) {
            return (kotlinType5.mo253J0() instanceof utils) || (kotlinType5.mo253J0().mo290r() instanceof TypeParameterDescriptor) || (kotlinType5 instanceof NewCapturedType) || (kotlinType5 instanceof StubTypes);
        }

        /* JADX INFO: renamed from: b */
        public final SpecialTypes4 m526b(KotlinType5 type, boolean z9, boolean z10) {
            Intrinsics3.m34267g(type, "type");
            if (type instanceof SpecialTypes4) {
                return (SpecialTypes4) type;
            }
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (!z10 && !m527d(type, z9)) {
                return null;
            }
            if (type instanceof KotlinType) {
                KotlinType kotlinType = (KotlinType) type;
                Intrinsics3.m34262b(kotlinType.m256R0().mo253J0(), kotlinType.m257S0().mo253J0());
            }
            return new SpecialTypes4(flexibleTypes2.m273c(type).mo262N0(false), z9, defaultConstructorMarker);
        }

        /* JADX INFO: renamed from: d */
        public final boolean m527d(KotlinType5 kotlinType5, boolean z9) {
            if (!m525a(kotlinType5)) {
                return false;
            }
            if (kotlinType5 instanceof StubTypes) {
                return TypeUtils.m580l(kotlinType5);
            }
            ClassifierDescriptor classifierDescriptorMo290r = kotlinType5.mo253J0().mo290r();
            TypeParameterDescriptorImpl typeParameterDescriptorImpl = classifierDescriptorMo290r instanceof TypeParameterDescriptorImpl ? (TypeParameterDescriptorImpl) classifierDescriptorMo290r : null;
            if (typeParameterDescriptorImpl == null || typeParameterDescriptorImpl.m7984Q0()) {
                return (z9 && (kotlinType5.mo253J0().mo290r() instanceof TypeParameterDescriptor)) ? TypeUtils.m580l(kotlinType5) : !NewKotlinTypeChecker3.f586a.m896a(kotlinType5);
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

    @Override // p009A8.TypeCapabilities3
    /* JADX INFO: renamed from: A0 */
    public KotlinType2 mo260A0(KotlinType2 replacement) {
        Intrinsics3.m34267g(replacement, "replacement");
        return SpecialTypes2.m337e(replacement.mo296M0(), this.f413j);
    }

    @Override // p009A8.SpecialTypes5, p009A8.KotlinType2
    /* JADX INFO: renamed from: K0 */
    public boolean mo254K0() {
        return false;
    }

    @Override // p009A8.KotlinType5
    /* JADX INFO: renamed from: Q0 */
    public KotlinType4 mo262N0(boolean z9) {
        return z9 ? mo328S0().mo262N0(z9) : this;
    }

    @Override // p009A8.KotlinType5
    /* JADX INFO: renamed from: R0 */
    public KotlinType4 mo264P0(TypeAttributes2 newAttributes) {
        Intrinsics3.m34267g(newAttributes, "newAttributes");
        return new SpecialTypes4(mo328S0().mo264P0(newAttributes), this.f413j);
    }

    @Override // p009A8.SpecialTypes5
    /* JADX INFO: renamed from: S0 */
    public KotlinType4 mo328S0() {
        return this.f412i;
    }

    /* JADX INFO: renamed from: V0 */
    public final KotlinType4 m522V0() {
        return this.f412i;
    }

    @Override // p009A8.SpecialTypes5
    /* JADX INFO: renamed from: W0, reason: merged with bridge method [inline-methods] */
    public SpecialTypes4 mo321U0(KotlinType4 delegate) {
        Intrinsics3.m34267g(delegate, "delegate");
        return new SpecialTypes4(delegate, this.f413j);
    }

    @Override // p009A8.KotlinType4
    public String toString() {
        return mo328S0() + " & Any";
    }

    @Override // p009A8.TypeCapabilities3
    /* JADX INFO: renamed from: u0 */
    public boolean mo267u0() {
        return (mo328S0().mo253J0() instanceof utils) || (mo328S0().mo253J0().mo290r() instanceof TypeParameterDescriptor);
    }

    public SpecialTypes4(KotlinType4 kotlinType4, boolean z9) {
        this.f412i = kotlinType4;
        this.f413j = z9;
    }
}
