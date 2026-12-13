package p009A8;

import java.util.List;
import p489t8.MemberScope3;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: A8.y0, reason: use source file name */
/* JADX INFO: compiled from: KotlinType.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class KotlinType6 extends KotlinType2 {
    public KotlinType6() {
        super(null);
    }

    @Override // p009A8.KotlinType2
    /* JADX INFO: renamed from: H0 */
    public List<TypeProjection> mo251H0() {
        return mo317N0().mo251H0();
    }

    @Override // p009A8.KotlinType2
    /* JADX INFO: renamed from: I0 */
    public TypeAttributes2 mo252I0() {
        return mo317N0().mo252I0();
    }

    @Override // p009A8.KotlinType2
    /* JADX INFO: renamed from: J0 */
    public TypeConstructor mo253J0() {
        return mo317N0().mo253J0();
    }

    @Override // p009A8.KotlinType2
    /* JADX INFO: renamed from: K0 */
    public boolean mo254K0() {
        return mo317N0().mo254K0();
    }

    @Override // p009A8.KotlinType2
    /* JADX INFO: renamed from: M0 */
    public final KotlinType5 mo296M0() {
        KotlinType2 kotlinType2Mo317N0 = mo317N0();
        while (kotlinType2Mo317N0 instanceof KotlinType6) {
            kotlinType2Mo317N0 = ((KotlinType6) kotlinType2Mo317N0).mo317N0();
        }
        Intrinsics3.m34265e(kotlinType2Mo317N0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.UnwrappedType");
        return (KotlinType5) kotlinType2Mo317N0;
    }

    /* JADX INFO: renamed from: N0 */
    public abstract KotlinType2 mo317N0();

    /* JADX INFO: renamed from: O0 */
    public boolean mo318O0() {
        return true;
    }

    @Override // p009A8.KotlinType2
    /* JADX INFO: renamed from: p */
    public MemberScope3 mo259p() {
        return mo317N0().mo259p();
    }

    public String toString() {
        return mo318O0() ? mo317N0().toString() : "<Not computed yet>";
    }
}
