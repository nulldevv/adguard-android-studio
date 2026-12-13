package p089J7;

import java.util.List;
import p017B7.MemberScope3;
import p080I7.KotlinType4;
import p080I7.KotlinType5;
import p080I7.TypeAttributes2;
import p080I7.TypeProjection;
import p098K7.ErrorScopeKind;
import p098K7.ErrorUtils;
import p116M7.EnumC0993b;
import p116M7.InterfaceC0995d;
import p160R6.TypeParameterDescriptor;
import p386n6.Collections5;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: J7.i, reason: use source file name */
/* JADX INFO: compiled from: NewCapturedType.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class NewCapturedType extends KotlinType4 implements InterfaceC0995d {

    /* JADX INFO: renamed from: i */
    public final EnumC0993b f2462i;

    /* JADX INFO: renamed from: j */
    public final NewCapturedType2 f2463j;

    /* JADX INFO: renamed from: k */
    public final KotlinType5 f2464k;

    /* JADX INFO: renamed from: l */
    public final TypeAttributes2 f2465l;

    /* JADX INFO: renamed from: m */
    public final boolean f2466m;

    /* JADX INFO: renamed from: n */
    public final boolean f2467n;

    public /* synthetic */ NewCapturedType(EnumC0993b enumC0993b, NewCapturedType2 newCapturedType2, KotlinType5 kotlinType5, TypeAttributes2 typeAttributes2, boolean z9, boolean z10, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(enumC0993b, newCapturedType2, kotlinType5, (i9 & 8) != 0 ? TypeAttributes2.f2252i.m2640i() : typeAttributes2, (i9 & 16) != 0 ? false : z9, (i9 & 32) != 0 ? false : z10);
    }

    @Override // p080I7.KotlinType2
    /* JADX INFO: renamed from: H0 */
    public List<TypeProjection> mo2483H0() {
        return Collections5.m22325m();
    }

    @Override // p080I7.KotlinType2
    /* JADX INFO: renamed from: I0 */
    public TypeAttributes2 mo2484I0() {
        return this.f2465l;
    }

    @Override // p080I7.KotlinType2
    /* JADX INFO: renamed from: K0 */
    public boolean mo2486K0() {
        return this.f2466m;
    }

    @Override // p080I7.KotlinType5
    /* JADX INFO: renamed from: R0 */
    public KotlinType4 mo2495P0(TypeAttributes2 newAttributes) {
        Intrinsics.m19859f(newAttributes, "newAttributes");
        return new NewCapturedType(this.f2462i, mo2485J0(), this.f2464k, newAttributes, mo2486K0(), this.f2467n);
    }

    /* JADX INFO: renamed from: S0 */
    public final EnumC0993b m3060S0() {
        return this.f2462i;
    }

    @Override // p080I7.KotlinType2
    /* JADX INFO: renamed from: T0, reason: merged with bridge method [inline-methods] */
    public NewCapturedType2 mo2485J0() {
        return this.f2463j;
    }

    /* JADX INFO: renamed from: U0 */
    public final KotlinType5 m3062U0() {
        return this.f2464k;
    }

    /* JADX INFO: renamed from: V0 */
    public final boolean m3063V0() {
        return this.f2467n;
    }

    @Override // p080I7.KotlinType4
    /* JADX INFO: renamed from: W0, reason: merged with bridge method [inline-methods] */
    public NewCapturedType mo2493N0(boolean z9) {
        return new NewCapturedType(this.f2462i, mo2485J0(), this.f2464k, mo2484I0(), z9, false, 32, null);
    }

    @Override // p080I7.KotlinType5
    /* JADX INFO: renamed from: X0, reason: merged with bridge method [inline-methods] */
    public NewCapturedType mo2559T0(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.m19859f(kotlinTypeRefiner, "kotlinTypeRefiner");
        EnumC0993b enumC0993b = this.f2462i;
        NewCapturedType2 newCapturedType2M3071g = mo2485J0().mo2521p(kotlinTypeRefiner);
        KotlinType5 kotlinType5 = this.f2464k;
        return new NewCapturedType(enumC0993b, newCapturedType2M3071g, kotlinType5 != null ? kotlinTypeRefiner.mo2713a(kotlinType5).mo2526M0() : null, mo2484I0(), mo2486K0(), false, 32, null);
    }

    @Override // p080I7.KotlinType2
    /* JADX INFO: renamed from: o */
    public MemberScope3 mo2491o() {
        return ErrorUtils.m3453a(ErrorScopeKind.CAPTURED_TYPE_SCOPE, true, new String[0]);
    }

    public NewCapturedType(EnumC0993b captureStatus, NewCapturedType2 constructor, KotlinType5 kotlinType5, TypeAttributes2 attributes, boolean z9, boolean z10) {
        Intrinsics.m19859f(captureStatus, "captureStatus");
        Intrinsics.m19859f(constructor, "constructor");
        Intrinsics.m19859f(attributes, "attributes");
        this.f2462i = captureStatus;
        this.f2463j = constructor;
        this.f2464k = kotlinType5;
        this.f2465l = attributes;
        this.f2466m = z9;
        this.f2467n = z10;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NewCapturedType(EnumC0993b captureStatus, KotlinType5 kotlinType5, TypeProjection projection, TypeParameterDescriptor typeParameter) {
        Intrinsics.m19859f(captureStatus, "captureStatus");
        Intrinsics.m19859f(projection, "projection");
        Intrinsics.m19859f(typeParameter, "typeParameter");
        TypeAttributes2 typeAttributes2 = null;
        boolean z9 = false;
        boolean z10 = false;
        this(captureStatus, new NewCapturedType2(projection, null, null, typeParameter, 6, null), kotlinType5, typeAttributes2, z9, z10, 56, null);
    }
}
