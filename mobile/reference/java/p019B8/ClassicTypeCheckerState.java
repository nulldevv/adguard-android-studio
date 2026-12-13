package p019B8;

import p009A8.AbstractTypeChecker3;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: B8.a, reason: use source file name */
/* JADX INFO: compiled from: ClassicTypeCheckerState.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ClassicTypeCheckerState {
    /* JADX INFO: renamed from: a */
    public static final AbstractTypeChecker3 m776a(boolean z9, boolean z10, ClassicTypeSystemContext typeSystemContext, KotlinTypePreparator kotlinTypePreparator, KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics3.m34267g(typeSystemContext, "typeSystemContext");
        Intrinsics3.m34267g(kotlinTypePreparator, "kotlinTypePreparator");
        Intrinsics3.m34267g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new AbstractTypeChecker3(z9, z10, true, typeSystemContext, kotlinTypePreparator, kotlinTypeRefiner);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ AbstractTypeChecker3 m777b(boolean z9, boolean z10, ClassicTypeSystemContext classicTypeSystemContext, KotlinTypePreparator kotlinTypePreparator, KotlinTypeRefiner kotlinTypeRefiner, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        if ((i10 & 4) != 0) {
            classicTypeSystemContext = NewKotlinTypeChecker4.f588a;
        }
        if ((i10 & 8) != 0) {
            kotlinTypePreparator = KotlinTypePreparator.a.f561a;
        }
        if ((i10 & 16) != 0) {
            kotlinTypeRefiner = KotlinTypeRefiner.a.f562a;
        }
        return m776a(z9, z10, classicTypeSystemContext, kotlinTypePreparator, kotlinTypeRefiner);
    }
}
