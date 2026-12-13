package p019B8;

import p009A8.AbstractTypeChecker2;
import p009A8.AbstractTypeChecker3;
import p009A8.KotlinType2;
import p009A8.KotlinType5;
import p412m8.OverridingUtil;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: B8.m, reason: use source file name */
/* JADX INFO: compiled from: NewKotlinTypeChecker.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class NewKotlinTypeChecker2 implements NewKotlinTypeChecker {

    /* JADX INFO: renamed from: c */
    public final KotlinTypeRefiner f583c;

    /* JADX INFO: renamed from: d */
    public final KotlinTypePreparator f584d;

    /* JADX INFO: renamed from: e */
    public final OverridingUtil f585e;

    public NewKotlinTypeChecker2(KotlinTypeRefiner kotlinTypeRefiner, KotlinTypePreparator kotlinTypePreparator) {
        Intrinsics3.m34267g(kotlinTypeRefiner, "kotlinTypeRefiner");
        Intrinsics3.m34267g(kotlinTypePreparator, "kotlinTypePreparator");
        this.f583c = kotlinTypeRefiner;
        this.f584d = kotlinTypePreparator;
        OverridingUtil overridingUtilM35241m = OverridingUtil.m35241m(mo890d());
        Intrinsics3.m34266f(overridingUtilM35241m, "createWithTypeRefiner(...)");
        this.f585e = overridingUtilM35241m;
    }

    @Override // p019B8.NewKotlinTypeChecker
    /* JADX INFO: renamed from: a */
    public OverridingUtil mo889a() {
        return this.f585e;
    }

    @Override // p019B8.KotlinTypeChecker
    /* JADX INFO: renamed from: b */
    public boolean mo858b(KotlinType2 subtype, KotlinType2 supertype) {
        Intrinsics3.m34267g(subtype, "subtype");
        Intrinsics3.m34267g(supertype, "supertype");
        return m894g(ClassicTypeCheckerState.m777b(true, false, null, m893f(), mo890d(), 6, null), subtype.mo296M0(), supertype.mo296M0());
    }

    @Override // p019B8.KotlinTypeChecker
    /* JADX INFO: renamed from: c */
    public boolean mo859c(KotlinType2 a10, KotlinType2 b10) {
        Intrinsics3.m34267g(a10, "a");
        Intrinsics3.m34267g(b10, "b");
        return m892e(ClassicTypeCheckerState.m777b(false, false, null, m893f(), mo890d(), 6, null), a10.mo296M0(), b10.mo296M0());
    }

    @Override // p019B8.NewKotlinTypeChecker
    /* JADX INFO: renamed from: d */
    public KotlinTypeRefiner mo890d() {
        return this.f583c;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m892e(AbstractTypeChecker3 abstractTypeChecker3, KotlinType5 a10, KotlinType5 b10) {
        Intrinsics3.m34267g(abstractTypeChecker3, "<this>");
        Intrinsics3.m34267g(a10, "a");
        Intrinsics3.m34267g(b10, "b");
        return AbstractTypeChecker2.f341a.m427k(abstractTypeChecker3, a10, b10);
    }

    /* JADX INFO: renamed from: f */
    public KotlinTypePreparator m893f() {
        return this.f584d;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m894g(AbstractTypeChecker3 abstractTypeChecker3, KotlinType5 subType, KotlinType5 superType) {
        Intrinsics3.m34267g(abstractTypeChecker3, "<this>");
        Intrinsics3.m34267g(subType, "subType");
        Intrinsics3.m34267g(superType, "superType");
        return AbstractTypeChecker2.m420t(AbstractTypeChecker2.f341a, abstractTypeChecker3, subType, superType, false, 8, null);
    }

    public /* synthetic */ NewKotlinTypeChecker2(KotlinTypeRefiner kotlinTypeRefiner, KotlinTypePreparator kotlinTypePreparator, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(kotlinTypeRefiner, (i10 & 2) != 0 ? KotlinTypePreparator.a.f561a : kotlinTypePreparator);
    }
}
