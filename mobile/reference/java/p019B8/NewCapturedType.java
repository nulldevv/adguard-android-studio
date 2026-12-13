package p019B8;

import java.util.List;
import p009A8.KotlinType4;
import p009A8.KotlinType5;
import p009A8.TypeAttributes2;
import p009A8.TypeProjection;
import p029C8.ErrorScopeKind;
import p029C8.ErrorUtils;
import p049E8.EnumC0504b;
import p049E8.InterfaceC0506d;
import p098J7.TypeParameterDescriptor;
import p334f7.Collections4;
import p489t8.MemberScope3;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: B8.i, reason: use source file name */
/* JADX INFO: compiled from: NewCapturedType.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class NewCapturedType extends KotlinType4 implements InterfaceC0506d {

    /* JADX INFO: renamed from: i */
    public final EnumC0504b f564i;

    /* JADX INFO: renamed from: j */
    public final NewCapturedType2 f565j;

    /* JADX INFO: renamed from: k */
    public final KotlinType5 f566k;

    /* JADX INFO: renamed from: l */
    public final TypeAttributes2 f567l;

    /* JADX INFO: renamed from: m */
    public final boolean f568m;

    /* JADX INFO: renamed from: n */
    public final boolean f569n;

    public /* synthetic */ NewCapturedType(EnumC0504b enumC0504b, NewCapturedType2 newCapturedType2, KotlinType5 kotlinType5, TypeAttributes2 typeAttributes2, boolean z9, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(enumC0504b, newCapturedType2, kotlinType5, (i10 & 8) != 0 ? TypeAttributes2.f335i.m411i() : typeAttributes2, (i10 & 16) != 0 ? false : z9, (i10 & 32) != 0 ? false : z10);
    }

    @Override // p009A8.KotlinType2
    /* JADX INFO: renamed from: H0 */
    public List<TypeProjection> mo251H0() {
        return Collections4.m28624m();
    }

    @Override // p009A8.KotlinType2
    /* JADX INFO: renamed from: I0 */
    public TypeAttributes2 mo252I0() {
        return this.f567l;
    }

    @Override // p009A8.KotlinType2
    /* JADX INFO: renamed from: K0 */
    public boolean mo254K0() {
        return this.f568m;
    }

    @Override // p009A8.KotlinType5
    /* JADX INFO: renamed from: R0 */
    public KotlinType4 mo264P0(TypeAttributes2 newAttributes) {
        Intrinsics3.m34267g(newAttributes, "newAttributes");
        return new NewCapturedType(this.f564i, mo253J0(), this.f566k, newAttributes, mo254K0(), this.f569n);
    }

    /* JADX INFO: renamed from: S0 */
    public final EnumC0504b m874S0() {
        return this.f564i;
    }

    @Override // p009A8.KotlinType2
    /* JADX INFO: renamed from: T0, reason: merged with bridge method [inline-methods] */
    public NewCapturedType2 mo253J0() {
        return this.f565j;
    }

    /* JADX INFO: renamed from: U0 */
    public final KotlinType5 m876U0() {
        return this.f566k;
    }

    /* JADX INFO: renamed from: V0 */
    public final boolean m877V0() {
        return this.f569n;
    }

    @Override // p009A8.KotlinType4
    /* JADX INFO: renamed from: W0, reason: merged with bridge method [inline-methods] */
    public NewCapturedType mo262N0(boolean z9) {
        return new NewCapturedType(this.f564i, mo253J0(), this.f566k, mo252I0(), z9, false, 32, null);
    }

    @Override // p009A8.KotlinType5
    /* JADX INFO: renamed from: X0, reason: merged with bridge method [inline-methods] */
    public NewCapturedType mo329T0(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics3.m34267g(kotlinTypeRefiner, "kotlinTypeRefiner");
        EnumC0504b enumC0504b = this.f564i;
        NewCapturedType2 newCapturedType2M885g = mo253J0().mo289q(kotlinTypeRefiner);
        KotlinType5 kotlinType5 = this.f566k;
        return new NewCapturedType(enumC0504b, newCapturedType2M885g, kotlinType5 != null ? kotlinTypeRefiner.mo486a(kotlinType5).mo296M0() : null, mo252I0(), mo254K0(), false, 32, null);
    }

    @Override // p009A8.KotlinType2
    /* JADX INFO: renamed from: p */
    public MemberScope3 mo259p() {
        return ErrorUtils.m1468a(ErrorScopeKind.CAPTURED_TYPE_SCOPE, true, new String[0]);
    }

    public NewCapturedType(EnumC0504b captureStatus, NewCapturedType2 constructor, KotlinType5 kotlinType5, TypeAttributes2 attributes, boolean z9, boolean z10) {
        Intrinsics3.m34267g(captureStatus, "captureStatus");
        Intrinsics3.m34267g(constructor, "constructor");
        Intrinsics3.m34267g(attributes, "attributes");
        this.f564i = captureStatus;
        this.f565j = constructor;
        this.f566k = kotlinType5;
        this.f567l = attributes;
        this.f568m = z9;
        this.f569n = z10;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NewCapturedType(EnumC0504b captureStatus, KotlinType5 kotlinType5, TypeProjection projection, TypeParameterDescriptor typeParameter) {
        Intrinsics3.m34267g(captureStatus, "captureStatus");
        Intrinsics3.m34267g(projection, "projection");
        Intrinsics3.m34267g(typeParameter, "typeParameter");
        TypeAttributes2 typeAttributes2 = null;
        boolean z9 = false;
        boolean z10 = false;
        this(captureStatus, new NewCapturedType2(projection, null, null, typeParameter, 6, null), kotlinType5, typeAttributes2, z9, z10, 56, null);
    }
}
