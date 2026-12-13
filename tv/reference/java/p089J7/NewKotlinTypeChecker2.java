package p089J7;

import p080I7.AbstractTypeChecker2;
import p080I7.AbstractTypeChecker3;
import p080I7.KotlinType2;
import p080I7.KotlinType5;
import p457u7.OverridingUtil;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: J7.m, reason: use source file name */
/* JADX INFO: compiled from: NewKotlinTypeChecker.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class NewKotlinTypeChecker2 implements NewKotlinTypeChecker {

    /* JADX INFO: renamed from: c */
    public final KotlinTypeRefiner f2481c;

    /* JADX INFO: renamed from: d */
    public final KotlinTypePreparator f2482d;

    /* JADX INFO: renamed from: e */
    public final OverridingUtil f2483e;

    public NewKotlinTypeChecker2(KotlinTypeRefiner kotlinTypeRefiner, KotlinTypePreparator kotlinTypePreparator) {
        Intrinsics.m19859f(kotlinTypeRefiner, "kotlinTypeRefiner");
        Intrinsics.m19859f(kotlinTypePreparator, "kotlinTypePreparator");
        this.f2481c = kotlinTypeRefiner;
        this.f2482d = kotlinTypePreparator;
        OverridingUtil overridingUtilM25368m = OverridingUtil.m25368m(mo3076d());
        Intrinsics.m19858e(overridingUtilM25368m, "createWithTypeRefiner(...)");
        this.f2483e = overridingUtilM25368m;
    }

    @Override // p089J7.NewKotlinTypeChecker
    /* JADX INFO: renamed from: a */
    public OverridingUtil mo3075a() {
        return this.f2483e;
    }

    @Override // p089J7.KotlinTypeChecker
    /* JADX INFO: renamed from: b */
    public boolean mo3044b(KotlinType2 a9, KotlinType2 b9) {
        Intrinsics.m19859f(a9, "a");
        Intrinsics.m19859f(b9, "b");
        return m3078e(ClassicTypeCheckerState.m2963b(false, false, null, m3079f(), mo3076d(), 6, null), a9.mo2526M0(), b9.mo2526M0());
    }

    @Override // p089J7.KotlinTypeChecker
    /* JADX INFO: renamed from: c */
    public boolean mo3045c(KotlinType2 subtype, KotlinType2 supertype) {
        Intrinsics.m19859f(subtype, "subtype");
        Intrinsics.m19859f(supertype, "supertype");
        return m3080g(ClassicTypeCheckerState.m2963b(true, false, null, m3079f(), mo3076d(), 6, null), subtype.mo2526M0(), supertype.mo2526M0());
    }

    @Override // p089J7.NewKotlinTypeChecker
    /* JADX INFO: renamed from: d */
    public KotlinTypeRefiner mo3076d() {
        return this.f2481c;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m3078e(AbstractTypeChecker3 abstractTypeChecker3, KotlinType5 a9, KotlinType5 b9) {
        Intrinsics.m19859f(abstractTypeChecker3, "<this>");
        Intrinsics.m19859f(a9, "a");
        Intrinsics.m19859f(b9, "b");
        return AbstractTypeChecker2.f2258a.m2656k(abstractTypeChecker3, a9, b9);
    }

    /* JADX INFO: renamed from: f */
    public KotlinTypePreparator m3079f() {
        return this.f2482d;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m3080g(AbstractTypeChecker3 abstractTypeChecker3, KotlinType5 subType, KotlinType5 superType) {
        Intrinsics.m19859f(abstractTypeChecker3, "<this>");
        Intrinsics.m19859f(subType, "subType");
        Intrinsics.m19859f(superType, "superType");
        return AbstractTypeChecker2.m2649t(AbstractTypeChecker2.f2258a, abstractTypeChecker3, subType, superType, false, 8, null);
    }

    public /* synthetic */ NewKotlinTypeChecker2(KotlinTypeRefiner kotlinTypeRefiner, KotlinTypePreparator kotlinTypePreparator, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(kotlinTypeRefiner, (i9 & 2) != 0 ? KotlinTypePreparator.a.f2459a : kotlinTypePreparator);
    }
}
