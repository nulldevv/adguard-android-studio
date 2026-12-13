package p098J7;

import java.util.Collection;
import p009A8.KotlinType2;
import p009A8.TypeConstructor;
import p323e7.Unit;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: J7.e0, reason: use source file name */
/* JADX INFO: compiled from: SupertypeLoopChecker.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface SupertypeLoopChecker {

    /* JADX INFO: renamed from: J7.e0$a */
    /* JADX INFO: compiled from: SupertypeLoopChecker.kt */
    public static final class a implements SupertypeLoopChecker {

        /* JADX INFO: renamed from: a */
        public static final a f5865a = new a();

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p098J7.SupertypeLoopChecker
        /* JADX INFO: renamed from: a */
        public Collection<KotlinType2> mo6918a(TypeConstructor currentTypeConstructor, Collection<? extends KotlinType2> superTypes, Function1<? super TypeConstructor, ? extends Iterable<? extends KotlinType2>> neighbors, Function1<? super KotlinType2, Unit> reportLoop) {
            Intrinsics3.m34267g(currentTypeConstructor, "currentTypeConstructor");
            Intrinsics3.m34267g(superTypes, "superTypes");
            Intrinsics3.m34267g(neighbors, "neighbors");
            Intrinsics3.m34267g(reportLoop, "reportLoop");
            return superTypes;
        }
    }

    /* JADX INFO: renamed from: a */
    Collection<KotlinType2> mo6918a(TypeConstructor typeConstructor, Collection<? extends KotlinType2> collection, Function1<? super TypeConstructor, ? extends Iterable<? extends KotlinType2>> function1, Function1<? super KotlinType2, Unit> function2);
}
