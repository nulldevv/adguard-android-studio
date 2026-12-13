package p080I7;

import java.util.List;
import p017B7.MemberScope3;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: I7.y0, reason: use source file name */
/* JADX INFO: compiled from: KotlinType.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class KotlinType6 extends KotlinType2 {
    public KotlinType6() {
        super(null);
    }

    @Override // p080I7.KotlinType2
    /* JADX INFO: renamed from: H0 */
    public List<TypeProjection> mo2483H0() {
        return mo2547N0().mo2483H0();
    }

    @Override // p080I7.KotlinType2
    /* JADX INFO: renamed from: I0 */
    public TypeAttributes2 mo2484I0() {
        return mo2547N0().mo2484I0();
    }

    @Override // p080I7.KotlinType2
    /* JADX INFO: renamed from: J0 */
    public TypeConstructor mo2485J0() {
        return mo2547N0().mo2485J0();
    }

    @Override // p080I7.KotlinType2
    /* JADX INFO: renamed from: K0 */
    public boolean mo2486K0() {
        return mo2547N0().mo2486K0();
    }

    @Override // p080I7.KotlinType2
    /* JADX INFO: renamed from: M0 */
    public final KotlinType5 mo2526M0() {
        KotlinType2 kotlinType2Mo2547N0 = mo2547N0();
        while (kotlinType2Mo2547N0 instanceof KotlinType6) {
            kotlinType2Mo2547N0 = ((KotlinType6) kotlinType2Mo2547N0).mo2547N0();
        }
        Intrinsics.m19857d(kotlinType2Mo2547N0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.UnwrappedType");
        return (KotlinType5) kotlinType2Mo2547N0;
    }

    /* JADX INFO: renamed from: N0 */
    public abstract KotlinType2 mo2547N0();

    /* JADX INFO: renamed from: O0 */
    public boolean mo2548O0() {
        return true;
    }

    @Override // p080I7.KotlinType2
    /* JADX INFO: renamed from: o */
    public MemberScope3 mo2491o() {
        return mo2547N0().mo2491o();
    }

    public String toString() {
        return mo2548O0() ? mo2547N0().toString() : "<Not computed yet>";
    }
}
