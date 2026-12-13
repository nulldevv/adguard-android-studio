package p269a8;

import p009A8.KotlinType;
import p009A8.KotlinType2;
import p009A8.KotlinType4;
import p009A8.KotlinType5;
import p009A8.KotlinTypeFactory;
import p009A8.SpecialTypes5;
import p009A8.TypeAttributes2;
import p009A8.TypeCapabilities;
import p009A8.TypeUtils;
import p009A8.TypeWithEnhancement4;
import p059F8.TypeUtils2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: a8.g, reason: use source file name */
/* JADX INFO: compiled from: typeEnhancement.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class typeEnhancement4 extends SpecialTypes5 implements TypeCapabilities {

    /* JADX INFO: renamed from: i */
    public final KotlinType4 f12957i;

    public typeEnhancement4(KotlinType4 delegate) {
        Intrinsics3.m34267g(delegate, "delegate");
        this.f12957i = delegate;
    }

    @Override // p009A8.TypeCapabilities3
    /* JADX INFO: renamed from: A0 */
    public KotlinType2 mo260A0(KotlinType2 replacement) {
        Intrinsics3.m34267g(replacement, "replacement");
        KotlinType5 kotlinType5Mo296M0 = replacement.mo296M0();
        if (!TypeUtils2.m3313t(kotlinType5Mo296M0) && !TypeUtils.m580l(kotlinType5Mo296M0)) {
            return kotlinType5Mo296M0;
        }
        if (kotlinType5Mo296M0 instanceof KotlinType4) {
            return m14464V0((KotlinType4) kotlinType5Mo296M0);
        }
        if (kotlinType5Mo296M0 instanceof KotlinType) {
            KotlinType kotlinType = (KotlinType) kotlinType5Mo296M0;
            return TypeWithEnhancement4.m602d(KotlinTypeFactory.m299d(m14464V0(kotlinType.m256R0()), m14464V0(kotlinType.m257S0())), TypeWithEnhancement4.m599a(kotlinType5Mo296M0));
        }
        throw new IllegalStateException(("Incorrect type: " + kotlinType5Mo296M0).toString());
    }

    @Override // p009A8.SpecialTypes5, p009A8.KotlinType2
    /* JADX INFO: renamed from: K0 */
    public boolean mo254K0() {
        return false;
    }

    @Override // p009A8.KotlinType5
    /* JADX INFO: renamed from: Q0 */
    public KotlinType4 mo262N0(boolean z9) {
        return z9 ? mo328S0().mo262N0(true) : this;
    }

    @Override // p009A8.SpecialTypes5
    /* JADX INFO: renamed from: S0 */
    public KotlinType4 mo328S0() {
        return this.f12957i;
    }

    /* JADX INFO: renamed from: V0 */
    public final KotlinType4 m14464V0(KotlinType4 kotlinType4) {
        KotlinType4 kotlinType4Mo262N0 = kotlinType4.mo262N0(false);
        return !TypeUtils2.m3313t(kotlinType4) ? kotlinType4Mo262N0 : new typeEnhancement4(kotlinType4Mo262N0);
    }

    @Override // p009A8.KotlinType4
    /* JADX INFO: renamed from: W0, reason: merged with bridge method [inline-methods] */
    public typeEnhancement4 mo264P0(TypeAttributes2 newAttributes) {
        Intrinsics3.m34267g(newAttributes, "newAttributes");
        return new typeEnhancement4(mo328S0().mo264P0(newAttributes));
    }

    @Override // p009A8.SpecialTypes5
    /* JADX INFO: renamed from: X0, reason: merged with bridge method [inline-methods] */
    public typeEnhancement4 mo321U0(KotlinType4 delegate) {
        Intrinsics3.m34267g(delegate, "delegate");
        return new typeEnhancement4(delegate);
    }

    @Override // p009A8.TypeCapabilities3
    /* JADX INFO: renamed from: u0 */
    public boolean mo267u0() {
        return true;
    }
}
