package p009A8;

import java.util.List;
import p019B8.KotlinTypeRefiner;
import p019B8.NewKotlinTypeChecker5;
import p049E8.InterfaceC0511i;
import p108K7.Annotations2;
import p108K7.Annotations3;
import p489t8.MemberScope3;
import p568kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: A8.G, reason: use source file name */
/* JADX INFO: compiled from: KotlinType.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class KotlinType2 implements Annotations2, InterfaceC0511i {

    /* JADX INFO: renamed from: e */
    public int f286e;

    public KotlinType2() {
    }

    /* JADX INFO: renamed from: G0 */
    public final int m295G0() {
        return KotlinType3.m314a(this) ? super.hashCode() : (((mo253J0().hashCode() * 31) + mo251H0().hashCode()) * 31) + (mo254K0() ? 1 : 0);
    }

    /* JADX INFO: renamed from: H0 */
    public abstract List<TypeProjection> mo251H0();

    /* JADX INFO: renamed from: I0 */
    public abstract TypeAttributes2 mo252I0();

    /* JADX INFO: renamed from: J0 */
    public abstract TypeConstructor mo253J0();

    /* JADX INFO: renamed from: K0 */
    public abstract boolean mo254K0();

    /* JADX INFO: renamed from: L0 */
    public abstract KotlinType2 mo261L0(KotlinTypeRefiner kotlinTypeRefiner);

    /* JADX INFO: renamed from: M0 */
    public abstract KotlinType5 mo296M0();

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KotlinType2)) {
            return false;
        }
        KotlinType2 kotlinType2 = (KotlinType2) obj;
        return mo254K0() == kotlinType2.mo254K0() && NewKotlinTypeChecker5.f589a.m966a(mo296M0(), kotlinType2.mo296M0());
    }

    @Override // p108K7.Annotations2
    public Annotations3 getAnnotations() {
        return AnnotationsTypeAttribute2.m500a(mo252I0());
    }

    public final int hashCode() {
        int i10 = this.f286e;
        if (i10 != 0) {
            return i10;
        }
        int iM295G0 = m295G0();
        this.f286e = iM295G0;
        return iM295G0;
    }

    /* JADX INFO: renamed from: p */
    public abstract MemberScope3 mo259p();

    public /* synthetic */ KotlinType2(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
