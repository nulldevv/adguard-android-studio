package p009A8;

import java.util.List;
import p019B8.KotlinTypeRefiner;
import p019B8.utils;
import p029C8.ErrorScopeKind;
import p029C8.ErrorUtils;
import p334f7.Collections4;
import p489t8.MemberScope3;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: A8.e, reason: use source file name */
/* JADX INFO: compiled from: StubTypes.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class StubTypes2 extends KotlinType4 {

    /* JADX INFO: renamed from: l */
    public static final a f337l = new a(null);

    /* JADX INFO: renamed from: i */
    public final utils f338i;

    /* JADX INFO: renamed from: j */
    public final boolean f339j;

    /* JADX INFO: renamed from: k */
    public final MemberScope3 f340k;

    /* JADX INFO: renamed from: A8.e$a */
    /* JADX INFO: compiled from: StubTypes.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public StubTypes2(utils originalTypeVariable, boolean z9) {
        Intrinsics3.m34267g(originalTypeVariable, "originalTypeVariable");
        this.f338i = originalTypeVariable;
        this.f339j = z9;
        this.f340k = ErrorUtils.m1469b(ErrorScopeKind.STUB_TYPE_SCOPE, originalTypeVariable.toString());
    }

    @Override // p009A8.KotlinType2
    /* JADX INFO: renamed from: H0 */
    public List<TypeProjection> mo251H0() {
        return Collections4.m28624m();
    }

    @Override // p009A8.KotlinType2
    /* JADX INFO: renamed from: I0 */
    public TypeAttributes2 mo252I0() {
        return TypeAttributes2.f335i.m411i();
    }

    @Override // p009A8.KotlinType2
    /* JADX INFO: renamed from: K0 */
    public boolean mo254K0() {
        return this.f339j;
    }

    @Override // p009A8.KotlinType5
    /* JADX INFO: renamed from: Q0 */
    public KotlinType4 mo262N0(boolean z9) {
        return z9 == mo254K0() ? this : mo353T0(z9);
    }

    @Override // p009A8.KotlinType5
    /* JADX INFO: renamed from: R0 */
    public KotlinType4 mo264P0(TypeAttributes2 newAttributes) {
        Intrinsics3.m34267g(newAttributes, "newAttributes");
        return this;
    }

    /* JADX INFO: renamed from: S0 */
    public final utils m412S0() {
        return this.f338i;
    }

    /* JADX INFO: renamed from: T0 */
    public abstract StubTypes2 mo353T0(boolean z9);

    @Override // p009A8.KotlinType5
    /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
    public StubTypes2 mo329T0(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics3.m34267g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // p009A8.KotlinType2
    /* JADX INFO: renamed from: p */
    public MemberScope3 mo259p() {
        return this.f340k;
    }
}
