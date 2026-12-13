package p423n8;

import ch.qos.logback.classic.spi.CallerData;
import ch.qos.logback.core.CoreConstants;
import java.util.List;
import p009A8.KotlinType4;
import p009A8.TypeAttributes2;
import p009A8.TypeProjection;
import p019B8.KotlinTypeRefiner;
import p029C8.ErrorScopeKind;
import p029C8.ErrorUtils;
import p049E8.InterfaceC0506d;
import p334f7.Collections4;
import p489t8.MemberScope3;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: n8.a, reason: use source file name */
/* JADX INFO: compiled from: CapturedTypeConstructor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class CapturedTypeConstructor extends KotlinType4 implements InterfaceC0506d {

    /* JADX INFO: renamed from: i */
    public final TypeProjection f37638i;

    /* JADX INFO: renamed from: j */
    public final CapturedTypeConstructor2 f37639j;

    /* JADX INFO: renamed from: k */
    public final boolean f37640k;

    /* JADX INFO: renamed from: l */
    public final TypeAttributes2 f37641l;

    public /* synthetic */ CapturedTypeConstructor(TypeProjection typeProjection, CapturedTypeConstructor2 capturedTypeConstructor2, boolean z9, TypeAttributes2 typeAttributes2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(typeProjection, (i10 & 2) != 0 ? new CapturedTypeConstructor3(typeProjection) : capturedTypeConstructor2, (i10 & 4) != 0 ? false : z9, (i10 & 8) != 0 ? TypeAttributes2.f335i.m411i() : typeAttributes2);
    }

    @Override // p009A8.KotlinType2
    /* JADX INFO: renamed from: H0 */
    public List<TypeProjection> mo251H0() {
        return Collections4.m28624m();
    }

    @Override // p009A8.KotlinType2
    /* JADX INFO: renamed from: I0 */
    public TypeAttributes2 mo252I0() {
        return this.f37641l;
    }

    @Override // p009A8.KotlinType2
    /* JADX INFO: renamed from: K0 */
    public boolean mo254K0() {
        return this.f37640k;
    }

    @Override // p009A8.KotlinType5
    /* JADX INFO: renamed from: R0 */
    public KotlinType4 mo264P0(TypeAttributes2 newAttributes) {
        Intrinsics3.m34267g(newAttributes, "newAttributes");
        return new CapturedTypeConstructor(this.f37638i, mo253J0(), mo254K0(), newAttributes);
    }

    @Override // p009A8.KotlinType2
    /* JADX INFO: renamed from: S0, reason: merged with bridge method [inline-methods] */
    public CapturedTypeConstructor2 mo253J0() {
        return this.f37639j;
    }

    @Override // p009A8.KotlinType4
    /* JADX INFO: renamed from: T0, reason: merged with bridge method [inline-methods] */
    public CapturedTypeConstructor mo262N0(boolean z9) {
        return z9 == mo254K0() ? this : new CapturedTypeConstructor(this.f37638i, mo253J0(), z9, mo252I0());
    }

    @Override // p009A8.KotlinType5
    /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
    public CapturedTypeConstructor mo329T0(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics3.m34267g(kotlinTypeRefiner, "kotlinTypeRefiner");
        TypeProjection typeProjectionMo346q = this.f37638i.mo346q(kotlinTypeRefiner);
        Intrinsics3.m34266f(typeProjectionMo346q, "refine(...)");
        return new CapturedTypeConstructor(typeProjectionMo346q, mo253J0(), mo254K0(), mo252I0());
    }

    @Override // p009A8.KotlinType2
    /* JADX INFO: renamed from: p */
    public MemberScope3 mo259p() {
        return ErrorUtils.m1468a(ErrorScopeKind.CAPTURED_TYPE_SCOPE, true, new String[0]);
    }

    @Override // p009A8.KotlinType4
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Captured(");
        sb.append(this.f37638i);
        sb.append(CoreConstants.RIGHT_PARENTHESIS_CHAR);
        sb.append(mo254K0() ? CallerData.f14938NA : "");
        return sb.toString();
    }

    public CapturedTypeConstructor(TypeProjection typeProjection, CapturedTypeConstructor2 constructor, boolean z9, TypeAttributes2 attributes) {
        Intrinsics3.m34267g(typeProjection, "typeProjection");
        Intrinsics3.m34267g(constructor, "constructor");
        Intrinsics3.m34267g(attributes, "attributes");
        this.f37638i = typeProjection;
        this.f37639j = constructor;
        this.f37640k = z9;
        this.f37641l = attributes;
    }
}
