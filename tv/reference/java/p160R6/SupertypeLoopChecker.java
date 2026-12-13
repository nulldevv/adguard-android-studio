package p160R6;

import java.util.Collection;
import p080I7.KotlinType2;
import p080I7.TypeConstructor;
import p376m6.Unit;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: R6.e0, reason: use source file name */
/* JADX INFO: compiled from: SupertypeLoopChecker.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface SupertypeLoopChecker {

    /* JADX INFO: renamed from: R6.e0$a */
    /* JADX INFO: compiled from: SupertypeLoopChecker.kt */
    public static final class a implements SupertypeLoopChecker {

        /* JADX INFO: renamed from: a */
        public static final a f5102a = new a();

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p160R6.SupertypeLoopChecker
        /* JADX INFO: renamed from: a */
        public Collection<KotlinType2> mo5800a(TypeConstructor currentTypeConstructor, Collection<? extends KotlinType2> superTypes, Function1<? super TypeConstructor, ? extends Iterable<? extends KotlinType2>> neighbors, Function1<? super KotlinType2, Unit> reportLoop) {
            Intrinsics.m19859f(currentTypeConstructor, "currentTypeConstructor");
            Intrinsics.m19859f(superTypes, "superTypes");
            Intrinsics.m19859f(neighbors, "neighbors");
            Intrinsics.m19859f(reportLoop, "reportLoop");
            return superTypes;
        }
    }

    /* JADX INFO: renamed from: a */
    Collection<KotlinType2> mo5800a(TypeConstructor typeConstructor, Collection<? extends KotlinType2> collection, Function1<? super TypeConstructor, ? extends Iterable<? extends KotlinType2>> function1, Function1<? super KotlinType2, Unit> function2);
}
