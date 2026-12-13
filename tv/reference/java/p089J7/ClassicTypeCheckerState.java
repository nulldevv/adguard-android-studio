package p089J7;

import p080I7.AbstractTypeChecker3;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: J7.a, reason: use source file name */
/* JADX INFO: compiled from: ClassicTypeCheckerState.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ClassicTypeCheckerState {
    /* JADX INFO: renamed from: a */
    public static final AbstractTypeChecker3 m2962a(boolean z9, boolean z10, ClassicTypeSystemContext typeSystemContext, KotlinTypePreparator kotlinTypePreparator, KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.m19859f(typeSystemContext, "typeSystemContext");
        Intrinsics.m19859f(kotlinTypePreparator, "kotlinTypePreparator");
        Intrinsics.m19859f(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new AbstractTypeChecker3(z9, z10, true, typeSystemContext, kotlinTypePreparator, kotlinTypeRefiner);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ AbstractTypeChecker3 m2963b(boolean z9, boolean z10, ClassicTypeSystemContext classicTypeSystemContext, KotlinTypePreparator kotlinTypePreparator, KotlinTypeRefiner kotlinTypeRefiner, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            z10 = true;
        }
        if ((i9 & 4) != 0) {
            classicTypeSystemContext = NewKotlinTypeChecker4.f2486a;
        }
        if ((i9 & 8) != 0) {
            kotlinTypePreparator = KotlinTypePreparator.a.f2459a;
        }
        if ((i9 & 16) != 0) {
            kotlinTypeRefiner = KotlinTypeRefiner.a.f2460a;
        }
        return m2962a(z9, z10, classicTypeSystemContext, kotlinTypePreparator, kotlinTypeRefiner);
    }
}
