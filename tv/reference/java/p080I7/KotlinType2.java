package p080I7;

import java.util.List;
import p017B7.MemberScope3;
import p089J7.KotlinTypeRefiner;
import p089J7.NewKotlinTypeChecker5;
import p116M7.InterfaceC1000i;
import p169S6.Annotations2;
import p169S6.Annotations3;
import p522kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: I7.G, reason: use source file name */
/* JADX INFO: compiled from: KotlinType.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class KotlinType2 implements Annotations2, InterfaceC1000i {

    /* JADX INFO: renamed from: e */
    public int f2203e;

    public KotlinType2() {
    }

    /* JADX INFO: renamed from: G0 */
    public final int m2525G0() {
        return KotlinType3.m2544a(this) ? super.hashCode() : (((mo2485J0().hashCode() * 31) + mo2483H0().hashCode()) * 31) + (mo2486K0() ? 1 : 0);
    }

    /* JADX INFO: renamed from: H0 */
    public abstract List<TypeProjection> mo2483H0();

    /* JADX INFO: renamed from: I0 */
    public abstract TypeAttributes2 mo2484I0();

    /* JADX INFO: renamed from: J0 */
    public abstract TypeConstructor mo2485J0();

    /* JADX INFO: renamed from: K0 */
    public abstract boolean mo2486K0();

    /* JADX INFO: renamed from: L0 */
    public abstract KotlinType2 mo2492L0(KotlinTypeRefiner kotlinTypeRefiner);

    /* JADX INFO: renamed from: M0 */
    public abstract KotlinType5 mo2526M0();

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KotlinType2)) {
            return false;
        }
        KotlinType2 kotlinType2 = (KotlinType2) obj;
        return mo2486K0() == kotlinType2.mo2486K0() && NewKotlinTypeChecker5.f2487a.m3152a(mo2526M0(), kotlinType2.mo2526M0());
    }

    @Override // p169S6.Annotations2
    public Annotations3 getAnnotations() {
        return AnnotationsTypeAttribute2.m2727a(mo2484I0());
    }

    public final int hashCode() {
        int i9 = this.f2203e;
        if (i9 != 0) {
            return i9;
        }
        int iM2525G0 = m2525G0();
        this.f2203e = iM2525G0;
        return iM2525G0;
    }

    /* JADX INFO: renamed from: o */
    public abstract MemberScope3 mo2491o();

    public /* synthetic */ KotlinType2(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
