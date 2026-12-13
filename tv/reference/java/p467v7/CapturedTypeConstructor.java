package p467v7;

import ch.qos.logback.classic.spi.CallerData;
import ch.qos.logback.core.CoreConstants;
import java.util.List;
import p017B7.MemberScope3;
import p080I7.KotlinType4;
import p080I7.TypeAttributes2;
import p080I7.TypeProjection;
import p089J7.KotlinTypeRefiner;
import p098K7.ErrorScopeKind;
import p098K7.ErrorUtils;
import p116M7.InterfaceC0995d;
import p386n6.Collections5;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: v7.a, reason: use source file name */
/* JADX INFO: compiled from: CapturedTypeConstructor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class CapturedTypeConstructor extends KotlinType4 implements InterfaceC0995d {

    /* JADX INFO: renamed from: i */
    public final TypeProjection f21158i;

    /* JADX INFO: renamed from: j */
    public final CapturedTypeConstructor2 f21159j;

    /* JADX INFO: renamed from: k */
    public final boolean f21160k;

    /* JADX INFO: renamed from: l */
    public final TypeAttributes2 f21161l;

    public /* synthetic */ CapturedTypeConstructor(TypeProjection typeProjection, CapturedTypeConstructor2 capturedTypeConstructor2, boolean z9, TypeAttributes2 typeAttributes2, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(typeProjection, (i9 & 2) != 0 ? new CapturedTypeConstructor3(typeProjection) : capturedTypeConstructor2, (i9 & 4) != 0 ? false : z9, (i9 & 8) != 0 ? TypeAttributes2.f2252i.m2640i() : typeAttributes2);
    }

    @Override // p080I7.KotlinType2
    /* JADX INFO: renamed from: H0 */
    public List<TypeProjection> mo2483H0() {
        return Collections5.m22325m();
    }

    @Override // p080I7.KotlinType2
    /* JADX INFO: renamed from: I0 */
    public TypeAttributes2 mo2484I0() {
        return this.f21161l;
    }

    @Override // p080I7.KotlinType2
    /* JADX INFO: renamed from: K0 */
    public boolean mo2486K0() {
        return this.f21160k;
    }

    @Override // p080I7.KotlinType5
    /* JADX INFO: renamed from: R0 */
    public KotlinType4 mo2495P0(TypeAttributes2 newAttributes) {
        Intrinsics.m19859f(newAttributes, "newAttributes");
        return new CapturedTypeConstructor(this.f21158i, mo2485J0(), mo2486K0(), newAttributes);
    }

    @Override // p080I7.KotlinType2
    /* JADX INFO: renamed from: S0, reason: merged with bridge method [inline-methods] */
    public CapturedTypeConstructor2 mo2485J0() {
        return this.f21159j;
    }

    @Override // p080I7.KotlinType4
    /* JADX INFO: renamed from: T0, reason: merged with bridge method [inline-methods] */
    public CapturedTypeConstructor mo2493N0(boolean z9) {
        return z9 == mo2486K0() ? this : new CapturedTypeConstructor(this.f21158i, mo2485J0(), z9, mo2484I0());
    }

    @Override // p080I7.KotlinType5
    /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
    public CapturedTypeConstructor mo2559T0(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.m19859f(kotlinTypeRefiner, "kotlinTypeRefiner");
        TypeProjection typeProjectionMo2576p = this.f21158i.mo2576p(kotlinTypeRefiner);
        Intrinsics.m19858e(typeProjectionMo2576p, "refine(...)");
        return new CapturedTypeConstructor(typeProjectionMo2576p, mo2485J0(), mo2486K0(), mo2484I0());
    }

    @Override // p080I7.KotlinType2
    /* JADX INFO: renamed from: o */
    public MemberScope3 mo2491o() {
        return ErrorUtils.m3453a(ErrorScopeKind.CAPTURED_TYPE_SCOPE, true, new String[0]);
    }

    @Override // p080I7.KotlinType4
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Captured(");
        sb.append(this.f21158i);
        sb.append(CoreConstants.RIGHT_PARENTHESIS_CHAR);
        sb.append(mo2486K0() ? CallerData.f8635NA : "");
        return sb.toString();
    }

    public CapturedTypeConstructor(TypeProjection typeProjection, CapturedTypeConstructor2 constructor, boolean z9, TypeAttributes2 attributes) {
        Intrinsics.m19859f(typeProjection, "typeProjection");
        Intrinsics.m19859f(constructor, "constructor");
        Intrinsics.m19859f(attributes, "attributes");
        this.f21158i = typeProjection;
        this.f21159j = constructor;
        this.f21160k = z9;
        this.f21161l = attributes;
    }
}
