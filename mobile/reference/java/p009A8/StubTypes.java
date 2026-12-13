package p009A8;

import ch.qos.logback.classic.spi.CallerData;
import p019B8.utils;
import p049E8.InterfaceC0512j;
import p489t8.MemberScope3;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: A8.X, reason: use source file name */
/* JADX INFO: compiled from: StubTypes.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class StubTypes extends StubTypes2 implements InterfaceC0512j {

    /* JADX INFO: renamed from: m */
    public final TypeConstructor f319m;

    /* JADX INFO: renamed from: n */
    public final MemberScope3 f320n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StubTypes(utils originalTypeVariable, boolean z9, TypeConstructor constructor) {
        super(originalTypeVariable, z9);
        Intrinsics3.m34267g(originalTypeVariable, "originalTypeVariable");
        Intrinsics3.m34267g(constructor, "constructor");
        this.f319m = constructor;
        this.f320n = originalTypeVariable.mo287o().m3985i().mo259p();
    }

    @Override // p009A8.KotlinType2
    /* JADX INFO: renamed from: J0 */
    public TypeConstructor mo253J0() {
        return this.f319m;
    }

    @Override // p009A8.StubTypes2
    /* JADX INFO: renamed from: T0 */
    public StubTypes2 mo353T0(boolean z9) {
        return new StubTypes(m412S0(), z9, mo253J0());
    }

    @Override // p009A8.StubTypes2, p009A8.KotlinType2
    /* JADX INFO: renamed from: p */
    public MemberScope3 mo259p() {
        return this.f320n;
    }

    @Override // p009A8.KotlinType4
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Stub (BI): ");
        sb.append(m412S0());
        sb.append(mo254K0() ? CallerData.f14938NA : "");
        return sb.toString();
    }
}
