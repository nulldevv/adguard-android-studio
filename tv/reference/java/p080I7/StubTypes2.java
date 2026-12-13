package p080I7;

import java.util.List;
import p017B7.MemberScope3;
import p089J7.KotlinTypeRefiner;
import p089J7.utils;
import p098K7.ErrorScopeKind;
import p098K7.ErrorUtils;
import p386n6.Collections5;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: I7.e, reason: use source file name */
/* JADX INFO: compiled from: StubTypes.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class StubTypes2 extends KotlinType4 {

    /* JADX INFO: renamed from: l */
    public static final a f2254l = new a(null);

    /* JADX INFO: renamed from: i */
    public final utils f2255i;

    /* JADX INFO: renamed from: j */
    public final boolean f2256j;

    /* JADX INFO: renamed from: k */
    public final MemberScope3 f2257k;

    /* JADX INFO: renamed from: I7.e$a */
    /* JADX INFO: compiled from: StubTypes.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public StubTypes2(utils originalTypeVariable, boolean z9) {
        Intrinsics.m19859f(originalTypeVariable, "originalTypeVariable");
        this.f2255i = originalTypeVariable;
        this.f2256j = z9;
        this.f2257k = ErrorUtils.m3454b(ErrorScopeKind.STUB_TYPE_SCOPE, originalTypeVariable.toString());
    }

    @Override // p080I7.KotlinType2
    /* JADX INFO: renamed from: H0 */
    public List<TypeProjection> mo2483H0() {
        return Collections5.m22325m();
    }

    @Override // p080I7.KotlinType2
    /* JADX INFO: renamed from: I0 */
    public TypeAttributes2 mo2484I0() {
        return TypeAttributes2.f2252i.m2640i();
    }

    @Override // p080I7.KotlinType2
    /* JADX INFO: renamed from: K0 */
    public boolean mo2486K0() {
        return this.f2256j;
    }

    @Override // p080I7.KotlinType5
    /* JADX INFO: renamed from: Q0 */
    public KotlinType4 mo2493N0(boolean z9) {
        return z9 == mo2486K0() ? this : mo2583T0(z9);
    }

    @Override // p080I7.KotlinType5
    /* JADX INFO: renamed from: R0 */
    public KotlinType4 mo2495P0(TypeAttributes2 newAttributes) {
        Intrinsics.m19859f(newAttributes, "newAttributes");
        return this;
    }

    /* JADX INFO: renamed from: S0 */
    public final utils m2641S0() {
        return this.f2255i;
    }

    /* JADX INFO: renamed from: T0 */
    public abstract StubTypes2 mo2583T0(boolean z9);

    @Override // p080I7.KotlinType5
    /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
    public StubTypes2 mo2559T0(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.m19859f(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // p080I7.KotlinType2
    /* JADX INFO: renamed from: o */
    public MemberScope3 mo2491o() {
        return this.f2257k;
    }
}
