package p080I7;

import ch.qos.logback.classic.spi.CallerData;
import p017B7.MemberScope3;
import p089J7.utils;
import p116M7.InterfaceC1001j;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: I7.X, reason: use source file name */
/* JADX INFO: compiled from: StubTypes.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class StubTypes extends StubTypes2 implements InterfaceC1001j {

    /* JADX INFO: renamed from: m */
    public final TypeConstructor f2236m;

    /* JADX INFO: renamed from: n */
    public final MemberScope3 f2237n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StubTypes(utils originalTypeVariable, boolean z9, TypeConstructor constructor) {
        super(originalTypeVariable, z9);
        Intrinsics.m19859f(originalTypeVariable, "originalTypeVariable");
        Intrinsics.m19859f(constructor, "constructor");
        this.f2236m = constructor;
        this.f2237n = originalTypeVariable.mo2519n().m4926i().mo2491o();
    }

    @Override // p080I7.KotlinType2
    /* JADX INFO: renamed from: J0 */
    public TypeConstructor mo2485J0() {
        return this.f2236m;
    }

    @Override // p080I7.StubTypes2
    /* JADX INFO: renamed from: T0 */
    public StubTypes2 mo2583T0(boolean z9) {
        return new StubTypes(m2641S0(), z9, mo2485J0());
    }

    @Override // p080I7.StubTypes2, p080I7.KotlinType2
    /* JADX INFO: renamed from: o */
    public MemberScope3 mo2491o() {
        return this.f2237n;
    }

    @Override // p080I7.KotlinType4
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Stub (BI): ");
        sb.append(m2641S0());
        sb.append(mo2486K0() ? CallerData.f8635NA : "");
        return sb.toString();
    }
}
