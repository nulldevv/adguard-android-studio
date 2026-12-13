package p337i7;

import p080I7.KotlinType;
import p080I7.KotlinType2;
import p080I7.KotlinType4;
import p080I7.KotlinType5;
import p080I7.KotlinTypeFactory;
import p080I7.SpecialTypes5;
import p080I7.TypeAttributes2;
import p080I7.TypeCapabilities;
import p080I7.TypeUtils;
import p080I7.TypeWithEnhancement4;
import p125N7.TypeUtils2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: i7.g, reason: use source file name */
/* JADX INFO: compiled from: typeEnhancement.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class typeEnhancement4 extends SpecialTypes5 implements TypeCapabilities {

    /* JADX INFO: renamed from: i */
    public final KotlinType4 f13964i;

    public typeEnhancement4(KotlinType4 delegate) {
        Intrinsics.m19859f(delegate, "delegate");
        this.f13964i = delegate;
    }

    @Override // p080I7.SpecialTypes5, p080I7.KotlinType2
    /* JADX INFO: renamed from: K0 */
    public boolean mo2486K0() {
        return false;
    }

    @Override // p080I7.KotlinType5
    /* JADX INFO: renamed from: Q0 */
    public KotlinType4 mo2493N0(boolean z9) {
        return z9 ? mo2558S0().mo2493N0(true) : this;
    }

    @Override // p080I7.SpecialTypes5
    /* JADX INFO: renamed from: S0 */
    public KotlinType4 mo2558S0() {
        return this.f13964i;
    }

    /* JADX INFO: renamed from: V0 */
    public final KotlinType4 m15699V0(KotlinType4 kotlinType4) {
        KotlinType4 kotlinType4Mo2493N0 = kotlinType4.mo2493N0(false);
        return !TypeUtils2.m4684t(kotlinType4) ? kotlinType4Mo2493N0 : new typeEnhancement4(kotlinType4Mo2493N0);
    }

    @Override // p080I7.KotlinType4
    /* JADX INFO: renamed from: W0, reason: merged with bridge method [inline-methods] */
    public typeEnhancement4 mo2495P0(TypeAttributes2 newAttributes) {
        Intrinsics.m19859f(newAttributes, "newAttributes");
        return new typeEnhancement4(mo2558S0().mo2495P0(newAttributes));
    }

    @Override // p080I7.SpecialTypes5
    /* JADX INFO: renamed from: X0, reason: merged with bridge method [inline-methods] */
    public typeEnhancement4 mo2551U0(KotlinType4 delegate) {
        Intrinsics.m19859f(delegate, "delegate");
        return new typeEnhancement4(delegate);
    }

    @Override // p080I7.TypeCapabilities3
    /* JADX INFO: renamed from: n0 */
    public KotlinType2 mo2498n0(KotlinType2 replacement) {
        Intrinsics.m19859f(replacement, "replacement");
        KotlinType5 kotlinType5Mo2526M0 = replacement.mo2526M0();
        if (!TypeUtils2.m4684t(kotlinType5Mo2526M0) && !TypeUtils.m2807l(kotlinType5Mo2526M0)) {
            return kotlinType5Mo2526M0;
        }
        if (kotlinType5Mo2526M0 instanceof KotlinType4) {
            return m15699V0((KotlinType4) kotlinType5Mo2526M0);
        }
        if (kotlinType5Mo2526M0 instanceof KotlinType) {
            KotlinType kotlinType = (KotlinType) kotlinType5Mo2526M0;
            return TypeWithEnhancement4.m2829d(KotlinTypeFactory.m2529d(m15699V0(kotlinType.m2488R0()), m15699V0(kotlinType.m2489S0())), TypeWithEnhancement4.m2826a(kotlinType5Mo2526M0));
        }
        throw new IllegalStateException(("Incorrect type: " + kotlinType5Mo2526M0).toString());
    }

    @Override // p080I7.TypeCapabilities3
    /* JADX INFO: renamed from: y0 */
    public boolean mo2499y0() {
        return true;
    }
}
